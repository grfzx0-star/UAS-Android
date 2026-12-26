#!/usr/bin/env python3
"""Phase 1 UI smoke verification for the UAS-Android foundation.

Runs against an already-booted emulator with the debug APK installed and the
main activity launched. Dumps the UI hierarchy, drives the password generator
and the strength checker, and exits non-zero with a diagnostic on the first
failed assertion.
"""
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET
from pathlib import Path

OUT = Path("artifacts")
OUT.mkdir(exist_ok=True)


def adb(*args, check=True):
    return subprocess.run(["adb", *args], check=check, text=True, capture_output=True)


def ui():
    adb("shell", "uiautomator", "dump", "/sdcard/window.xml")
    adb("pull", "/sdcard/window.xml", str(OUT / "window.xml"))
    root = ET.parse(OUT / "window.xml").getroot()
    return list(root.iter("node"))


def text_values(nodes):
    return [n.attrib.get("text", "") for n in nodes if n.attrib.get("text")]


def bounds(node):
    m = re.search(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", node.attrib.get("bounds", ""))
    if not m:
        raise AssertionError(f"Node has no usable bounds: {node.attrib}")
    x1, y1, x2, y2 = map(int, m.groups())
    return x1, y1, x2, y2


def tap(node):
    x1, y1, x2, y2 = bounds(node)
    adb("shell", "input", "tap", str((x1 + x2) // 2), str((y1 + y2) // 2))
    time.sleep(1)


nodes = ui()
visible = text_values(nodes)
required = ["Password Tools", "Password Generator", "Strength Checker", "Generate password"]
missing = [label for label in required if not any(label in value for value in visible)]
if missing:
    raise AssertionError("Required UI labels missing: " + ", ".join(missing))

length_node = next(
    (n for n in nodes if re.fullmatch(r"Length: \d+ characters", n.attrib.get("text", ""))), None
)
if length_node is None:
    raise AssertionError("Password length label not found")

slider = next((n for n in nodes if "SeekBar" in n.attrib.get("class", "")), None)
if slider is None:
    raise AssertionError("Accessible password-length slider not found")
x1, y1, x2, y2 = bounds(slider)
adb(
    "shell", "input", "swipe",
    str(x1 + int((x2 - x1) * 0.25)), str((y1 + y2) // 2),
    str(x1 + int((x2 - x1) * 0.75)), str((y1 + y2) // 2),
    "350",
)
time.sleep(1)
nodes = ui()
lengths = [
    int(m.group(1))
    for value in text_values(nodes)
    if (m := re.fullmatch(r"Length: (\d+) characters", value))
]
if not lengths or lengths[0] == 18:
    raise AssertionError("Slider did not change the selected password length")

generate = next((n for n in nodes if n.attrib.get("text") == "Generate password"), None)
if generate is None:
    raise AssertionError("Generate password control not found after slider interaction")
tap(generate)
nodes = ui()
generated = [
    v for v in text_values(nodes)
    if re.fullmatch(rf"[A-Za-z0-9!@#%+=?]{{{lengths[0]}}}", v)
]
if not generated:
    raise AssertionError("Generated password missing or has an unexpected length")
print(f"PASS: generated password length = {lengths[0]} (value intentionally not logged)")

nodes = ui()
field = next((n for n in nodes if "Enter a password to evaluate" in n.attrib.get("text", "")), None)
if field is None:
    raise AssertionError("Strength Checker input not found")
tap(field)
adb("shell", "input", "text", "Aa1234567890")
time.sleep(1)
nodes = ui()
if not any("Heuristic estimate: Good" in v for v in text_values(nodes)):
    raise AssertionError("Strength Checker did not display the expected local estimate")
print("PASS: Strength Checker responded to test input")

sys.exit(0)

#!/usr/bin/env bash
# Phase 1 AVD smoke orchestration. Invoked from the workflow as a single line:
#   bash .github/scripts/verify_phase1_smoke.sh
# The android-emulator-runner action executes the `script:` input line by line,
# so multi-line shell constructs and heredocs must live in a file like this one.
set +e

mkdir -p artifacts

adb install -r app/build/outputs/apk/debug/app-debug.apk
INSTALL_STATUS=$?

if [ "$INSTALL_STATUS" -eq 0 ]; then
  adb shell am force-stop com.uas.android
  adb shell am start -n com.uas.android/.MainActivity
  sleep 5
  python3 .github/scripts/verify_phase1_ui.py
  TEST_STATUS=$?
else
  echo "FAIL: adb install exited with $INSTALL_STATUS"
  TEST_STATUS=$INSTALL_STATUS
fi

adb logcat -d -t 5000 > artifacts/logcat.txt
adb shell screencap -p /sdcard/uas-phase1-screen.png
adb pull /sdcard/uas-phase1-screen.png artifacts/uas-phase1-screen.png

if grep -E "FATAL EXCEPTION|ANR in com.uas.android" artifacts/logcat.txt; then
  echo "FAIL: crash or ANR marker found in logcat"
  TEST_STATUS=1
fi

exit "$TEST_STATUS"

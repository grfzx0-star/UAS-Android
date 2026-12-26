package com.uas.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.security.SecureRandom

private val accentPalette = listOf(
    Color(0xFF3157D5), Color(0xFF008577), Color(0xFF8A45B6),
    Color(0xFFE05A36), Color(0xFFB04472), Color(0xFF394B59)
)

// Labels used by screen readers (TalkBack) for the accent swatches.
private val accentLabels = listOf("Blue", "Teal", "Purple", "Orange", "Rose", "Slate")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PasswordToolsApp() }
    }
}

@Composable
private fun PasswordToolsApp() {
    var selectedAccent by rememberSaveable { mutableIntStateOf(0) }
    val accent = accentPalette[selectedAccent]
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = accent,
            secondary = accent,
            tertiary = accent,
            background = Color(0xFFF7F8FC),
            surface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            PasswordToolsScreen(selectedAccent) { selectedAccent = it }
        }
    }
}

@Composable
private fun PasswordToolsScreen(selectedAccent: Int, onAccentSelected: (Int) -> Unit) {
    var passwordLength by rememberSaveable { mutableIntStateOf(18) }
    // Password values stay in composition memory and are not written to saved instance state.
    var generatedPassword by remember { mutableStateOf("") }
    var passwordToCheck by remember { mutableStateOf("") }

    val clipboard = LocalClipboardManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            // targetSdk 35 lays out edge-to-edge, so keep content clear of system bars and cutouts.
            .safeDrawingPadding()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Password Tools", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Private by design · Works offline", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Appearance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Choose an accent color", style = MaterialTheme.typography.bodySmall)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    accentPalette.forEachIndexed { index, color ->
                        val isSelected = selectedAccent == index
                        val label = accentLabels.getOrElse(index) { "Accent ${index + 1}" }
                        Surface(
                            modifier = Modifier
                                .size(36.dp)
                                .semantics {
                                    contentDescription = "$label accent color"
                                    selected = isSelected
                                }
                                .border(
                                    width = if (isSelected) 3.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.onSurface else Color.LightGray,
                                    shape = CircleShape
                                )
                                .padding(3.dp)
                                .background(color, CircleShape)
                                .clickable(role = Role.RadioButton) { onAccentSelected(index) },
                            color = color,
                            shape = CircleShape
                        ) {}
                    }
                }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Password Generator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Length: $passwordLength characters")
                Slider(value = passwordLength.toFloat(), onValueChange = { passwordLength = it.toInt() }, valueRange = 8f..40f, steps = 31)
                Button(onClick = { generatedPassword = generatePassword(passwordLength) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Generate password")
                }
                if (generatedPassword.isNotEmpty()) {
                    SelectionContainer {
                        Text(
                            generatedPassword,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background, RoundedCornerShape(8.dp)).padding(12.dp)
                        )
                    }
                    Button(
                        onClick = { clipboard.setText(AnnotatedString(generatedPassword)) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Copy password")
                    }
                }
            }
        }

        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Strength Checker", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                TextField(
                    value = passwordToCheck,
                    onValueChange = { passwordToCheck = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Enter a password to evaluate") },
                    singleLine = true,
                    // Password keyboard type keeps IME suggestions and learning disabled.
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )
                if (passwordToCheck.isNotEmpty()) {
                    Text("Heuristic estimate: ${estimateStrength(passwordToCheck)}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    Text("This is a local estimate, not a security guarantee.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Spacer(modifier = Modifier.height(2.dp))
    }
}

private const val LOWER_CHARS = "abcdefghijkmnopqrstuvwxyz"
private const val UPPER_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ"
private const val DIGIT_CHARS = "23456789"
private const val SYMBOL_CHARS = "!@#%+=?"

private fun generatePassword(length: Int): String {
    val random = SecureRandom()
    val classes = listOf(LOWER_CHARS, UPPER_CHARS, DIGIT_CHARS, SYMBOL_CHARS)
    val chars = ArrayList<Char>(length)
    // Guarantee at least one character from every required character class.
    classes.forEach { chars.add(it[random.nextInt(it.length)]) }
    val alphabet = classes.joinToString("")
    while (chars.size < length) chars.add(alphabet[random.nextInt(alphabet.length)])
    // Fisher-Yates shuffle so the guaranteed characters are not at fixed positions.
    for (i in chars.lastIndex downTo 1) {
        val j = random.nextInt(i + 1)
        val swap = chars[i]
        chars[i] = chars[j]
        chars[j] = swap
    }
    return chars.joinToString("")
}

private fun estimateStrength(password: String): String {
    var score = 0
    if (password.length >= 12) score++
    if (password.length >= 16) score++
    if (password.any(Char::isLowerCase) && password.any(Char::isUpperCase)) score++
    if (password.any(Char::isDigit)) score++
    if (password.any { !it.isLetterOrDigit() }) score++
    return when (score) {
        in 0..1 -> "Weak"
        2 -> "Fair"
        3 -> "Good"
        else -> "Strong"
    }
}

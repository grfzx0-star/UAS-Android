package com.uas.android

import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.os.Build
import android.os.Bundle
import android.os.PersistableBundle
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.uas.android.ui.theme.AccentPalette
import com.uas.android.ui.theme.UasTheme
import java.security.SecureRandom
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PasswordToolsApp() }
    }
}

@Composable
private fun PasswordToolsApp() {
    var selectedAccent by rememberSaveable { mutableIntStateOf(0) }
    UasTheme(accentIndex = selectedAccent) {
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

    val context = LocalContext.current
    val clipboardManager = remember(context) {
        requireNotNull(context.getSystemService(ClipboardManager::class.java)) {
            "ClipboardManager is unavailable"
        }
    }
    var copiedPassword by remember { mutableStateOf("") }
    var copyCount by remember { mutableIntStateOf(0) }
    var passwordVisible by remember { mutableStateOf(false) }

    // Clear the copied password from the shared clipboard after a short timeout.
    // Note: this timer lives in the composition, so a configuration change cancels it.
    LaunchedEffect(copyCount) {
        if (copyCount == 0) return@LaunchedEffect
        delay(CLIPBOARD_CLEAR_TIMEOUT_MS)
        val current = clipboardManager.primaryClip
            ?.takeIf { it.itemCount > 0 }
            ?.getItemAt(0)
            ?.coerceToText(context)
            ?.toString()
        if (copiedPassword.isNotEmpty() && current == copiedPassword) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                clipboardManager.clearPrimaryClip()
            } else {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""))
            }
        }
        copiedPassword = ""
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 28.dp),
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
                    AccentPalette.forEachIndexed { index, color ->
                        Surface(
                            modifier = Modifier.size(36.dp).border(
                                width = if (selectedAccent == index) 3.dp else 1.dp,
                                color = if (selectedAccent == index) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outlineVariant,
                                shape = CircleShape
                            ).padding(3.dp).background(color, CircleShape).clickable { onAccentSelected(index) },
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
                        onClick = {
                            val clip = ClipData.newPlainText("password", generatedPassword)
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                // Mark the clip as sensitive so clipboard previews do not show it.
                                clip.description.extras = PersistableBundle().apply {
                                    putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true)
                                }
                            }
                            clipboardManager.setPrimaryClip(clip)
                            copiedPassword = generatedPassword
                            copyCount++
                        },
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
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        TextButton(onClick = { passwordVisible = !passwordVisible }) {
                            Text(if (passwordVisible) "Hide" else "Show")
                        }
                    }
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

private const val CLIPBOARD_CLEAR_TIMEOUT_MS = 30_000L

private fun generatePassword(length: Int): String {
    val alphabet = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#%+=?"
    val random = SecureRandom()
    return buildString(length) { repeat(length) { append(alphabet[random.nextInt(alphabet.length)]) } }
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

package org.voiceline.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.ScreenSpec
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun FunctionalEntryScreen(nav: NavHostController, spec: ScreenSpec, role: UserRole? = null) {
    when (spec.number) {
        4 -> SignInForm(nav, role)
        5 -> PinForm(nav)
        6 -> ConsentForm(nav)
        8 -> NotificationPrivacyForm(nav)
        else -> EntryInformationScreen(nav, spec)
    }
}

@Composable
private fun EntryInformationScreen(nav: NavHostController, spec: ScreenSpec) {
    ScreenColumn {
        BrandHeader(spec.header, if (spec.allowBack) ({ nav.popBackStack() }) else null, showProfile = false)
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
            Text(spec.title, style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(10.dp))
            Text(spec.subtitle, style = MaterialTheme.typography.bodyLarge, color = MutedText)
            Spacer(Modifier.height(28.dp))
            spec.cards.forEach { item ->
                VoiceLineCard { Text(item.first, style = MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp)); Text(item.second, style = MaterialTheme.typography.bodyMedium, color = MutedText) }
                Spacer(Modifier.height(12.dp))
            }
            spec.notice?.let { PrivacyNoticeCard(it); Spacer(Modifier.height(16.dp)) }
            PrimaryButton(spec.primaryLabel) { nav.navigate(spec.nextRoute) }
            if (spec.number == 2) TextButton(onClick = { nav.navigate(Routes.Role) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Choose workspace or browse 48 screens") }
        }
    }
}

@Composable
private fun SignInForm(nav: NavHostController, role: UserRole?) {
    var identity by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val valid = identity.contains("@") && password.length >= 6
    EntryFormShell(nav, "Sign in", "Welcome back", "Use your private account details. Nothing sensitive appears in notifications.") {
        OutlinedTextField(identity, { identity = it }, Modifier.fillMaxWidth(), label = { Text("Email address") }, leadingIcon = { Icon(Icons.Outlined.Email, null) }, singleLine = true, isError = submitted && !identity.contains("@"), supportingText = { if (submitted && !identity.contains("@")) Text("Enter a valid email address") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it }, Modifier.fillMaxWidth(), label = { Text("Password") }, leadingIcon = { Icon(Icons.Outlined.Lock, null) }, singleLine = true, visualTransformation = PasswordVisualTransformation(), isError = submitted && password.length < 6, supportingText = { if (submitted && password.length < 6) Text("Password must contain at least 6 characters") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password))
        Spacer(Modifier.height(20.dp))
        PrimaryButton(if (loading) "Signing in…" else "Sign in", {
            submitted = true
            if (valid && !loading) {
                loading = true
                scope.launch {
                    delay(600)
                    val destination = when (role) {
                        UserRole.PROVIDER -> Routes.ProviderHome
                        UserRole.ADMIN -> Routes.AdminHome
                        else -> if (role == UserRole.CLIENT) Routes.ClientHome else Routes.CreatePin
                    }
                    nav.navigate(destination) {
                        if (role != null) popUpTo(nav.graph.id) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            }
        }, Modifier, !loading)
        TextButton(onClick = { }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Use a one-time code") }
        TextButton(onClick = { nav.navigate(Routes.Role) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Switch workspace") }
    }
}

@Composable
private fun PinForm(nav: NavHostController) {
    var pin by remember { mutableStateOf("") }; var confirm by remember { mutableStateOf("") }; var submitted by remember { mutableStateOf(false) }
    val valid = pin.length == 4 && pin.all(Char::isDigit) && pin == confirm
    EntryFormShell(nav, "Secure your account", "Create a private PIN", "VoiceLine locks after inactivity or when you use Quick exit.") {
        OutlinedTextField(pin, { if (it.length <= 4) pin = it.filter(Char::isDigit) }, Modifier.fillMaxWidth(), label = { Text("4-digit PIN") }, singleLine = true, visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword), isError = submitted && pin.length != 4)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(confirm, { if (it.length <= 4) confirm = it.filter(Char::isDigit) }, Modifier.fillMaxWidth(), label = { Text("Confirm PIN") }, singleLine = true, visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword), isError = submitted && confirm != pin, supportingText = { if (submitted && confirm != pin) Text("PINs do not match") })
        Spacer(Modifier.height(20.dp)); PrimaryButton("Create PIN") { submitted = true; if (valid) nav.navigate(Routes.Consent) }
        TextButton(onClick = { nav.navigate(Routes.Consent) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Set up later") }
    }
}

@Composable
private fun ConsentForm(nav: NavHostController) {
    var telehealth by remember { mutableStateOf(false) }; var health by remember { mutableStateOf(false) }; var research by remember { mutableStateOf(false) }
    EntryFormShell(nav, "Consent", "Before you continue", "Required choices are separate from optional research participation.") {
        ConsentToggle("Telehealth consultation", "Required to consult a provider", telehealth) { telehealth = it }
        ConsentToggle("Health information use", "Required to provide and document care", health) { health = it }
        ConsentToggle("Anonymous service research", "Optional; does not affect your care", research) { research = it }
        Spacer(Modifier.height(18.dp)); PrimaryButton("Accept required choices", { nav.navigate(Routes.NotificationPrivacy) }, Modifier, telehealth && health)
        TextButton(onClick = { }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Read consent details") }
    }
}

@Composable
private fun NotificationPrivacyForm(nav: NavHostController) {
    var neutral by remember { mutableStateOf(true) }; var previews by remember { mutableStateOf(false) }; var lockAfterExit by remember { mutableStateOf(true) }
    EntryFormShell(nav, "Notification privacy", "Keep alerts discreet", "These settings help on shared phones and lock screens.") {
        ConsentToggle("Neutral notification text", "Show “You have an update”", neutral) { neutral = it }
        ConsentToggle("Show message previews", "May reveal care information", previews) { previews = it }
        ConsentToggle("Lock after Quick exit", "Require your PIN to return", lockAfterExit) { lockAfterExit = it }
        Spacer(Modifier.height(18.dp)); PrimaryButton("Save privacy settings") { nav.navigate(Routes.Role) }
    }
}

@Composable
private fun ConsentToggle(title: String, subtitle: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) { Text(title, style = MaterialTheme.typography.titleMedium); Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText) }
        Switch(checked, onChecked)
    }
    HorizontalDivider(color = SoftGrey)
}

@Composable
private fun EntryFormShell(nav: NavHostController, header: String, title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit) {
    ScreenColumn {
        BrandHeader(header, { nav.popBackStack() }, showProfile = false)
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
            Text(title, style = MaterialTheme.typography.headlineLarge); Spacer(Modifier.height(8.dp)); Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MutedText); Spacer(Modifier.height(24.dp)); content()
        }
    }
}

@Composable
private fun PrivacyNoticeCard(text: String) {
    Surface(color = QuietBlue, shape = MaterialTheme.shapes.medium) { Text(text, Modifier.padding(16.dp), style = MaterialTheme.typography.bodyMedium, color = VoiceBlack) }
}

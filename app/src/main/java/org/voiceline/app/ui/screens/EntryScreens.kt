package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) { delay(900); onFinished() }
    Box(Modifier.fillMaxSize().background(LineCobalt), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(shape = RoundedCornerShape(26.dp), color = Color.White, modifier = Modifier.size(112.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Text("L", color = LineCobalt, style = MaterialTheme.typography.displaySmall)
                    Box(Modifier.size(12.dp).background(SignalYellow).align(Alignment.TopCenter).offset(y = 20.dp))
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("VoiceLine", color = Color.White, style = MaterialTheme.typography.headlineLarge)
            Text("Private support. Your voice.", color = Color.White.copy(alpha = .8f))
        }
    }
}

@Composable
fun WelcomeScreen(onContinue: () -> Unit) {
    ScreenColumn {
        Spacer(Modifier.height(44.dp))
        VoiceLineLogo(Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.weight(.6f))
        Box(Modifier.fillMaxWidth().padding(24.dp).height(230.dp).background(QuietBlue, RoundedCornerShape(32.dp)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(90.dp).background(LineCobalt, RoundedCornerShape(28.dp)), contentAlignment = Alignment.Center) {
                    Text("Li", color = Color.White, style = MaterialTheme.typography.headlineLarge)
                }
                Spacer(Modifier.height(18.dp))
                Text("Care that listens", style = MaterialTheme.typography.headlineMedium)
            }
        }
        Column(Modifier.padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Private sexual and reproductive health support—wherever you are.", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text("Connect with verified professionals, ask questions safely, and keep control of your care.", color = MutedText, textAlign = TextAlign.Center)
            Spacer(Modifier.height(28.dp))
            PrimaryButton("Get started", onContinue)
            Spacer(Modifier.height(14.dp))
            Text("If you are in immediate danger, contact local emergency services.", style = MaterialTheme.typography.bodyMedium, color = MutedText, textAlign = TextAlign.Center)
        }
        Spacer(Modifier.weight(1f))
    }
}

@Composable
fun RoleScreen(onRole: (UserRole) -> Unit, onDemo: () -> Unit) {
    ScreenColumn {
        BrandHeader(showProfile = false)
        Column(Modifier.padding(24.dp).verticalScroll(rememberScrollState())) {
            Text("How will you use VoiceLine?", style = MaterialTheme.typography.headlineMedium)
            Text("Choose your secure workspace.", color = MutedText)
            Spacer(Modifier.height(28.dp))
            RoleCard(Icons.Outlined.Person, "I need support", "Book care, message providers and join consultations.") { onRole(UserRole.CLIENT) }
            Spacer(Modifier.height(14.dp))
            RoleCard(Icons.Outlined.HealthAndSafety, "I am a provider", "Manage consultations, notes and follow-up care.") { onRole(UserRole.PROVIDER) }
            Spacer(Modifier.height(14.dp))
            RoleCard(Icons.Outlined.AdminPanelSettings, "Administration", "Verification, safety and service controls.") { onRole(UserRole.ADMIN) }
            Spacer(Modifier.height(30.dp))
            SecondaryButton("Explore demo app", onDemo)
            Spacer(Modifier.height(16.dp))
            Text("Demo mode uses sample information and does not connect to live services.", style = MaterialTheme.typography.bodyMedium, color = MutedText, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun RoleCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    VoiceLineCard(onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).background(QuietBlue, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = LineCobalt) }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) { Text(title, style = MaterialTheme.typography.titleLarge); Text(subtitle, color = MutedText) }
            Icon(Icons.Outlined.ArrowForward, null, tint = LineCobalt)
        }
    }
}

@Composable
fun SignInScreen(role: UserRole, onBack: () -> Unit, onSignedIn: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    ScreenColumn {
        BrandHeader("Sign in", onBack, showProfile = false)
        Column(Modifier.padding(24.dp).verticalScroll(rememberScrollState())) {
            Text(when (role) { UserRole.CLIENT -> "Welcome back"; UserRole.PROVIDER -> "Provider access"; UserRole.ADMIN -> "Admin access" }, style = MaterialTheme.typography.headlineMedium)
            Text("Your session is private and protected.", color = MutedText)
            Spacer(Modifier.height(28.dp))
            OutlinedTextField(email, { email = it }, label = { Text("Email or phone") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true)
            Spacer(Modifier.height(14.dp))
            OutlinedTextField(
                password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true,
                visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = { IconButton({ visible = !visible }) { Icon(if (visible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility, null) } }
            )
            TextButton(onClick = {}) { Text("Forgot password?") }
            Spacer(Modifier.height(14.dp))
            PrimaryButton("Sign in", onSignedIn)
            Spacer(Modifier.height(12.dp))
            SecondaryButton("Continue in demo mode", onSignedIn)
        }
    }
}

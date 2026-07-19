package org.voiceline.app.ui.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun DeviceCheckScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Device check", { nav.popBackStack() })
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Text("Let's make sure everything is ready for your consultation.", color = MutedText)
            Spacer(Modifier.height(14.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.HealthAndSafety, "Dr Amina Okafor", "Nurse (SRH) • Today at 10:30", trailing = "20 min") }
            Spacer(Modifier.height(14.dp))
            CameraPlaceholder("Your camera preview", "R", Modifier.fillMaxWidth().height(220.dp))
            Spacer(Modifier.height(14.dp))
            VoiceLineCard {
                CheckRow(Icons.Outlined.Videocam, "Camera", "Front camera")
                HorizontalDivider(Modifier.padding(vertical = 10.dp))
                CheckRow(Icons.Outlined.Mic, "Microphone", "Built-in microphone")
                HorizontalDivider(Modifier.padding(vertical = 10.dp))
                CheckRow(Icons.Outlined.VolumeUp, "Speaker", "Built-in speaker")
            }
            Spacer(Modifier.height(12.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Lock, "Private and secure", "Your consultation is confidential.") }
            Spacer(Modifier.height(14.dp))
            PrimaryButton("Join consultation") { nav.navigate(Routes.Permissions) }
        }
    }
}

@Composable
private fun CheckRow(icon: ImageVector, title: String, subtitle: String) {
    InfoRow(icon, title, subtitle, SuccessGreen, "Ready")
}

@Composable
fun PermissionsScreen(nav: NavHostController) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        nav.navigate(Routes.Waiting) { popUpTo(Routes.Permissions) { inclusive = true } }
    }
    ScreenColumn {
        BrandHeader("Permissions needed", { nav.popBackStack() })
        Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("We need access to your camera and microphone", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Text("This helps you have a smooth, secure consultation with your provider.", color = MutedText, textAlign = TextAlign.Center)
            Spacer(Modifier.height(24.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Videocam, "Camera access", "Lets your provider see you during the consultation.", trailing = "Required") }
            Spacer(Modifier.height(12.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Mic, "Microphone access", "Lets your provider hear you clearly.", trailing = "Required") }
            Spacer(Modifier.height(24.dp))
            PrimaryButton("Allow camera & microphone") { launcher.launch(arrayOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO)) }
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Join with audio only") { launcher.launch(arrayOf(Manifest.permission.RECORD_AUDIO)) }
            TextButton(onClick = {}) { Text("How VoiceLine protects you") }
        }
    }
}

@Composable
fun WaitingRoomScreen(nav: NavHostController) {
    var seconds by remember { mutableIntStateOf(134) }
    LaunchedEffect(Unit) { while (true) { delay(1000); seconds++ } }
    ScreenColumn {
        BrandHeader("Private waiting room", { nav.popBackStack() })
        Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(32.dp))
            CircularProgressIndicator(color = LineCobalt, strokeWidth = 3.dp, modifier = Modifier.size(54.dp))
            Spacer(Modifier.height(28.dp))
            Text("Your provider will join shortly", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Text("Thanks for your patience. We've let your provider know you're here.", color = MutedText, textAlign = TextAlign.Center)
            Spacer(Modifier.height(30.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.HealthAndSafety, "Dr Amina Okafor", "Nurse (SRH) • 20 min", trailing = "10:30") }
            Spacer(Modifier.height(12.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Schedule, "Time waiting", "We'll notify you when your provider joins.", trailing = "%02d:%02d".format(seconds / 60, seconds % 60)) }
            Spacer(Modifier.height(12.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Shield, "You're in a private space", "Only your provider can enter this room.") }
            Spacer(Modifier.weight(1f))
            PrimaryButton("Simulate provider joining") { nav.navigate(Routes.LiveCall) }
            TextButton(onClick = {}) { Text("Need help?") }
        }
    }
}

@Composable
fun LiveCallScreen(nav: NavHostController, providerMode: Boolean) {
    var mic by remember { mutableStateOf(true) }
    var camera by remember { mutableStateOf(true) }
    var speaker by remember { mutableStateOf(true) }
    var showMore by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(1122) }
    LaunchedEffect(Unit) { while (true) { delay(1000); seconds++ } }
    Box(Modifier.fillMaxSize().background(Color(0xFF171A21)).windowInsetsPadding(WindowInsets.safeDrawing)) {
        CameraPlaceholder(if (providerMode) "River23" else "Dr Amina Okafor", if (providerMode) "R" else "AO", Modifier.fillMaxSize(), dark = true)
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            StatusPill("Secure • Private", SuccessGreen)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("%02d:%02d".format(seconds / 60, seconds % 60), color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(10.dp))
                TextButton(onClick = { nav.navigate(Routes.Welcome) { popUpTo(nav.graph.id) { inclusive = true }; launchSingleTop = true } }, colors = ButtonDefaults.textButtonColors(contentColor = Color.White)) { Text("Quick exit") }
            }
        }
        CameraPlaceholder(if (providerMode) "You" else "You", if (providerMode) "AO" else "R", Modifier.align(Alignment.TopEnd).padding(top = 70.dp, end = 16.dp).size(105.dp, 145.dp), dark = false)
        Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(16.dp)) {
            if (providerMode) {
                VoiceLineCard(onClick = { nav.navigate(Routes.Notes) }) { InfoRow(Icons.Outlined.Description, "Share resource or take notes", "Keep the call active while documenting", SignalYellow, "Open") }
                Spacer(Modifier.height(10.dp))
            } else {
                Surface(shape = RoundedCornerShape(30.dp), color = Color.White.copy(alpha = .94f), modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("You can pause or leave at any time.", modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp), style = MaterialTheme.typography.bodyMedium)
                }
                Spacer(Modifier.height(10.dp))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                CallControl(if (mic) Icons.Outlined.Mic else Icons.Outlined.MicOff, "Mic", mic) { mic = !mic }
                CallControl(if (camera) Icons.Outlined.Videocam else Icons.Outlined.VideocamOff, "Camera", camera) { camera = !camera }
                CallControl(if (providerMode) Icons.Outlined.Description else Icons.Outlined.MoreHoriz, if (providerMode) "Notes" else "More", true) { if (providerMode) nav.navigate(Routes.Notes) else showMore = true }
                CallControl(Icons.Filled.CallEnd, "End", false, DangerRed) { nav.navigate(if (providerMode) Routes.Notes else Routes.Complete) { popUpTo(if (providerMode) Routes.ProviderCall else Routes.LiveCall) { inclusive = true } } }
            }
        }
        if (showMore) AlertDialog(
            onDismissRequest = { showMore = false },
            title = { Text("Consultation options") },
            text = { Column { TextButton(onClick = { speaker = !speaker }) { Text(if (speaker) "Use earpiece" else "Use speaker") }; TextButton(onClick = { showMore = false; nav.navigate(Routes.Connection) }) { Text("Open private chat") }; TextButton(onClick = { showMore = false; nav.navigate(Routes.Safety) }) { Text("Safety support") } } },
            confirmButton = { TextButton(onClick = { showMore = false }) { Text("Close") } }
        )
    }
}

@Composable
private fun CallControl(icon: ImageVector, label: String, active: Boolean, color: Color = Color.White, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(onClick, Modifier.size(48.dp).background(if (color == DangerRed) DangerRed else Color.White.copy(alpha = .95f), CircleShape)) {
            Icon(icon, label, tint = if (color == DangerRed) Color.White else if (active) VoiceBlack else DangerRed)
        }
        Text(label, color = Color.White, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun ConnectionScreen(nav: NavHostController) {
    Box(Modifier.fillMaxSize().background(Color(0xFF22252D)).windowInsetsPadding(WindowInsets.safeDrawing)) {
        CameraPlaceholder("Dr Amina Okafor", "AO", Modifier.fillMaxSize(), dark = true)
        VoiceLineCard(Modifier.align(Alignment.Center).padding(18.dp)) {
            Box(Modifier.size(54.dp).background(SignalYellow.copy(alpha = .2f), CircleShape).align(Alignment.CenterHorizontally), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.SignalCellularAlt, null, tint = SignalYellow) }
            Spacer(Modifier.height(12.dp))
            Text("Your connection is unstable", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            Text("Video quality may improve if you switch.", color = MutedText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(18.dp))
            PrimaryButton("Switch to audio") { nav.popBackStack() }
            Spacer(Modifier.height(8.dp)); SecondaryButton("Retry video") { nav.popBackStack() }
            TextButton(onClick = { nav.popBackStack() }, modifier = Modifier.fillMaxWidth()) { Text("Continue in chat") }
        }
    }
}

@Composable
fun SafetySupportScreen(nav: NavHostController) {
    Box(Modifier.fillMaxSize().background(Color(0xFF252830)).windowInsetsPadding(WindowInsets.safeDrawing)) {
        CameraPlaceholder("Active consultation", "AO", Modifier.fillMaxSize(), dark = true)
        Surface(Modifier.align(Alignment.BottomCenter).fillMaxWidth(), shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp), color = Color.White) {
            Column(Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) { IconButton({ nav.popBackStack() }) { Icon(Icons.Outlined.Close, "Close") } }
                Text("Need support right now?", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Text("You're in control. Choose what feels right for you.", color = MutedText, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(18.dp))
                SafetyChoice(Icons.Outlined.Pause, "Pause consultation", "Take a break and return anytime.") { nav.popBackStack() }
                SafetyChoice(Icons.Outlined.MarkUnreadChatAlt, "Message provider privately", "Share something privately.") { nav.popBackStack() }
                SafetyChoice(Icons.Outlined.ExitToApp, "Leave quietly", "End the call and return home.") { nav.navigate(Routes.ClientHome) { popUpTo(Routes.LiveCall) { inclusive = true } } }
                VoiceLineCard { InfoRow(Icons.Outlined.WarningAmber, "Get immediate help", "Contact local support or emergency services.", SignalYellow) }
                Spacer(Modifier.height(10.dp)); Text("Emergency services vary by location. Use this option if you are in immediate danger.", style = MaterialTheme.typography.bodyMedium, color = MutedText, textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
private fun SafetyChoice(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    VoiceLineCard(onClick = onClick) { InfoRow(icon, title, subtitle) }; Spacer(Modifier.height(9.dp))
}

@Composable
fun SessionCompleteScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Session complete", { nav.navigate(Routes.ClientHome) }, showProfile = false)
        Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(60.dp).background(SignalYellow, CircleShape), contentAlignment = Alignment.Center) { Icon(Icons.Outlined.Check, null, tint = VoiceBlack) }
            Spacer(Modifier.height(16.dp)); Text("Your consultation is complete", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Text("Thanks for speaking with Dr Amina Okafor.", color = MutedText)
            Spacer(Modifier.height(22.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Schedule, "Duration", "24 minutes", trailing = "Complete") }
            Spacer(Modifier.height(18.dp)); SectionTitle("Here's a summary of your care")
            VoiceLineCard { InfoRow(Icons.Outlined.Description, "Advice shared", "Personalised information and support") }
            Spacer(Modifier.height(9.dp)); VoiceLineCard { InfoRow(Icons.Outlined.Medication, "Prescription", "1 item prescribed", SignalYellow) }
            Spacer(Modifier.height(9.dp)); VoiceLineCard { InfoRow(Icons.Outlined.Event, "Follow-up", "As needed") }
            Spacer(Modifier.height(18.dp)); SecondaryButton("View care plan") { nav.navigate(Routes.Appointments) }
            Spacer(Modifier.height(9.dp)); PrimaryButton("Done") { nav.navigate(Routes.ClientHome) { popUpTo(Routes.ClientHome) { inclusive = false } } }
            Spacer(Modifier.height(18.dp)); Text("How was your experience today?", style = MaterialTheme.typography.titleMedium)
            Row { repeat(5) { IconButton({}) { Icon(Icons.Outlined.StarOutline, "Rate ${it + 1}", tint = LineCobalt) } } }
        }
    }
}

@Composable
private fun CameraPlaceholder(label: String, initials: String, modifier: Modifier, dark: Boolean = false) {
    Box(
        modifier.clip(RoundedCornerShape(20.dp)).background(
            Brush.linearGradient(if (dark) listOf(Color(0xFF35415A), Color(0xFF141820)) else listOf(QuietBlue, Color(0xFFDCE5FF)))
        ), contentAlignment = Alignment.Center
    ) {
        InitialsAvatar(initials, 78.dp, if (dark) LineCobalt else VoiceBlack)
        Surface(Modifier.align(Alignment.BottomStart).padding(12.dp), color = Color.Black.copy(alpha = .6f), shape = RoundedCornerShape(8.dp)) { Text(label, color = Color.White, modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)) }
    }
}

package org.voiceline.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun AdminHomeScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader()
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Text("Good morning, Admin.", style = MaterialTheme.typography.headlineMedium)
            Text("Here's what's happening today.", color = MutedText)
            Spacer(Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { Metric("Active consultations", "128", "+12%", Modifier.weight(1f)); Metric("Providers online", "42", "+5%", Modifier.weight(1f)) }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { Metric("Waiting clients", "37", "−8%", Modifier.weight(1f)); Metric("Safety escalations", "6", "+20%", Modifier.weight(1f)) }
            Spacer(Modifier.height(22.dp)); SectionTitle("Requires your attention")
            AdminAction(Icons.Outlined.VerifiedUser, "3 provider verifications", "Awaiting review") { nav.navigate(Routes.Verification) }
            AdminAction(Icons.Outlined.Shield, "2 safety escalations", "Need assignment") { nav.navigate(Routes.SafetyCentre) }
            AdminAction(Icons.Outlined.Schedule, "12 consultations waiting", "Over 15 minutes") { nav.navigate(Routes.Services) }
            AdminAction(Icons.Outlined.Tune, "Service controls", "Availability and notices") { nav.navigate(Routes.Services) }
            Spacer(Modifier.height(16.dp)); SecondaryButton("Return to role selection") { nav.navigate(Routes.Role) { popUpTo(Routes.AdminHome) { inclusive = true } } }
        }
    }
}

@Composable
private fun Metric(label: String, value: String, change: String, modifier: Modifier) {
    VoiceLineCard(modifier) { Text(label, color = MutedText); Text(value, style = MaterialTheme.typography.headlineMedium); Text(change + " vs last 7 days", color = if (change.startsWith("−")) DangerRed else SuccessGreen, style = MaterialTheme.typography.bodyMedium) }
}

@Composable
private fun AdminAction(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    VoiceLineCard(onClick = onClick) { InfoRow(icon, title, subtitle, trailing = "Open") }; Spacer(Modifier.height(9.dp))
}

@Composable
fun VerificationScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Verification review", { nav.popBackStack() })
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            VoiceLineCard { Row(verticalAlignment = Alignment.CenterVertically) { InitialsAvatar("AO", 60.dp); Spacer(Modifier.width(14.dp)); Column { Text("Amina Okafor", style = MaterialTheme.typography.titleLarge); Text("Nurse (SRH)", color = MutedText); Text("Applicant ID: PV-2025-0412", color = MutedText) } } }
            Spacer(Modifier.height(12.dp)); VoiceLineCard { VerificationRow("Professional certificate"); VerificationRow("Practice licence"); VerificationRow("Government ID"); VerificationRow("Proof of address") }
            Spacer(Modifier.height(12.dp)); VoiceLineCard { InfoRow(Icons.Outlined.Security, "Identity match", "Match confirmed", SuccessGreen, "Verified") }
            Spacer(Modifier.height(10.dp)); VoiceLineCard { InfoRow(Icons.Outlined.School, "Safeguarding training", "Valid until 12 May 2026", SuccessGreen, "Complete") }
            Spacer(Modifier.height(18.dp)); SecondaryButton("Request information") {}; Spacer(Modifier.height(8.dp)); PrimaryButton("Approve provider") { nav.popBackStack() }; TextButton({}, Modifier.fillMaxWidth()) { Text("Decline", color = DangerRed) }
        }
    }
}

@Composable
private fun VerificationRow(label: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Outlined.CheckCircle, null, tint = LineCobalt); Spacer(Modifier.width(10.dp)); Text(label, Modifier.weight(1f)); Text("Verified", color = SuccessGreen) }
}

@Composable
fun SafetyCentreScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Safety centre", { nav.popBackStack() })
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Row(verticalAlignment = Alignment.CenterVertically) { Text("Active escalations", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.weight(1f)); StatusPill("6", DangerRed) }
            Spacer(Modifier.height(16.dp))
            Escalation("Critical", "River23", "Suicidal thoughts", "12m ago", DangerRed)
            Escalation("High", "StarGirl", "Intimate partner violence", "25m ago", Color(0xFFFF7A00))
            Escalation("High", "BlueMoon", "Coercive sexual experience", "47m ago", Color(0xFFFF7A00))
            Escalation("Review", "QuietOne", "Parental disclosure concern", "1h ago", LineCobalt)
            Spacer(Modifier.height(12.dp)); PrimaryButton("Open escalation protocol") {}
        }
    }
}

@Composable
private fun Escalation(level: String, alias: String, reason: String, time: String, color: Color) {
    VoiceLineCard {
        Row { StatusPill(level, color); Spacer(Modifier.weight(1f)); Text(time, color = MutedText) }
        Spacer(Modifier.height(8.dp)); Text("Client • $alias", style = MaterialTheme.typography.titleLarge); Text(reason, color = MutedText); Spacer(Modifier.height(8.dp)); Text("Assigned to  T. Moyo", style = MaterialTheme.typography.bodyMedium)
    }; Spacer(Modifier.height(9.dp))
}

@Composable
fun ServiceControlsScreen(nav: NavHostController) {
    val services = remember { mutableStateListOf(true, true, true, true) }
    ScreenColumn {
        BrandHeader("Service controls", { nav.popBackStack() })
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Text("Service availability", style = MaterialTheme.typography.headlineMedium); Text("Manage categories, providers and wait times.", color = MutedText)
            Spacer(Modifier.height(16.dp))
            listOf("Contraception" to "12 online • 8 min", "STI support" to "9 online • 12 min", "Period health" to "8 online • 10 min", "Relationships" to "7 online • 15 min").forEachIndexed { index, item ->
                VoiceLineCard { Row(verticalAlignment = Alignment.CenterVertically) { InitialsAvatar((index + 1).toString(), 38.dp, if (index % 2 == 0) LineCobalt else SignalYellow); Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { Text(item.first, style = MaterialTheme.typography.titleMedium); Text(item.second, color = MutedText) }; Switch(services[index], { services[index] = it }, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = LineCobalt)) } }; Spacer(Modifier.height(9.dp))
            }
            Spacer(Modifier.height(10.dp)); Text("Content notice", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField("VoiceLine is a private space for sexual and reproductive health support. In an emergency, call your local emergency number.", {}, modifier = Modifier.fillMaxWidth(), minLines = 4)
            Spacer(Modifier.height(16.dp)); VoiceLineCard { InfoRow(Icons.Outlined.CheckCircle, "All changes ready to publish", "4 services updated • Notice updated", SignalYellow) }
            Spacer(Modifier.height(14.dp)); PrimaryButton("Publish changes") { nav.popBackStack() }
        }
    }
}

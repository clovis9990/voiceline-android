package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import org.voiceline.app.model.DemoData
import org.voiceline.app.model.ProviderPresence
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun ProviderHomeScreen(nav: NavHostController) {
    var presence by remember { mutableStateOf(ProviderPresence.AVAILABLE_NOW) }
    var requestVisible by remember { mutableStateOf(true) }

    ScreenColumn {
        BrandHeader()
        Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
            Text("Good morning, Amina.", style = MaterialTheme.typography.headlineMedium)
            Text("You have 4 consultations today.", color = MutedText)
            Spacer(Modifier.height(18.dp))

            VoiceLineCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(44.dp).background(
                            if (presence == ProviderPresence.AVAILABLE_NOW) SuccessGreen.copy(alpha = .12f) else QuietBlue,
                            RoundedCornerShape(12.dp)
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Outlined.WifiTethering,
                            null,
                            tint = if (presence == ProviderPresence.AVAILABLE_NOW) SuccessGreen else LineCobalt
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Immediate consultations", style = MaterialTheme.typography.titleMedium)
                        Text(
                            when (presence) {
                                ProviderPresence.AVAILABLE_NOW -> "You can receive new requests"
                                ProviderPresence.BUSY -> "You are marked busy"
                                ProviderPresence.SCHEDULED_ONLY -> "Scheduled appointments only"
                                ProviderPresence.OFFLINE -> "You will not receive requests"
                            },
                            color = MutedText
                        )
                    }
                    Switch(
                        checked = presence == ProviderPresence.AVAILABLE_NOW,
                        onCheckedChange = {
                            presence = if (it) ProviderPresence.AVAILABLE_NOW else ProviderPresence.SCHEDULED_ONLY
                        }
                    )
                }
            }

            if (presence == ProviderPresence.AVAILABLE_NOW && requestVisible) {
                Spacer(Modifier.height(14.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = QuietBlue),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                Modifier.size(10.dp).background(SignalYellow, RoundedCornerShape(50)),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("New consultation request", color = LineCobalt, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.weight(1f))
                            Text("30 sec", color = MutedText)
                        }
                        Spacer(Modifier.height(14.dp))
                        Text(DemoData.immediateRequest.service, style = MaterialTheme.typography.titleLarge)
                        Text(DemoData.immediateRequest.reason, color = MutedText)
                        Spacer(Modifier.height(10.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Videocam, null, tint = LineCobalt, modifier = Modifier.size(19.dp))
                            Spacer(Modifier.width(7.dp))
                            Text("Video • about ${DemoData.immediateRequest.estimatedDurationMinutes} min", color = MutedText)
                        }
                        Spacer(Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            SecondaryButton("Decline", { requestVisible = false }, Modifier.weight(1f))
                            PrimaryButton("Accept", {
                                requestVisible = false
                                presence = ProviderPresence.BUSY
                                nav.navigate(Routes.Briefing)
                            }, Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            VoiceLineCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InitialsAvatar("R", 50.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("River23", style = MaterialTheme.typography.titleLarge)
                        Text("10:30 • Contraception advice", color = MutedText)
                    }
                    StatusPill("Next")
                }
                Spacer(Modifier.height(16.dp))
                PrimaryButton("Review session briefing") { nav.navigate(Routes.Briefing) }
            }
            Spacer(Modifier.height(22.dp))
            SectionTitle("Today")
            ProviderAgenda("11:15", "QuietOne", "Period health", "Confirmed")
            ProviderAgenda("13:30", "BlueMoon", "STI support", "Confirmed")
            ProviderAgenda("15:00", "StarGirl", "Relationships", "Review")
            Spacer(Modifier.height(22.dp))
            SectionTitle("Quick actions")
            VoiceLineCard { InfoRow(Icons.Outlined.Description, "Draft notes", "2 consultations need completion", SignalYellow, "Open") }
            Spacer(Modifier.height(10.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.MarkUnreadChatAlt, "Client messages", "3 unread conversations", trailing = "Open") }
            Spacer(Modifier.height(10.dp))
            SecondaryButton("Return to role selection") {
                nav.navigate(Routes.Role) { popUpTo(Routes.ProviderHome) { inclusive = true } }
            }
        }
    }
}

@Composable
private fun ProviderAgenda(time: String, alias: String, reason: String, status: String) {
    VoiceLineCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(time, color = LineCobalt, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(alias, style = MaterialTheme.typography.titleMedium)
                Text(reason, color = MutedText)
            }
            StatusPill(status, if (status == "Review") SignalYellow else SuccessGreen)
        }
    }
    Spacer(Modifier.height(9.dp))
}

@Composable
fun SessionBriefingScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Session briefing", nav::popBackStack)
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            Text("Your next consultation", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))
            VoiceLineCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InitialsAvatar("R", 54.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("River23", style = MaterialTheme.typography.titleLarge)
                        Text("Age 18–21", color = MutedText)
                    }
                    Text("10:30", fontWeight = FontWeight.Bold)
                }
                HorizontalDivider(Modifier.padding(vertical = 14.dp))
                BriefRow(Icons.Outlined.Forum, "Reason for visit", "Contraception advice")
                BriefRow(Icons.Outlined.Badge, "Preferred pronouns", "they / them")
                BriefRow(Icons.Outlined.ChatBubbleOutline, "Communication needs", "Prefers text chat if needed")
                BriefRow(Icons.Outlined.VerifiedUser, "Consent status", "Consent confirmed", SuccessGreen)
                BriefRow(Icons.Outlined.Shield, "Safety flag", "No active concerns", SuccessGreen)
            }
            Spacer(Modifier.height(12.dp))
            VoiceLineCard { InfoRow(Icons.Outlined.Lock, "Private and secure", "The consultation uses a private, expiring room.") }
            Spacer(Modifier.height(18.dp))
            PrimaryButton("Open consultation room") { nav.navigate(Routes.ProviderCall) }
        }
    }
}

@Composable
private fun BriefRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    valueColor: Color = VoiceBlack
) {
    Row(Modifier.fillMaxWidth().padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = LineCobalt, modifier = Modifier.size(21.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, color = MutedText, style = MaterialTheme.typography.bodyMedium)
            Text(value, color = valueColor, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun ClinicalNotesScreen(nav: NavHostController) {
    var notes by remember { mutableStateOf("Client seeking contraception advice. Discussed options, side effects and access.") }
    var assessment by remember { mutableStateOf("No immediate clinical concerns. Client feels informed and comfortable.") }
    ScreenColumn {
        BrandHeader("Clinical notes", nav::popBackStack)
        Column(Modifier.padding(18.dp).verticalScroll(rememberScrollState())) {
            VoiceLineCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InitialsAvatar("R")
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("River23 • Call active", style = MaterialTheme.typography.titleMedium)
                        Text("Secure • 22:17", color = SuccessGreen)
                    }
                    Icon(Icons.Outlined.Videocam, null, tint = LineCobalt)
                }
            }
            Spacer(Modifier.height(12.dp))
            StatusPill("Autosaved • Provider only", LineCobalt)
            Spacer(Modifier.height(16.dp))
            NoteField("Consultation notes", notes) { notes = it }
            Spacer(Modifier.height(12.dp))
            NoteField("Assessment", assessment) { assessment = it }
            Spacer(Modifier.height(12.dp))
            NoteField("Advice", "Discussed LARC, pill and emergency contraception.") {}
            Spacer(Modifier.height(12.dp))
            NoteField("Follow-up", "Client to reach out if needed.") {}
            Spacer(Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SecondaryButton("Save draft", nav::popBackStack, Modifier.weight(1f))
                PrimaryButton("Complete", {
                    nav.navigate(Routes.ProviderHome) {
                        popUpTo(Routes.ProviderHome) { inclusive = false }
                    }
                }, Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun NoteField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value,
        onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        minLines = 3,
        shape = RoundedCornerShape(14.dp)
    )
}
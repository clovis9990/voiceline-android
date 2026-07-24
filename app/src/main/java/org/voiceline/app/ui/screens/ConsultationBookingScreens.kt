package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.voiceline.app.model.ConsultationMode
import org.voiceline.app.model.DemoData
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

@Composable
fun ConsultationChoiceScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Start a consultation", nav::popBackStack)
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text("How would you like to consult?", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Text(
                "Choose immediate support or reserve a time that works for you.",
                color = MutedText
            )
            Spacer(Modifier.height(24.dp))

            ConsultationPathCard(
                icon = Icons.Outlined.Bolt,
                title = "Talk to a provider now",
                description = "We’ll match you with an available, verified provider.",
                meta = "Typical wait: 5–10 minutes",
                primary = true
            ) { nav.navigate(Routes.ConsultNow) }

            Spacer(Modifier.height(14.dp))

            ConsultationPathCard(
                icon = Icons.Outlined.CalendarMonth,
                title = "Book for later",
                description = "Choose a provider, date and consultation time.",
                meta = "Appointments from today onward",
                primary = false
            ) { nav.navigate(Routes.BookLater) }

            Spacer(Modifier.height(20.dp))
            VoiceLineCard {
                InfoRow(
                    Icons.Outlined.PhoneInTalk,
                    "Weak internet?",
                    "Choose audio during booking or switch during the consultation."
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "VoiceLine is not an emergency service. For immediate danger, contact local emergency services.",
                style = MaterialTheme.typography.bodySmall,
                color = MutedText
            )
        }
    }
}

@Composable
private fun ConsultationPathCard(
    icon: ImageVector,
    title: String,
    description: String,
    meta: String,
    primary: Boolean,
    onClick: () -> Unit
) {
    val background = if (primary) LineCobalt else Color.White
    val foreground = if (primary) Color.White else VoiceBlack
    val secondary = if (primary) Color.White.copy(alpha = 0.78f) else MutedText

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = background),
        elevation = CardDefaults.cardElevation(defaultElevation = if (primary) 4.dp else 1.dp)
    ) {
        Column(Modifier.padding(20.dp)) {
            Box(
                Modifier
                    .size(48.dp)
                    .background(
                        if (primary) Color.White.copy(alpha = 0.14f) else QuietBlue,
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = if (primary) SignalYellow else LineCobalt)
            }
            Spacer(Modifier.height(18.dp))
            Text(title, style = MaterialTheme.typography.titleLarge, color = foreground)
            Spacer(Modifier.height(6.dp))
            Text(description, color = secondary)
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Schedule, null, tint = secondary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(7.dp))
                Text(meta, color = secondary, style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Outlined.ArrowForward, null, tint = foreground)
            }
        }
    }
}

@Composable
fun ConsultNowScreen(nav: NavHostController) {
    var reason by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf("General support") }
    var selectedMode by remember { mutableStateOf(ConsultationMode.VIDEO) }

    ScreenColumn {
        BrandHeader("Talk to a provider now", nav::popBackStack)
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text("Tell us what you need", style = MaterialTheme.typography.headlineMedium)
            Text("This helps us find the right available provider.", color = MutedText)
            Spacer(Modifier.height(20.dp))

            Text("Type of support", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            listOf("General support", "Contraception", "STI support", "Relationships").forEach { service ->
                SelectableRow(
                    label = service,
                    selected = selectedService == service,
                    onClick = { selectedService = service }
                )
                Spacer(Modifier.height(8.dp))
            }

            Spacer(Modifier.height(12.dp))
            Text("How would you like to connect?", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModeChip("Video", Icons.Outlined.Videocam, selectedMode == ConsultationMode.VIDEO, Modifier.weight(1f)) { selectedMode = ConsultationMode.VIDEO }
                ModeChip("Audio", Icons.Outlined.Call, selectedMode == ConsultationMode.AUDIO, Modifier.weight(1f)) { selectedMode = ConsultationMode.AUDIO }
                ModeChip("Chat", Icons.Outlined.ChatBubbleOutline, selectedMode == ConsultationMode.CHAT, Modifier.weight(1f)) { selectedMode = ConsultationMode.CHAT }
            }

            Spacer(Modifier.height(20.dp))
            OutlinedTextField(
                value = reason,
                onValueChange = { reason = it },
                label = { Text("Briefly describe what you need") },
                placeholder = { Text("You can keep this short") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                shape = RoundedCornerShape(14.dp)
            )
            Spacer(Modifier.height(16.dp))
            VoiceLineCard {
                InfoRow(
                    Icons.Outlined.Timer,
                    "Estimated wait",
                    "About 5–10 minutes based on current availability",
                    SuccessGreen
                )
            }
            Spacer(Modifier.height(18.dp))
            PrimaryButton("Find an available provider") {
                nav.navigate(Routes.ImmediateWaiting)
            }
        }
    }
}

@Composable
fun ImmediateWaitingScreen(nav: NavHostController) {
    var keepWaiting by remember { mutableStateOf(true) }

    ScreenColumn {
        BrandHeader("Finding a provider", nav::popBackStack)
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            CircularProgressIndicator(color = LineCobalt, strokeWidth = 5.dp, modifier = Modifier.size(62.dp))
            Spacer(Modifier.height(24.dp))
            Text("We’re finding the right provider", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(
                if (keepWaiting) "Your request is active. You can leave this screen and we’ll notify you when a provider accepts."
                else "Your request is paused.",
                color = MutedText
            )
            Spacer(Modifier.height(22.dp))
            StatusPill("Estimated wait: 5–10 min", SuccessGreen)
            Spacer(Modifier.height(22.dp))

            VoiceLineCard {
                InfoRow(Icons.Outlined.HealthAndSafety, "Matching by service", "Verified providers with the right skills")
                HorizontalDivider(Modifier.padding(vertical = 12.dp))
                InfoRow(Icons.Outlined.NotificationsActive, "We’ll alert you", "You do not need to stay on this screen")
                HorizontalDivider(Modifier.padding(vertical = 12.dp))
                InfoRow(Icons.Outlined.Lock, "Private by design", "No call room opens until a provider accepts")
            }
            Spacer(Modifier.height(18.dp))

            PrimaryButton("Demo: provider accepted") {
                nav.navigate(Routes.DeviceCheck) {
                    popUpTo(Routes.ImmediateWaiting) { inclusive = true }
                }
            }
            Spacer(Modifier.height(10.dp))
            SecondaryButton(if (keepWaiting) "Pause request" else "Resume request") {
                keepWaiting = !keepWaiting
            }
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = { nav.navigate(Routes.BookLater) }) {
                Text("Book the earliest appointment instead")
            }
        }
    }
}

@Composable
fun BookLaterScreen(nav: NavHostController) {
    var selectedProviderId by remember { mutableStateOf(DemoData.amina.id) }
    var selectedSlotId by remember { mutableStateOf(DemoData.availabilitySlots.first().id) }
    var selectedMode by remember { mutableStateOf(ConsultationMode.VIDEO) }
    var confirmed by remember { mutableStateOf(false) }

    ScreenColumn {
        BrandHeader("Book for later", nav::popBackStack)
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            if (confirmed) {
                Text("Your consultation is booked", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(12.dp))
                VoiceLineCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        InitialsAvatar("AO", 52.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Dr Amina Okafor", style = MaterialTheme.typography.titleLarge)
                            Text("Today • 16:30", color = LineCobalt, fontWeight = FontWeight.Bold)
                            Text("Video consultation", color = MutedText)
                        }
                        StatusPill("Confirmed", SuccessGreen)
                    }
                }
                Spacer(Modifier.height(16.dp))
                VoiceLineCard {
                    InfoRow(Icons.Outlined.Notifications, "Reminders enabled", "Before your appointment and when your provider arrives")
                }
                Spacer(Modifier.height(20.dp))
                PrimaryButton("View consultations") {
                    nav.navigate(Routes.Appointments) {
                        popUpTo(Routes.BookLater) { inclusive = true }
                    }
                }
                return@Column
            }

            Text("Choose your appointment", style = MaterialTheme.typography.headlineMedium)
            Text("Select a provider or choose the earliest suitable time.", color = MutedText)
            Spacer(Modifier.height(20.dp))

            Text("Provider", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            listOf(DemoData.amina, DemoData.kaleb, DemoData.naledi).forEach { provider ->
                VoiceLineCard(onClick = { selectedProviderId = provider.id }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = selectedProviderId == provider.id, onClick = { selectedProviderId = provider.id })
                        Spacer(Modifier.width(6.dp))
                        InitialsAvatar(provider.initials, 44.dp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(provider.name, style = MaterialTheme.typography.titleMedium)
                            Text(provider.nextAvailableLabel, color = MutedText)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            Spacer(Modifier.height(12.dp))
            Text("Available times", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            DemoData.availabilitySlots
                .filter { it.providerId == selectedProviderId && it.available }
                .forEach { slot ->
                    SelectableRow(
                        label = "${slot.dateLabel} at ${slot.timeLabel}",
                        selected = selectedSlotId == slot.id,
                        onClick = { selectedSlotId = slot.id }
                    )
                    Spacer(Modifier.height(8.dp))
                }

            Spacer(Modifier.height(12.dp))
            Text("Consultation mode", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ModeChip("Video", Icons.Outlined.Videocam, selectedMode == ConsultationMode.VIDEO, Modifier.weight(1f)) { selectedMode = ConsultationMode.VIDEO }
                ModeChip("Audio", Icons.Outlined.Call, selectedMode == ConsultationMode.AUDIO, Modifier.weight(1f)) { selectedMode = ConsultationMode.AUDIO }
                ModeChip("Chat", Icons.Outlined.ChatBubbleOutline, selectedMode == ConsultationMode.CHAT, Modifier.weight(1f)) { selectedMode = ConsultationMode.CHAT }
            }

            Spacer(Modifier.height(20.dp))
            PrimaryButton("Confirm appointment") { confirmed = true }
        }
    }
}

@Composable
private fun SelectableRow(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) QuietBlue else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) LineCobalt else SoftBorder)
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = selected, onClick = onClick)
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun ModeChip(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) LineCobalt else Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) LineCobalt else SoftBorder)
    ) {
        Column(
            Modifier.padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, null, tint = if (selected) Color.White else LineCobalt)
            Spacer(Modifier.height(5.dp))
            Text(label, color = if (selected) Color.White else VoiceBlack, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
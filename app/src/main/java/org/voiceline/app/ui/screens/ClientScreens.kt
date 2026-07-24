package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.voiceline.app.model.BookingType
import org.voiceline.app.model.DemoData
import org.voiceline.app.model.Provider
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

private data class ClientTab(val label: String, val icon: ImageVector, val route: String)
private val clientTabs = listOf(
    ClientTab("Home", Icons.Outlined.Home, Routes.ClientHome),
    ClientTab("Providers", Icons.Outlined.HealthAndSafety, Routes.Providers),
    ClientTab("Visits", Icons.Outlined.CalendarMonth, Routes.Appointments),
    ClientTab("Messages", Icons.Outlined.ChatBubbleOutline, Routes.Messages),
    ClientTab("Profile", Icons.Outlined.PersonOutline, Routes.Profile)
)

@Composable
private fun ClientScaffold(nav: NavHostController, selected: String, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                clientTabs.forEach { tab ->
                    NavigationBarItem(
                        selected = selected == tab.route,
                        onClick = { if (selected != tab.route) nav.navigate(tab.route) { launchSingleTop = true } },
                        icon = { Icon(tab.icon, tab.label) },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(indicatorColor = QuietBlue, selectedIconColor = LineCobalt)
                    )
                }
            }
        }, content = content
    )
}

@Composable
fun ClientHomeScreen(nav: NavHostController) = ClientScaffold(nav, Routes.ClientHome) { padding ->
    LazyColumn(
        Modifier.fillMaxSize().padding(padding).windowInsetsPadding(WindowInsets.statusBars),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item { BrandHeader() }
        item {
            Column(Modifier.padding(20.dp)) {
                Text("Good morning, River.", style = MaterialTheme.typography.headlineMedium)
                Text("What kind of support feels right today?", color = MutedText)
                Spacer(Modifier.height(20.dp))

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    VoiceLineCard(
                        modifier = Modifier.weight(1f),
                        onClick = { nav.navigate(Routes.ConsultNow) }
                    ) {
                        Box(
                            Modifier.size(44.dp).background(LineCobalt, RoundedCornerShape(13.dp)),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Outlined.Bolt, null, tint = SignalYellow) }
                        Spacer(Modifier.height(14.dp))
                        Text("Talk now", style = MaterialTheme.typography.titleLarge)
                        Text("Match with an available provider", color = MutedText)
                        Spacer(Modifier.height(10.dp))
                        Text("Usually 5–10 min", color = SuccessGreen, fontWeight = FontWeight.Bold)
                    }
                    VoiceLineCard(
                        modifier = Modifier.weight(1f),
                        onClick = { nav.navigate(Routes.BookLater) }
                    ) {
                        Box(
                            Modifier.size(44.dp).background(QuietBlue, RoundedCornerShape(13.dp)),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Outlined.CalendarMonth, null, tint = LineCobalt) }
                        Spacer(Modifier.height(14.dp))
                        Text("Book later", style = MaterialTheme.typography.titleLarge)
                        Text("Choose a provider and time", color = MutedText)
                        Spacer(Modifier.height(10.dp))
                        Text("Times from today", color = LineCobalt, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(Modifier.height(22.dp))
                SectionTitle("Next consultation")
                VoiceLineCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        InitialsAvatar("AO", 50.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Today at 10:30", color = LineCobalt, fontWeight = FontWeight.Bold)
                            Text("Dr Amina Okafor", style = MaterialTheme.typography.titleLarge)
                            Text("Contraception advice • 20 min", color = MutedText)
                        }
                        StatusPill("Confirmed", SuccessGreen)
                    }
                    Spacer(Modifier.height(16.dp))
                    PrimaryButton("Prepare for consultation") { nav.navigate(Routes.DeviceCheck) }
                }

                Spacer(Modifier.height(24.dp))
                SectionTitle("Find support")
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ServiceTile("Contraception", Icons.Outlined.Shield, LineCobalt, Modifier.weight(1f)) { nav.navigate(Routes.ConsultationChoice) }
                    ServiceTile("STI support", Icons.Outlined.Biotech, SignalYellow, Modifier.weight(1f)) { nav.navigate(Routes.ConsultationChoice) }
                }
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ServiceTile("Period health", Icons.Outlined.WaterDrop, LineCobalt, Modifier.weight(1f)) { nav.navigate(Routes.ConsultationChoice) }
                    ServiceTile("Relationships", Icons.Outlined.Forum, SignalYellow, Modifier.weight(1f)) { nav.navigate(Routes.ConsultationChoice) }
                }
                Spacer(Modifier.height(24.dp))
                SectionTitle("Your space")
                VoiceLineCard(onClick = { nav.navigate(Routes.Messages) }) {
                    InfoRow(Icons.Outlined.ChatBubbleOutline, "Messages", "1 new private message", trailing = "Open")
                }
                Spacer(Modifier.height(10.dp))
                VoiceLineCard(onClick = { nav.navigate(Routes.Appointments) }) {
                    InfoRow(Icons.Outlined.Description, "Care plans", "Advice and follow-up from your visits")
                }
            }
        }
    }
}

@Composable
private fun ServiceTile(label: String, icon: ImageVector, color: Color, modifier: Modifier, onClick: () -> Unit) {
    VoiceLineCard(modifier, onClick) {
        Box(
            Modifier.size(42.dp).background(color, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) { Icon(icon, null, tint = if (color == SignalYellow) VoiceBlack else Color.White) }
        Spacer(Modifier.height(12.dp))
        Text(label, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
fun ProvidersScreen(nav: NavHostController) = ClientScaffold(nav, Routes.Providers) { padding ->
    Column(Modifier.fillMaxSize().padding(padding).windowInsetsPadding(WindowInsets.statusBars)) {
        BrandHeader()
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("Find a provider", style = MaterialTheme.typography.headlineMedium)
                Text("Verified professionals who listen without judgement.", color = MutedText)
                Spacer(Modifier.height(8.dp))
            }
            item {
                OutlinedTextField(
                    "",
                    {},
                    placeholder = { Text("Search by topic or provider") },
                    leadingIcon = { Icon(Icons.Outlined.Search, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp)
                )
            }
            items(listOf(DemoData.amina, DemoData.kaleb, DemoData.naledi)) { provider ->
                ProviderCard(provider, onTalkNow = { nav.navigate(Routes.ConsultNow) }, onBook = { nav.navigate(Routes.BookLater) })
            }
        }
    }
}

@Composable
private fun ProviderCard(provider: Provider, onTalkNow: () -> Unit, onBook: () -> Unit) {
    VoiceLineCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            InitialsAvatar(provider.initials, 52.dp, if (provider.available) LineCobalt else MutedText)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(provider.name, style = MaterialTheme.typography.titleLarge)
                Text(provider.credential, color = MutedText)
                Text(provider.speciality, color = MutedText)
            }
            StatusPill(if (provider.available) "Available now" else "Later", if (provider.available) SuccessGreen else MutedText)
        }
        Spacer(Modifier.height(8.dp))
        Text(provider.nextAvailableLabel, color = MutedText)
        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (provider.available) SecondaryButton("Talk now", onTalkNow, Modifier.weight(1f))
            PrimaryButton("Book", onBook, Modifier.weight(1f))
        }
    }
}

@Composable
fun AppointmentsScreen(nav: NavHostController) = ClientScaffold(nav, Routes.Appointments) { padding ->
    Column(Modifier.fillMaxSize().padding(padding).windowInsetsPadding(WindowInsets.statusBars)) {
        BrandHeader()
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("Consultations", style = MaterialTheme.typography.headlineMedium)
                Text("Immediate and scheduled care in one place.", color = MutedText)
            }
            items(DemoData.appointments) { appointment ->
                VoiceLineCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        InitialsAvatar(appointment.provider.initials)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(appointment.provider.name, style = MaterialTheme.typography.titleMedium)
                            Text("${appointment.dateLabel} • ${appointment.timeLabel}", color = LineCobalt)
                            Text(appointment.reason, color = MutedText)
                        }
                        StatusPill(if (appointment.bookingType == BookingType.NOW) "Now" else "Scheduled")
                    }
                    Spacer(Modifier.height(14.dp))
                    PrimaryButton(if (appointment.dateLabel == "Today") "Prepare to join" else "View appointment") {
                        nav.navigate(if (appointment.dateLabel == "Today") Routes.DeviceCheck else Routes.ClientHome)
                    }
                }
            }
            item { PrimaryButton("Start a consultation") { nav.navigate(Routes.ConsultationChoice) } }
        }
    }
}

@Composable
fun MessagesScreen(nav: NavHostController) = ClientScaffold(nav, Routes.Messages) { padding ->
    Column(Modifier.fillMaxSize().padding(padding).windowInsetsPadding(WindowInsets.statusBars)) {
        BrandHeader()
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Text("Private messages", style = MaterialTheme.typography.headlineMedium)
                Text("Your messages stay inside VoiceLine.", color = MutedText)
            }
            items(DemoData.messages) { message ->
                VoiceLineCard {
                    Row {
                        InitialsAvatar(message.sender.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""), 44.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(message.sender, style = MaterialTheme.typography.titleMedium)
                            Text(message.message, color = MutedText)
                        }
                        Text(message.time, style = MaterialTheme.typography.bodyMedium, color = MutedText)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(nav: NavHostController) = ClientScaffold(nav, Routes.Profile) { padding ->
    Column(Modifier.fillMaxSize().padding(padding).windowInsetsPadding(WindowInsets.statusBars)) {
        BrandHeader()
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InitialsAvatar("R", 64.dp)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text("River23", style = MaterialTheme.typography.headlineMedium)
                        Text("Private client profile", color = MutedText)
                    }
                }
            }
            item { VoiceLineCard { InfoRow(Icons.Outlined.Lock, "Privacy and security", "PIN, devices and session controls") } }
            item { VoiceLineCard { InfoRow(Icons.Outlined.Language, "Language", "English") } }
            item { VoiceLineCard { InfoRow(Icons.Outlined.Notifications, "Notifications", "Discreet reminders enabled") } }
            item { VoiceLineCard { InfoRow(Icons.Outlined.HelpOutline, "Help and support", "Contact VoiceLine safely") } }
            item { SecondaryButton("Sign out") { nav.navigate(Routes.Welcome) { popUpTo(0) } } }
        }
    }
}
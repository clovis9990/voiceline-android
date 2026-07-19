package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.ScreenSpec
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

private val icons = listOf(Icons.Outlined.Shield, Icons.Outlined.HealthAndSafety, Icons.Outlined.ChatBubbleOutline, Icons.Outlined.Description)

@Composable
fun JourneyScreen(nav: NavHostController, spec: ScreenSpec) {
    ScreenColumn {
        BrandHeader(spec.header, onBack = if (spec.allowBack) ({ nav.popBackStack() }) else null, showProfile = spec.showProfile)
        Scaffold(
            containerColor = Color.White,
            bottomBar = { if (spec.section != "ENTRY & PRIVACY") RoleBottomBar(nav, spec) }
        ) { scaffoldPadding -> LazyColumn(Modifier.fillMaxSize().padding(scaffoldPadding), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { ScreenIntroduction(spec) }
            when (spec.section) {
                "CLIENT CARE", "PROVIDER WORKSPACE", "ADMIN & GOVERNANCE" -> {
                    spec.cards.chunked(2).forEach { row ->
                        item {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                row.forEach { card -> DashboardTile(card, Modifier.weight(1f)) }
                                if (row.size == 1) Spacer(Modifier.weight(1f))
                            }
                        }
                    }
                }
                "PROVIDER CONSULTATION" -> {
                    item { ConsultationPanel(spec.cards) }
                }
                else -> spec.cards.forEachIndexed { index, card ->
                    item { DetailRow(card, icons[index % icons.size], index) }
                }
            }
            spec.notice?.let { notice -> item { PrivacyNotice(notice) } }
            item {
                PrimaryButton(spec.primaryLabel) { nav.navigate(spec.nextRoute) }
                spec.secondaryLabel?.let { label ->
                    Spacer(Modifier.height(10.dp))
                    SecondaryButton(label) {
                        if (spec.number == 2) nav.navigate(Routes.Role) else nav.popBackStack()
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        } }
    }
}

private data class NavDestination(val label: String, val route: String, val icon: ImageVector)

@Composable
private fun RoleBottomBar(nav: NavHostController, spec: ScreenSpec) {
    val destinations = when {
        spec.section.startsWith("CLIENT") -> listOf(
            NavDestination("Home", Routes.ClientHome, Icons.Outlined.Home), NavDestination("Find care", Routes.Providers, Icons.Outlined.Search),
            NavDestination("My care", Routes.Appointments, Icons.Outlined.CalendarMonth), NavDestination("Privacy", Routes.Profile, Icons.Outlined.Lock)
        )
        spec.section.startsWith("PROVIDER") -> listOf(
            NavDestination("Home", Routes.ProviderHome, Icons.Outlined.Home), NavDestination("Queue", Routes.ProviderQueue, Icons.Outlined.List),
            NavDestination("Follow-ups", Routes.FollowUps, Icons.Outlined.EventNote), NavDestination("Resources", Routes.Resources, Icons.Outlined.MenuBook)
        )
        else -> listOf(
            NavDestination("Overview", Routes.AdminHome, Icons.Outlined.Dashboard), NavDestination("Safety", Routes.SafetyCentre, Icons.Outlined.Shield),
            NavDestination("Users", Routes.UserManagement, Icons.Outlined.PeopleOutline), NavDestination("Services", Routes.Services, Icons.Outlined.Tune)
        )
    }
    NavigationBar(containerColor = Color.White, tonalElevation = 4.dp) {
        destinations.forEach { item -> NavigationBarItem(
            selected = spec.route == item.route,
            onClick = { if (spec.route != item.route) nav.navigate(item.route) { launchSingleTop = true } },
            icon = { Icon(item.icon, item.label) }, label = { Text(item.label) },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = LineCobalt, selectedTextColor = LineCobalt, indicatorColor = QuietBlue, unselectedIconColor = MutedText, unselectedTextColor = MutedText)
        ) }
    }
}

@Composable
private fun ScreenIntroduction(spec: ScreenSpec) {
    Column {
        Text(spec.section, color = LineCobalt, style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(8.dp))
        Text(spec.title, style = MaterialTheme.typography.headlineMedium, color = VoiceBlack)
        Spacer(Modifier.height(6.dp))
        Text(spec.subtitle, style = MaterialTheme.typography.bodyLarge, color = MutedText)
    }
}

@Composable
private fun DetailRow(card: Triple<String, String, String?>, icon: ImageVector, index: Int) {
    VoiceLineCard {
        if (index == 0) InfoRow(icon, card.first, card.second, LineCobalt, card.third)
        else Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text(card.first, style = MaterialTheme.typography.titleMedium); Text(card.second, style = MaterialTheme.typography.bodyMedium, color = MutedText) }
            card.third?.let { Text(it, style = MaterialTheme.typography.labelLarge, color = LineCobalt) }
        }
    }
}

@Composable
private fun DashboardTile(card: Triple<String, String, String?>, modifier: Modifier) {
    Surface(modifier.heightIn(min = 142.dp), shape = RoundedCornerShape(18.dp), color = if (card.third == "Priority") Color(0xFFFFF1F1) else QuietBlue) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Box(Modifier.size(10.dp).background(SignalYellow, RoundedCornerShape(2.dp)))
            Spacer(Modifier.height(18.dp))
            Text(card.first, style = MaterialTheme.typography.titleMedium)
            Text(card.second, style = MaterialTheme.typography.bodyMedium, color = MutedText)
            card.third?.let { Text(it, color = LineCobalt, style = MaterialTheme.typography.labelLarge) }
        }
    }
}

@Composable
private fun ConsultationPanel(cards: List<Triple<String, String, String?>>) {
    Surface(shape = RoundedCornerShape(24.dp), color = VoiceBlack) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(10.dp).background(SuccessGreen, RoundedCornerShape(5.dp)))
                Spacer(Modifier.width(8.dp)); Text("SECURE SESSION", color = Color.White, style = MaterialTheme.typography.labelLarge)
            }
            cards.forEach { card ->
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White.copy(alpha = .10f)) {
                    Column(Modifier.fillMaxWidth().padding(14.dp)) {
                        Text(card.first, color = Color.White, style = MaterialTheme.typography.titleMedium)
                        Text(card.second, color = Color(0xFFE1E4EA), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun PrivacyNotice(text: String) {
    Surface(color = QuietBlue, shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(Icons.Outlined.Lock, null, tint = LineCobalt)
            Spacer(Modifier.width(12.dp)); Text(text, style = MaterialTheme.typography.bodyMedium, color = VoiceBlack)
        }
    }
}

@Composable
fun RoleGatewayScreen(nav: NavHostController) {
    ScreenColumn {
        BrandHeader("Choose workspace", { nav.popBackStack() }, showProfile = false)
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { ScreenIntroduction(ScreenSpec(0,"","ACCESS","","Where do you want to go?","Choose a role to test its complete journey.",emptyList(),"","")) }
            item { RoleCard("Client", "Care discovery, booking and private consultations", Icons.Outlined.PersonOutline, 16) { nav.navigate(Routes.signIn(UserRole.CLIENT)) } }
            item { RoleCard("Healthcare provider", "Queue, clinical tools and provider video flow", Icons.Outlined.HealthAndSafety, 16) { nav.navigate(Routes.signIn(UserRole.PROVIDER)) } }
            item { RoleCard("Administrator", "Verification, safety, services and governance", Icons.Outlined.AdminPanelSettings, 8) { nav.navigate(Routes.signIn(UserRole.ADMIN)) } }
            item { SecondaryButton("Browse all 48 numbered screens") { nav.navigate(Routes.Index) } }
        }
    }
}

@Composable
private fun RoleCard(title: String, subtitle: String, icon: ImageVector, count: Int, onClick: () -> Unit) {
    Surface(Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(20.dp), color = QuietBlue) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(50.dp).background(LineCobalt, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = Color.White) }
            Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)) { Text(title, style = MaterialTheme.typography.titleLarge); Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText) }
            StatusPill("$count")
        }
    }
}

@Composable
fun ScreenIndexScreen(nav: NavHostController, specs: List<ScreenSpec>) {
    ScreenColumn {
        BrandHeader("All 48 screens", { nav.popBackStack() })
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { Text("Tap any numbered destination", style = MaterialTheme.typography.headlineMedium); Text("8 entry · 8 client · 8 client call · 8 provider · 8 provider call · 8 admin", style = MaterialTheme.typography.bodyMedium, color = MutedText) }
            specs.groupBy { it.section }.forEach { (section, group) ->
                item { SectionTitle(section) }
                items(group.size) { i ->
                    val screen = group[i]
                    VoiceLineCard(onClick = { nav.navigate(screen.route) }) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            InitialsAvatar(screen.number.toString(), 38.dp)
                            Spacer(Modifier.width(12.dp)); Column { Text(screen.title, style = MaterialTheme.typography.titleMedium); Text(screen.subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText) }
                        }
                    }
                }
            }
        }
    }
}

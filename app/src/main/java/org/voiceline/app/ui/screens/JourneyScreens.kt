package org.voiceline.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.voiceline.app.ui.ScreenSpec
import org.voiceline.app.ui.components.*
import org.voiceline.app.ui.theme.*

/** Production-shaped destination used by the 48-screen contract. Each screen has
 * its own content, state copy and linked next action while sharing exact brand UI. */
@Composable
fun JourneyScreen(nav: NavHostController, spec: ScreenSpec) {
    ScreenColumn {
        BrandHeader(spec.header, onBack = if (spec.allowBack) ({ nav.popBackStack() }) else null, showProfile = spec.showProfile)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { BrandHero(spec.section, spec.title, spec.subtitle) }
            spec.cards.forEachIndexed { index, card ->
                item {
                    VoiceLineCard {
                        InfoRow(
                            icon = listOf(Icons.Outlined.Shield, Icons.Outlined.HealthAndSafety, Icons.Outlined.ChatBubbleOutline, Icons.Outlined.Description)[index % 4],
                            title = card.first,
                            subtitle = card.second,
                            tint = if (index % 2 == 0) LineCobalt else Color(0xFFD7A900),
                            trailing = card.third
                        )
                    }
                }
            }
            if (spec.notice != null) {
                item {
                    Surface(color = QuietBlue, shape = MaterialTheme.shapes.medium) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Outlined.Lock, null, tint = LineCobalt)
                            Spacer(Modifier.width(12.dp))
                            Text(spec.notice, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            item {
                Spacer(Modifier.height(4.dp))
                PrimaryButton(spec.primaryLabel, { nav.navigate(spec.nextRoute) })
                if (spec.secondaryLabel != null) {
                    Spacer(Modifier.height(10.dp))
                    SecondaryButton(spec.secondaryLabel, { nav.popBackStack() })
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun ScreenIndexScreen(nav: NavHostController, specs: List<ScreenSpec>) {
    ScreenColumn {
        BrandHeader("MVP screen index", { nav.popBackStack() })
        LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { BrandHero("QA & DEMO", "48 linked screens", "Open any accepted client, provider, consultation or admin destination.") }
            specs.groupBy { it.section }.forEach { (section, group) ->
                item { SectionTitle(section) }
                items(group.size) { i ->
                    val screen = group[i]
                    VoiceLineCard(onClick = { nav.navigate(screen.route) }) {
                        Text("${screen.number}. ${screen.title}", style = MaterialTheme.typography.titleMedium)
                        Text(screen.subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText)
                    }
                }
            }
        }
    }
}

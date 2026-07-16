package org.voiceline.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.voiceline.app.ui.theme.*

@Composable
fun VoiceLineLogo(modifier: Modifier = Modifier, compact: Boolean = false) {
    Row(modifier = modifier, verticalAlignment = Alignment.Bottom) {
        Text("Voice", fontSize = if (compact) 19.sp else 25.sp, fontWeight = FontWeight.Medium, color = VoiceBlack)
        Box(
            Modifier
                .height(if (compact) 25.dp else 32.dp)
                .width(if (compact) 20.dp else 25.dp)
                .border(if (compact) 2.dp else 3.dp, LineCobalt)
        ) {
            Text("L", color = LineCobalt, fontSize = if (compact) 18.sp else 23.sp, modifier = Modifier.align(Alignment.CenterStart))
        }
        Box(Modifier.width(if (compact) 9.dp else 12.dp).height(if (compact) 25.dp else 32.dp)) {
            Box(Modifier.width(if (compact) 6.dp else 8.dp).height(if (compact) 16.dp else 21.dp).background(LineCobalt).align(Alignment.BottomCenter))
            Box(Modifier.size(if (compact) 6.dp else 8.dp).background(SignalYellow).align(Alignment.TopCenter))
        }
        Text("ne", fontSize = if (compact) 19.sp else 25.sp, fontWeight = FontWeight.Medium, color = VoiceBlack)
    }
}

@Composable
fun BrandHeader(
    title: String? = null,
    onBack: (() -> Unit)? = null,
    showProfile: Boolean = true
) {
    Column(Modifier.fillMaxWidth().background(Color.White)) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            VoiceLineLogo(compact = true)
            if (showProfile) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Notifications, null, tint = VoiceBlack)
                    Spacer(Modifier.width(12.dp))
                    InitialsAvatar("AM", 32.dp, LineCobalt)
                }
            }
        }
        if (title != null) {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (onBack != null) {
                    IconButton(onClick = onBack) { Icon(Icons.Outlined.ArrowBack, "Back") }
                }
                Text(title, style = MaterialTheme.typography.titleMedium)
            }
        }
        Row(Modifier.fillMaxWidth().height(8.dp)) {
            Box(Modifier.weight(1f).fillMaxHeight().background(LineCobalt))
            Spacer(Modifier.width(10.dp))
            Box(Modifier.size(8.dp).background(SignalYellow))
            Spacer(Modifier.width(20.dp))
        }
    }
}

@Composable
fun InitialsAvatar(initials: String, size: androidx.compose.ui.unit.Dp = 44.dp, color: Color = LineCobalt) {
    Box(Modifier.size(size).clip(CircleShape).background(color), contentAlignment = Alignment.Center) {
        Text(initials, color = Color.White, fontWeight = FontWeight.Bold, fontSize = (size.value * .34f).sp)
    }
}

@Composable
fun VoiceLineCard(modifier: Modifier = Modifier, onClick: (() -> Unit)? = null, content: @Composable ColumnScope.() -> Unit) {
    val base = modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White)
        .border(1.dp, Color(0xFFE1E4EA), RoundedCornerShape(16.dp))
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
        .padding(16.dp)
    Column(base, content = content)
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = LineCobalt)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, LineCobalt),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = LineCobalt)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun InfoRow(icon: ImageVector, title: String, subtitle: String, tint: Color = LineCobalt, trailing: String? = null) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(tint.copy(alpha = .1f)), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = tint, modifier = Modifier.size(21.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText)
        }
        if (trailing != null) Text(trailing, style = MaterialTheme.typography.labelLarge, color = tint)
    }
}

@Composable
fun SectionTitle(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        if (action != null) TextButton(onClick = { onAction?.invoke() }) { Text(action) }
    }
}

@Composable
fun StatusPill(text: String, color: Color = SuccessGreen) {
    Surface(color = color.copy(alpha = .1f), shape = RoundedCornerShape(20.dp)) {
        Text(text, color = color, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
    }
}

@Composable
fun ScreenColumn(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize().background(Color.White).windowInsetsPadding(WindowInsets.safeDrawing),
        content = content
    )
}

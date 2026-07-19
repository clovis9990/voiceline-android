package org.voiceline.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.voiceline.app.ui.theme.*
import org.voiceline.app.R

@Composable
fun VoiceLineLogo(modifier: Modifier = Modifier, compact: Boolean = false) {
    Image(
        painter = painterResource(R.drawable.voiceline_wordmark),
        contentDescription = "VoiceLine",
        contentScale = ContentScale.Fit,
        modifier = modifier.width(if (compact) 112.dp else 196.dp).height(if (compact) 32.dp else 54.dp)
    )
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
        Row(Modifier.fillMaxWidth().height(10.dp), verticalAlignment = Alignment.Top) {
            Box(Modifier.width(10.dp).fillMaxHeight().background(LineCobalt))
            Box(Modifier.weight(1f).height(6.dp).background(LineCobalt))
            Spacer(Modifier.width(10.dp))
            Box(Modifier.size(9.dp).background(SignalYellow))
            Spacer(Modifier.width(18.dp))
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
fun PrimaryButton(text: String, onClick: () -> Unit) {
    PrimaryButton(text, onClick, Modifier, true)
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier) {
    PrimaryButton(text, onClick, modifier, true)
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier, enabled: Boolean) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = LineCobalt)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit) {
    SecondaryButton(text, onClick, Modifier)
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit, modifier: Modifier) {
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

@Composable
fun BrandHero(eyebrow: String? = null, title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth()) {
        if (eyebrow != null) Text(eyebrow.uppercase(), color = LineCobalt, style = MaterialTheme.typography.labelLarge)
        Spacer(Modifier.height(6.dp))
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(6.dp))
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MutedText)
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth().height(7.dp)) {
            Box(Modifier.weight(1f).fillMaxHeight().background(LineCobalt))
            Spacer(Modifier.width(10.dp)); Box(Modifier.size(7.dp).background(SignalYellow))
        }
    }
}

package com.samevibe.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen(content: @Composable () -> Unit) =
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { content() }

@Composable
fun Logo() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(Modifier.size(104.dp, 52.dp)) {
            val r = size.height / 2
            drawCircle(Violet, r, Offset(r, r))
            drawCircle(Coral.copy(alpha = .85f), r, Offset(size.width - r, r))
            val w = size.width
            val p = Path().apply {
                moveTo(w * .2f, r)
                cubicTo(w * .3f, r - 18, w * .4f, r + 18, w * .5f, r)
                cubicTo(w * .6f, r - 18, w * .7f, r + 18, w * .8f, r)
            }
            drawPath(p, Color.White, style = Stroke(4.dp.toPx(), cap = StrokeCap.Round))
        }
        Spacer(Modifier.height(12.dp))
        Text(buildAnnotatedString {
            withStyle(SpanStyle(color = MaterialTheme.colorScheme.onBackground)) { append("Same") }
            withStyle(SpanStyle(color = Violet)) { append("Vibe") }
        }, fontSize = 32.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) =
    Button(
        onClick, modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Violet, contentColor = Color.White)
    ) { Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }

@Composable
fun OutlineButton(text: String, onClick: () -> Unit) =
    OutlinedButton(
        onClick, Modifier.fillMaxWidth().heightIn(min = 52.dp), shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Violet)
    ) { Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Violet) }

@Composable
fun CategoryChip(text: String, selected: Boolean, onClick: () -> Unit) =
    Surface(
        Modifier.heightIn(min = 44.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        color = if (selected) Violet else MaterialTheme.colorScheme.surface,
        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Box(Modifier.padding(horizontal = 16.dp), contentAlignment = Alignment.Center) {
            Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface)
        }
    }

@Composable
fun MatchBadge(percent: Int) {
    val high = percent >= 80
    Surface(shape = RoundedCornerShape(14.dp), color = if (high) Mint else Coral) {
        Text("$percent% match", Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = if (high) Night else Color.White)
    }
}

@Composable
fun AvatarRow(count: Int) {
    val cols = listOf(Violet, Coral, Mint)
    Row {
        repeat(count) { i ->
            Box(Modifier.offset(x = (-8 * i).dp).size(32.dp).background(cols[i % 3], CircleShape))
        }
    }
}

@Composable
fun ActivityCard(a: Activity, onClick: () -> Unit) =
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Box(Modifier.size(64.dp).background(if (a.match >= 80) Violet else Coral, RoundedCornerShape(14.dp)))
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(a.title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(a.place, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(a.date, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                MatchBadge(a.match)
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                AvatarRow(3)
                Text("${a.joined}/${a.total} participants", Modifier.padding(start = 4.dp), fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }

@Composable
fun BottomBar(onMessages: () -> Unit) =
    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
        val items: List<Triple<String, ImageVector, () -> Unit>> = listOf(
            Triple("Accueil", Icons.Default.Home, {}), Triple("Créer", Icons.Default.Add, {}),
            Triple("Messages", Icons.Default.Email, onMessages), Triple("Profil", Icons.Default.Person, {})
        )
        items.forEachIndexed { i, (label, icon, click) ->
            NavigationBarItem(
                selected = i == 0, onClick = click, icon = { Icon(icon, label) }, label = { Text(label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White, indicatorColor = Violet, selectedTextColor = Violet)
            )
        }
    }

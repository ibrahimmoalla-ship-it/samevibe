package com.samevibe.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onSignup: () -> Unit, onLogin: () -> Unit) = Screen {
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.weight(1f))
        Logo()
        Spacer(Modifier.height(24.dp))
        Text("Trouve tes personnes,\npartage tes passions !", fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
        Spacer(Modifier.weight(1f))
        PrimaryButton("Créer mon compte", onSignup)
        Spacer(Modifier.height(12.dp))
        OutlineButton("J’ai déjà un compte", onLogin)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InterestsScreen(onContinue: () -> Unit) = Screen {
    var picked by remember { mutableStateOf(setOf("Football", "Randonnée", "Voyages")) }
    var level by remember { mutableStateOf("Intermédiaire") }
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(20.dp)) {
        Text("Tes centres d’intérêt", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Choisis au moins 3 passions", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(16.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            categories.forEach { c ->
                CategoryChip(c, c in picked) { picked = if (c in picked) picked - c else picked + c }
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("Ton niveau", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Débutant", "Intermédiaire", "Confirmé").forEach { l ->
                CategoryChip(l, l == level) { level = l }
            }
        }
        Spacer(Modifier.weight(1f))
        val ok = picked.size >= 3
        Button(onContinue, Modifier.fillMaxWidth().heightIn(min = 52.dp), enabled = ok,
            shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)
        ) { Text(if (ok) "Continuer" else "Choisis encore ${3 - picked.size}", fontSize = 16.sp, color = Color.White) }
    }
}

@Composable
fun DiscoveryScreen(onOpen: (Int) -> Unit, onMessages: () -> Unit) {
    var filter by remember { mutableStateOf("Tout") }
    val shown = activities.filter { filter == "Tout" || it.category == filter }
    Scaffold(containerColor = MaterialTheme.colorScheme.background, bottomBar = { BottomBar(onMessages) }) { pad ->
        LazyColumn(Modifier.padding(pad).systemBarsPadding().padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Text("Bonjour Amine 👋", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Que fais-tu aujourd’hui ?", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField("", {}, Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                    placeholder = { Text("Rechercher une activité, une personne…") },
                    leadingIcon = { Icon(Icons.Default.Search, null) })
                Spacer(Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("Tout", "Football", "Gaming", "Randonnée", "Camping")) { c ->
                        CategoryChip(c, c == filter) { filter = c }
                    }
                }
            }
            items(shown) { a -> ActivityCard(a) { onOpen(a.id) } }
        }
    }
}

@Composable
fun DetailScreen(id: Int, onBack: () -> Unit, onChat: () -> Unit) {
    val a = activities.first { it.id == id }
    val host = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var joined by remember { mutableStateOf(false) }
    Scaffold(containerColor = MaterialTheme.colorScheme.background, snackbarHost = { SnackbarHost(host) }) { pad ->
        Column(Modifier.padding(pad).fillMaxSize()) {
            Box(Modifier.fillMaxWidth().height(240.dp)
                .background(Brush.linearGradient(listOf(Violet, Coral)))) {
                IconButton(onBack, Modifier.systemBarsPadding()) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour", tint = Color.White)
                }
                Column(Modifier.align(Alignment.BottomStart).padding(20.dp)) {
                    MatchBadge(a.match)
                    Spacer(Modifier.height(8.dp))
                    Text(a.title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
            Column(Modifier.padding(20.dp).weight(1f)) {
                Text("📍 ${a.place}    🗓 ${a.date}    👥 ${a.joined + if (joined) 1 else 0}/${a.total}", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(12.dp))
                Text("Une sortie conviviale entre étudiants, tous niveaux bienvenus.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(20.dp))
                Text("Participants", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                AvatarRow(6)
                Spacer(Modifier.height(20.dp))
                Box(Modifier.fillMaxWidth().height(150.dp)
                    .background(MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp)),
                    contentAlignment = Alignment.Center) { Text("Carte du lieu") }
            }
            Column(Modifier.padding(20.dp)) {
                PrimaryButton(if (joined) "Ouvrir le chat" else "Rejoindre l’activité", {
                    if (joined) onChat() else {
                        joined = true
                        scope.launch { host.showSnackbar("Tu as rejoint l’activité 🎉") }
                    }
                })
            }
        }
    }
}

@Composable
fun ChatScreen(onBack: () -> Unit) = Screen {
    val msgs = remember {
        mutableStateListOf("Salut ! Tu viens au match ?" to false, "Oui, je rejoins à 18h30 !" to true,
            "Super, on se voit au Lac 1 🔥" to false)
    }
    var text by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().systemBarsPadding().imePadding()) {
        Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Retour") }
            Box(Modifier.size(44.dp).background(Coral, CircleShape))
            Column(Modifier.padding(start = 12.dp)) {
                Text("Yasmine B.", fontWeight = FontWeight.SemiBold)
                Text("● en ligne", fontSize = 12.sp, color = Mint, fontWeight = FontWeight.SemiBold)
            }
        }
        LazyColumn(Modifier.weight(1f).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)) {
            items(msgs) { (m, sent) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = if (sent) Arrangement.End else Arrangement.Start) {
                    Surface(shape = RoundedCornerShape(18.dp), color = if (sent) Violet else MaterialTheme.colorScheme.surface,
                        border = if (sent) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                        Text(m, Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            color = if (sent) Color.White else MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(text, { text = it }, Modifier.weight(1f), shape = RoundedCornerShape(26.dp),
                placeholder = { Text("Écrire un message…") })
            Spacer(Modifier.width(8.dp))
            FilledIconButton({ if (text.isNotBlank()) { msgs.add(text to true); text = "" } },
                Modifier.size(52.dp), colors = IconButtonDefaults.filledIconButtonColors(containerColor = Violet)) {
                Icon(Icons.AutoMirrored.Filled.Send, "Envoyer", tint = Color.White)
            }
        }
    }
}

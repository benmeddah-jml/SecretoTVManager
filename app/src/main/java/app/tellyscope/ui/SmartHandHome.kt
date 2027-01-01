// SPDX-License-Identifier: GPL-3.0-only
package app.tellyscope.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.tellyscope.R

/** SmartHand's start screen: a few large tiles. */
@Composable
fun SmartHandHome(tv: String, onRemote: () -> Unit, onTab: (TvTab) -> Unit, onSettings: () -> Unit) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Image(painterResource(R.drawable.sh_icon), contentDescription = null, modifier = Modifier.size(56.dp))
                Column {
                    Text("SmartHand", style = MaterialTheme.typography.headlineMedium)
                    Text(tv, color = MaterialTheme.colorScheme.primary)
                }
            }
            Text(stringResource(R.string.sh_question), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Tile("🎮", stringResource(R.string.sh_remote), Modifier.fillMaxWidth(), onRemote)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile("📱", stringResource(TvTab.Apps.label), Modifier.weight(1f)) { onTab(TvTab.Apps) }
                Tile("📁", stringResource(TvTab.Files.label), Modifier.weight(1f)) { onTab(TvTab.Files) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile("📊", stringResource(TvTab.Overview.label), Modifier.weight(1f)) { onTab(TvTab.Overview) }
                Tile("🛠️", stringResource(TvTab.Tweaks.label), Modifier.weight(1f)) { onTab(TvTab.Tweaks) }
            }
            Tile("⚙️", stringResource(R.string.sh_settings), Modifier.fillMaxWidth(), onSettings)
        }
    }
}

@Composable
private fun Tile(symbol: String, label: String, modifier: Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(128.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
    ) {
        Column(
            Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(symbol, fontSize = 42.sp)
            Text(label, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        }
    }
}

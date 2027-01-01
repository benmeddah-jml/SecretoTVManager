// SPDX-License-Identifier: GPL-3.0-only
package app.tellyscope.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.tellyscope.R
import kotlinx.coroutines.delay

/** Name and signature shown for a moment when the app opens. */
@Composable
fun SmartHandIntro() {
    var show by rememberSaveable { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1800)
        show = false
    }
    if (!show) return
    Column(
        Modifier.fillMaxSize().background(Color(0xFF021664)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painterResource(R.drawable.sh_icon), contentDescription = null, modifier = Modifier.size(180.dp))
        Text("SmartHand", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("Developed by Djamel Benmeddah", color = Color(0xFFB9CCF5), fontSize = 13.sp)
    }
}

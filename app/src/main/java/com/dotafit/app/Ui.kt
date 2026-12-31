package com.dotafit.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val Gold = Color(0xFFE3B65B)
val Panel = Color(0xFF1B222D)
val Dark = Color(0xFF0B0E13)

@Composable
fun GameCard(content: @Composable ColumnScope.() -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(modifier = Modifier.fillMaxWidth().clip(shape).background(Panel)
        .border(1.dp, Color(0xFF8A6A35), shape).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
}

@Composable
fun Bar(title: String, value: Int, goal: Int, unit: String, color: Color) {
    val part = (value.toFloat() / goal.coerceAtLeast(1)).coerceIn(0f, 1f)
    Column {
        Text("$title: $value / $goal $unit", fontSize = 13.sp)
        Box(modifier = Modifier.fillMaxWidth().height(14.dp).background(Color.Black)) {
            Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(part).background(color))
        }
    }
}

@Composable
fun FormDialog(title: String, fields: List

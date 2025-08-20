package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*

@Composable
fun DirectionButton(label: String, modifier: Modifier, onClick: (String) -> Unit) {
    Button(
        onClick = { onClick(label) },
        modifier = modifier.size(52.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = Color.DarkGray,
            contentColor = Color.White
        )
    ) {
        Text(label, fontSize = 10.sp)
    }
}

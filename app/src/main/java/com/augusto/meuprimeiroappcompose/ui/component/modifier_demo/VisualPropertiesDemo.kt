package com.augusto.meuprimeiroappcompose.ui.component.modifier_demo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.augusto.meuprimeiroappcompose.ui.theme.MeuPrimeiroAppComposeTheme

const val X = 100

@Composable
fun VisualPropertiesDemo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Background color

        Box(
            modifier = Modifier
                .size(200.dp)
//                .background(color = Color(0xFF00FF00))
//                .background(brush = Brush.horizontalGradient(
//                    listOf(
//                        Color.Yellow,
//                        Color.Green,
//                        Color.Blue
//                    )
//                ))
                .background(Color(red = 0, green = 0, blue = 255, alpha = 255))
        )

        // Borda simples

        Box(
            modifier = Modifier
                .size(200.dp)
                .border(width = 3.dp, color = Color.Red, shape = CircleShape)
                .background(Color(red = 0, green = 255, blue = 0, alpha = 255))
        )

        // Sombra
        Box(
            modifier = Modifier
                .size(200.dp)
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(8.dp))
                .background(Color(red = 255, green = 0, blue = 0, alpha = 255))
        )

        // GraficsLayer (transformações visuais avançadas)
        Box(
            modifier = Modifier
                .size(200.dp)
                .graphicsLayer {
                    val rotationZ = X * 0.15f
                    this.rotationZ = rotationZ
                    rotationX = 15f

                    scaleY = 2f

                    alpha = 0.5f
                }
                .background(Color(red = 255, green = 255, blue = 0, alpha = 255))
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun VisualPropertiesDemoPreview() {
    MeuPrimeiroAppComposeTheme {
        VisualPropertiesDemo()
    }
}
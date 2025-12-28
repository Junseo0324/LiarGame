package com.devhjs.liargame.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    steps: Int = 0,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }

    Slider(
        value = value,
        onValueChange = onValueChange,
        valueRange = valueRange,
        steps = steps,
        interactionSource = interactionSource,
        modifier = modifier.height(40.dp),
        thumb = {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .shadow(4.dp, CircleShape)
                    .background(Color.White, CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                        .align(Alignment.Center)
                )
            }
        },
        track = { sliderState ->
            val trackHeight = 8.dp
            
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(trackHeight)
            ) {
                // Background Track
                drawRoundRect(
                    color = Color.LightGray.copy(alpha = 0.5f),
                    size = Size(size.width, size.height),
                    cornerRadius = CornerRadius(trackHeight.toPx() / 2, trackHeight.toPx() / 2)
                )

                // Active Track
                val activeWidth = size.width * ((sliderState.value - sliderState.valueRange.start) / (sliderState.valueRange.endInclusive - sliderState.valueRange.start))
                drawRoundRect(
                    color = Color.Gray,
                    size = Size(activeWidth, size.height),
                    cornerRadius = CornerRadius(trackHeight.toPx() / 2, trackHeight.toPx() / 2)
                )
                
                // Draw ticks if steps > 0
                if (steps > 0) {
                   val stepWidth = size.width / (steps + 1)
                   for (i in 1..steps) {
                       drawCircle(
                           color = Color.White.copy(alpha = 0.5f),
                           radius = 2.dp.toPx(),
                           center = Offset(i * stepWidth, size.height / 2)
                       )
                   }
                }
            }
        }
    )
}

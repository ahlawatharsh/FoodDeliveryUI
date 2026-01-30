package com.example.fooddelivery.ui.screens.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.fooddelivery.data.ProductHighlightState
import com.example.fooddelivery.data.ProductHighlightType
import com.example.fooddelivery.ui.theme.AppTheme

@Composable
fun ProductHighlights(
    modifier: Modifier = Modifier,
    highlights: List<ProductHighlightState>
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        highlights.onEach { item->
            Highlight(
                text = item.text,
                colors = HighlightsDefaults.colors(type = item.type)
            )
        }
    }
}

@Composable
private fun Highlight(
    modifier: Modifier = Modifier,
    text:String,
    colors: HighlightsColors = HighlightsDefaults.defaultColors
){
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(percent = 50),
        contentColor = colors.contentColor,
        color = colors.containerColor
    ) {
        Box(modifier = Modifier.padding(
            vertical = 10.dp,
            horizontal = 12.dp
        )){
            Text(
                text,
                style = AppTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

private object HighlightsDefaults{
    val defaultColors = HighlightsColors(
        contentColor = Color.Unspecified,
        containerColor = Color.Unspecified
    )

    @Composable
    fun colors(type: ProductHighlightType) :HighlightsColors = when(type){
        ProductHighlightType.PRIMARY -> HighlightsColors(
            containerColor = AppTheme.colors.highlightSurface,
            contentColor = AppTheme.colors.onHighlightSurface
        )
        ProductHighlightType.SECONDARY -> HighlightsColors(
            containerColor = AppTheme.colors.actionSurface,
            contentColor = AppTheme.colors.onActionSurface
        )
    }
}

@Immutable
private data class HighlightsColors(
    val containerColor:Color,
    val contentColor: Color
)
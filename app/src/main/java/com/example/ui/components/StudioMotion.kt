package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class ScreenClass {
    COMPACT,
    MEDIUM,
    EXPANDED;

    companion object {
        fun fromWidth(width: Dp): ScreenClass = when {
            width < 600.dp -> COMPACT
            width < 840.dp -> MEDIUM
            else -> EXPANDED
        }
    }
}

@Composable
fun LuminaryLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f

        val leftFacet = Path().apply {
            moveTo(cx, 0f)
            lineTo(0f, cy)
            lineTo(cx, h * 0.56f)
            close()
        }
        val rightFacet = Path().apply {
            moveTo(cx, 0f)
            lineTo(w, cy)
            lineTo(cx, h * 0.56f)
            close()
        }
        val bottomLeft = Path().apply {
            moveTo(0f, cy)
            lineTo(cx, h)
            lineTo(cx, h * 0.56f)
            close()
        }
        val bottomRight = Path().apply {
            moveTo(w, cy)
            lineTo(cx, h)
            lineTo(cx, h * 0.56f)
            close()
        }

        drawPath(
            path = leftFacet,
            brush = Brush.linearGradient(
                colors = listOf(primary, primary.copy(alpha = 0.72f)),
                start = Offset(0f, 0f),
                end = Offset(cx, cy)
            )
        )
        drawPath(
            path = rightFacet,
            brush = Brush.linearGradient(
                colors = listOf(tertiary, primary),
                start = Offset(cx, 0f),
                end = Offset(w, cy)
            )
        )
        drawPath(
            path = bottomLeft,
            color = primary.copy(alpha = 0.85f)
        )
        drawPath(
            path = bottomRight,
            brush = Brush.linearGradient(
                colors = listOf(secondary, secondary.copy(alpha = 0.85f)),
                start = Offset(cx, cy),
                end = Offset(w, h)
            )
        )
    }
}

@Composable
fun StudioInteractiveCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    highlighted: Boolean = false,
    cornerRadius: Dp = 24.dp,
    contentPadding: Dp = 24.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()

    val scale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.98f
            isHovered -> 1.01f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "card_scale"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            highlighted -> MaterialTheme.colorScheme.primary
            isHovered || isPressed -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            else -> MaterialTheme.colorScheme.outlineVariant
        },
        label = "card_border"
    )

    val containerColor = if (highlighted) {
        MaterialTheme.colorScheme.surfaceContainerHigh
    } else {
        MaterialTheme.colorScheme.surface
    }

    val elevation = when {
        highlighted -> 6.dp
        isHovered -> 8.dp
        else -> 2.dp
    }

    Surface(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor,
        tonalElevation = if (highlighted) 4.dp else 1.dp,
        shadowElevation = elevation,
        border = BorderStroke(if (highlighted) 1.5.dp else 1.dp, borderColor)
    ) {
        Box(
            modifier = Modifier.clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                role = Role.Button,
                onClick = onClick
            )
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content
            )
        }
    }
}

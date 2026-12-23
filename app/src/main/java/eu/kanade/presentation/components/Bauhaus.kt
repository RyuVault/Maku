package eu.kanade.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Maku Bauhaus palette: primary red, signal yellow, cobalt blue, paper cream and black ink. */
object MakuColors {
    val Red = Color(0xFFD62828)
    val Yellow = Color(0xFFF4C300)
    val Blue = Color(0xFF1F4E9C)
    val Cream = Color(0xFFF2EBDD)
    val Ink = Color(0xFF111111)
    val Paper = Color(0xFFF7F0E3)
}

/** The Maku mark: a yellow circle, blue triangle, red square and a black M. */
@Composable
fun MakuMark(
    modifier: Modifier = Modifier,
    monochrome: Color? = null,
) {
    Canvas(modifier = modifier) {
        val side = minOf(size.width, size.height)
        val originX = (size.width - side) / 2f
        val originY = (size.height - side) / 2f
        val u = side / 108f
        fun x(v: Float) = originX + v * u
        fun y(v: Float) = originY + v * u

        val blue = monochrome ?: MakuColors.Blue
        val yellow = monochrome ?: MakuColors.Yellow
        val red = monochrome ?: MakuColors.Red
        val ink = monochrome ?: MakuColors.Ink

        val triangle = Path().apply {
            moveTo(x(23f), y(84f))
            lineTo(x(23f), y(46f))
            lineTo(x(51f), y(84f))
            close()
        }
        drawPath(triangle, blue)

        drawCircle(
            color = yellow,
            radius = 14f * u,
            center = Offset(x(72f), y(40f)),
        )

        drawRect(
            color = red,
            topLeft = Offset(x(56f), y(58f)),
            size = Size(26f * u, 26f * u),
        )

        val letter = Path().apply {
            moveTo(x(31f), y(62f))
            lineTo(x(31f), y(35f))
            lineTo(x(44f), y(53f))
            lineTo(x(57f), y(35f))
            lineTo(x(57f), y(62f))
        }
        drawPath(
            path = letter,
            color = ink,
            style = Stroke(
                width = 7f * u,
                cap = StrokeCap.Square,
                join = StrokeJoin.Miter,
            ),
        )
    }
}

/** Bauhaus construction stripes used as a divider under headers. */
@Composable
fun BauhausStripe(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxWidth().height(8.dp)) {
        val w = size.width
        val h = size.height
        val third = w / 3f
        drawRect(MakuColors.Red, size = Size(third, h))
        drawRect(MakuColors.Yellow, topLeft = Offset(third, 0f), size = Size(third, h))
        drawRect(MakuColors.Blue, topLeft = Offset(third * 2f, 0f), size = Size(w - third * 2f, h))
        drawLine(MakuColors.Ink, Offset(0f, h), Offset(w, h), strokeWidth = 3.dp.toPx())
    }
}

/**
 * Full-color yellow hero header for the More tab: title, tagline and the Maku mark on the right.
 */
@Composable
fun BauhausBanner(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(MakuColors.Yellow)
            .border(BorderStroke(3.dp, MakuColors.Ink)),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                color = MakuColors.Blue,
                radius = 78.dp.toPx(),
                center = Offset(w * 0.86f, h * 0.56f),
                style = Stroke(width = 3.dp.toPx()),
            )
            drawRect(
                color = MakuColors.Red,
                topLeft = Offset(w * 0.58f, h - 26.dp.toPx()),
                size = Size(w * 0.42f, 26.dp.toPx()),
            )
            drawLine(
                color = MakuColors.Ink,
                start = Offset(w * 0.58f, h - 26.dp.toPx()),
                end = Offset(w * 0.58f, h),
                strokeWidth = 3.dp.toPx(),
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 22.dp, top = 18.dp, bottom = 24.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Black,
                color = MakuColors.Ink,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MakuColors.Ink,
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 24.dp)
                .size(108.dp)
                .background(MakuColors.Cream)
                .border(BorderStroke(3.dp, MakuColors.Ink)),
            contentAlignment = Alignment.Center,
        ) {
            MakuMark(modifier = Modifier.size(86.dp))
        }
    }
}

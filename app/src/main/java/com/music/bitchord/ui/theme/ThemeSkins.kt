package com.music.bitchord.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.music.bitchord.data.settings.AppSkin
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.graphics.lerp
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.sin
import kotlin.random.Random

/** The colours one [AppSkin] paints with; [sky] is drawn behind every page. */
internal class SkinPalette(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val outline: Color,
    val accent: Color,
    val onSurfaceVariant: Color,
    val sky: List<Color>,
    val glow: Color,
    val light: Boolean = false,
    /** How far down the window the sky reaches; 1 makes the whole page a gradient. */
    val skyFraction: Float = 0.55f,
    /** Whether the sky is a live field of drifting, colour-shifting blobs. */
    val animated: Boolean = false,
)

private val Sonara = SkinPalette(
    background = Color(0xFF07080F),
    surface = Color(0xFF0F111C),
    surfaceVariant = Color(0xFF1A1D2E),
    outline = Color(0xFF272B42),
    accent = Color(0xFF9D8CFF),
    onSurfaceVariant = Color(0xFF9396B0),
    sky = listOf(Color(0xFF2A2463), Color(0xFF151838), Color(0xFF07080F)),
    glow = Color(0xFF6B5CFF),
)

private val Vice = SkinPalette(
    background = Color(0xFF0E0612),
    surface = Color(0xFF180B1E),
    surfaceVariant = Color(0xFF26132E),
    outline = Color(0xFF3A1D45),
    accent = Color(0xFFFF5CAD),
    onSurfaceVariant = Color(0xFFB394B8),
    sky = listOf(Color(0xFFFF7A59), Color(0xFFC2306F), Color(0xFF4A1660), Color(0xFF0E0612)),
    glow = Color(0xFF34E7FF),
)

private val Doom = SkinPalette(
    background = Color(0xFF090B0D),
    surface = Color(0xFF12161A),
    surfaceVariant = Color(0xFF1C2228),
    outline = Color(0xFF2C343C),
    accent = Color(0xFFA9BCCD),
    onSurfaceVariant = Color(0xFF8A96A2),
    sky = listOf(Color(0xFF3A4652), Color(0xFF1C232A), Color(0xFF090B0D)),
    glow = Color(0xFF7F99B2),
)

private val Winter = SkinPalette(
    background = Color(0xFF040A12),
    surface = Color(0xFF0A1420),
    surfaceVariant = Color(0xFF13202F),
    outline = Color(0xFF1F3246),
    accent = Color(0xFF7CF5CF),
    onSurfaceVariant = Color(0xFF8FA6B8),
    sky = listOf(Color(0xFF0F3A4A), Color(0xFF0A1E33), Color(0xFF040A12)),
    glow = Color(0xFF4DFFB0),
)

private val Space = SkinPalette(
    background = Color(0xFF000000),
    surface = Color(0xFF0A0A0C),
    surfaceVariant = Color(0xFF17161A),
    outline = Color(0xFF29262C),
    accent = Color(0xFFFFB86B),
    onSurfaceVariant = Color(0xFF9A948E),
    sky = listOf(Color(0xFF1A1208), Color(0xFF060504), Color(0xFF000000)),
    glow = Color(0xFFFF9F43),
)

private val Midnight = SkinPalette(
    background = Color(0xFF0A0920),
    surface = Color(0xFF13123A),
    surfaceVariant = Color(0xFF1E1C4D),
    outline = Color(0xFF2E2B66),
    accent = Color(0xFFB69CFF),
    onSurfaceVariant = Color(0xFFA19FCB),
    sky = listOf(Color(0xFF3B2A8F), Color(0xFF221C5E), Color(0xFF0A0920)),
    glow = Color(0xFF8A5CFF),
    skyFraction = 1f,
)

private val Ember = SkinPalette(
    background = Color(0xFF140707),
    surface = Color(0xFF210D0B),
    surfaceVariant = Color(0xFF331612),
    outline = Color(0xFF4A231C),
    accent = Color(0xFFFFA24C),
    onSurfaceVariant = Color(0xFFC9A398),
    sky = listOf(Color(0xFF8C2A1C), Color(0xFF4A1410), Color(0xFF140707)),
    glow = Color(0xFFFF7A2E),
    skyFraction = 1f,
)

private val Sunrise = SkinPalette(
    background = Color(0xFFFFF6F0),
    surface = Color(0xFFFFEFE6),
    surfaceVariant = Color(0xFFFCE3D8),
    outline = Color(0xFFF2CDBF),
    accent = Color(0xFFE2557A),
    onSurfaceVariant = Color(0xFF7A5A55),
    sky = listOf(Color(0xFFFFC2A1), Color(0xFFFFD9CC), Color(0xFFFFF6F0)),
    glow = Color(0xFFFF8FA3),
    light = true,
    skyFraction = 1f,
)

private val Ocean = SkinPalette(
    background = Color(0xFFF2FBFB),
    surface = Color(0xFFE8F6F7),
    surfaceVariant = Color(0xFFD9EEF1),
    outline = Color(0xFFBFDDE3),
    accent = Color(0xFF0E8FA8),
    onSurfaceVariant = Color(0xFF4F6D74),
    sky = listOf(Color(0xFF9FD8F5), Color(0xFFC6F0E4), Color(0xFFF2FBFB)),
    glow = Color(0xFF5FE0C8),
    light = true,
    skyFraction = 1f,
)

private val Lavender = SkinPalette(
    background = Color(0xFFFAF6FF),
    surface = Color(0xFFF3ECFD),
    surfaceVariant = Color(0xFFE9DFFA),
    outline = Color(0xFFD7C9F0),
    accent = Color(0xFF7B4FD6),
    onSurfaceVariant = Color(0xFF66597D),
    sky = listOf(Color(0xFFD3BFFF), Color(0xFFF6D3EC), Color(0xFFFAF6FF)),
    glow = Color(0xFFE59BD8),
    light = true,
    skyFraction = 1f,
)

private val Aurora = SkinPalette(
    background = Color(0xFF07070D),
    surface = Color(0xFF111119),
    surfaceVariant = Color(0xFF1C1C27),
    outline = Color(0xFF2C2C3B),
    accent = Color(0xFF9DE3FF),
    onSurfaceVariant = Color(0xFFAAAABF),
    sky = listOf(Color(0xFF6A3DFF), Color(0xFFFF4FA3), Color(0xFF07070D)),
    glow = Color(0xFF7AF0FF),
    skyFraction = 1f,
    animated = true,
)

private val AuroraLight = SkinPalette(
    background = Color(0xFFFBFAFF),
    surface = Color(0xFFF3F1FA),
    surfaceVariant = Color(0xFFE8E5F3),
    outline = Color(0xFFD4D0E4),
    accent = Color(0xFF5B3FD9),
    onSurfaceVariant = Color(0xFF5F5A73),
    sky = listOf(Color(0xFFB9A6FF), Color(0xFFFFB3D4), Color(0xFFFBFAFF)),
    glow = Color(0xFF7AD7FF),
    light = true,
    skyFraction = 1f,
    animated = true,
)

internal fun AppSkin.palette(): SkinPalette? = when (this) {
    AppSkin.DARK -> null
    AppSkin.SONARA -> Sonara
    AppSkin.VICE -> Vice
    AppSkin.DOOM -> Doom
    AppSkin.WINTER -> Winter
    AppSkin.SPACE -> Space
    AppSkin.MIDNIGHT -> Midnight
    AppSkin.EMBER -> Ember
    AppSkin.SUNRISE -> Sunrise
    AppSkin.OCEAN -> Ocean
    AppSkin.LAVENDER -> Lavender
    AppSkin.AURORA -> Aurora
    AppSkin.AURORA_LIGHT -> AuroraLight
}

/** Whether the skin's sky moves, and so needs [rememberSkinClock] ticking. */
fun AppSkin.isAnimated(): Boolean = palette()?.animated == true

/**
 * Seconds since the skin was picked, advanced every frame for an animated skin
 * and frozen at zero otherwise. Read it only in a draw lambda so a tick redraws
 * the sky and recomposes nothing.
 */
@Composable
fun rememberSkinClock(skin: AppSkin): State<Float> {
    val clock = remember { mutableFloatStateOf(0f) }
    if (skin.isAnimated()) {
        LaunchedEffect(skin) {
            val start = withFrameNanos { it }
            while (true) {
                withFrameNanos { clock.floatValue = (it - start) / 1_000_000_000f }
            }
        }
    }
    return clock
}

/** Whether the skin paints dark content on a light page; null for the plain theme. */
fun AppSkin.isLight(): Boolean? = palette()?.light

/** A swatch for the picker: the skin's sky over its background. */
fun AppSkin.previewColors(): List<Color> =
    palette()?.let { listOf(it.sky.first(), it.accent, it.background) }
        ?: listOf(Color(0xFF1C1C1E), Color.White, Color.Black)

internal fun SkinPalette.colorScheme(): ColorScheme = if (light) {
    lightColorScheme(
        primary = Color.Black,
        onPrimary = Color.White,
        secondary = accent,
        onSecondary = Color.White,
        tertiary = glow,
        background = background,
        onBackground = Color.Black,
        surface = surface,
        onSurface = Color.Black,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
    )
} else darkColorScheme(
    primary = Color.White,
    onPrimary = Color.Black,
    secondary = accent,
    onSecondary = Color.Black,
    tertiary = glow,
    background = background,
    onBackground = Color.White,
    surface = surface,
    onSurface = Color.White,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,
    outline = outline,
)

/**
 * Paints the skin's sky into the top of the window: a vertical wash in the
 * skin's colours with one soft light source, plus the skin's signature shape.
 */
fun DrawScope.drawSkinSky(skin: AppSkin, time: Float = 0f) {
    val p = skin.palette() ?: return
    if (p.animated) {
        drawAuroraField(p, time)
        return
    }
    val w = size.width
    val h = size.height
    val skyHeight = max(h * p.skyFraction, 1f)
    drawRect(
        brush = Brush.verticalGradient(p.sky, startY = 0f, endY = skyHeight),
        size = size.copy(height = skyHeight),
    )
    when (skin) {
        AppSkin.VICE -> {
            // A low neon sun on the horizon.
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color(0xCCFFC46B), Color(0x55FF4F9A), Color.Transparent),
                    center = Offset(w * 0.5f, skyHeight * 0.42f),
                    radius = w * 0.55f,
                ),
                radius = w * 0.55f,
                center = Offset(w * 0.5f, skyHeight * 0.42f),
            )
            drawLine(
                color = p.glow.copy(alpha = 0.45f),
                start = Offset(0f, skyHeight * 0.62f),
                end = Offset(w, skyHeight * 0.62f),
                strokeWidth = 2f,
            )
        }
        AppSkin.WINTER -> {
            // Aurora curtains: three soft diagonal bands.
            val bands = listOf(
                Color(0x664DFFB0) to 0.18f,
                Color(0x4433D6FF) to 0.32f,
                Color(0x339C7CFF) to 0.46f,
            )
            bands.forEach { (color, y) ->
                drawOval(
                    brush = Brush.radialGradient(
                        listOf(color, Color.Transparent),
                        center = Offset(w * 0.5f, skyHeight * y),
                        radius = w * 0.7f,
                    ),
                    topLeft = Offset(-w * 0.2f, skyHeight * (y - 0.12f)),
                    size = size.copy(width = w * 1.4f, height = skyHeight * 0.24f),
                )
            }
        }
        AppSkin.SPACE -> {
            // A black hole: a bright accretion ring around a dark core.
            val c = Offset(w * 0.5f, skyHeight * 0.38f)
            val r = w * 0.34f
            drawOval(
                brush = Brush.radialGradient(
                    listOf(Color.Transparent, Color(0x99FFB86B), Color(0x33FF7A2E), Color.Transparent),
                    center = c,
                    radius = r * 1.6f,
                ),
                topLeft = Offset(c.x - r * 1.6f, c.y - r * 0.45f),
                size = size.copy(width = r * 3.2f, height = r * 0.9f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color.Black, Color.Black, Color(0xAAFFB86B), Color.Transparent),
                    center = c,
                    radius = r * 0.62f,
                ),
                radius = r * 0.62f,
                center = c,
            )
        }
        else -> {
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(p.glow.copy(alpha = 0.35f), Color.Transparent),
                    center = Offset(w * 0.8f, 0f),
                    radius = w * 0.9f,
                ),
                radius = w * 0.9f,
                center = Offset(w * 0.8f, 0f),
            )
        }
    }
}

/** How long one random arrangement of the aurora holds before blending into the next. */
private const val AURORA_PHASE_SECONDS = 7f
private const val AURORA_BLOBS = 5

private class AuroraBlob(val color: Color, val x: Float, val y: Float, val radius: Float)

/** One random arrangement: colours and places chosen afresh for each [phase]. */
private fun auroraPhase(phase: Int, light: Boolean): List<AuroraBlob> {
    val random = Random(phase * 7919 + if (light) 1 else 0)
    val baseHue = random.nextFloat() * 360f
    return List(AURORA_BLOBS) { index ->
        val hue = (baseHue + index * (360f / AURORA_BLOBS) + random.nextFloat() * 50f) % 360f
        AuroraBlob(
            color = if (light) {
                Color.hsv(hue, 0.42f + random.nextFloat() * 0.2f, 1f, alpha = 0.55f)
            } else {
                Color.hsv(hue, 0.75f + random.nextFloat() * 0.2f, 0.7f + random.nextFloat() * 0.25f, alpha = 0.6f)
            },
            x = random.nextFloat(),
            y = random.nextFloat(),
            radius = 0.45f + random.nextFloat() * 0.4f,
        )
    }
}

/**
 * The Aurora skins' sky: soft blobs of colour scattered anywhere on the page,
 * each drifting on its own slow orbit, every few seconds blending into a new
 * random set of colours and places.
 */
private fun DrawScope.drawAuroraField(p: SkinPalette, time: Float) {
    val w = size.width
    val h = size.height
    val span = max(w, h)
    val phaseTime = time / AURORA_PHASE_SECONDS
    val phase = floor(phaseTime).toInt()
    val raw = phaseTime - phase
    val t = raw * raw * (3f - 2f * raw)
    val from = auroraPhase(phase, p.light)
    val to = auroraPhase(phase + 1, p.light)
    for (i in 0 until AURORA_BLOBS) {
        val a = from[i]
        val b = to[i]
        val wobble = time * (0.21f + i * 0.07f)
        val cx = (a.x + (b.x - a.x) * t) * w + sin(wobble) * w * 0.08f
        val cy = (a.y + (b.y - a.y) * t) * h + cos(wobble * 1.3f) * h * 0.06f
        val radius = (a.radius + (b.radius - a.radius) * t) * span * 0.6f
        val color = lerp(a.color, b.color, t)
        val center = Offset(cx, cy)
        drawCircle(
            brush = Brush.radialGradient(listOf(color, color.copy(alpha = 0f)), center = center, radius = radius),
            radius = radius,
            center = center,
        )
    }
}

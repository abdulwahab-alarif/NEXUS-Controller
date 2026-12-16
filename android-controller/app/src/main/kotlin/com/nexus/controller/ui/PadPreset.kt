package com.nexus.controller.ui

import androidx.compose.ui.graphics.Color
import com.nexus.core.PadStyle
import com.nexus.protocol.Protocol

/**
 * A round control: [fx]/[fy] are its centre as fractions of the screen width/height,
 * [size] is its diameter as a fraction of the screen height.
 */
data class PadSlot(val fx: Float, val fy: Float, val size: Float)

/** A rectangular control: [fx]/[fw] are fractions of the screen width, [fy]/[fh] of its height. */
data class PadRect(val fx: Float, val fy: Float, val fw: Float, val fh: Float)

/**
 * Where every control sits. Positions are fractions of the screen, never fixed dp, so the
 * same pad lands correctly on a tall phone and a wide tablet.
 */
data class PadLayout(
    val leftStick: PadSlot, val rightStick: PadSlot, val dpad: PadSlot, val face: PadSlot,
    val faceSpacing: Float,
    val lt: PadRect, val lb: PadRect, val rt: PadRect, val rb: PadRect,
    val l3: PadRect, val select: PadRect, val start: PadRect, val r3: PadRect
)

/** Every colour the skin draws with, so a new look is a new palette and nothing else. */
data class PadPalette(
    val bodyTop: Color, val bodyBottom: Color, val bodyRim: Color,
    val well: Color, val wellRim: Color, val knob: Color, val knobRim: Color,
    val cap: Color, val capRim: Color,
    val accent: Color, val accentGlow: Color,
    val shoulder: Color, val shoulderRim: Color, val shoulderFill: Color,
    val label: Color
)

/** What is printed on a face button: a letter (Xbox) or a geometric symbol (PlayStation). */
enum class FaceSymbol { LETTER, TRIANGLE, CIRCLE, CROSS, SQUARE }

data class PadPreset(
    val style: PadStyle,
    val palette: PadPalette,
    val layout: PadLayout,
    /** Cap colour per protocol face bit. */
    val faceColors: Map<Int, Color>,
    /** Symbol colour per protocol face bit. */
    val glyphColors: Map<Int, Color>,
    val faceSymbols: Map<Int, FaceSymbol>,
    val faceLetters: Map<Int, String>
)

// Barq's dark navy, shared by both skins so the app still feels like one product.
private val BodyTop = Color(0xFF232C3D)
private val BodyBottom = Color(0xFF090D14)
private val BodyRim = Color(0xFF39465E)
private val Well = Color(0xFF0B1017)
private val WellRim = Color(0xFF2C384C)
private val Knob = Color(0xFF232C3D)
private val KnobRim = Color(0xFF4A5878)
private val Cap = Color(0xFF161D29)
private val CapRim = Color(0xFF3A4760)
private val Label = Color(0xFFB7C4DA)

private fun palette(accent: Color, accentGlow: Color) = PadPalette(
    bodyTop = BodyTop, bodyBottom = BodyBottom, bodyRim = BodyRim,
    well = Well, wellRim = WellRim, knob = Knob, knobRim = KnobRim,
    cap = Cap, capRim = CapRim,
    accent = accent, accentGlow = accentGlow,
    shoulder = Color(0xFF1A2233), shoulderRim = Color(0xFF37455E), shoulderFill = accentGlow,
    label = Label
)

/**
 * Xbox: left stick high on the left, D-pad low on the left, face cluster high on the right,
 * right stick low on the right. Letters on coloured caps.
 */
private val xboxPreset = PadPreset(
    style = PadStyle.XBOX,
    palette = palette(Color(0xFF7BE495), Color(0xFF34D399)),
    layout = PadLayout(
        leftStick = PadSlot(0.185f, 0.430f, 0.330f),
        rightStick = PadSlot(0.815f, 0.775f, 0.300f),
        dpad = PadSlot(0.140f, 0.800f, 0.225f),
        face = PadSlot(0.815f, 0.420f, 0.122f),
        faceSpacing = 1.52f,
        lt = PadRect(0.038f, 0.056f, 0.162f, 0.082f),
        lb = PadRect(0.062f, 0.150f, 0.130f, 0.058f),
        rt = PadRect(0.800f, 0.056f, 0.162f, 0.082f),
        rb = PadRect(0.808f, 0.150f, 0.130f, 0.058f),
        l3 = PadRect(0.300f, 0.795f, 0.072f, 0.056f),
        select = PadRect(0.400f, 0.795f, 0.072f, 0.056f),
        start = PadRect(0.528f, 0.795f, 0.072f, 0.056f),
        r3 = PadRect(0.628f, 0.795f, 0.072f, 0.056f)
    ),
    faceColors = mapOf(
        Protocol.BTN_A to Color(0xFF4CAF50), Protocol.BTN_B to Color(0xFFE0453C),
        Protocol.BTN_X to Color(0xFF2E86D6), Protocol.BTN_Y to Color(0xFFF2B233)
    ),
    glyphColors = mapOf(
        Protocol.BTN_A to Color(0xFF08110A), Protocol.BTN_B to Color(0xFF12080A),
        Protocol.BTN_X to Color(0xFF07101A), Protocol.BTN_Y to Color(0xFF140F04)
    ),
    faceSymbols = mapOf(
        Protocol.BTN_A to FaceSymbol.LETTER, Protocol.BTN_B to FaceSymbol.LETTER,
        Protocol.BTN_X to FaceSymbol.LETTER, Protocol.BTN_Y to FaceSymbol.LETTER
    ),
    faceLetters = mapOf(
        Protocol.BTN_A to "A", Protocol.BTN_B to "B", Protocol.BTN_X to "X", Protocol.BTN_Y to "Y"
    )
)

/**
 * PlayStation: D-pad and face cluster high, both sticks low and symmetric. Dark caps with the
 * four coloured symbols, which is the PS4/PS5 look.
 */
private val playstationPreset = PadPreset(
    style = PadStyle.PLAYSTATION,
    palette = palette(Color(0xFF9BB4FF), Color(0xFF6C8FF5)),
    layout = PadLayout(
        leftStick = PadSlot(0.205f, 0.770f, 0.300f),
        rightStick = PadSlot(0.795f, 0.770f, 0.300f),
        dpad = PadSlot(0.150f, 0.400f, 0.230f),
        face = PadSlot(0.850f, 0.400f, 0.122f),
        faceSpacing = 1.52f,
        lt = PadRect(0.038f, 0.056f, 0.162f, 0.082f),
        lb = PadRect(0.062f, 0.150f, 0.130f, 0.058f),
        rt = PadRect(0.800f, 0.056f, 0.162f, 0.082f),
        rb = PadRect(0.808f, 0.150f, 0.130f, 0.058f),
        l3 = PadRect(0.300f, 0.795f, 0.072f, 0.056f),
        select = PadRect(0.400f, 0.795f, 0.072f, 0.056f),
        start = PadRect(0.528f, 0.795f, 0.072f, 0.056f),
        r3 = PadRect(0.628f, 0.795f, 0.072f, 0.056f)
    ),
    faceColors = mapOf(
        Protocol.BTN_A to Cap, Protocol.BTN_B to Cap, Protocol.BTN_X to Cap, Protocol.BTN_Y to Cap
    ),
    glyphColors = mapOf(
        Protocol.BTN_A to Color(0xFF7C9BFF), Protocol.BTN_B to Color(0xFFF0656E),
        Protocol.BTN_X to Color(0xFFE88BD6), Protocol.BTN_Y to Color(0xFF3FD0B0)
    ),
    faceSymbols = mapOf(
        Protocol.BTN_A to FaceSymbol.CROSS, Protocol.BTN_B to FaceSymbol.CIRCLE,
        Protocol.BTN_X to FaceSymbol.SQUARE, Protocol.BTN_Y to FaceSymbol.TRIANGLE
    ),
    faceLetters = mapOf(
        Protocol.BTN_A to "A", Protocol.BTN_B to "B", Protocol.BTN_X to "X", Protocol.BTN_Y to "Y"
    )
)

fun presetFor(style: PadStyle): PadPreset = when (style) {
    PadStyle.XBOX -> xboxPreset
    PadStyle.PLAYSTATION -> playstationPreset
}

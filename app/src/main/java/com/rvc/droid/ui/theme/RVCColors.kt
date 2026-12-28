package com.rvc.droid.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Palette "Graphite Studio" di RVC-Droid.
 *
 * Ispirata agli editor audio Android moderni (AudioLab): superfici graphite,
 * testi chiari ad alto contrasto, accento rosso per le azioni principali e
 * blu per cloud/sincronizzazione. I nomi storici restano alias stabili per
 * non dover toccare tutti i componenti esistenti.
 */
object RVCColors {
    // ------------------------------------------------------------ superfici
    val bg = Color(0xFF101010)
    val bgElevated = Color(0xFF171717)
    val surface = Color(0xFF242424)
    val surface2 = Color(0xFF303030)
    val surface3 = Color(0xFF3D3D3D)
    val surfaceHover = Color(0xFF474747)
    val border = Color(0xFF393939)
    val borderStrong = Color(0xFF5A5A5A)
    val overlay = Color(0xB3000000)

    // Alias storici (la UI esistente li usa largamente).
    val bgDeep = bg
    val bgSurface = surface
    val bgCard = surface2

    // ---------------------------------------------------------------- testo
    val text = Color(0xFFF2F2F2)
    val textDim = Color(0xFFC4C4C4)
    val textMute = Color(0xFF929292)
    val textInverse = Color(0xFF0B0B0B)
    val textPrimary = text
    val textSecondary = textDim

    // --------------------------------------------------------------- accento
    val accent = Color(0xFFE53935)
    val accentStrong = Color(0xFFFF6B61)
    val accent2 = Color(0xFF2A88CC)
    val accentSoft = Color(0x26E53935)
    val accentContrast = Color(0xFFFFFFFF)
    val focus = Color(0xFFFF9B93)

    val accentCyan = accent2
    val accentCyanDim = Color(0xFF1F6699)
    val accentPurple = accent2
    val sliderActive = accent

    // ------------------------------------------------------------ semantica
    val success = Color(0xFF34C77B)
    val successSoft = Color(0x2634C77B)
    val warning = Color(0xFFFFB020)
    val warningSoft = Color(0x29FFB020)
    val danger = Color(0xFFFF453A)
    val dangerSoft = Color(0x29FF453A)
    val info = Color(0xFF2A88CC)
    val infoSoft = Color(0x262A88CC)

    val accentGreen = success
    val accentGreenDim = Color(0xFF1E8F58)
    val accentOrange = warning
    val accentOrangeDim = Color(0xFFB47714)
    val accentRed = danger
    val accentYellow = warning

    // --------------------------------------------------------- waveform/meter
    val wavePlayed = accent
    val waveRest = Color(0xFF595959)
    val meterLow = success
    val meterMid = warning
    val meterHigh = danger
    val meterBg = surface2

    // ------------------------------------------------------------- controlli
    val knobBg = surface3
    val knobBorder = borderStrong
    val sliderTrack = border

    // --------------------------------------------------------- pannelli/misc
    val panelHeader = surface3
    val chipBg = surface3
    val scrim = Color(0x99000000)
    val transparent = Color(0x00000000)

    /** Converte un colore in hover/soft con alpha controllata. */
    fun soft(color: Color, alpha: Float = 0.15f): Color = color.copy(alpha = alpha)
}

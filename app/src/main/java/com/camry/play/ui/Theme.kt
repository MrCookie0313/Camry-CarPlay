package com.camry.play.ui

import android.content.Context
import android.graphics.drawable.GradientDrawable

/** 固定渐变随昼夜主题重建，不采样投屏层。 */
fun Context.glass(radius: Int, featured: Boolean = false): GradientDrawable {
    val light = Theme.c === Theme.day
    val colors = when {
        featured && light -> longArrayOf(0xFFFCFEFF, 0xFFD4EBFF, 0xFFE1DCFF)
        featured -> longArrayOf(0xFF142D43, 0xFF153955, 0xFF312D56)
        light -> longArrayOf(0xEDFFFFFF, 0xBFFFFFFF)
        else -> longArrayOf(0xEA202A3B, 0xDE151D2B)
    }
    return GradientDrawable(GradientDrawable.Orientation.TL_BR, colors.map { it.toInt() }.toIntArray()).apply {
        cornerRadius = dp(radius).toFloat()
        setStroke(dp(1), if (light) 0xFFFFFFFF.toInt() else 0x26FFFFFF)
    }
}

fun backdrop(): GradientDrawable {
    val colors = if (Theme.c === Theme.day)
        intArrayOf(0xFFC9E6FF.toInt(), 0xFFEDF2FB.toInt(), 0xFFDDD9F6.toInt())
    else intArrayOf(0xFF112A40.toInt(), 0xFF080E19.toInt(), 0xFF201B34.toInt())
    return GradientDrawable(GradientDrawable.Orientation.TL_BR, colors)
}

class Palette(
    val bg: Int, val ctl: Int, val ctl2: Int, val ln: Int, val off: Int, val tx: Int, val mu: Int,
    val ac: Int, val acTx: Int, val sel: Int, val selTx: Int, val ok: Int, val warn: Int, val bad: Int, val badTx: Int,
    val scrim: Int, val veil: Int, val pop: Int, val press: Int,
)

object Theme {
    private fun c(v: Long) = v.toInt()

    val day = Palette(
        bg = c(0xFFEDF2FB), ctl = c(0x18204A80), ctl2 = c(0x18204A80), ln = c(0x22203D68), off = c(0xFFBCC5D2),
        tx = c(0xFF101D33), mu = c(0xFF485C75), ac = c(0xFF0065D9), acTx = c(0xFFFFFFFF), sel = c(0xFFCFE5FF),
        selTx = c(0xFF004EA9), ok = c(0xFF0F7D46), warn = c(0xFF935700), bad = c(0xFFC3271D), badTx = c(0xFFFFFFFF),
        scrim = c(0x7315171B), veil = c(0x2E15171B), pop = c(0xFFFFFFFF), press = c(0x1F15171B),
    )
    val night = Palette(
        bg = c(0xFF090F19), ctl = c(0x19FFFFFF), ctl2 = c(0x21FFFFFF), ln = c(0x24FFFFFF), off = c(0xFF45484D),
        tx = c(0xFFECEDEF), mu = c(0xFFB3C3D7), ac = c(0xFF126CDD), acTx = c(0xFFFFFFFF), sel = c(0xFF193E67),
        selTx = c(0xFFB8DCFF), ok = c(0xFF42C985), warn = c(0xFFECB04A), bad = c(0xFFFF6359), badTx = c(0xFF090F19),
        scrim = c(0x9E000000), veil = c(0x47000000), pop = c(0xFF182131), press = c(0x29FFFFFF),
    )

    /** 当前这一套。换了以后要重建界面。 */
    var c = day
}

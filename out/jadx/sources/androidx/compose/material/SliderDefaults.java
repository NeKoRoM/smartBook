package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jv\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material/SliderDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "Landroidx/compose/material/SliderColors;", "a", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SliderColors;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SliderDefaults {

    /* JADX INFO: renamed from: a */
    public static final SliderDefaults f14058a = new SliderDefaults();

    private SliderDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SliderColors m10021a(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, Composer composer, int i3, int i4, int i5) {
        long jM17853g;
        long jM9416j = (i5 & 1) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j3;
        if ((i5 & 2) != 0) {
            MaterialTheme materialTheme = MaterialTheme.f13391a;
            jM17853g = ColorKt.m17853g(Color.m17826l(materialTheme.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), materialTheme.m9756a(composer, 6).m9420n());
        } else {
            jM17853g = j4;
        }
        long jM9416j2 = (i5 & 4) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j5;
        long jM17826l = (i5 & 8) != 0 ? Color.m17826l(jM9416j2, 0.24f, 0.0f, 0.0f, 0.0f, 14, null) : j6;
        long jM17826l2 = (i5 & 16) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null) : j7;
        long jM17826l3 = (i5 & 32) != 0 ? Color.m17826l(jM17826l2, 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j8;
        long jM17826l4 = (i5 & 64) != 0 ? Color.m17826l(ColorsKt.m9434b(jM9416j2, composer, (i3 >> 6) & 14), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j9;
        long jM17826l5 = (i5 & 128) != 0 ? Color.m17826l(jM9416j2, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j10;
        long jM17826l6 = (i5 & 256) != 0 ? Color.m17826l(jM17826l4, 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jM17826l7 = (i5 & 512) != 0 ? Color.m17826l(jM17826l3, 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(436017687, i3, i4, "androidx.compose.material.SliderDefaults.colors (Slider.kt:500)");
        }
        DefaultSliderColors defaultSliderColors = new DefaultSliderColors(jM9416j, jM17853g, jM9416j2, jM17826l, jM17826l2, jM17826l3, jM17826l4, jM17826l5, jM17826l6, jM17826l7, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultSliderColors;
    }
}

package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jv\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m150671d2 = {"Landroidx/compose/material/SwitchDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "checkedThumbColor", "checkedTrackColor", "", "checkedTrackAlpha", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedTrackAlpha", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "Landroidx/compose/material/SwitchColors;", "a", "(JJFJJFJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material/SwitchColors;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SwitchDefaults {

    /* JADX INFO: renamed from: a */
    public static final SwitchDefaults f14716a = new SwitchDefaults();

    private SwitchDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SwitchColors m10274a(long j3, long j4, float f3, long j5, long j6, float f4, long j7, long j8, long j9, long j10, Composer composer, int i3, int i4, int i5) {
        long jM17853g;
        int i6;
        long jM17853g2;
        long jM17853g3;
        long jM17853g4;
        long jM9419m = (i5 & 1) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9419m() : j3;
        long j11 = (i5 & 2) != 0 ? jM9419m : j4;
        float f5 = (i5 & 4) != 0 ? 0.54f : f3;
        long jM9420n = (i5 & 8) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9420n() : j5;
        long jM9415i = (i5 & 16) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9415i() : j6;
        float f6 = (i5 & 32) != 0 ? 0.38f : f4;
        if ((i5 & 64) != 0) {
            jM17853g = ColorKt.m17853g(Color.m17826l(jM9419m, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f13391a.m9756a(composer, 6).m9420n());
        } else {
            jM17853g = j7;
        }
        if ((i5 & 128) != 0) {
            i6 = 6;
            jM17853g2 = ColorKt.m17853g(Color.m17826l(j11, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f13391a.m9756a(composer, 6).m9420n());
        } else {
            i6 = 6;
            jM17853g2 = j8;
        }
        if ((i5 & 256) != 0) {
            long jM17826l = Color.m17826l(jM9420n, ContentAlpha.f12829a.m9478b(composer, i6), 0.0f, 0.0f, 0.0f, 14, null);
            i6 = 6;
            jM17853g3 = ColorKt.m17853g(jM17826l, MaterialTheme.f13391a.m9756a(composer, 6).m9420n());
        } else {
            jM17853g3 = j9;
        }
        if ((i5 & 512) != 0) {
            jM17853g4 = ColorKt.m17853g(Color.m17826l(jM9415i, ContentAlpha.f12829a.m9478b(composer, i6), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f13391a.m9756a(composer, 6).m9420n());
        } else {
            jM17853g4 = j10;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1032127534, i3, i4, "androidx.compose.material.SwitchDefaults.colors (Switch.kt:344)");
        }
        DefaultSwitchColors defaultSwitchColors = new DefaultSwitchColors(jM9419m, Color.m17826l(j11, f5, 0.0f, 0.0f, 0.0f, 14, null), jM9420n, Color.m17826l(jM9415i, f6, 0.0f, 0.0f, 0.0f, 14, null), jM17853g, Color.m17826l(jM17853g2, f5, 0.0f, 0.0f, 0.0f, 14, null), jM17853g3, Color.m17826l(jM17853g4, f6, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultSwitchColors;
    }
}

package androidx.compose.material3;

import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J²\u0001\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001e\u001a\u00020\u001a8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u00020\u0004*\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m150671d2 = {"Landroidx/compose/material3/SwitchDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/SwitchColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SwitchColors;", "Landroidx/compose/ui/graphics/Color;", "checkedThumbColor", "checkedTrackColor", "checkedBorderColor", "checkedIconColor", "uncheckedThumbColor", "uncheckedTrackColor", "uncheckedBorderColor", "uncheckedIconColor", "disabledCheckedThumbColor", "disabledCheckedTrackColor", "disabledCheckedBorderColor", "disabledCheckedIconColor", "disabledUncheckedThumbColor", "disabledUncheckedTrackColor", "disabledUncheckedBorderColor", "disabledUncheckedIconColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SwitchColors;", "Landroidx/compose/ui/unit/Dp;", "F", "getIconSize-D9Ej5fM", "()F", "IconSize", "Landroidx/compose/material3/ColorScheme;", "c", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SwitchColors;", "defaultSwitchColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SwitchDefaults {

    /* JADX INFO: renamed from: a */
    public static final SwitchDefaults f20772a = new SwitchDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float IconSize = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: c */
    public static final int f20774c = 0;

    private SwitchDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SwitchColors m12977a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(435552781, i3, -1, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:299)");
        }
        SwitchColors switchColorsM12979c = m12979c(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return switchColorsM12979c;
    }

    /* JADX INFO: renamed from: b */
    public final SwitchColors m12978b(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, Composer composer, int i3, int i4, int i5) {
        long jM17853g;
        long jM17853g2;
        int i6;
        long jM17853g3;
        long jM17853g4;
        long jM17853g5;
        long jM17853g6;
        long jM17853g7;
        long jM11251g = (i5 & 1) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14664o(), composer, 6) : j3;
        long jM11251g2 = (i5 & 2) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14667r(), composer, 6) : j4;
        long jM17841e = (i5 & 4) != 0 ? Color.INSTANCE.m17841e() : j5;
        long jM11251g3 = (i5 & 8) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14666q(), composer, 6) : j6;
        long jM11251g4 = (i5 & 16) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14674y(), composer, 6) : j7;
        long jM11251g5 = (i5 & 32) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14649B(), composer, 6) : j8;
        long jM11251g6 = (i5 & 64) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14673x(), composer, 6) : j9;
        long jM11251g7 = (i5 & 128) != 0 ? ColorSchemeKt.m11251g(SwitchTokens.f24263a.m14648A(), composer, 6) : j10;
        if ((i5 & 256) != 0) {
            SwitchTokens switchTokens = SwitchTokens.f24263a;
            jM17853g = ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11251g(switchTokens.m14650a(), composer, 6), switchTokens.m14651b(), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g = j11;
        }
        if ((i5 & 512) != 0) {
            SwitchTokens switchTokens2 = SwitchTokens.f24263a;
            jM17853g2 = ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11251g(switchTokens2.m14654e(), composer, 6), switchTokens2.m14655f(), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g2 = j12;
        }
        long jM17841e2 = (i5 & 1024) != 0 ? Color.INSTANCE.m17841e() : j13;
        if ((i5 & C13781a.f101803n) != 0) {
            SwitchTokens switchTokens3 = SwitchTokens.f24263a;
            i6 = 6;
            jM17853g3 = ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11251g(switchTokens3.m14652c(), composer, 6), switchTokens3.m14653d(), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            i6 = 6;
            jM17853g3 = j14;
        }
        if ((i5 & 4096) != 0) {
            SwitchTokens switchTokens4 = SwitchTokens.f24263a;
            long jM17826l = Color.m17826l(ColorSchemeKt.m11251g(switchTokens4.m14656g(), composer, i6), switchTokens4.m14657h(), 0.0f, 0.0f, 0.0f, 14, null);
            i6 = 6;
            jM17853g4 = ColorKt.m17853g(jM17826l, MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g4 = j15;
        }
        if ((i5 & Segment.SIZE) != 0) {
            SwitchTokens switchTokens5 = SwitchTokens.f24263a;
            long jM17826l2 = Color.m17826l(ColorSchemeKt.m11251g(switchTokens5.m14660k(), composer, i6), switchTokens5.m14655f(), 0.0f, 0.0f, 0.0f, 14, null);
            i6 = 6;
            jM17853g5 = ColorKt.m17853g(jM17826l2, MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g5 = j16;
        }
        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            SwitchTokens switchTokens6 = SwitchTokens.f24263a;
            long jM17826l3 = Color.m17826l(ColorSchemeKt.m11251g(switchTokens6.m14661l(), composer, i6), switchTokens6.m14655f(), 0.0f, 0.0f, 0.0f, 14, null);
            i6 = 6;
            jM17853g6 = ColorKt.m17853g(jM17826l3, MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g6 = j17;
        }
        if ((i5 & 32768) != 0) {
            SwitchTokens switchTokens7 = SwitchTokens.f24263a;
            jM17853g7 = ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11251g(switchTokens7.m14658i(), composer, i6), switchTokens7.m14659j(), 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.f18408a.m12007a(composer, 6).getSurface());
        } else {
            jM17853g7 = j18;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1937926421, i3, i4, "androidx.compose.material3.SwitchDefaults.colors (Switch.kt:362)");
        }
        SwitchColors switchColors = new SwitchColors(jM11251g, jM11251g2, jM17841e, jM11251g3, jM11251g4, jM11251g5, jM11251g6, jM11251g7, jM17853g, jM17853g2, jM17841e2, jM17853g3, jM17853g4, jM17853g5, jM17853g6, jM17853g7, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return switchColors;
    }

    /* JADX INFO: renamed from: c */
    public final SwitchColors m12979c(ColorScheme colorScheme) {
        SwitchColors defaultSwitchColorsCached = colorScheme.getDefaultSwitchColorsCached();
        if (defaultSwitchColorsCached != null) {
            return defaultSwitchColorsCached;
        }
        SwitchTokens switchTokens = SwitchTokens.f24263a;
        long jM11249e = ColorSchemeKt.m11249e(colorScheme, switchTokens.m14664o());
        long jM11249e2 = ColorSchemeKt.m11249e(colorScheme, switchTokens.m14667r());
        Color.Companion companion = Color.INSTANCE;
        SwitchColors switchColors = new SwitchColors(jM11249e, jM11249e2, companion.m17841e(), ColorSchemeKt.m11249e(colorScheme, switchTokens.m14666q()), ColorSchemeKt.m11249e(colorScheme, switchTokens.m14674y()), ColorSchemeKt.m11249e(colorScheme, switchTokens.m14649B()), ColorSchemeKt.m11249e(colorScheme, switchTokens.m14673x()), ColorSchemeKt.m11249e(colorScheme, switchTokens.m14648A()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14650a()), switchTokens.m14651b(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14654e()), switchTokens.m14655f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), companion.m17841e(), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14652c()), switchTokens.m14653d(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14656g()), switchTokens.m14657h(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14660k()), switchTokens.m14655f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14661l()), switchTokens.m14655f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), ColorKt.m17853g(Color.m17826l(ColorSchemeKt.m11249e(colorScheme, switchTokens.m14658i()), switchTokens.m14659j(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), null);
        colorScheme.m11206i1(switchColors);
        return switchColors;
    }
}

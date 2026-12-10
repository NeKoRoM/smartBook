package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.AssistChipTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0006JN\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0010R\u001d\u0010\"\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010$\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010!R\u0018\u0010(\u001a\u00020\u0004*\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u00020\u0004*\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0011\u0010.\u001a\u00020+8G¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, m150671d2 = {"Landroidx/compose/material3/AssistChipDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/ChipColors;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "Landroidx/compose/ui/unit/Dp;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/ChipElevation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "", "enabled", "Landroidx/compose/ui/graphics/Color;", "borderColor", "disabledBorderColor", "borderWidth", "Landroidx/compose/foundation/BorderStroke;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "Landroidx/compose/material3/ChipBorder;", "a", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "e", "f", "F", "i", "()F", "Height", "getIconSize-D9Ej5fM", "IconSize", "Landroidx/compose/material3/ColorScheme;", "g", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "defaultAssistChipColors", "h", "defaultElevatedAssistChipColors", "Landroidx/compose/ui/graphics/Shape;", "j", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AssistChipDefaults {

    /* JADX INFO: renamed from: a */
    public static final AssistChipDefaults f16175a = new AssistChipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconSize;

    static {
        AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
        Height = assistChipTokens.m14022a();
        IconSize = assistChipTokens.m14043v();
    }

    private AssistChipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ChipBorder m10846a(long j3, long j4, float f3, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM11251g = (i4 & 1) != 0 ? ColorSchemeKt.m11251g(AssistChipTokens.f22670a.m14040s(), composer, 6) : j3;
        if ((i4 & 2) != 0) {
            AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(assistChipTokens.m14038q(), composer, 6), assistChipTokens.m14039r(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        float fM14041t = (i4 & 4) != 0 ? AssistChipTokens.f22670a.m14041t() : f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(382372847, i3, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1152)");
        }
        ChipBorder chipBorder = new ChipBorder(jM11251g, jM17826l, fM14041t, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipBorder;
    }

    /* JADX INFO: renamed from: b */
    public final BorderStroke m10847b(boolean z2, long j3, long j4, float f3, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM11251g = (i4 & 2) != 0 ? ColorSchemeKt.m11251g(AssistChipTokens.f22670a.m14040s(), composer, 6) : j3;
        if ((i4 & 4) != 0) {
            AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(assistChipTokens.m14038q(), composer, 6), assistChipTokens.m14039r(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        float fM14041t = (i4 & 8) != 0 ? AssistChipTokens.f22670a.m14041t() : f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1458649561, i3, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1124)");
        }
        if (!z2) {
            jM11251g = jM17826l;
        }
        BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(fM14041t, jM11251g);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStrokeM3936a;
    }

    /* JADX INFO: renamed from: c */
    public final ChipColors m10848c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1961061417, i3, -1, "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:1019)");
        }
        ChipColors chipColorsM10852g = m10852g(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipColorsM10852g;
    }

    /* JADX INFO: renamed from: d */
    public final ChipElevation m10849d(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = AssistChipTokens.f22670a.m14037p();
        }
        float f9 = (i4 & 2) != 0 ? f3 : f4;
        float f10 = (i4 & 4) != 0 ? f3 : f5;
        float f11 = (i4 & 8) != 0 ? f3 : f6;
        if ((i4 & 16) != 0) {
            f7 = AssistChipTokens.f22670a.m14028g();
        }
        float f12 = f7;
        float f13 = (i4 & 32) != 0 ? f3 : f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(245366099, i3, -1, "androidx.compose.material3.AssistChipDefaults.assistChipElevation (Chip.kt:1098)");
        }
        ChipElevation chipElevation = new ChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipElevation;
    }

    /* JADX INFO: renamed from: e */
    public final ChipColors m10850e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(655175583, i3, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1163)");
        }
        ChipColors chipColorsM10853h = m10853h(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipColorsM10853h;
    }

    /* JADX INFO: renamed from: f */
    public final ChipElevation m10851f(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = AssistChipTokens.f22670a.m14030i();
        }
        if ((i4 & 2) != 0) {
            f4 = AssistChipTokens.f22670a.m14036o();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = AssistChipTokens.f22670a.m14034m();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = AssistChipTokens.f22670a.m14035n();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = AssistChipTokens.f22670a.m14028g();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = AssistChipTokens.f22670a.m14032k();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1457698077, i3, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipElevation (Chip.kt:1244)");
        }
        ChipElevation chipElevation = new ChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipElevation;
    }

    /* JADX INFO: renamed from: g */
    public final ChipColors m10852g(ColorScheme colorScheme) {
        ChipColors defaultAssistChipColorsCached = colorScheme.getDefaultAssistChipColorsCached();
        if (defaultAssistChipColorsCached != null) {
            return defaultAssistChipColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
        ChipColors chipColors = new ChipColors(jM17841e, ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14044w()), ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14042u()), ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14042u()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14026e()), assistChipTokens.m14027f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14024c()), assistChipTokens.m14025d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14024c()), assistChipTokens.m14025d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11242y0(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: h */
    public final ChipColors m10853h(ColorScheme colorScheme) {
        ChipColors defaultElevatedAssistChipColorsCached = colorScheme.getDefaultElevatedAssistChipColorsCached();
        if (defaultElevatedAssistChipColorsCached != null) {
            return defaultElevatedAssistChipColorsCached;
        }
        AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
        ChipColors chipColors = new ChipColors(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14029h()), ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14044w()), ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14042u()), ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14042u()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14031j()), assistChipTokens.m14033l(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14026e()), assistChipTokens.m14027f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14024c()), assistChipTokens.m14025d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14024c()), assistChipTokens.m14025d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11137E0(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: i */
    public final float m10854i() {
        return Height;
    }

    /* JADX INFO: renamed from: j */
    public final Shape m10855j(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1988153916, i3, -1, "androidx.compose.material3.AssistChipDefaults.<get-shape> (Chip.kt:1255)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(AssistChipTokens.f22670a.m14023b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }
}

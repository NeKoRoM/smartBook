package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.InputChipTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J^\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010!\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010$\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010 R\u001d\u0010&\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b%\u0010 R\u0018\u0010*\u001a\u00020\u0004*\u00020'8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010-\u001a\u00020+8G¢\u0006\u0006\u001a\u0004\b\"\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006."}, m150671d2 = {"Landroidx/compose/material3/InputChipDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/SelectableChipColors;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/ui/unit/Dp;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/SelectableChipElevation;", "f", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "", "enabled", "selected", "Landroidx/compose/ui/graphics/Color;", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "Landroidx/compose/foundation/BorderStroke;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "Height", "c", "getIconSize-D9Ej5fM", "IconSize", "getAvatarSize-D9Ej5fM", "AvatarSize", "Landroidx/compose/material3/ColorScheme;", "a", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "defaultInputChipColors", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InputChipDefaults {

    /* JADX INFO: renamed from: a */
    public static final InputChipDefaults f18291a = new InputChipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float AvatarSize;

    static {
        InputChipTokens inputChipTokens = InputChipTokens.f23472a;
        Height = inputChipTokens.m14315d();
        IconSize = inputChipTokens.m14324m();
        AvatarSize = inputChipTokens.m14313b();
    }

    private InputChipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SelectableChipColors m11909a(ColorScheme colorScheme) {
        SelectableChipColors defaultInputChipColorsCached = colorScheme.getDefaultInputChipColorsCached();
        if (defaultInputChipColorsCached != null) {
            return defaultInputChipColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        InputChipTokens inputChipTokens = InputChipTokens.f23472a;
        SelectableChipColors selectableChipColors = new SelectableChipColors(jM17841e, ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14330s()), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14331t()), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14334w()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14317f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14318g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14320i()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14325n()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14319h()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14326o()), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14327p()), ColorSchemeKt.m11249e(colorScheme, inputChipTokens.m14329r()), null);
        colorScheme.m11165S0(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: b */
    public final float m11910b() {
        return Height;
    }

    /* JADX INFO: renamed from: c */
    public final Shape m11911c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1052444143, i3, -1, "androidx.compose.material3.InputChipDefaults.<get-shape> (Chip.kt:1721)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(InputChipTokens.f23472a.m14316e(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: d */
    public final BorderStroke m11912d(boolean z2, boolean z3, long j3, long j4, long j5, long j6, float f3, float f4, Composer composer, int i3, int i4) {
        long jM11251g = (i4 & 4) != 0 ? ColorSchemeKt.m11251g(InputChipTokens.f23472a.m14332u(), composer, 6) : j3;
        long jM17841e = (i4 & 8) != 0 ? Color.INSTANCE.m17841e() : j4;
        long jM17826l = (i4 & 16) != 0 ? Color.m17826l(ColorSchemeKt.m11251g(InputChipTokens.f23472a.m14321j(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j5;
        long jM17841e2 = (i4 & 32) != 0 ? Color.INSTANCE.m17841e() : j6;
        float fM14333v = (i4 & 64) != 0 ? InputChipTokens.f23472a.m14333v() : f3;
        float fM14328q = (i4 & 128) != 0 ? InputChipTokens.f23472a.m14328q() : f4;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2050575347, i3, -1, "androidx.compose.material3.InputChipDefaults.inputChipBorder (Chip.kt:1709)");
        }
        if (!z2) {
            jM11251g = z3 ? jM17841e2 : jM17826l;
        } else if (z3) {
            jM11251g = jM17841e;
        }
        if (z3) {
            fM14333v = fM14328q;
        }
        BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(fM14333v, jM11251g);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStrokeM3936a;
    }

    /* JADX INFO: renamed from: e */
    public final SelectableChipColors m11913e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-770375587, i3, -1, "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1568)");
        }
        SelectableChipColors selectableChipColorsM11909a = m11909a(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipColorsM11909a;
    }

    /* JADX INFO: renamed from: f */
    public final SelectableChipElevation m11914f(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = InputChipTokens.f23472a.m14314c();
        }
        float f9 = (i4 & 2) != 0 ? f3 : f4;
        float f10 = (i4 & 4) != 0 ? f3 : f5;
        float f11 = (i4 & 8) != 0 ? f3 : f6;
        if ((i4 & 16) != 0) {
            f7 = InputChipTokens.f23472a.m14322k();
        }
        float f12 = f7;
        float f13 = (i4 & 32) != 0 ? f3 : f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1745270109, i3, -1, "androidx.compose.material3.InputChipDefaults.inputChipElevation (Chip.kt:1672)");
        }
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipElevation;
    }
}

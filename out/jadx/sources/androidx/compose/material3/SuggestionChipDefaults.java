package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.AssistChipTokens;
import androidx.compose.material3.tokens.SuggestionChipTokens;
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
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u0006JN\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0010R\u001d\u0010\"\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u0018\u0010(\u001a\u00020\u0004*\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010'R\u0011\u0010,\u001a\u00020)8G¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, m150671d2 = {"Landroidx/compose/material3/SuggestionChipDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/ChipColors;", "h", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "Landroidx/compose/ui/unit/Dp;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/ChipElevation;", "i", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "", "enabled", "Landroidx/compose/ui/graphics/Color;", "borderColor", "disabledBorderColor", "borderWidth", "Landroidx/compose/foundation/BorderStroke;", "g", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "Landroidx/compose/material3/ChipBorder;", "f", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "Height", "c", "getIconSize-D9Ej5fM", "IconSize", "Landroidx/compose/material3/ColorScheme;", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "defaultElevatedSuggestionChipColors", "Landroidx/compose/ui/graphics/Shape;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SuggestionChipDefaults {

    /* JADX INFO: renamed from: a */
    public static final SuggestionChipDefaults f20672a = new SuggestionChipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconSize;

    static {
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.f24211a;
        Height = suggestionChipTokens.m14625a();
        IconSize = suggestionChipTokens.m14647w();
    }

    private SuggestionChipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final ChipColors m12931a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1671233087, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1857)");
        }
        ChipColors chipColorsM12933c = m12933c(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipColorsM12933c;
    }

    /* JADX INFO: renamed from: b */
    public final ChipElevation m12932b(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = SuggestionChipTokens.f24211a.m14633i();
        }
        if ((i4 & 2) != 0) {
            f4 = SuggestionChipTokens.f24211a.m14638n();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = SuggestionChipTokens.f24211a.m14636l();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = SuggestionChipTokens.f24211a.m14637m();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = SuggestionChipTokens.f24211a.m14631g();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = SuggestionChipTokens.f24211a.m14635k();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1118088467, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipElevation (Chip.kt:1932)");
        }
        ChipElevation chipElevation = new ChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipElevation;
    }

    /* JADX INFO: renamed from: c */
    public final ChipColors m12933c(ColorScheme colorScheme) {
        ChipColors defaultElevatedSuggestionChipColorsCached = colorScheme.getDefaultElevatedSuggestionChipColorsCached();
        if (defaultElevatedSuggestionChipColorsCached != null) {
            return defaultElevatedSuggestionChipColorsCached;
        }
        SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.f24211a;
        long jM11249e = ColorSchemeKt.m11249e(colorScheme, suggestionChipTokens.m14632h());
        long jM11249e2 = ColorSchemeKt.m11249e(colorScheme, suggestionChipTokens.m14644t());
        long jM11249e3 = ColorSchemeKt.m11249e(colorScheme, suggestionChipTokens.m14646v());
        Color.Companion companion = Color.INSTANCE;
        long jM17842f = companion.m17842f();
        long jM11249e4 = ColorSchemeKt.m11249e(colorScheme, suggestionChipTokens.m14634j());
        AssistChipTokens assistChipTokens = AssistChipTokens.f22670a;
        ChipColors chipColors = new ChipColors(jM11249e, jM11249e2, jM11249e3, jM17842f, Color.m17826l(jM11249e4, assistChipTokens.m14033l(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, suggestionChipTokens.m14627c()), suggestionChipTokens.m14628d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, assistChipTokens.m14024c()), assistChipTokens.m14025d(), 0.0f, 0.0f, 0.0f, 14, null), companion.m17842f(), null);
        colorScheme.m11145I0(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: d */
    public final float m12934d() {
        return Height;
    }

    /* JADX INFO: renamed from: e */
    public final Shape m12935e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(641188183, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.<get-shape> (Chip.kt:1943)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(SuggestionChipTokens.f24211a.m14626b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: f */
    public final ChipBorder m12936f(long j3, long j4, float f3, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM11251g = (i4 & 1) != 0 ? ColorSchemeKt.m11251g(SuggestionChipTokens.f24211a.m14642r(), composer, 6) : j3;
        if ((i4 & 2) != 0) {
            SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.f24211a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(suggestionChipTokens.m14640p(), composer, 6), suggestionChipTokens.m14641q(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        float fM14643s = (i4 & 4) != 0 ? SuggestionChipTokens.f24211a.m14643s() : f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(439283919, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1845)");
        }
        ChipBorder chipBorder = new ChipBorder(jM11251g, jM17826l, fM14643s, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipBorder;
    }

    /* JADX INFO: renamed from: g */
    public final BorderStroke m12937g(boolean z2, long j3, long j4, float f3, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM11251g = (i4 & 2) != 0 ? ColorSchemeKt.m11251g(SuggestionChipTokens.f24211a.m14642r(), composer, 6) : j3;
        if ((i4 & 4) != 0) {
            SuggestionChipTokens suggestionChipTokens = SuggestionChipTokens.f24211a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(suggestionChipTokens.m14640p(), composer, 6), suggestionChipTokens.m14641q(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        float fM14643s = (i4 & 8) != 0 ? SuggestionChipTokens.f24211a.m14643s() : f3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-637354809, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1818)");
        }
        if (!z2) {
            jM11251g = jM17826l;
        }
        BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(fM14643s, jM11251g);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStrokeM3936a;
    }

    /* JADX INFO: renamed from: h */
    public final ChipColors m12938h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1918570697, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1739)");
        }
        ChipColors chipColorsM11086s = ChipKt.m11086s(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipColorsM11086s;
    }

    /* JADX INFO: renamed from: i */
    public final ChipElevation m12939i(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = SuggestionChipTokens.f24211a.m14639o();
        }
        float f9 = (i4 & 2) != 0 ? f3 : f4;
        float f10 = (i4 & 4) != 0 ? f3 : f5;
        float f11 = (i4 & 8) != 0 ? f3 : f6;
        if ((i4 & 16) != 0) {
            f7 = SuggestionChipTokens.f24211a.m14631g();
        }
        float f12 = f7;
        float f13 = (i4 & 32) != 0 ? f3 : f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1929994057, i3, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipElevation (Chip.kt:1792)");
        }
        ChipElevation chipElevation = new ChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return chipElevation;
    }
}

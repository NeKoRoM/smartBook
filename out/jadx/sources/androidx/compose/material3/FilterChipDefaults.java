package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilterChipTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J^\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u0006JN\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0010R\u001d\u0010#\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010%\u001a\u00020\u00078\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b$\u0010\"R\u0018\u0010)\u001a\u00020\u0004*\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0018\u0010+\u001a\u00020\u0004*\u00020&8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0011\u0010/\u001a\u00020,8G¢\u0006\u0006\u001a\u0004\b-\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, m150671d2 = {"Landroidx/compose/material3/FilterChipDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/SelectableChipColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/ui/unit/Dp;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/SelectableChipElevation;", "e", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "", "enabled", "selected", "Landroidx/compose/ui/graphics/Color;", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "Landroidx/compose/foundation/BorderStroke;", "c", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "h", "()F", "Height", "getIconSize-D9Ej5fM", "IconSize", "Landroidx/compose/material3/ColorScheme;", "g", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "defaultFilterChipColors", "f", "defaultElevatedFilterChipColors", "Landroidx/compose/ui/graphics/Shape;", "i", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FilterChipDefaults {

    /* JADX INFO: renamed from: a */
    public static final FilterChipDefaults f18054a = new FilterChipDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float Height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconSize;

    static {
        FilterChipTokens filterChipTokens = FilterChipTokens.f23393a;
        Height = filterChipTokens.m14282a();
        IconSize = filterChipTokens.m14276C();
    }

    private FilterChipDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final SelectableChipColors m11783a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1082953289, i3, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1430)");
        }
        SelectableChipColors selectableChipColorsM11788f = m11788f(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipColorsM11788f;
    }

    /* JADX INFO: renamed from: b */
    public final SelectableChipElevation m11784b(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = FilterChipTokens.f23393a.m14289h();
        }
        if ((i4 & 2) != 0) {
            f4 = FilterChipTokens.f23393a.m14295n();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = FilterChipTokens.f23393a.m14293l();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = FilterChipTokens.f23393a.m14294m();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = FilterChipTokens.f23393a.m14288g();
        }
        float f12 = f7;
        if ((i4 & 32) != 0) {
            f8 = FilterChipTokens.f23393a.m14291j();
        }
        float f13 = f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(684803697, i3, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipElevation (Chip.kt:1536)");
        }
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipElevation;
    }

    /* JADX INFO: renamed from: c */
    public final BorderStroke m11785c(boolean z2, boolean z3, long j3, long j4, long j5, long j6, float f3, float f4, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM11251g = (i4 & 4) != 0 ? ColorSchemeKt.m11251g(FilterChipTokens.f23393a.m14274A(), composer, 6) : j3;
        long jM17841e = (i4 & 8) != 0 ? Color.INSTANCE.m17841e() : j4;
        if ((i4 & 16) != 0) {
            FilterChipTokens filterChipTokens = FilterChipTokens.f23393a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(filterChipTokens.m14301t(), composer, 6), filterChipTokens.m14302u(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j5;
        }
        long jM17841e2 = (i4 & 32) != 0 ? Color.INSTANCE.m17841e() : j6;
        float fM14275B = (i4 & 64) != 0 ? FilterChipTokens.f23393a.m14275B() : f3;
        float fM14306y = (i4 & 128) != 0 ? FilterChipTokens.f23393a.m14306y() : f4;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1138342447, i3, -1, "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1415)");
        }
        if (!z2) {
            jM11251g = z3 ? jM17841e2 : jM17826l;
        } else if (z3) {
            jM11251g = jM17841e;
        }
        if (z3) {
            fM14275B = fM14306y;
        }
        BorderStroke borderStrokeM3936a = BorderStrokeKt.m3936a(fM14275B, jM11251g);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return borderStrokeM3936a;
    }

    /* JADX INFO: renamed from: d */
    public final SelectableChipColors m11786d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1743772077, i3, -1, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1273)");
        }
        SelectableChipColors selectableChipColorsM11789g = m11789g(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipColorsM11789g;
    }

    /* JADX INFO: renamed from: e */
    public final SelectableChipElevation m11787e(float f3, float f4, float f5, float f6, float f7, float f8, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = FilterChipTokens.f23393a.m14298q();
        }
        if ((i4 & 2) != 0) {
            f4 = FilterChipTokens.f23393a.m14307z();
        }
        float f9 = f4;
        if ((i4 & 4) != 0) {
            f5 = FilterChipTokens.f23393a.m14304w();
        }
        float f10 = f5;
        if ((i4 & 8) != 0) {
            f6 = FilterChipTokens.f23393a.m14305x();
        }
        float f11 = f6;
        if ((i4 & 16) != 0) {
            f7 = FilterChipTokens.f23393a.m14288g();
        }
        float f12 = f7;
        float f13 = (i4 & 32) != 0 ? f3 : f8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-757972185, i3, -1, "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1378)");
        }
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(f3, f9, f10, f11, f12, f13, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return selectableChipElevation;
    }

    /* JADX INFO: renamed from: f */
    public final SelectableChipColors m11788f(ColorScheme colorScheme) {
        SelectableChipColors defaultElevatedFilterChipColorsCached = colorScheme.getDefaultElevatedFilterChipColorsCached();
        if (defaultElevatedFilterChipColorsCached != null) {
            return defaultElevatedFilterChipColorsCached;
        }
        FilterChipTokens filterChipTokens = FilterChipTokens.f23393a;
        SelectableChipColors selectableChipColors = new SelectableChipColors(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14297p()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14280G()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14281H()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14281H()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14290i()), filterChipTokens.m14292k(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14284c()), filterChipTokens.m14285d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14286e()), filterChipTokens.m14287f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14286e()), filterChipTokens.m14287f(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14296o()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14290i()), filterChipTokens.m14292k(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14278E()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14279F()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14279F()), null);
        colorScheme.m11143H0(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: g */
    public final SelectableChipColors m11789g(ColorScheme colorScheme) {
        SelectableChipColors defaultFilterChipColorsCached = colorScheme.getDefaultFilterChipColorsCached();
        if (defaultFilterChipColorsCached != null) {
            return defaultFilterChipColorsCached;
        }
        Color.Companion companion = Color.INSTANCE;
        long jM17841e = companion.m17841e();
        FilterChipTokens filterChipTokens = FilterChipTokens.f23393a;
        SelectableChipColors selectableChipColors = new SelectableChipColors(jM17841e, ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14280G()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14281H()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14281H()), companion.m17841e(), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14284c()), filterChipTokens.m14285d(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14286e()), filterChipTokens.m14287f(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14286e()), filterChipTokens.m14287f(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14303v()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14299r()), filterChipTokens.m14300s(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14278E()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14279F()), ColorSchemeKt.m11249e(colorScheme, filterChipTokens.m14279F()), null);
        colorScheme.m11159P0(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: h */
    public final float m11790h() {
        return Height;
    }

    /* JADX INFO: renamed from: i */
    public final Shape m11791i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1598643637, i3, -1, "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1547)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(FilterChipTokens.f23393a.m14283b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }
}

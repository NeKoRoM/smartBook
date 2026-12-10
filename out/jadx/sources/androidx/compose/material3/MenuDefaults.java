package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JN\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\u00020\u00108\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0018\u001a\u00020\u00108\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\u00078Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u00020\u0004*\u00020$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m150671d2 = {"Landroidx/compose/material3/MenuDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/MenuItemColors;", "g", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/MenuItemColors;", "Landroidx/compose/ui/graphics/Color;", "textColor", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "h", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/MenuItemColors;", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "f", "()F", "TonalElevation", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ShadowElevation", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "()Landroidx/compose/foundation/layout/PaddingValues;", "DropdownMenuItemContentPadding", "Landroidx/compose/ui/graphics/Shape;", "e", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "a", "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "Landroidx/compose/material3/ColorScheme;", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/MenuItemColors;", "defaultMenuItemColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MenuDefaults {

    /* JADX INFO: renamed from: a */
    public static final MenuDefaults f18435a = new MenuDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float TonalElevation = ElevationTokens.f23024a.m14164a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ShadowElevation = MenuTokens.f23555a.m14359b();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final PaddingValues DropdownMenuItemContentPadding = PaddingKt.m5384b(MenuKt.f18448c, C1840Dp.m23553h(0));

    /* JADX INFO: renamed from: e */
    public static final int f18439e = 0;

    private MenuDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final long m12030a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1787427929, i3, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:198)");
        }
        long jM11251g = ColorSchemeKt.m11251g(MenuTokens.f23555a.m14358a(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: b */
    public final MenuItemColors m12031b(ColorScheme colorScheme) {
        MenuItemColors menuItemColorsM11241y = colorScheme.getDefaultMenuItemColorsCached();
        if (menuItemColorsM11241y != null) {
            return menuItemColorsM11241y;
        }
        ListTokens listTokens = ListTokens.f23524a;
        MenuItemColors menuItemColors = new MenuItemColors(ColorSchemeKt.m11249e(colorScheme, listTokens.m14344j()), ColorSchemeKt.m11249e(colorScheme, listTokens.m14346l()), ColorSchemeKt.m11249e(colorScheme, listTokens.m14354t()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, listTokens.m14338d()), listTokens.m14339e(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, listTokens.m14340f()), listTokens.m14341g(), 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, listTokens.m14342h()), listTokens.m14343i(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11171V0(menuItemColors);
        return menuItemColors;
    }

    /* JADX INFO: renamed from: c */
    public final PaddingValues m12032c() {
        return DropdownMenuItemContentPadding;
    }

    /* JADX INFO: renamed from: d */
    public final float m12033d() {
        return ShadowElevation;
    }

    /* JADX INFO: renamed from: e */
    public final Shape m12034e(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(218702739, i3, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:194)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(MenuTokens.f23555a.m14360c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: f */
    public final float m12035f() {
        return TonalElevation;
    }

    /* JADX INFO: renamed from: g */
    public final MenuItemColors m12036g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1326531516, i3, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:204)");
        }
        MenuItemColors menuItemColorsM12031b = m12031b(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return menuItemColorsM12031b;
    }

    /* JADX INFO: renamed from: h */
    public final MenuItemColors m12037h(long j3, long j4, long j5, long j6, long j7, long j8, Composer composer, int i3, int i4) {
        long jM17842f = (i4 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i4 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i4 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i4 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        long jM17842f5 = (i4 & 16) != 0 ? Color.INSTANCE.m17842f() : j7;
        long jM17842f6 = (i4 & 32) != 0 ? Color.INSTANCE.m17842f() : j8;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1278543580, i3, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:229)");
        }
        MenuItemColors menuItemColorsM12038a = m12031b(MaterialTheme.f18408a.m12007a(composer, 6)).m12038a(jM17842f, jM17842f2, jM17842f3, jM17842f4, jM17842f5, jM17842f6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return menuItemColorsM12038a;
    }
}

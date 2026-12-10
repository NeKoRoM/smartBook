package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.NavigationDrawerTokens;
import androidx.compose.material3.tokens.ScrimTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00148Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00148Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00148Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u0016R\u0011\u0010\u001e\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/material3/DrawerDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "ModalDrawerElevation", "c", "e", "PermanentDrawerElevation", "a", "DismissibleDrawerElevation", "MaximumDrawerWidth", "Landroidx/compose/ui/graphics/Shape;", "g", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "f", "(Landroidx/compose/runtime/Composer;I)J", "scrimColor", "h", "standardContainerColor", "modalContainerColor", "Landroidx/compose/foundation/layout/WindowInsets;", "i", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DrawerDefaults {

    /* JADX INFO: renamed from: a */
    public static final DrawerDefaults f17785a = new DrawerDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ModalDrawerElevation = ElevationTokens.f23024a.m14164a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float PermanentDrawerElevation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float DismissibleDrawerElevation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float MaximumDrawerWidth;

    static {
        NavigationDrawerTokens navigationDrawerTokens = NavigationDrawerTokens.f23613a;
        PermanentDrawerElevation = navigationDrawerTokens.m14387l();
        DismissibleDrawerElevation = navigationDrawerTokens.m14387l();
        MaximumDrawerWidth = navigationDrawerTokens.m14382g();
    }

    private DrawerDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final float m11644a() {
        return DismissibleDrawerElevation;
    }

    /* JADX INFO: renamed from: b */
    public final float m11645b() {
        return MaximumDrawerWidth;
    }

    /* JADX INFO: renamed from: c */
    public final long m11646c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(706424321, i3, -1, "androidx.compose.material3.DrawerDefaults.<get-modalContainerColor> (NavigationDrawer.kt:882)");
        }
        long jM11251g = ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14385j(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: d */
    public final float m11647d() {
        return ModalDrawerElevation;
    }

    /* JADX INFO: renamed from: e */
    public final float m11648e() {
        return PermanentDrawerElevation;
    }

    /* JADX INFO: renamed from: f */
    public final long m11649f(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1055074989, i3, -1, "androidx.compose.material3.DrawerDefaults.<get-scrimColor> (NavigationDrawer.kt:863)");
        }
        long jM17826l = Color.m17826l(ColorSchemeKt.m11251g(ScrimTokens.f24046a.m14575a(), composer, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM17826l;
    }

    /* JADX INFO: renamed from: g */
    public final Shape m11650g(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(928378975, i3, -1, "androidx.compose.material3.DrawerDefaults.<get-shape> (NavigationDrawer.kt:859)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(NavigationDrawerTokens.f23613a.m14381f(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: h */
    public final long m11651h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-125949421, i3, -1, "androidx.compose.material3.DrawerDefaults.<get-standardContainerColor> (NavigationDrawer.kt:878)");
        }
        long jM11251g = ColorSchemeKt.m11251g(NavigationDrawerTokens.f23613a.m14386k(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: i */
    public final WindowInsets m11652i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-909973510, i3, -1, "androidx.compose.material3.DrawerDefaults.<get-windowInsets> (NavigationDrawer.kt:891)");
        }
        WindowInsets windowInsetsM13857a = SystemBarsDefaultInsets_androidKt.m13857a(WindowInsets.INSTANCE, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsM5558h = WindowInsetsKt.m5558h(windowInsetsM13857a, WindowInsetsSides.m5632r(companion.m5648l(), companion.m5646j()));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5558h;
    }
}

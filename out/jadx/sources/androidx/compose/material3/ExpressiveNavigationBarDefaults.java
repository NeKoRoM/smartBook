package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00048Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\r\u001a\u00020\n8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/material3/ExpressiveNavigationBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "c", "contentColor", "Landroidx/compose/material3/NavigationBarArrangement;", "a", "()I", "arrangement", "Landroidx/compose/foundation/layout/WindowInsets;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ExpressiveNavigationBarDefaults {

    /* JADX INFO: renamed from: a */
    public static final ExpressiveNavigationBarDefaults f17995a = new ExpressiveNavigationBarDefaults();

    private ExpressiveNavigationBarDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final int m11742a() {
        return NavigationBarArrangement.INSTANCE.m12142b();
    }

    /* JADX INFO: renamed from: b */
    public final long m11743b(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1666471887, i3, -1, "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-containerColor> (ExpressiveNavigationBar.kt:244)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ColorSchemeKeyTokens.SurfaceContainer, composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: c */
    public final long m11744c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(190518351, i3, -1, "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-contentColor> (ExpressiveNavigationBar.kt:249)");
        }
        long jM11251g = ColorSchemeKt.m11251g(ColorSchemeKeyTokens.OnSurfaceVariant, composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11251g;
    }

    /* JADX INFO: renamed from: d */
    public final WindowInsets m11745d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1317880490, i3, -1, "androidx.compose.material3.ExpressiveNavigationBarDefaults.<get-windowInsets> (ExpressiveNavigationBar.kt:259)");
        }
        WindowInsets windowInsetsM13857a = SystemBarsDefaultInsets_androidKt.m13857a(WindowInsets.INSTANCE, composer, 6);
        WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
        WindowInsets windowInsetsM5558h = WindowInsetsKt.m5558h(windowInsetsM13857a, WindowInsetsSides.m5632r(companion.m5643g(), companion.m5641e()));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5558h;
    }
}

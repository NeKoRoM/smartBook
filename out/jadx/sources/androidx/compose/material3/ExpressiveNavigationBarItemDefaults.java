package androidx.compose.material3;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material3/ExpressiveNavigationBarItemDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/NavigationItemColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationItemColors;", "Landroidx/compose/material3/ColorScheme;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/NavigationItemColors;", "defaultExpressiveNavigationBarItemColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExpressiveNavigationBarItemDefaults {

    /* JADX INFO: renamed from: a */
    public static final ExpressiveNavigationBarItemDefaults f17996a = new ExpressiveNavigationBarItemDefaults();

    private ExpressiveNavigationBarItemDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final NavigationItemColors m11746a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1959617551, i3, -1, "androidx.compose.material3.ExpressiveNavigationBarItemDefaults.colors (ExpressiveNavigationBar.kt:272)");
        }
        NavigationItemColors navigationItemColorsM11747b = m11747b(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return navigationItemColorsM11747b;
    }

    /* JADX INFO: renamed from: b */
    public final NavigationItemColors m11747b(ColorScheme colorScheme) {
        NavigationItemColors defaultExpressiveNavigationBarItemColorsCached = colorScheme.getDefaultExpressiveNavigationBarItemColorsCached();
        if (defaultExpressiveNavigationBarItemColorsCached != null) {
            return defaultExpressiveNavigationBarItemColorsCached;
        }
        NavigationItemColors navigationItemColors = new NavigationItemColors(ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18003g), ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18004h), ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18005i), ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18006j), ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18007k), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18006j), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, ExpressiveNavigationBarKt.f18007k), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11147J0(navigationItemColors);
        return navigationItemColors;
    }
}

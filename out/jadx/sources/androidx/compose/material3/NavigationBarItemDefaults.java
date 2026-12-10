package androidx.compose.material3;

import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\n\u001a\u00020\u0004*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material3/NavigationBarItemDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/NavigationBarItemColors;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationBarItemColors;", "Landroidx/compose/material3/ColorScheme;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/NavigationBarItemColors;", "defaultNavigationBarItemColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationBarItemDefaults {

    /* JADX INFO: renamed from: a */
    public static final NavigationBarItemDefaults f18711a = new NavigationBarItemDefaults();

    private NavigationBarItemDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final NavigationBarItemColors m12149a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1018883954, i3, -1, "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:311)");
        }
        NavigationBarItemColors navigationBarItemColorsM12150b = m12150b(MaterialTheme.f18408a.m12007a(composer, 6));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return navigationBarItemColorsM12150b;
    }

    /* JADX INFO: renamed from: b */
    public final NavigationBarItemColors m12150b(ColorScheme colorScheme) {
        NavigationBarItemColors defaultNavigationBarItemColorsCached = colorScheme.getDefaultNavigationBarItemColorsCached();
        if (defaultNavigationBarItemColorsCached != null) {
            return defaultNavigationBarItemColorsCached;
        }
        NavigationBarTokens navigationBarTokens = NavigationBarTokens.f23577a;
        NavigationBarItemColors navigationBarItemColors = new NavigationBarItemColors(ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14364a()), ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14369f()), ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14365b()), ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14373j()), ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14374k()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14373j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, navigationBarTokens.m14374k()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m11173W0(navigationBarItemColors);
        return navigationBarItemColors;
    }
}

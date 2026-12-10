package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DarkThemeKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m3990a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1100791446, i3, -1, "androidx.compose.foundation.isSystemInDarkTheme (DarkTheme.kt:40)");
        }
        boolean zM3991a = DarkTheme_androidKt.m3991a(composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return zM3991a;
    }
}

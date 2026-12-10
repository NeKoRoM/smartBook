package androidx.compose.foundation;

import android.content.res.Configuration;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"", "a", "(Landroidx/compose/runtime/Composer;I)Z", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DarkTheme_androidKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m3991a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-882615028, i3, -1, "androidx.compose.foundation._isSystemInDarkTheme (DarkTheme.android.kt:46)");
        }
        boolean z2 = (((Configuration) composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f())).uiMode & 48) == 32;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return z2;
    }
}

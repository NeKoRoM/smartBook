package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsets$Companion;", "Landroidx/compose/foundation/layout/WindowInsets;", "a", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "systemBarsForVisualComponents", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SystemBarsDefaultInsets_androidKt {
    /* JADX INFO: renamed from: a */
    public static final WindowInsets m13857a(WindowInsets.Companion companion, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2011811170, i3, -1, "androidx.compose.material3.internal.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:23)");
        }
        WindowInsets windowInsetsM5660d = WindowInsets_androidKt.m5660d(companion, composer, i3 & 14);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5660d;
    }
}

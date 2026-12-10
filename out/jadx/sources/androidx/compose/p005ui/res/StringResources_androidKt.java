package androidx.compose.p005ui.res;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "id", "", "a", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class StringResources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final String m21601a(int i3, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1223887937, i4, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:32)");
        }
        String string = Resources_androidKt.m21600a(composer, 0).getString(i3);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return string;
    }
}

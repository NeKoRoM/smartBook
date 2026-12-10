package androidx.compose.p005ui.res;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroid/content/res/Resources;", "a", "(Landroidx/compose/runtime/Composer;I)Landroid/content/res/Resources;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Resources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Resources m21600a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1554054999, i3, -1, "androidx.compose.ui.res.resources (Resources.android.kt:33)");
        }
        composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
        Resources resources = ((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())).getResources();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return resources;
    }
}

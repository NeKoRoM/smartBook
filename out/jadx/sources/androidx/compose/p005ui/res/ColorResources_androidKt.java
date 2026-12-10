package androidx.compose.p005ui.res;

import android.content.Context;
import android.os.Build;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "id", "Landroidx/compose/ui/graphics/Color;", "a", "(ILandroidx/compose/runtime/Composer;I)J", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorResources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final long m21586a(int i3, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1777644873, i4, -1, "androidx.compose.ui.res.colorResource (ColorResources.android.kt:36)");
        }
        Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
        long jM21585a = Build.VERSION.SDK_INT >= 23 ? ColorResourceHelper.f29429a.m21585a(context, i3) : ColorKt.m17848b(context.getResources().getColor(i3));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM21585a;
    }
}

package androidx.compose.p005ui.res;

import android.content.Context;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "id", "Landroidx/compose/ui/unit/Dp;", "a", "(ILandroidx/compose/runtime/Composer;I)F", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PrimitiveResources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final float m21597a(int i3, Composer composer, int i4) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(804324951, i4, -1, "androidx.compose.ui.res.dimensionResource (PrimitiveResources.android.kt:75)");
        }
        float fM23553h = C1840Dp.m23553h(((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())).getResources().getDimension(i3) / ((Density) composer.mo14900C(CompositionLocalsKt.m21159e())).getDensity());
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return fM23553h;
    }
}

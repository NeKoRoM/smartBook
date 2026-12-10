package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/compose/foundation/OverscrollEffect;", "a", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/OverscrollEffect;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidOverscroll_androidKt {
    /* JADX INFO: renamed from: a */
    public static final OverscrollEffect m3845a(Composer composer, int i3) {
        OverscrollEffect overscrollEffect;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1476348564, i3, -1, "androidx.compose.foundation.rememberOverscrollEffect (AndroidOverscroll.android.kt:63)");
        }
        Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) composer.mo14900C(OverscrollConfiguration_androidKt.m4183a());
        if (overscrollConfiguration != null) {
            composer.mo14936q(1586021609);
            boolean zMo14935p = composer.mo14935p(context) | composer.mo14935p(overscrollConfiguration);
            Object objMo14909L = composer.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new AndroidEdgeEffectOverscrollEffect(context, overscrollConfiguration);
                composer.mo14902E(objMo14909L);
            }
            overscrollEffect = (AndroidEdgeEffectOverscrollEffect) objMo14909L;
            composer.mo14933n();
        } else {
            composer.mo14936q(1586120933);
            composer.mo14933n();
            overscrollEffect = NoOpOverscrollEffect.f5969a;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return overscrollEffect;
    }
}

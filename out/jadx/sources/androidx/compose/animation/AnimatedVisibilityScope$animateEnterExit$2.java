package androidx.compose.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class AnimatedVisibilityScope$animateEnterExit$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AnimatedVisibilityScope f4415g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ EnterTransition f4416h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ExitTransition f4417i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f4418j;

    /* JADX INFO: renamed from: b */
    public final Modifier m2786b(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(1840112047);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1840112047, i3, -1, "androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit.<anonymous> (AnimatedVisibility.kt:668)");
        }
        Modifier modifierMo2732j0 = modifier.mo2732j0(EnterExitTransitionKt.m2859g(this.f4415g.getTransition(), this.f4416h, this.f4417i, null, this.f4418j, composer, 0, 4));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierMo2732j0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m2786b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}

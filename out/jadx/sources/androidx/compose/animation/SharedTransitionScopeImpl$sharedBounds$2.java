package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SharedTransitionScopeImpl$sharedBounds$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AnimatedVisibilityScope f4663g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ EnterTransition f4664h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ExitTransition f4665i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ SharedTransitionScope.SharedContentState f4666j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ SharedTransitionScope.ResizeMode f4667k;

    /* JADX INFO: renamed from: b */
    public final Modifier m3103b(Modifier modifier, Composer composer, int i3) {
        Modifier modifierM3114f;
        composer.mo14936q(-419341573);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-419341573, i3, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.<anonymous> (SharedTransitionScope.kt:770)");
        }
        Transition transition = this.f4663g.getTransition();
        EnterTransition enterTransition = this.f4664h;
        ExitTransition exitTransition = this.f4665i;
        boolean zMo14911N = composer.mo14911N(this.f4666j);
        final SharedTransitionScope.SharedContentState sharedContentState = this.f4666j;
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<Boolean>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(sharedContentState.m3082f());
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Modifier modifierM2859g = EnterExitTransitionKt.m2859g(transition, enterTransition, exitTransition, (Function0) objMo14909L, "enter/exit for " + this.f4666j.getCom.ironsource.v8.h.W java.lang.String(), composer, 0, 0);
        if (this.f4667k instanceof ScaleToBoundsImpl) {
            composer.mo14936q(-805247216);
            Modifier.Companion companion = Modifier.INSTANCE;
            ScaleToBoundsImpl scaleToBoundsImpl = (ScaleToBoundsImpl) this.f4667k;
            boolean zMo14911N2 = composer.mo14911N(this.f4666j);
            final SharedTransitionScope.SharedContentState sharedContentState2 = this.f4666j;
            Object objMo14909L2 = composer.mo14909L();
            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new Function0<Boolean>() { // from class: androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(sharedContentState2.m3082f());
                    }
                };
                composer.mo14902E(objMo14909L2);
            }
            modifierM3114f = SharedTransitionScopeKt.m3114f(companion, scaleToBoundsImpl, (Function0) objMo14909L2);
            composer.mo14933n();
        } else {
            composer.mo14936q(-804630006);
            composer.mo14933n();
            modifierM3114f = Modifier.INSTANCE;
        }
        Modifier modifierMo2732j0 = modifierM2859g.mo2732j0(modifierM3114f);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierMo2732j0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3103b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}

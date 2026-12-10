package androidx.compose.animation;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/ui/Modifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SharedTransitionScopeImpl$sharedBoundsImpl$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SharedTransitionScope.SharedContentState f4670g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Transition f4671h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f4672i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ SharedTransitionScopeImpl f4673j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ SharedTransitionScope.PlaceHolderSize f4674k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ boolean f4675l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SharedTransitionScope.OverlayClip f4676m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f4677n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f4678o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BoundsTransform f4679p;

    /* JADX INFO: renamed from: b */
    public final Modifier m3104b(Modifier modifier, Composer composer, int i3) {
        Transition transitionM3663f;
        composer.mo14936q(-1843478929);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1843478929, i3, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:968)");
        }
        Object obj = this.f4670g.getCom.ironsource.v8.h.W java.lang.String();
        composer.mo14913P(-359675295, obj);
        SharedTransitionScopeImpl sharedTransitionScopeImpl = this.f4673j;
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = sharedTransitionScopeImpl.m3090r(obj);
            composer.mo14902E(objMo14909L);
        }
        SharedElement sharedElement = (SharedElement) objMo14909L;
        composer.mo14913P(-359672306, this.f4671h);
        boolean z2 = false;
        if (this.f4671h != null) {
            composer.mo14936q(1735101820);
            Transition transition = this.f4671h;
            String string = obj.toString();
            Function1 function1 = this.f4672i;
            boolean zMo14935p = composer.mo14935p(transition);
            Object objMo14909L2 = composer.mo14909L();
            if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = transition.m3604i();
                composer.mo14902E(objMo14909L2);
            }
            if (transition.m3615v()) {
                objMo14909L2 = transition.m3604i();
            }
            composer.mo14936q(1329676753);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
            }
            Boolean bool = (Boolean) function1.invoke(objMo14909L2);
            bool.booleanValue();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            Object objM3612q = transition.m3612q();
            composer.mo14936q(1329676753);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1329676753, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:974)");
            }
            Boolean bool2 = (Boolean) function1.invoke(objM3612q);
            bool2.booleanValue();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            transitionM3663f = androidx.compose.animation.core.TransitionKt.m3659b(transition, bool, bool2, string, composer, 0);
            composer.mo14933n();
        } else {
            composer.mo14936q(1735245009);
            Function1 function2 = this.f4672i;
            Intrinsics.m151742h(function2, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
            Boolean bool3 = (Boolean) ((Function1) TypeIntrinsics.m151802f(function2, 1)).invoke(Unit.f175455a);
            boolean zBooleanValue = bool3.booleanValue();
            Object objMo14909L3 = composer.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                if (sharedElement.m3028c() == null) {
                    z2 = zBooleanValue;
                } else if (!zBooleanValue) {
                    z2 = true;
                }
                objMo14909L3 = new MutableTransitionState(Boolean.valueOf(z2));
                composer.mo14902E(objMo14909L3);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objMo14909L3;
            mutableTransitionState.m3432h(bool3);
            transitionM3663f = androidx.compose.animation.core.TransitionKt.m3663f(mutableTransitionState, null, composer, MutableTransitionState.f5030d, 2);
            composer.mo14933n();
        }
        Transition transition2 = transitionM3663f;
        composer.mo14913P(-359633642, Boolean.valueOf(this.f4673j.mo3074m()));
        Transition.DeferredAnimation deferredAnimationM3660c = androidx.compose.animation.core.TransitionKt.m3660c(transition2, VectorConvertersKt.m3690c(Rect.INSTANCE), null, composer, 0, 2);
        composer.mo14918U();
        boolean zMo14935p2 = composer.mo14935p(transition2);
        SharedTransitionScopeImpl sharedTransitionScopeImpl2 = this.f4673j;
        BoundsTransform boundsTransform = this.f4679p;
        Object objMo14909L4 = composer.mo14909L();
        if (zMo14935p2 || objMo14909L4 == companion.m14946a()) {
            objMo14909L4 = new BoundsAnimation(sharedTransitionScopeImpl2, transition2, deferredAnimationM3660c, boundsTransform);
            composer.mo14902E(objMo14909L4);
        }
        BoundsAnimation boundsAnimation = (BoundsAnimation) objMo14909L4;
        boundsAnimation.m2804m(deferredAnimationM3660c, this.f4679p);
        composer.mo14918U();
        SharedElementInternalState sharedElementInternalStateM3088l = this.f4673j.m3088l(sharedElement, boundsAnimation, this.f4674k, this.f4675l, this.f4670g, this.f4676m, this.f4677n, this.f4678o, composer, 0);
        composer.mo14918U();
        Modifier modifierMo2732j0 = modifier.mo2732j0(new SharedBoundsNodeElement(sharedElementInternalStateM3088l));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierMo2732j0;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3104b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}

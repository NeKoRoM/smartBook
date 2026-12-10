package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ao\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \"$\u0010&\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"\u0012\u0004\u0012\u00020#0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u001b\u0010+\u001a\u00020'8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "targetState", "", "label", "Landroidx/compose/animation/core/Transition;", "h", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/core/TransitionState;", "transitionState", "f", "(Landroidx/compose/animation/core/TransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/core/MutableTransitionState;", "g", "(Landroidx/compose/animation/core/MutableTransitionState;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition;", "S", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "c", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/Transition$DeferredAnimation;", "initialState", "childLabel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/Transition;", "initialValue", "targetValue", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "animationSpec", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/Transition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Lkotlin/Function1;", "Landroidx/compose/animation/core/SeekableTransitionState;", "", "a", "Lkotlin/jvm/functions/Function1;", "SeekableTransitionStateTotalDurationChanged", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Lkotlin/Lazy;", "e", "()Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "SeekableStateObserver", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TransitionKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f5253a = new Function1<SeekableTransitionState<?>, Unit>() { // from class: androidx.compose.animation.core.TransitionKt$SeekableTransitionStateTotalDurationChanged$1
        /* JADX INFO: renamed from: b */
        public final void m3668b(SeekableTransitionState seekableTransitionState) {
            seekableTransitionState.m3482K();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m3668b((SeekableTransitionState) obj);
            return Unit.f175455a;
        }
    };

    /* JADX INFO: renamed from: b */
    private static final Lazy f5254b = LazyKt.m150665a(LazyThreadSafetyMode.NONE, new Function0<SnapshotStateObserver>() { // from class: androidx.compose.animation.core.TransitionKt$SeekableStateObserver$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SnapshotStateObserver invoke() {
            SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.animation.core.TransitionKt$SeekableStateObserver$2.1
                /* JADX INFO: renamed from: b */
                public final void m3667b(Function0 function0) {
                    function0.invoke();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3667b((Function0) obj);
                    return Unit.f175455a;
                }
            });
            snapshotStateObserver.m16835s();
            return snapshotStateObserver;
        }
    });

    /* JADX INFO: renamed from: b */
    public static final Transition m3659b(final Transition transition, Object obj, Object obj2, String str, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-198307638, i3, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1825)");
        }
        int i4 = (i3 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i4 > 4 && composer.mo14935p(transition)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Transition(new MutableTransitionState(obj), transition, transition.getLabel() + " > " + str);
            composer.mo14902E(objMo14909L);
        }
        final Transition transition2 = (Transition) objMo14909L;
        if ((i4 <= 4 || !composer.mo14935p(transition)) && (i3 & 6) != 4) {
            z2 = false;
        }
        boolean zMo14935p = composer.mo14935p(transition2) | z2;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    transition.m3600d(transition2);
                    final Transition transition3 = transition;
                    final Transition transition4 = transition2;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            transition3.m3588E(transition4);
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15217b(transition2, (Function1) objMo14909L2, composer, 0);
        if (transition.m3615v()) {
            transition2.m3590H(obj, obj2, transition.getLastSeekedTimeNanos());
        } else {
            transition2.m3598S(obj2);
            transition2.m3594L(false);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transition2;
    }

    /* JADX INFO: renamed from: c */
    public static final Transition.DeferredAnimation m3660c(final Transition transition, TwoWayConverter twoWayConverter, String str, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1714122528, i3, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1779)");
        }
        int i5 = (i3 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i5 > 4 && composer.mo14935p(transition)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Transition.DeferredAnimation(twoWayConverter, str);
            composer.mo14902E(objMo14909L);
        }
        final Transition.DeferredAnimation deferredAnimation = (Transition.DeferredAnimation) objMo14909L;
        if ((i5 <= 4 || !composer.mo14935p(transition)) && (i3 & 6) != 4) {
            z2 = false;
        }
        boolean zMo14911N = composer.mo14911N(deferredAnimation) | z2;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final Transition transition2 = transition;
                    final Transition.DeferredAnimation deferredAnimation2 = deferredAnimation;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            transition2.m3586C(deferredAnimation2);
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15217b(deferredAnimation, (Function1) objMo14909L2, composer, 0);
        if (transition.m3615v()) {
            deferredAnimation.m3622d();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return deferredAnimation;
    }

    /* JADX INFO: renamed from: d */
    public static final State m3661d(final Transition transition, Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec, TwoWayConverter twoWayConverter, String str, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-304821198, i3, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1900)");
        }
        int i4 = (i3 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i4 > 4 && composer.mo14935p(transition)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
            Object transitionAnimationState = new Transition.TransitionAnimationState(obj, AnimationStateKt.m3278i(twoWayConverter, obj2), twoWayConverter, str);
            composer.mo14902E(transitionAnimationState);
            objMo14909L = transitionAnimationState;
        }
        final Transition.TransitionAnimationState transitionAnimationState2 = (Transition.TransitionAnimationState) objMo14909L;
        if (transition.m3615v()) {
            transitionAnimationState2.m3640J(obj, obj2, finiteAnimationSpec);
        } else {
            transitionAnimationState2.m3642L(obj2, finiteAnimationSpec);
        }
        if ((i4 <= 4 || !composer.mo14935p(transition)) && (i3 & 6) != 4) {
            z2 = false;
        }
        boolean zMo14935p = composer.mo14935p(transitionAnimationState2) | z2;
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    transition.m3599c(transitionAnimationState2);
                    final Transition transition2 = transition;
                    final Transition.TransitionAnimationState transitionAnimationState3 = transitionAnimationState2;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            transition2.m3587D(transitionAnimationState3);
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15217b(transitionAnimationState2, (Function1) objMo14909L2, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transitionAnimationState2;
    }

    /* JADX INFO: renamed from: e */
    public static final SnapshotStateObserver m3662e() {
        return (SnapshotStateObserver) f5254b.getValue();
    }

    /* JADX INFO: renamed from: f */
    public static final Transition m3663f(TransitionState transitionState, String str, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1643203617, i3, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:820)");
        }
        int i5 = (i3 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i5 > 4 && composer.mo14935p(transitionState)) || (i3 & 6) == 4;
        Object objMo14909L = composer.mo14909L();
        if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Transition(transitionState, str);
            composer.mo14902E(objMo14909L);
        }
        final Transition transition = (Transition) objMo14909L;
        if (transitionState instanceof SeekableTransitionState) {
            composer.mo14936q(1030413636);
            Object objMo3427a = transitionState.mo3427a();
            Object objMo3428b = transitionState.mo3428b();
            if ((i5 <= 4 || !composer.mo14935p(transitionState)) && (i3 & 6) != 4) {
                z2 = false;
            }
            Object objMo14909L2 = composer.mo14909L();
            if (z2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                objMo14909L2 = new TransitionKt$rememberTransition$1$1(transitionState, null);
                composer.mo14902E(objMo14909L2);
            }
            EffectsKt.m15219d(objMo3427a, objMo3428b, (Function2) objMo14909L2, composer, 0);
            composer.mo14933n();
        } else {
            composer.mo14936q(1030875195);
            transition.m3601e(transitionState.mo3428b(), composer, 0);
            composer.mo14933n();
        }
        boolean zMo14935p = composer.mo14935p(transition);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
            objMo14909L3 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final Transition transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$2$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            transition2.m3616x();
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        EffectsKt.m15217b(transition, (Function1) objMo14909L3, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transition;
    }

    /* JADX INFO: renamed from: g */
    public static final Transition m3664g(MutableTransitionState mutableTransitionState, String str, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(882913843, i3, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:873)");
        }
        Transition transitionM3663f = m3663f(mutableTransitionState, str, composer, i3 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transitionM3663f;
    }

    /* JADX INFO: renamed from: h */
    public static final Transition m3665h(Object obj, String str, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2029166765, i3, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:91)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = new Transition(obj, str);
            composer.mo14902E(objMo14909L);
        }
        final Transition transition = (Transition) objMo14909L;
        transition.m3601e(obj, composer, (i3 & 8) | 48 | (i3 & 14));
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final Transition transition2 = transition;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            transition2.m3616x();
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15217b(transition, (Function1) objMo14909L2, composer, 54);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transition;
    }
}

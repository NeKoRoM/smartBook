package androidx.compose.animation.core;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "S"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", m151441f = "Transition.kt", m151442l = {IronSourceError.ERROR_BN_BINDING_SKIP_INVISIBLE}, m151443m = "invokeSuspend")
final class SeekableTransitionState$animateTo$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5096l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Transition f5097m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SeekableTransitionState f5098n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f5099o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ FiniteAnimationSpec f5100p;

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", m151441f = "Transition.kt", m151442l = {2191, 636, 638, 690, 692}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C05451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f5101l;

        /* JADX INFO: renamed from: m */
        Object f5102m;

        /* JADX INFO: renamed from: n */
        int f5103n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ SeekableTransitionState f5104o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Object f5105p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Transition f5106q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ FiniteAnimationSpec f5107r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05451(SeekableTransitionState seekableTransitionState, Object obj, Transition transition, FiniteAnimationSpec finiteAnimationSpec, Continuation continuation) {
            super(2, continuation);
            this.f5104o = seekableTransitionState;
            this.f5105p = obj;
            this.f5106q = transition;
            this.f5107r = finiteAnimationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C05451(this.f5104o, this.f5105p, this.f5106q, this.f5107r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05451) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:43:0x00f4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:49:0x0115  */
        /* JADX WARN: Code duplicated, block: B:51:0x0126  */
        /* JADX WARN: Code duplicated, block: B:52:0x0128  */
        /* JADX WARN: Code duplicated, block: B:62:0x015b  */
        /* JADX WARN: Code duplicated, block: B:64:0x0165  */
        /* JADX WARN: Code duplicated, block: B:67:0x0198  */
        /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:72:0x01d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:75:0x01e8 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            SeekableTransitionState seekableTransitionState;
            SeekableTransitionState seekableTransitionState2;
            SeekableTransitionState seekableTransitionState3;
            SeekableTransitionState.SeekingAnimationState seekingAnimationState;
            FiniteAnimationSpec finiteAnimationSpec;
            VectorizedFiniteAnimationSpec vectorizedFiniteAnimationSpecMo3244a;
            VectorizedAnimationSpec animationSpec;
            AnimationVector1D animationVector1DM3488b;
            long jE;
            AnimationVector1D initialVelocity;
            SeekableTransitionState seekableTransitionState4;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5103n;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        seekableTransitionState = (SeekableTransitionState) this.f5102m;
                        mutex = (Mutex) this.f5101l;
                        ResultKt.m150695b(obj);
                    } else {
                        if (i3 == 2) {
                            ResultKt.m150695b(obj);
                            seekableTransitionState2 = this.f5104o;
                            this.f5103n = 3;
                            if (seekableTransitionState2.m3456U(this) == objF) {
                                return objF;
                            }
                            if (!Intrinsics.m151739e(this.f5104o.mo3427a(), this.f5105p)) {
                                if (this.f5104o.m3479G() < 1.0f) {
                                    seekingAnimationState = this.f5104o.currentAnimation;
                                    finiteAnimationSpec = this.f5107r;
                                    if (finiteAnimationSpec != null) {
                                        vectorizedFiniteAnimationSpecMo3244a = finiteAnimationSpec.mo3244a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a));
                                    } else {
                                        vectorizedFiniteAnimationSpecMo3244a = null;
                                    }
                                    if (seekingAnimationState != null) {
                                        if (seekingAnimationState != null) {
                                            animationSpec = seekingAnimationState.getAnimationSpec();
                                        } else {
                                            animationSpec = null;
                                        }
                                        if (animationSpec != null) {
                                            long progressNanos = seekingAnimationState.getProgressNanos();
                                            AnimationVector1D start = seekingAnimationState.getStart();
                                            AnimationVector1D animationVector1DM3487a = SeekableTransitionState.f5068q.m3487a();
                                            initialVelocity = seekingAnimationState.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                            }
                                            animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos, start, animationVector1DM3487a, initialVelocity);
                                        } else if (seekingAnimationState != null) {
                                            animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                        } else {
                                            animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                        }
                                        if (seekingAnimationState == null) {
                                            seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                                        }
                                        seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                                        seekingAnimationState.m3499k(false);
                                        seekingAnimationState.m3503o(this.f5104o.m3479G());
                                        seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                                        seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                                        seekingAnimationState.m3502n(0L);
                                        seekingAnimationState.m3501m(animationVector1DM3488b);
                                        if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                            jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                                        } else {
                                            jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                                        }
                                        seekingAnimationState.m3498j(jE);
                                        this.f5104o.currentAnimation = seekingAnimationState;
                                    } else {
                                        if (seekingAnimationState != null) {
                                            animationSpec = seekingAnimationState.getAnimationSpec();
                                        } else {
                                            animationSpec = null;
                                        }
                                        if (animationSpec != null) {
                                            long progressNanos2 = seekingAnimationState.getProgressNanos();
                                            AnimationVector1D start2 = seekingAnimationState.getStart();
                                            AnimationVector1D animationVector1DM3487a2 = SeekableTransitionState.f5068q.m3487a();
                                            initialVelocity = seekingAnimationState.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                            }
                                            animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos2, start2, animationVector1DM3487a2, initialVelocity);
                                        } else if (seekingAnimationState != null) {
                                            animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                        } else {
                                            animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                        }
                                        if (seekingAnimationState == null) {
                                            seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                                        }
                                        seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                                        seekingAnimationState.m3499k(false);
                                        seekingAnimationState.m3503o(this.f5104o.m3479G());
                                        seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                                        seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                                        seekingAnimationState.m3502n(0L);
                                        seekingAnimationState.m3501m(animationVector1DM3488b);
                                        if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                            jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                                        } else {
                                            jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                                        }
                                        seekingAnimationState.m3498j(jE);
                                        this.f5104o.currentAnimation = seekingAnimationState;
                                    }
                                }
                                seekableTransitionState3 = this.f5104o;
                                this.f5101l = null;
                                this.f5102m = null;
                                this.f5103n = 4;
                                if (seekableTransitionState3.m3452M(this) == objF) {
                                    return objF;
                                }
                                this.f5104o.mo3429d(this.f5105p);
                                seekableTransitionState4 = this.f5104o;
                                this.f5103n = 5;
                                if (seekableTransitionState4.m3455T(this) == objF) {
                                    return objF;
                                }
                            }
                            return Unit.f175455a;
                        }
                        if (i3 == 3) {
                            ResultKt.m150695b(obj);
                            if (!Intrinsics.m151739e(this.f5104o.mo3427a(), this.f5105p)) {
                                if (this.f5104o.m3479G() < 1.0f) {
                                    seekingAnimationState = this.f5104o.currentAnimation;
                                    finiteAnimationSpec = this.f5107r;
                                    if (finiteAnimationSpec != null) {
                                        vectorizedFiniteAnimationSpecMo3244a = finiteAnimationSpec.mo3244a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a));
                                    } else {
                                        vectorizedFiniteAnimationSpecMo3244a = null;
                                    }
                                    if (seekingAnimationState != null || !Intrinsics.m151739e(vectorizedFiniteAnimationSpecMo3244a, seekingAnimationState.getAnimationSpec())) {
                                        if (seekingAnimationState != null) {
                                            animationSpec = seekingAnimationState.getAnimationSpec();
                                        } else {
                                            animationSpec = null;
                                        }
                                        if (animationSpec != null) {
                                            long progressNanos3 = seekingAnimationState.getProgressNanos();
                                            AnimationVector1D start3 = seekingAnimationState.getStart();
                                            AnimationVector1D animationVector1DM3487a3 = SeekableTransitionState.f5068q.m3487a();
                                            initialVelocity = seekingAnimationState.getInitialVelocity();
                                            if (initialVelocity == null) {
                                                initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                            }
                                            animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos3, start3, animationVector1DM3487a3, initialVelocity);
                                        } else if (seekingAnimationState != null || seekingAnimationState.getProgressNanos() == 0) {
                                            animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                        } else {
                                            long durationNanos = seekingAnimationState.getDurationNanos();
                                            if (durationNanos == Long.MIN_VALUE) {
                                                durationNanos = this.f5104o.getTotalDurationNanos();
                                            }
                                            float f3 = durationNanos / 1.0E9f;
                                            animationVector1DM3488b = f3 <= 0.0f ? SeekableTransitionState.f5068q.m3488b() : new AnimationVector1D(1.0f / f3);
                                        }
                                        if (seekingAnimationState == null) {
                                            seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                                        }
                                        seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                                        seekingAnimationState.m3499k(false);
                                        seekingAnimationState.m3503o(this.f5104o.m3479G());
                                        seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                                        seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                                        seekingAnimationState.m3502n(0L);
                                        seekingAnimationState.m3501m(animationVector1DM3488b);
                                        if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                            jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                                        } else {
                                            jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                                        }
                                        seekingAnimationState.m3498j(jE);
                                        this.f5104o.currentAnimation = seekingAnimationState;
                                    }
                                }
                                seekableTransitionState3 = this.f5104o;
                                this.f5101l = null;
                                this.f5102m = null;
                                this.f5103n = 4;
                                if (seekableTransitionState3.m3452M(this) == objF) {
                                    return objF;
                                }
                                this.f5104o.mo3429d(this.f5105p);
                                seekableTransitionState4 = this.f5104o;
                                this.f5103n = 5;
                                if (seekableTransitionState4.m3455T(this) == objF) {
                                    return objF;
                                }
                            }
                            return Unit.f175455a;
                        }
                        if (i3 == 4) {
                            ResultKt.m150695b(obj);
                            this.f5104o.mo3429d(this.f5105p);
                            seekableTransitionState4 = this.f5104o;
                            this.f5103n = 5;
                            if (seekableTransitionState4.m3455T(this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                    }
                    this.f5104o.m3454Q(0.0f);
                    return Unit.f175455a;
                }
                ResultKt.m150695b(obj);
                Object objMo3428b = this.f5104o.mo3428b();
                if (!Intrinsics.m151739e(this.f5105p, objMo3428b)) {
                    this.f5104o.m3450I();
                    this.f5104o.m3454Q(0.0f);
                    this.f5106q.m3598S(this.f5105p);
                    this.f5106q.m3593K(0L);
                    this.f5104o.mo3429d(objMo3428b);
                    this.f5104o.m3485R(this.f5105p);
                }
                Mutex compositionContinuationMutex = this.f5104o.getCompositionContinuationMutex();
                SeekableTransitionState seekableTransitionState5 = this.f5104o;
                this.f5101l = compositionContinuationMutex;
                this.f5102m = seekableTransitionState5;
                this.f5103n = 1;
                if (compositionContinuationMutex.mo159705d(null, this) == objF) {
                    return objF;
                }
                mutex = compositionContinuationMutex;
                seekableTransitionState = seekableTransitionState5;
                Object composedTargetState = seekableTransitionState.getComposedTargetState();
                mutex.mo159706e(null);
                if (!Intrinsics.m151739e(this.f5105p, composedTargetState)) {
                    SeekableTransitionState seekableTransitionState6 = this.f5104o;
                    this.f5101l = null;
                    this.f5102m = null;
                    this.f5103n = 2;
                    if (seekableTransitionState6.m3448B(this) == objF) {
                        return objF;
                    }
                    seekableTransitionState2 = this.f5104o;
                    this.f5103n = 3;
                    if (seekableTransitionState2.m3456U(this) == objF) {
                        return objF;
                    }
                    if (!Intrinsics.m151739e(this.f5104o.mo3427a(), this.f5105p)) {
                        if (this.f5104o.m3479G() < 1.0f) {
                            seekingAnimationState = this.f5104o.currentAnimation;
                            finiteAnimationSpec = this.f5107r;
                            if (finiteAnimationSpec != null) {
                                vectorizedFiniteAnimationSpecMo3244a = finiteAnimationSpec.mo3244a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a));
                            } else {
                                vectorizedFiniteAnimationSpecMo3244a = null;
                            }
                            if (seekingAnimationState != null) {
                                if (seekingAnimationState != null) {
                                    animationSpec = seekingAnimationState.getAnimationSpec();
                                } else {
                                    animationSpec = null;
                                }
                                if (animationSpec != null) {
                                    long progressNanos4 = seekingAnimationState.getProgressNanos();
                                    AnimationVector1D start4 = seekingAnimationState.getStart();
                                    AnimationVector1D animationVector1DM3487a4 = SeekableTransitionState.f5068q.m3487a();
                                    initialVelocity = seekingAnimationState.getInitialVelocity();
                                    if (initialVelocity == null) {
                                        initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                    }
                                    animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos4, start4, animationVector1DM3487a4, initialVelocity);
                                } else if (seekingAnimationState != null) {
                                    animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                } else {
                                    animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                }
                                if (seekingAnimationState == null) {
                                    seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                                }
                                seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                                seekingAnimationState.m3499k(false);
                                seekingAnimationState.m3503o(this.f5104o.m3479G());
                                seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                                seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                                seekingAnimationState.m3502n(0L);
                                seekingAnimationState.m3501m(animationVector1DM3488b);
                                if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                    jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                                } else {
                                    jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                                }
                                seekingAnimationState.m3498j(jE);
                                this.f5104o.currentAnimation = seekingAnimationState;
                            } else {
                                if (seekingAnimationState != null) {
                                    animationSpec = seekingAnimationState.getAnimationSpec();
                                } else {
                                    animationSpec = null;
                                }
                                if (animationSpec != null) {
                                    long progressNanos5 = seekingAnimationState.getProgressNanos();
                                    AnimationVector1D start5 = seekingAnimationState.getStart();
                                    AnimationVector1D animationVector1DM3487a5 = SeekableTransitionState.f5068q.m3487a();
                                    initialVelocity = seekingAnimationState.getInitialVelocity();
                                    if (initialVelocity == null) {
                                        initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                    }
                                    animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos5, start5, animationVector1DM3487a5, initialVelocity);
                                } else if (seekingAnimationState != null) {
                                    animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                } else {
                                    animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                                }
                                if (seekingAnimationState == null) {
                                    seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                                }
                                seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                                seekingAnimationState.m3499k(false);
                                seekingAnimationState.m3503o(this.f5104o.m3479G());
                                seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                                seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                                seekingAnimationState.m3502n(0L);
                                seekingAnimationState.m3501m(animationVector1DM3488b);
                                if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                    jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                                } else {
                                    jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                                }
                                seekingAnimationState.m3498j(jE);
                                this.f5104o.currentAnimation = seekingAnimationState;
                            }
                        }
                        seekableTransitionState3 = this.f5104o;
                        this.f5101l = null;
                        this.f5102m = null;
                        this.f5103n = 4;
                        if (seekableTransitionState3.m3452M(this) == objF) {
                            return objF;
                        }
                        this.f5104o.mo3429d(this.f5105p);
                        seekableTransitionState4 = this.f5104o;
                        this.f5103n = 5;
                        if (seekableTransitionState4.m3455T(this) == objF) {
                            return objF;
                        }
                        this.f5104o.m3454Q(0.0f);
                    }
                } else if (!Intrinsics.m151739e(this.f5104o.mo3427a(), this.f5105p)) {
                    if (this.f5104o.m3479G() < 1.0f) {
                        seekingAnimationState = this.f5104o.currentAnimation;
                        finiteAnimationSpec = this.f5107r;
                        if (finiteAnimationSpec != null) {
                            vectorizedFiniteAnimationSpecMo3244a = finiteAnimationSpec.mo3244a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a));
                        } else {
                            vectorizedFiniteAnimationSpecMo3244a = null;
                        }
                        if (seekingAnimationState != null) {
                            if (seekingAnimationState != null) {
                                animationSpec = seekingAnimationState.getAnimationSpec();
                            } else {
                                animationSpec = null;
                            }
                            if (animationSpec != null) {
                                long progressNanos6 = seekingAnimationState.getProgressNanos();
                                AnimationVector1D start6 = seekingAnimationState.getStart();
                                AnimationVector1D animationVector1DM3487a6 = SeekableTransitionState.f5068q.m3487a();
                                initialVelocity = seekingAnimationState.getInitialVelocity();
                                if (initialVelocity == null) {
                                    initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                }
                                animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos6, start6, animationVector1DM3487a6, initialVelocity);
                            } else if (seekingAnimationState != null) {
                                animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                            } else {
                                animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                            }
                            if (seekingAnimationState == null) {
                                seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                            }
                            seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                            seekingAnimationState.m3499k(false);
                            seekingAnimationState.m3503o(this.f5104o.m3479G());
                            seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                            seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                            seekingAnimationState.m3502n(0L);
                            seekingAnimationState.m3501m(animationVector1DM3488b);
                            if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                            } else {
                                jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                            }
                            seekingAnimationState.m3498j(jE);
                            this.f5104o.currentAnimation = seekingAnimationState;
                        } else {
                            if (seekingAnimationState != null) {
                                animationSpec = seekingAnimationState.getAnimationSpec();
                            } else {
                                animationSpec = null;
                            }
                            if (animationSpec != null) {
                                long progressNanos7 = seekingAnimationState.getProgressNanos();
                                AnimationVector1D start7 = seekingAnimationState.getStart();
                                AnimationVector1D animationVector1DM3487a7 = SeekableTransitionState.f5068q.m3487a();
                                initialVelocity = seekingAnimationState.getInitialVelocity();
                                if (initialVelocity == null) {
                                    initialVelocity = SeekableTransitionState.f5068q.m3488b();
                                }
                                animationVector1DM3488b = (AnimationVector1D) animationSpec.mo3528c(progressNanos7, start7, animationVector1DM3487a7, initialVelocity);
                            } else if (seekingAnimationState != null) {
                                animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                            } else {
                                animationVector1DM3488b = SeekableTransitionState.f5068q.m3488b();
                            }
                            if (seekingAnimationState == null) {
                                seekingAnimationState = new SeekableTransitionState.SeekingAnimationState();
                            }
                            seekingAnimationState.m3497i(vectorizedFiniteAnimationSpecMo3244a);
                            seekingAnimationState.m3499k(false);
                            seekingAnimationState.m3503o(this.f5104o.m3479G());
                            seekingAnimationState.getStart().mo3284e(0, this.f5104o.m3479G());
                            seekingAnimationState.m3500l(this.f5104o.getTotalDurationNanos());
                            seekingAnimationState.m3502n(0L);
                            seekingAnimationState.m3501m(animationVector1DM3488b);
                            if (vectorizedFiniteAnimationSpecMo3244a != null) {
                                jE = vectorizedFiniteAnimationSpecMo3244a.mo3529d(seekingAnimationState.getStart(), SeekableTransitionState.f5068q.m3487a(), animationVector1DM3488b);
                            } else {
                                jE = MathKt.m151832e(this.f5104o.getTotalDurationNanos() * (1.0d - ((double) this.f5104o.m3479G())));
                            }
                            seekingAnimationState.m3498j(jE);
                            this.f5104o.currentAnimation = seekingAnimationState;
                        }
                    }
                    seekableTransitionState3 = this.f5104o;
                    this.f5101l = null;
                    this.f5102m = null;
                    this.f5103n = 4;
                    if (seekableTransitionState3.m3452M(this) == objF) {
                        return objF;
                    }
                    this.f5104o.mo3429d(this.f5105p);
                    seekableTransitionState4 = this.f5104o;
                    this.f5103n = 5;
                    if (seekableTransitionState4.m3455T(this) == objF) {
                        return objF;
                    }
                    this.f5104o.m3454Q(0.0f);
                }
                return Unit.f175455a;
            } catch (Throwable th) {
                mutex.mo159706e(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$animateTo$2(Transition transition, SeekableTransitionState seekableTransitionState, Object obj, FiniteAnimationSpec finiteAnimationSpec, Continuation continuation) {
        super(1, continuation);
        this.f5097m = transition;
        this.f5098n = seekableTransitionState;
        this.f5099o = obj;
        this.f5100p = finiteAnimationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SeekableTransitionState$animateTo$2(this.f5097m, this.f5098n, this.f5099o, this.f5100p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SeekableTransitionState$animateTo$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5096l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C05451 c05451 = new C05451(this.f5098n, this.f5099o, this.f5097m, this.f5100p, null);
            this.f5096l = 1;
            if (CoroutineScopeKt.m158413g(c05451, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f5097m.m3584A();
        return Unit.f175455a;
    }
}

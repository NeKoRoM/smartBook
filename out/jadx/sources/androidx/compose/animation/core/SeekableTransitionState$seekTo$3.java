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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "S"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", m151441f = "Transition.kt", m151442l = {IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW}, m151443m = "invokeSuspend")
final class SeekableTransitionState$seekTo$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5114l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Object f5115m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f5116n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SeekableTransitionState f5117o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Transition f5118p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ float f5119q;

    /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", m151441f = "Transition.kt", m151442l = {531}, m151443m = "invokeSuspend")
    static final class C05461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f5120l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f5121m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Object f5122n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Object f5123o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ SeekableTransitionState f5124p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Transition f5125q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ float f5126r;

        /* JADX INFO: renamed from: androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "S", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", m151441f = "Transition.kt", m151442l = {IronSourceError.ERROR_NON_EXISTENT_INSTANCE}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f5127l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ SeekableTransitionState f5128m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SeekableTransitionState seekableTransitionState, Continuation continuation) {
                super(2, continuation);
                this.f5128m = seekableTransitionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f5128m, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f5127l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    SeekableTransitionState seekableTransitionState = this.f5128m;
                    this.f5127l = 1;
                    if (seekableTransitionState.m3452M(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05461(Object obj, Object obj2, SeekableTransitionState seekableTransitionState, Transition transition, float f3, Continuation continuation) {
            super(2, continuation);
            this.f5122n = obj;
            this.f5123o = obj2;
            this.f5124p = seekableTransitionState;
            this.f5125q = transition;
            this.f5126r = f3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05461 c05461 = new C05461(this.f5122n, this.f5123o, this.f5124p, this.f5125q, this.f5126r, continuation);
            c05461.f5121m = obj;
            return c05461;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C05461) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f5120l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f5121m;
                if (Intrinsics.m151739e(this.f5122n, this.f5123o)) {
                    this.f5124p.currentAnimation = null;
                    if (Intrinsics.m151739e(this.f5124p.mo3427a(), this.f5122n)) {
                        return Unit.f175455a;
                    }
                } else {
                    this.f5124p.m3450I();
                }
                if (!Intrinsics.m151739e(this.f5122n, this.f5123o)) {
                    this.f5125q.m3598S(this.f5122n);
                    this.f5125q.m3593K(0L);
                    this.f5124p.m3485R(this.f5122n);
                    this.f5125q.m3589F(this.f5126r);
                }
                this.f5124p.m3454Q(this.f5126r);
                if (this.f5124p.initialValueAnimations.m2574g()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AnonymousClass1(this.f5124p, null), 3, null);
                } else {
                    this.f5124p.lastFrameTimeNanos = Long.MIN_VALUE;
                }
                SeekableTransitionState seekableTransitionState = this.f5124p;
                this.f5120l = 1;
                if (seekableTransitionState.m3456U(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f5124p.m3453N();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$seekTo$3(Object obj, Object obj2, SeekableTransitionState seekableTransitionState, Transition transition, float f3, Continuation continuation) {
        super(1, continuation);
        this.f5115m = obj;
        this.f5116n = obj2;
        this.f5117o = seekableTransitionState;
        this.f5118p = transition;
        this.f5119q = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SeekableTransitionState$seekTo$3(this.f5115m, this.f5116n, this.f5117o, this.f5118p, this.f5119q, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SeekableTransitionState$seekTo$3) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5114l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C05461 c05461 = new C05461(this.f5115m, this.f5116n, this.f5117o, this.f5118p, this.f5119q, null);
            this.f5114l = 1;
            if (CoroutineScopeKt.m158413g(c05461, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

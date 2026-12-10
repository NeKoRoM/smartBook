package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "S"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", m151441f = "Transition.kt", m151442l = {477}, m151443m = "invokeSuspend")
final class SeekableTransitionState$snapTo$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f5129l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SeekableTransitionState f5130m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f5131n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Transition f5132o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeekableTransitionState$snapTo$2(SeekableTransitionState seekableTransitionState, Object obj, Transition transition, Continuation continuation) {
        super(1, continuation);
        this.f5130m = seekableTransitionState;
        this.f5131n = obj;
        this.f5132o = transition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SeekableTransitionState$snapTo$2(this.f5130m, this.f5131n, this.f5132o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SeekableTransitionState$snapTo$2) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5129l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            this.f5130m.m3449C();
            this.f5130m.lastFrameTimeNanos = Long.MIN_VALUE;
            this.f5130m.m3454Q(0.0f);
            Object obj2 = this.f5131n;
            if (Intrinsics.m151739e(obj2, this.f5130m.mo3427a())) {
                f3 = -4.0f;
            } else {
                f3 = Intrinsics.m151739e(obj2, this.f5130m.mo3428b()) ? -5.0f : -3.0f;
            }
            this.f5132o.m3598S(this.f5131n);
            this.f5132o.m3593K(0L);
            this.f5130m.m3485R(this.f5131n);
            this.f5130m.m3454Q(0.0f);
            this.f5130m.mo3429d(this.f5131n);
            this.f5132o.m3589F(f3);
            if (f3 == -3.0f) {
                SeekableTransitionState seekableTransitionState = this.f5130m;
                this.f5129l = 1;
                if (seekableTransitionState.m3456U(this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f5132o.m3584A();
        return Unit.f175455a;
    }
}

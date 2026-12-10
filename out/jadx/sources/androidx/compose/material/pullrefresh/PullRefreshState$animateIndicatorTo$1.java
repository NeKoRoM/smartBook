package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatorMutex;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", m151441f = "PullRefreshState.kt", m151442l = {187}, m151443m = "invokeSuspend")
final class PullRefreshState$animateIndicatorTo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f15579l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PullRefreshState f15580m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f15581n;

    /* JADX INFO: renamed from: androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", m151441f = "PullRefreshState.kt", m151442l = {188}, m151443m = "invokeSuspend")
    static final class C11351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f15582l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ PullRefreshState f15583m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ float f15584n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11351(PullRefreshState pullRefreshState, float f3, Continuation continuation) {
            super(1, continuation);
            this.f15583m = pullRefreshState;
            this.f15584n = f3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C11351(this.f15583m, this.f15584n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C11351) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f15582l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                float fM10580m = this.f15583m.m10580m();
                float f3 = this.f15584n;
                final PullRefreshState pullRefreshState = this.f15583m;
                Function2<Float, Float, Unit> function2 = new Function2<Float, Float, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshState.animateIndicatorTo.1.1.1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10599b(float f4, float f5) {
                        pullRefreshState.m10585w(f4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m10599b(((Number) obj2).floatValue(), ((Number) obj3).floatValue());
                        return Unit.f175455a;
                    }
                };
                this.f15582l = 1;
                if (SuspendAnimationKt.m3550e(fM10580m, f3, 0.0f, null, function2, this, 12, null) == objF) {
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
    PullRefreshState$animateIndicatorTo$1(PullRefreshState pullRefreshState, float f3, Continuation continuation) {
        super(2, continuation);
        this.f15580m = pullRefreshState;
        this.f15581n = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PullRefreshState$animateIndicatorTo$1(this.f15580m, this.f15581n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PullRefreshState$animateIndicatorTo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f15579l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutatorMutex mutatorMutex = this.f15580m.mutatorMutex;
            C11351 c11351 = new C11351(this.f15580m, this.f15581n, null);
            this.f15579l = 1;
            if (MutatorMutex.m4175e(mutatorMutex, null, c11351, this, 1, null) == objF) {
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

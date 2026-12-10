package androidx.view.compose;

import androidx.view.BackEventCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.activity.compose.OnBackInstance$job$1", m151441f = "PredictiveBackHandler.kt", m151442l = {154}, m151443m = "invokeSuspend")
final class OnBackInstance$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f1522l;

    /* JADX INFO: renamed from: m */
    int f1523m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f1524n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ OnBackInstance f1525o;

    /* JADX INFO: renamed from: androidx.activity.compose.OnBackInstance$job$1$1 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroidx/activity/BackEventCompat;", "it", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.activity.compose.OnBackInstance$job$1$1", m151441f = "PredictiveBackHandler.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C03411 extends SuspendLambda implements Function3<FlowCollector<? super BackEventCompat>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f1526l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Ref.BooleanRef f1527m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03411(Ref.BooleanRef booleanRef, Continuation continuation) {
            super(3, continuation);
            this.f1527m = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
            return new C03411(this.f1527m, continuation).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f1526l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f1527m.f175962b = true;
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnBackInstance$job$1(Function2 function2, OnBackInstance onBackInstance, Continuation continuation) {
        super(2, continuation);
        this.f1524n = function2;
        this.f1525o = onBackInstance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnBackInstance$job$1(this.f1524n, this.f1525o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OnBackInstance$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1523m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            Function2 function2 = this.f1524n;
            Flow flowM159084P = FlowKt.m159084P(FlowKt.m159114o(this.f1525o.getChannel()), new C03411(booleanRef2, null));
            this.f1522l = booleanRef2;
            this.f1523m = 1;
            if (function2.invoke(flowM159084P, this) == objF) {
                return objF;
            }
            booleanRef = booleanRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.f1522l;
            ResultKt.m150695b(obj);
        }
        if (booleanRef.f175962b) {
            return Unit.f175455a;
        }
        throw new IllegalStateException("You must collect the progress flow");
    }
}

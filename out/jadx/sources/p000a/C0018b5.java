package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import spay.sdk.domain.model.Scenarios;
import spay.sdk.domain.model.response.PaymentToolInfo;

/* JADX INFO: renamed from: a.b5 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$getPaymentToken$1", m151441f = "RedirectActivityViewModel.kt", m151442l = {392, 396}, m151443m = "invokeSuspend")
public final class C0018b5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f99l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0038d3 f100m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ PaymentToolInfo f101n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f102o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0018b5(C0038d3 c0038d3, PaymentToolInfo paymentToolInfo, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f100m = c0038d3;
        this.f101n = paymentToolInfo;
        this.f102o = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0018b5(this.f100m, this.f101n, this.f102o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0018b5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f99l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Scenarios scenariosMo101r = this.f100m.f261d.mo101r();
            if (Intrinsics.m151739e(scenariosMo101r, Scenarios.ManualPayScenario.INSTANCE)) {
                C0038d3 c0038d3 = this.f100m;
                PaymentToolInfo paymentToolInfo = this.f101n;
                boolean z2 = this.f102o;
                this.f99l = 1;
                if (C0038d3.m36l(c0038d3, paymentToolInfo, z2, this) == objF) {
                    return objF;
                }
            } else if (Intrinsics.m151739e(scenariosMo101r, Scenarios.AutoPayScenario.INSTANCE)) {
                C0038d3 c0038d4 = this.f100m;
                PaymentToolInfo paymentToolInfo2 = this.f101n;
                boolean z3 = this.f102o;
                this.f99l = 2;
                if (C0038d3.m34i(c0038d4, paymentToolInfo2, z3, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}

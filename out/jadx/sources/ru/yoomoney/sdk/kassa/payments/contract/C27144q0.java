package ru.yoomoney.sdk.kassa.payments.contract;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.q0 */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractVmFactory$create$1$1$2", m151441f = "ContractVmFactory.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "invokeSuspend")
public final class C27144q0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192209l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27140o0 f192210m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27144q0(C27140o0 c27140o0, Continuation continuation) {
        super(1, continuation);
        this.f192210m = c27140o0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27144q0(this.f192210m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27144q0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192209l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27140o0 c27140o0 = this.f192210m;
            InterfaceC27158x0 interfaceC27158x0 = c27140o0.f192189e;
            int i4 = c27140o0.f192200p;
            String str = c27140o0.f192201q;
            this.f192209l = 1;
            obj = interfaceC27158x0.mo166977a(i4, str, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}

package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.i1 */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListViewModelFactory$create$1$1$2", m151441f = "BankListViewModelFactory.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
public final class C27467i1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192992l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27461g1 f192993m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27467i1(C27461g1 c27461g1, Continuation continuation) {
        super(1, continuation);
        this.f192993m = c27461g1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27467i1(this.f192993m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27467i1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192992l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27461g1 c27461g1 = this.f192993m;
            InterfaceC27449c1 interfaceC27449c1 = c27461g1.f192973e;
            String str = c27461g1.f192974f.f192975a;
            this.f192992l = 1;
            obj = interfaceC27449c1.mo167054a(str, this);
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

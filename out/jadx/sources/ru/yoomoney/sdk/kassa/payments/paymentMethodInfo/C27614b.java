package ru.yoomoney.sdk.kassa.payments.paymentMethodInfo;

import com.google.protobuf.DescriptorProtos;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27380h;
import ru.yoomoney.sdk.kassa.payments.model.C27422z;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27378g;
import ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C27614b implements InterfaceC27435a {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.b$a */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.MockPaymentInfoGateway", m151441f = "MockPaymentInfoGateway.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "getPaymentMethodInfo")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193442l;

        /* JADX INFO: renamed from: n */
        public int f193444n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193442l = obj;
            this.f193444n |= Integer.MIN_VALUE;
            return C27614b.this.mo167053a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a
    /* JADX INFO: renamed from: a */
    public final Object mo167053a(String str, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193444n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193444n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193442l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193444n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            aVar.f193444n = 1;
            if (DelayKt.m158438b(1000L, aVar) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return new AbstractC27387k0.b(new C27422z(PaymentMethodType.BANK_CARD, "11234567887654321", true, true, "11234567887654321", new C27380h("123456", "1234", "2020", "12", EnumC27378g.MASTER_CARD, PaymentMethodType.GOOGLE_PAY)));
    }
}

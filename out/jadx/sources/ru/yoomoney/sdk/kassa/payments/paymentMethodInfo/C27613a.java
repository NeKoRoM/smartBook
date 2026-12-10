package ru.yoomoney.sdk.kassa.payments.paymentMethodInfo;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.CardInfoResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.PaymentMethodBankCardResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentmethod.PaymentMethodResponse;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27380h;
import ru.yoomoney.sdk.kassa.payments.model.C27422z;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27394c;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27399h;
import ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.a */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C27613a implements InterfaceC27435a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27004c f193438a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.ApiV3PaymentMethodInfoGateway", m151441f = "ApiV3PaymentMethodInfoGateway.kt", m151442l = {37}, m151443m = "getPaymentMethodInfo")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193439l;

        /* JADX INFO: renamed from: n */
        public int f193441n;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193439l = obj;
            this.f193441n |= Integer.MIN_VALUE;
            return C27613a.this.mo167053a(null, this);
        }
    }

    public C27613a(InterfaceC27004c paymentsApi) {
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        this.f193438a = paymentsApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a
    /* JADX INFO: renamed from: a */
    public final Object mo167053a(String str, Continuation continuation) {
        a aVar;
        Object objM166908b;
        PaymentMethodType paymentMethodType;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193441n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193441n = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f193439l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193441n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27004c interfaceC27004c = this.f193438a;
            aVar.f193441n = 1;
            objM166908b = interfaceC27004c.m166908b(str, aVar);
            if (objM166908b == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166908b = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166908b);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        PaymentMethodResponse paymentMethodResponse = (PaymentMethodResponse) objM166908b;
        Intrinsics.m151744j(paymentMethodResponse, "<this>");
        Object c27422z = null;
        if (paymentMethodResponse instanceof PaymentMethodBankCardResponse) {
            PaymentMethodBankCardResponse paymentMethodBankCardResponse = (PaymentMethodBankCardResponse) paymentMethodResponse;
            int i5 = C27399h.f192778a[paymentMethodBankCardResponse.getType().ordinal()];
            if (i5 == 1) {
                paymentMethodType = PaymentMethodType.BANK_CARD;
            } else if (i5 == 2) {
                paymentMethodType = PaymentMethodType.GOOGLE_PAY;
            } else if (i5 == 3) {
                paymentMethodType = PaymentMethodType.SBERBANK;
            } else if (i5 == 4) {
                paymentMethodType = PaymentMethodType.YOO_MONEY;
            } else {
                if (i5 != 5) {
                    throw new IllegalAccessError("");
                }
                paymentMethodType = PaymentMethodType.SBP;
            }
            String id = paymentMethodBankCardResponse.getId();
            boolean saved = paymentMethodBankCardResponse.getSaved();
            boolean cscRequired = paymentMethodBankCardResponse.getCscRequired();
            String title = paymentMethodBankCardResponse.getTitle();
            CardInfoResponse card = paymentMethodBankCardResponse.getCard();
            c27422z = new C27422z(paymentMethodType, id, saved, cscRequired, title, card != null ? new C27380h(card.getFirst6(), card.getLast4(), card.getExpiryYear(), card.getExpiryMonth(), C27394c.m167035a(card.getCardType()), paymentMethodType) : null);
        }
        return c27422z != null ? new AbstractC27387k0.b(c27422z) : new AbstractC27387k0.a(new IllegalStateException());
    }
}

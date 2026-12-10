package p000a;

import kotlin.coroutines.Continuation;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.u2 */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC0208u2 {
    /* JADX INFO: renamed from: a */
    Object mo42a(String str, Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo43c(String str, PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: d */
    Object mo44d(String str, PaymentOrderRequestBody paymentOrderRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: e */
    Object mo45e(String str, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: f */
    Object mo46f(String str, SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: g */
    Object mo47g(String str, PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: h */
    Object mo48h(String str, ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: i */
    Object mo49i(String str, SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody, Continuation continuation);

    /* JADX INFO: renamed from: j */
    Object mo50j(String str, PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, Continuation continuation);
}

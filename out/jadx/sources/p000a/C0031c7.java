package p000a;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import spay.sdk.api.PaymentTokenResult;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: a.c7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C0031c7 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC0164p8 f251g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0031c7(AbstractC0164p8 abstractC0164p8) {
        super(0);
        this.f251g = abstractC0164p8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1<PaymentTokenResult, Unit> paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentTokenCallback$SPaySDK_release();
        if (paymentTokenCallback$SPaySDK_release != null) {
            paymentTokenCallback$SPaySDK_release.invoke(new PaymentTokenResult.Success(((AbstractC0164p8.b) this.f251g).f905a.getPaymentToken()));
        }
        return Unit.f175455a;
    }
}

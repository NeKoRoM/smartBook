package p000a;

import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import spay.sdk.domain.model.PaymentModel;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;

/* JADX INFO: renamed from: a.r6 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$paymentOrder$1", m151441f = "RedirectActivityViewModel.kt", m151442l = {460, 462}, m151443m = "invokeSuspend")
public final class C0182r6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public Object f992l;

    /* JADX INFO: renamed from: m */
    public int f993m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0038d3 f994n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ PaymentModel f995o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0182r6(C0038d3 c0038d3, PaymentModel paymentModel, Continuation continuation) {
        super(2, continuation);
        this.f994n = c0038d3;
        this.f995o = paymentModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0182r6(this.f994n, this.f995o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0182r6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objM158288g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f993m;
        if (i3 != 0) {
            if (i3 == 1) {
                String str2 = (String) this.f992l;
                ResultKt.m150695b(obj);
                str = str2;
                objM158288g = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        C0252y6 c0252y6 = this.f994n.f269m;
        str = "ip";
        this.f992l = "ip";
        this.f993m = 1;
        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
        c0252y6.getClass();
        objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, new C0242x6(c0252y6, null), this);
        if (objM158288g == objF) {
            return objF;
        }
        Map mapG = MapsKt.m151196g(new Pair(str, objM158288g));
        PaymentModel paymentModel = this.f995o;
        C0038d3 c0038d3 = this.f994n;
        C0106k0 c0106k0 = c0038d3.f266j;
        String authorization = paymentModel.getAuthorization();
        String merchantLogin = paymentModel.getMerchantLogin();
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "randomUUID().toString()");
        String strJ = StringsKt.m157963J(string, "-", "", false, 4, null);
        String strMo99p = c0038d3.f261d.mo99p();
        if (strMo99p == null) {
            strMo99p = paymentModel.getOrderId();
        }
        C0226w0 c0226w0 = new C0226w0(authorization, new PaymentOrderRequestBody(strJ, merchantLogin, strMo99p, paymentModel.getPaymentToken(), null, mapG, null, null, null, 464, null));
        boolean zMo100q = c0038d3.f261d.mo100q();
        this.f992l = paymentModel;
        this.f993m = 2;
        if (AbstractC0120l4.m113b(c0106k0, c0226w0, zMo100q, this, 2) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}

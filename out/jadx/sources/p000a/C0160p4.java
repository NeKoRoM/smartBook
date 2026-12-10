package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;

/* JADX INFO: renamed from: a.p4 */
/* JADX INFO: loaded from: classes8.dex */
public final class C0160p4 extends AbstractC0120l4<C0250y4> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0208u2 f893a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0029c5 f894b;

    /* JADX INFO: renamed from: c */
    public final C0096j0 f895c;

    /* JADX INFO: renamed from: d */
    public boolean f896d;

    public C0160p4(InterfaceC0208u2 sPayRepository, InterfaceC0029c5 sPayStorage, C0096j0 exceptionHandler) {
        Intrinsics.m151744j(sPayRepository, "sPayRepository");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(exceptionHandler, "exceptionHandler");
        this.f893a = sPayRepository;
        this.f894b = sPayStorage;
        this.f895c = exceptionHandler;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: d */
    public static final Object m129d(C0160p4 c0160p4, C0250y4 c0250y4, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        C0060f4 c0060f4;
        c0160p4.getClass();
        if (continuation instanceof C0060f4) {
            c0060f4 = (C0060f4) continuation;
            int i3 = c0060f4.f400n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0060f4.f400n = i3 - Integer.MIN_VALUE;
            } else {
                c0060f4 = new C0060f4(c0160p4, continuation);
            }
        } else {
            c0060f4 = new C0060f4(c0160p4, continuation);
        }
        Object obj = c0060f4.f398l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0060f4.f400n;
        boolean z2 = true;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (c0250y4.f1311b.isBnplEnabled()) {
                PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequest = PaymentTokenWithPurchaseRequestBody.copy$default(c0250y4.f1311b, null, null, 0, null, null, false, 31, null);
                String authorization = c0250y4.f1310a;
                Intrinsics.m151744j(authorization, "authorization");
                Intrinsics.m151744j(paymentTokenWithPurchaseRequest, "paymentTokenWithPurchaseRequest");
                Object c0250y5 = new C0250y4(authorization, paymentTokenWithPurchaseRequest);
                c0060f4.f400n = 1;
                Object objMo15c = c0160p4.mo15c(c0250y5, coroutineDispatcher, true, c0060f4);
                if (objMo15c != IntrinsicsKt.m151432f()) {
                    objMo15c = Unit.f175455a;
                }
                if (objMo15c == objF) {
                    return objF;
                }
            } else {
                z2 = false;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151433a(z2);
    }

    @Override // p000a.AbstractC0120l4
    /* JADX INFO: renamed from: c */
    public final Object mo15c(Object obj, CoroutineDispatcher coroutineDispatcher, boolean z2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(coroutineDispatcher.plus(SupervisorKt.m158647b(null, 1, null)), new C0219v3(this, (C0250y4) obj, coroutineDispatcher, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }
}

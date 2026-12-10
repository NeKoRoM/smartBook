package p000a;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.ContentResponseKt;
import spay.sdk.domain.model.response.PaymentTokenResponseBody;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.v3 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithPurchaseUseCase$invoke$2", m151441f = "GetPaymentTokenWithPurchaseUseCase.kt", m151442l = {50, 69}, m151443m = "invokeSuspend")
public final class C0219v3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public C0160p4 f1170l;

    /* JADX INFO: renamed from: m */
    public C0096j0.a f1171m;

    /* JADX INFO: renamed from: n */
    public int f1172n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0160p4 f1173o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0250y4 f1174p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ CoroutineDispatcher f1175q;

    /* JADX INFO: renamed from: a.v3$a */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithPurchaseUseCase$invoke$2$handledData$1", m151441f = "GetPaymentTokenWithPurchaseUseCase.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<PaymentTokenResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1176l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0160p4 f1177m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0250y4 f1178n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0160p4 c0160p4, C0250y4 c0250y4, Continuation continuation) {
            super(1, continuation);
            this.f1177m = c0160p4;
            this.f1178n = c0250y4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f1177m, this.f1178n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1176l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f1177m.f893a;
                C0250y4 c0250y4 = this.f1178n;
                String str = c0250y4.f1310a;
                PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody = c0250y4.f1311b;
                this.f1176l = 1;
                obj = interfaceC0208u2.mo43c(str, paymentTokenWithPurchaseRequestBody, this);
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

    /* JADX INFO: renamed from: a.v3$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithPurchaseUseCase$invoke$2$handledData$2", m151441f = "GetPaymentTokenWithPurchaseUseCase.kt", m151442l = {58}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1179l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0160p4 f1180m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0250y4 f1181n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f1182o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0160p4 c0160p4, C0250y4 c0250y4, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f1180m = c0160p4;
            this.f1181n = c0250y4;
            this.f1182o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f1180m, this.f1181n, this.f1182o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1179l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0160p4 c0160p4 = this.f1180m;
                C0250y4 c0250y4 = this.f1181n;
                CoroutineDispatcher coroutineDispatcher = this.f1182o;
                this.f1179l = 1;
                if (AbstractC0120l4.m112a(c0160p4, c0250y4, coroutineDispatcher, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0219v3(C0160p4 c0160p4, C0250y4 c0250y4, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f1173o = c0160p4;
        this.f1174p = c0250y4;
        this.f1175q = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0219v3(this.f1173o, this.f1174p, this.f1175q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0219v3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4 A[PHI: r1
      0x00c4: PHI (r1v4 a.p4) = (r1v3 a.p4), (r1v6 a.p4) binds: [B:19:0x0093, B:30:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0160p4 c0160p4;
        AbstractC0172q6 abstractC0172q6M16a;
        C0096j0.a aVar;
        SPayApiError errorResponse;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1172n;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = this.f1171m;
                c0160p4 = this.f1170l;
                ResultKt.m150695b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                c0160p4.f896d = true;
            } else {
                errorResponse = aVar.f552a.getErrorResponse();
                if (errorResponse != null) {
                    abstractC0172q6M16a = new AbstractC0172q6.k(new AbstractC0164p8.a(errorResponse));
                } else {
                    abstractC0172q6M16a = C0020b7.m17b();
                }
                c0160p4.f894b.mo31a(abstractC0172q6M16a);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        this.f1173o.f894b.mo31a(new AbstractC0172q6.g(new C0129m3(C0253y7.m156a(R.string.f191538u), "PaymentLoading")));
        C0160p4 c0160p5 = this.f1173o;
        C0096j0 c0096j0 = c0160p5.f895c;
        a aVar2 = new a(c0160p5, this.f1174p, null);
        b bVar = new b(this.f1173o, this.f1174p, this.f1175q, null);
        this.f1172n = 1;
        obj = c0096j0.m105a(aVar2, bVar, this);
        if (obj == objF) {
            return objF;
        }
        C0096j0.a aVar3 = (C0096j0.a) obj;
        c0160p4 = this.f1173o;
        C0250y4 c0250y4 = this.f1174p;
        CoroutineDispatcher coroutineDispatcher = this.f1175q;
        ContentResponse contentResponse = aVar3.f552a;
        if (contentResponse == null) {
            abstractC0172q6M16a = aVar3.f553b;
            if (abstractC0172q6M16a == null) {
                abstractC0172q6M16a = C0020b7.m16a();
            }
        } else if (contentResponse.isContentSuccess()) {
            Object content = aVar3.f552a.getContent();
            Intrinsics.m151741g(content);
            abstractC0172q6M16a = new AbstractC0172q6.k(new AbstractC0164p8.b((PaymentTokenResponseBody) content, c0160p4.f896d));
        } else {
            if (!ContentResponseKt.success(aVar3.f552a.getCode())) {
                this.f1170l = c0160p4;
                this.f1171m = aVar3;
                this.f1172n = 2;
                Object objM129d = C0160p4.m129d(c0160p4, c0250y4, coroutineDispatcher, this);
                if (objM129d == objF) {
                    return objF;
                }
                aVar = aVar3;
                obj = objM129d;
                if (((Boolean) obj).booleanValue()) {
                    c0160p4.f896d = true;
                } else {
                    errorResponse = aVar.f552a.getErrorResponse();
                    if (errorResponse != null) {
                        abstractC0172q6M16a = new AbstractC0172q6.k(new AbstractC0164p8.a(errorResponse));
                    } else {
                        abstractC0172q6M16a = C0020b7.m17b();
                    }
                }
                return Unit.f175455a;
            }
            abstractC0172q6M16a = C0020b7.m17b();
        }
        c0160p4.f894b.mo31a(abstractC0172q6M16a);
        return Unit.f175455a;
    }
}

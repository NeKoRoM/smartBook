package p000a;

import com.json.C13864o6;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.ContentResponseKt;
import spay.sdk.domain.model.response.PaymentTokenResponseBody;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.r2 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithOrderIdUseCase$invoke$2", m151441f = "GetPaymentTokenWithOrderIdUseCase.kt", m151442l = {IronSourceConstants.SET_USER_ID, 78}, m151443m = "invokeSuspend")
public final class C0178r2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0096j0.a<PaymentTokenResponseBody>>, Object> {

    /* JADX INFO: renamed from: l */
    public Object f964l;

    /* JADX INFO: renamed from: m */
    public int f965m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f966n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0005a3 f967o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0119l3 f968p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ CoroutineDispatcher f969q;

    /* JADX INFO: renamed from: a.r2$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithOrderIdUseCase$invoke$2$handledData$1", m151441f = "GetPaymentTokenWithOrderIdUseCase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<PaymentTokenResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f970l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0005a3 f971m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0119l3 f972n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0005a3 c0005a3, C0119l3 c0119l3, Continuation continuation) {
            super(1, continuation);
            this.f971m = c0005a3;
            this.f972n = c0119l3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f971m, this.f972n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f970l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f971m.f53a;
                C0119l3 c0119l3 = this.f972n;
                String str = c0119l3.f652a;
                PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody = c0119l3.f653b;
                this.f970l = 1;
                obj = interfaceC0208u2.mo47g(str, paymentTokenWithOrderIdRequestBody, this);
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

    /* JADX INFO: renamed from: a.r2$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithOrderIdUseCase$invoke$2$handledData$2", m151441f = "GetPaymentTokenWithOrderIdUseCase.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f973l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0005a3 f974m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0119l3 f975n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f976o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0005a3 c0005a3, C0119l3 c0119l3, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f974m = c0005a3;
            this.f975n = c0119l3;
            this.f976o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f974m, this.f975n, this.f976o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f973l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0005a3 c0005a3 = this.f974m;
                C0119l3 c0119l3 = this.f975n;
                CoroutineDispatcher coroutineDispatcher = this.f976o;
                this.f973l = 1;
                if (AbstractC0120l4.m112a(c0005a3, c0119l3, coroutineDispatcher, this) == objF) {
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
    public C0178r2(boolean z2, C0005a3 c0005a3, C0119l3 c0119l3, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f966n = z2;
        this.f967o = c0005a3;
        this.f968p = c0119l3;
        this.f969q = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0178r2(this.f966n, this.f967o, this.f968p, this.f969q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0178r2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        Object objM105a;
        AbstractC0172q6 abstractC0172q6M16a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f965m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            booleanRef = new Ref.BooleanRef();
            if (this.f966n) {
                this.f967o.f54b.mo31a(new AbstractC0172q6.g(new C0129m3(C0253y7.m156a(R.string.f191538u), "PaymentLoading")));
            }
            C0005a3 c0005a3 = this.f967o;
            C0096j0 c0096j0 = c0005a3.f55c;
            a aVar = new a(c0005a3, this.f968p, null);
            b bVar = new b(this.f967o, this.f968p, this.f969q, null);
            this.f964l = booleanRef;
            this.f965m = 1;
            objM105a = c0096j0.m105a(aVar, bVar, this);
            if (objM105a == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0096j0.a aVar2 = (C0096j0.a) this.f964l;
                ResultKt.m150695b(obj);
                return aVar2;
            }
            booleanRef = (Ref.BooleanRef) this.f964l;
            ResultKt.m150695b(obj);
            objM105a = obj;
        }
        C0096j0.a aVar3 = (C0096j0.a) objM105a;
        C0005a3 c0005a4 = this.f967o;
        C0119l3 c0119l3 = this.f968p;
        CoroutineDispatcher coroutineDispatcher = this.f969q;
        ContentResponse contentResponse = aVar3.f552a;
        if (contentResponse == null) {
            abstractC0172q6M16a = aVar3.f553b;
            if (abstractC0172q6M16a == null) {
                abstractC0172q6M16a = C0020b7.m16a();
            }
        } else {
            if (!contentResponse.isContentSuccess()) {
                if (ContentResponseKt.success(aVar3.f552a.getCode())) {
                    abstractC0172q6M16a = C0020b7.m17b();
                } else if (c0119l3.f653b.isBnplEnabled()) {
                    booleanRef.f175962b = true;
                    PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody = PaymentTokenWithOrderIdRequestBody.copy$default(c0119l3.f653b, null, null, 0, null, null, false, 31, null);
                    String authorization = c0119l3.f652a;
                    Intrinsics.m151744j(authorization, "authorization");
                    Intrinsics.m151744j(paymentTokenWithOrderIdRequestBody, "paymentTokenWithOrderIdRequestBody");
                    C0119l3 c0119l4 = new C0119l3(authorization, paymentTokenWithOrderIdRequestBody);
                    this.f964l = aVar3;
                    this.f965m = 2;
                    Object objMo15c = c0005a4.mo15c(c0119l4, coroutineDispatcher, false, this);
                    if (objMo15c != IntrinsicsKt.m151432f()) {
                        objMo15c = Unit.f175455a;
                    }
                    if (objMo15c == objF) {
                        return objF;
                    }
                } else {
                    SPayApiError errorResponse = aVar3.f552a.getErrorResponse();
                    if (errorResponse != null) {
                        abstractC0172q6M16a = new AbstractC0172q6.k(new AbstractC0164p8.a(errorResponse));
                    } else {
                        abstractC0172q6M16a = C0020b7.m17b();
                    }
                }
                return aVar3;
            }
            Object content = aVar3.f552a.getContent();
            Intrinsics.m151741g(content);
            abstractC0172q6M16a = new AbstractC0172q6.k(new AbstractC0164p8.b((PaymentTokenResponseBody) content, booleanRef.f175962b));
        }
        c0005a4.f54b.mo31a(abstractC0172q6M16a);
        return aVar3;
    }
}

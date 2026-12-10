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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.PaymentOrderResponseBody;

/* JADX INFO: renamed from: a.b0 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentOrderUseCase$invoke$2", m151441f = "GetPaymentOrderUseCase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER, 68, IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "invokeSuspend")
public final class C0013b0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0096j0.a<PaymentOrderResponseBody>>, Object> {

    /* JADX INFO: renamed from: l */
    public C0096j0.a f72l;

    /* JADX INFO: renamed from: m */
    public C0106k0 f73m;

    /* JADX INFO: renamed from: n */
    public C0226w0 f74n;

    /* JADX INFO: renamed from: o */
    public CoroutineDispatcher f75o;

    /* JADX INFO: renamed from: p */
    public C0096j0.a f76p;

    /* JADX INFO: renamed from: q */
    public int f77q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f78r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0106k0 f79s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0226w0 f80t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ CoroutineDispatcher f81u;

    /* JADX INFO: renamed from: a.b0$a */
    /* JADX INFO: loaded from: classes13.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentOrderUseCase$invoke$2$handledData$1", m151441f = "GetPaymentOrderUseCase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<PaymentOrderResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f82l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0106k0 f83m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0226w0 f84n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0106k0 c0106k0, C0226w0 c0226w0, Continuation continuation) {
            super(1, continuation);
            this.f83m = c0106k0;
            this.f84n = c0226w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f83m, this.f84n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f82l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f83m.f575a;
                C0226w0 c0226w0 = this.f84n;
                String str = c0226w0.f1216a;
                PaymentOrderRequestBody paymentOrderRequestBody = c0226w0.f1217b;
                this.f82l = 1;
                obj = interfaceC0208u2.mo44d(str, paymentOrderRequestBody, this);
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

    /* JADX INFO: renamed from: a.b0$b */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentOrderUseCase$invoke$2$handledData$2", m151441f = "GetPaymentOrderUseCase.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f85l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0106k0 f86m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0226w0 f87n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f88o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0106k0 c0106k0, C0226w0 c0226w0, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f86m = c0106k0;
            this.f87n = c0226w0;
            this.f88o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f86m, this.f87n, this.f88o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f85l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0106k0 c0106k0 = this.f86m;
                C0226w0 c0226w0 = this.f87n;
                CoroutineDispatcher coroutineDispatcher = this.f88o;
                this.f85l = 1;
                if (AbstractC0120l4.m112a(c0106k0, c0226w0, coroutineDispatcher, this) == objF) {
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
    public C0013b0(boolean z2, C0106k0 c0106k0, C0226w0 c0226w0, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f78r = z2;
        this.f79s = c0106k0;
        this.f80t = c0226w0;
        this.f81u = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0013b0(this.f78r, this.f79s, this.f80t, this.f81u, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0013b0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0096j0.a aVar;
        C0106k0 c0106k0;
        C0226w0 c0226w0;
        CoroutineDispatcher coroutineDispatcher;
        C0096j0.a aVar2;
        Unit unit;
        AbstractC0172q6 abstractC0172q6M16a;
        C0106k0 c0106k1;
        C0096j0.a aVar3;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f77q;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                aVar = this.f76p;
                coroutineDispatcher = this.f75o;
                c0226w0 = this.f74n;
                c0106k0 = this.f73m;
                aVar2 = this.f72l;
                ResultKt.m150695b(obj);
                unit = Unit.f175455a;
                if (unit == null) {
                    return aVar2;
                }
                abstractC0172q6M16a = aVar.f553b;
                if (abstractC0172q6M16a instanceof AbstractC0172q6.o) {
                    InterfaceC0029c5 interfaceC0029c5 = c0106k0.f576b;
                    if (abstractC0172q6M16a == null) {
                        abstractC0172q6M16a = C0020b7.m16a();
                    }
                    interfaceC0029c5.mo31a(abstractC0172q6M16a);
                    return aVar2;
                }
                this.f72l = aVar2;
                this.f73m = c0106k0;
                this.f74n = null;
                this.f75o = null;
                this.f76p = null;
                this.f77q = 3;
                obj = c0106k0.m108e(c0226w0, coroutineDispatcher, this);
                if (obj == objF) {
                    return objF;
                }
                c0106k1 = c0106k0;
                aVar3 = aVar2;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0106k1 = this.f73m;
                aVar3 = this.f72l;
                ResultKt.m150695b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                c0106k1.f576b.mo31a(new AbstractC0172q6.j(AbstractC0064f8.b.f409a));
            }
            return aVar3;
        }
        ResultKt.m150695b(obj);
        if (this.f78r) {
            this.f79s.f576b.mo31a(new AbstractC0172q6.g(new C0129m3(C0253y7.m156a(R.string.f191538u), "PaymentLoading")));
        }
        C0106k0 c0106k2 = this.f79s;
        C0096j0 c0096j0 = c0106k2.f577c;
        a aVar4 = new a(c0106k2, this.f80t, null);
        b bVar = new b(this.f79s, this.f80t, this.f81u, null);
        this.f77q = 1;
        obj = c0096j0.m105a(aVar4, bVar, this);
        if (obj == objF) {
            return objF;
        }
        aVar = (C0096j0.a) obj;
        c0106k0 = this.f79s;
        c0226w0 = this.f80t;
        CoroutineDispatcher coroutineDispatcher2 = this.f81u;
        ContentResponse contentResponse = aVar.f552a;
        if (contentResponse != null) {
            this.f72l = aVar;
            this.f73m = c0106k0;
            this.f74n = c0226w0;
            this.f75o = coroutineDispatcher2;
            this.f76p = aVar;
            this.f77q = 2;
            if (C0106k0.m107d(c0106k0, c0226w0, coroutineDispatcher2, contentResponse, this) == objF) {
                return objF;
            }
            coroutineDispatcher = coroutineDispatcher2;
            aVar2 = aVar;
            unit = Unit.f175455a;
        } else {
            coroutineDispatcher = coroutineDispatcher2;
            aVar2 = aVar;
            unit = null;
        }
        if (unit == null) {
            return aVar2;
        }
        abstractC0172q6M16a = aVar.f553b;
        if (abstractC0172q6M16a instanceof AbstractC0172q6.o) {
            InterfaceC0029c5 interfaceC0029c6 = c0106k0.f576b;
            if (abstractC0172q6M16a == null) {
                abstractC0172q6M16a = C0020b7.m16a();
            }
            interfaceC0029c6.mo31a(abstractC0172q6M16a);
            return aVar2;
        }
        this.f72l = aVar2;
        this.f73m = c0106k0;
        this.f74n = null;
        this.f75o = null;
        this.f76p = null;
        this.f77q = 3;
        obj = c0106k0.m108e(c0226w0, coroutineDispatcher, this);
        if (obj == objF) {
            return objF;
        }
        c0106k1 = c0106k0;
        aVar3 = aVar2;
        if (!((Boolean) obj).booleanValue()) {
            c0106k1.f576b.mo31a(new AbstractC0172q6.j(AbstractC0064f8.b.f409a));
        }
        return aVar3;
    }
}

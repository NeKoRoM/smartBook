package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import java.net.URLDecoder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata.ConfirmationDataResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata.ConfirmationDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.C27386k;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27398g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.s */
/* JADX INFO: loaded from: classes13.dex */
public final class C27088s implements InterfaceC27087r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27004c f191979a;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.s$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationInfoGateway", m151441f = "SBPConfirmationInfoGateway.kt", m151442l = {41, 43}, m151443m = "getConfirmationDetails")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27088s f191980l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f191981m;

        /* JADX INFO: renamed from: o */
        public int f191983o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191981m = obj;
            this.f191983o |= Integer.MIN_VALUE;
            return C27088s.this.mo166939a(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.s$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationInfoGateway$getConfirmationDetails$uri$1", m151441f = "SBPConfirmationInfoGateway.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f191984l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation continuation) {
            super(2, continuation);
            this.f191984l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new b(this.f191984l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            return URLDecoder.decode(this.f191984l, Charsets.UTF_8.name());
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.s$c */
    /* JADX INFO: loaded from: classes8.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationInfoGateway", m151441f = "SBPConfirmationInfoGateway.kt", m151442l = {59}, m151443m = "getPaymentDetails")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f191985l;

        /* JADX INFO: renamed from: n */
        public int f191987n;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191985l = obj;
            this.f191987n |= Integer.MIN_VALUE;
            return C27088s.this.mo166940b(null, this);
        }
    }

    public C27088s(InterfaceC27004c paymentsApi) {
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        this.f191979a = paymentsApi;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27087r
    /* JADX INFO: renamed from: a */
    public final Object mo166939a(String str, Continuation continuation) {
        a aVar;
        C27088s c27088s;
        Object objM166912f;
        Throwable thM150688e;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f191983o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f191983o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM158288g = aVar.f191981m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f191983o;
        if (i4 != 0) {
            if (i4 == 1) {
                c27088s = aVar.f191980l;
                ResultKt.m150695b(objM158288g);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM158288g);
                objM166912f = ((Result) objM158288g).getValue();
            }
            thM150688e = Result.m150688e(objM166912f);
            if (thM150688e == null) {
                return new AbstractC27387k0.a(thM150688e);
            }
            ConfirmationDetailsResponse confirmationDetailsResponse = (ConfirmationDetailsResponse) objM166912f;
            return !(confirmationDetailsResponse.getConfirmationData() instanceof ConfirmationDataResponse.SbpConfirmationDataResponse) ? new AbstractC27387k0.a(new ClassCastException()) : new AbstractC27387k0.b(new C27386k(confirmationDetailsResponse.getPaymentId(), ((ConfirmationDataResponse.SbpConfirmationDataResponse) confirmationDetailsResponse.getConfirmationData()).getUrl()));
        }
        ResultKt.m150695b(objM158288g);
        CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
        b bVar = new b(str, null);
        aVar.f191980l = this;
        aVar.f191983o = 1;
        objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, bVar, aVar);
        if (objM158288g == objF) {
            return objF;
        }
        c27088s = this;
        String uri = (String) objM158288g;
        InterfaceC27004c interfaceC27004c = c27088s.f191979a;
        Intrinsics.m151743i(uri, "uri");
        aVar.f191980l = null;
        aVar.f191983o = 2;
        objM166912f = interfaceC27004c.m166912f(uri, aVar);
        if (objM166912f == objF) {
            return objF;
        }
        thM150688e = Result.m150688e(objM166912f);
        if (thM150688e == null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        ConfirmationDetailsResponse confirmationDetailsResponse2 = (ConfirmationDetailsResponse) objM166912f;
        if (!(confirmationDetailsResponse2.getConfirmationData() instanceof ConfirmationDataResponse.SbpConfirmationDataResponse)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27087r
    /* JADX INFO: renamed from: b */
    public final Object mo166940b(String str, Continuation continuation) {
        c cVar;
        Object objM166907a;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f191987n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f191987n = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f191985l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f191987n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27004c interfaceC27004c = this.f191979a;
            cVar.f191987n = 1;
            objM166907a = interfaceC27004c.m166907a(str, cVar);
            if (objM166907a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166907a = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166907a);
        return thM150688e == null ? new AbstractC27387k0.b(C27398g.m167039a((PaymentDetailsResponse) objM166907a)) : new AbstractC27387k0.a(thM150688e);
    }
}

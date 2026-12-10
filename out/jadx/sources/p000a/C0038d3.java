package p000a;

import android.net.Uri;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import sberid.sdk.auth.login.SberIDLoginManager;
import spay.sdk.api.MerchantError;
import spay.sdk.api.PaymentResult;
import spay.sdk.api.PaymentTokenResult;
import spay.sdk.domain.model.Scenarios;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.PaymentToolInfo;
import spay.sdk.domain.model.response.SPayApiError;
import spay.sdk.domain.model.response.SessionIdResponseBody;
import spay.sdk.view.SPayButton;
import timber.log.Timber;

/* JADX INFO: renamed from: a.d3 */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C0038d3 extends ViewModel {

    /* JADX INFO: renamed from: y */
    public static boolean f259y;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0029c5 f260c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0087i1 f261d;

    /* JADX INFO: renamed from: f */
    public final C0191s5 f262f;

    /* JADX INFO: renamed from: g */
    public final C0262z6 f263g;

    /* JADX INFO: renamed from: h */
    public final C0005a3 f264h;

    /* JADX INFO: renamed from: i */
    public final C0160p4 f265i;

    /* JADX INFO: renamed from: j */
    public final C0106k0 f266j;

    /* JADX INFO: renamed from: k */
    public final C0008a6 f267k;

    /* JADX INFO: renamed from: l */
    public final C0142n6 f268l;

    /* JADX INFO: renamed from: m */
    public final C0252y6 f269m;

    /* JADX INFO: renamed from: n */
    public final C0144n8 f270n;

    /* JADX INFO: renamed from: o */
    public final C0023c f271o;

    /* JADX INFO: renamed from: p */
    public final C0174q8 f272p;

    /* JADX INFO: renamed from: q */
    public final C0180r4 f273q;

    /* JADX INFO: renamed from: r */
    public final C0127m1 f274r;

    /* JADX INFO: renamed from: s */
    public final C0125m f275s;

    /* JADX INFO: renamed from: t */
    public final MutableStateFlow f276t;

    /* JADX INFO: renamed from: u */
    public final MutableStateFlow f277u;

    /* JADX INFO: renamed from: v */
    public final StateFlow f278v;

    /* JADX INFO: renamed from: w */
    public final MutableStateFlow f279w;

    /* JADX INFO: renamed from: x */
    public C0031c7 f280x;

    /* JADX INFO: renamed from: a.d3$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$1", m151441f = "RedirectActivityViewModel.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_E_AC3}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f281l;

        public a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return C0038d3.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f281l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0038d3 c0038d3 = C0038d3.this;
                this.f281l = 1;
                C0070g4 c0070g4Mo71a = c0038d3.f261d.mo71a();
                Object objM113b = AbstractC0120l4.m113b(c0038d3.f270n, new C0203t7(c0070g4Mo71a != null ? c0070g4Mo71a.f437b : null), false, this, 6);
                if (objM113b != IntrinsicsKt.m151432f()) {
                    objM113b = Unit.f175455a;
                }
                if (objM113b == objF) {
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

    /* JADX INFO: renamed from: a.d3$b */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel$2", m151441f = "RedirectActivityViewModel.kt", m151442l = {137}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f283l;

        /* JADX INFO: renamed from: a.d3$b$a */
        /* JADX INFO: loaded from: classes11.dex */
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0038d3 f285b;

            public a(C0038d3 c0038d3) {
                this.f285b = c0038d3;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object obj2;
                Object objM32g;
                C0002a0 c0002a0 = (C0002a0) obj;
                if (c0002a0.f49b) {
                    obj2 = null;
                } else {
                    c0002a0.f49b = true;
                    obj2 = c0002a0.f48a;
                }
                AbstractC0172q6 abstractC0172q6 = (AbstractC0172q6) obj2;
                return (abstractC0172q6 != null && (objM32g = C0038d3.m32g(this.f285b, abstractC0172q6, continuation)) == IntrinsicsKt.m151432f()) ? objM32g : Unit.f175455a;
            }
        }

        public b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return C0038d3.this.new b(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f283l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                StateFlow stateFlowMo30a = C0038d3.this.f260c.mo30a();
                a aVar = new a(C0038d3.this);
                this.f283l = 1;
                if (stateFlowMo30a.collect(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: a.d3$c */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {292}, m151443m = "getSessionIdWithOrderId")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0070g4 f286l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f287m;

        /* JADX INFO: renamed from: o */
        public int f289o;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f287m = obj;
            this.f289o |= Integer.MIN_VALUE;
            return C0038d3.this.m37j(this);
        }
    }

    /* JADX INFO: renamed from: a.d3$d */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.RedirectActivityViewModel", m151441f = "RedirectActivityViewModel.kt", m151442l = {309}, m151443m = "getSessionIdWithPurchase")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0170q4 f290l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f291m;

        /* JADX INFO: renamed from: o */
        public int f293o;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f291m = obj;
            this.f293o |= Integer.MIN_VALUE;
            return C0038d3.this.m38n(this);
        }
    }

    public C0038d3(InterfaceC0029c5 sPayStorage, InterfaceC0087i1 sPayDataContract, C0191s5 getSessionIdWithOrderIdUseCase, C0262z6 getSessionIdWithPurchaseUseCase, C0005a3 getPaymentTokenWithOrderIdUseCase, C0160p4 getPaymentTokenWithPurchaseUseCase, C0106k0 getPaymentOrderUseCase, C0008a6 checkDeviceUseCase, C0142n6 getDeviceInfoUseCase, C0252y6 getIpAddressUseCase, C0144n8 getSessionStatusUseCase, C0023c continuePaymentActionUseCase, C0174q8 restoreSessionIdUseCase, C0180r4 orderScreenInteractor, C0127m1 bnplHandler, C0125m dynatraceUtil) {
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(getSessionIdWithOrderIdUseCase, "getSessionIdWithOrderIdUseCase");
        Intrinsics.m151744j(getSessionIdWithPurchaseUseCase, "getSessionIdWithPurchaseUseCase");
        Intrinsics.m151744j(getPaymentTokenWithOrderIdUseCase, "getPaymentTokenWithOrderIdUseCase");
        Intrinsics.m151744j(getPaymentTokenWithPurchaseUseCase, "getPaymentTokenWithPurchaseUseCase");
        Intrinsics.m151744j(getPaymentOrderUseCase, "getPaymentOrderUseCase");
        Intrinsics.m151744j(checkDeviceUseCase, "checkDeviceUseCase");
        Intrinsics.m151744j(getDeviceInfoUseCase, "getDeviceInfoUseCase");
        Intrinsics.m151744j(getIpAddressUseCase, "getIpAddressUseCase");
        Intrinsics.m151744j(getSessionStatusUseCase, "getSessionStatusUseCase");
        Intrinsics.m151744j(continuePaymentActionUseCase, "continuePaymentActionUseCase");
        Intrinsics.m151744j(restoreSessionIdUseCase, "restoreSessionIdUseCase");
        Intrinsics.m151744j(orderScreenInteractor, "orderScreenInteractor");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        this.f260c = sPayStorage;
        this.f261d = sPayDataContract;
        this.f262f = getSessionIdWithOrderIdUseCase;
        this.f263g = getSessionIdWithPurchaseUseCase;
        this.f264h = getPaymentTokenWithOrderIdUseCase;
        this.f265i = getPaymentTokenWithPurchaseUseCase;
        this.f266j = getPaymentOrderUseCase;
        this.f267k = checkDeviceUseCase;
        this.f268l = getDeviceInfoUseCase;
        this.f269m = getIpAddressUseCase;
        this.f270n = getSessionStatusUseCase;
        this.f271o = continuePaymentActionUseCase;
        this.f272p = restoreSessionIdUseCase;
        this.f273q = orderScreenInteractor;
        this.f274r = bnplHandler;
        this.f275s = dynatraceUtil;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(new C0002a0(Boolean.FALSE));
        this.f276t = mutableStateFlowM159308a;
        FlowKt.m159099c(mutableStateFlowM159308a);
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(new C0002a0(AbstractC0238x2.b.f1268a));
        this.f277u = mutableStateFlowM159308a2;
        this.f278v = FlowKt.m159099c(mutableStateFlowM159308a2);
        this.f279w = StateFlowKt.m159308a(new SessionIdResponseBody(null, null, null, null, null, null, 63, null));
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new a(null), 3, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new b(null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x051e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0537  */
    /* JADX WARN: Code duplicated, block: B:165:0x053a  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: g */
    public static final Object m32g(C0038d3 c0038d3, AbstractC0172q6 abstractC0172q6, Continuation continuation) throws Exception {
        C0072g6 c0072g6;
        C0125m c0125m;
        EnumC0095j enumC0095j;
        Object objM37j;
        MutableStateFlow mutableStateFlow;
        C0002a0 c0002a0;
        Function1 paymentTokenCallback$SPaySDK_release;
        Object error;
        C0125m c0125m2;
        EnumC0095j enumC0095j2;
        String description;
        String str;
        SessionIdResponseBody sessionIdResponseBody;
        Unit unit;
        C0023c c0023c;
        c0038d3.getClass();
        if (continuation instanceof C0072g6) {
            c0072g6 = (C0072g6) continuation;
            int i3 = c0072g6.f449o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0072g6.f449o = i3 - Integer.MIN_VALUE;
            } else {
                c0072g6 = new C0072g6(c0038d3, continuation);
            }
        } else {
            c0072g6 = new C0072g6(c0038d3, continuation);
        }
        Object obj = c0072g6.f447m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0072g6.f449o;
        boolean z2 = true;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (!(abstractC0172q6 instanceof AbstractC0172q6.e)) {
                if (abstractC0172q6 instanceof AbstractC0172q6.g) {
                    c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.g(((AbstractC0172q6.g) abstractC0172q6).f950a)));
                } else {
                    String str2 = "-1";
                    if (abstractC0172q6 instanceof AbstractC0172q6.m) {
                        Timber.Companion companion = Timber.INSTANCE;
                        StringBuilder sb = new StringBuilder("SESSION ID RESPONSE : ");
                        AbstractC0172q6.m mVar = (AbstractC0172q6.m) abstractC0172q6;
                        sb.append(mVar.f956a);
                        companion.mo168040g(sb.toString(), new Object[0]);
                        c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                        c0038d3.f279w.setValue(mVar.f956a);
                        MutableStateFlow mutableStateFlow2 = c0038d3.f277u;
                        String deeplink = ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getDeeplink();
                        Intrinsics.m151744j(deeplink, "<this>");
                        Uri uri = Uri.parse("https://" + deeplink);
                        Intrinsics.m151743i(uri, "parse(this)");
                        String queryParameter = uri.getQueryParameter("client_id");
                        if (queryParameter == null) {
                            queryParameter = "-1";
                        }
                        String queryParameter2 = uri.getQueryParameter("scope");
                        if (queryParameter2 == null) {
                            queryParameter2 = "-1";
                        }
                        String queryParameter3 = uri.getQueryParameter("state");
                        if (queryParameter3 == null) {
                            queryParameter3 = "-1";
                        }
                        String queryParameter4 = uri.getQueryParameter("nonce");
                        if (queryParameter4 == null) {
                            queryParameter4 = "-1";
                        }
                        String queryParameter5 = uri.getQueryParameter("code_challenge");
                        if (queryParameter5 == null) {
                            queryParameter5 = "-1";
                        }
                        String queryParameter6 = uri.getQueryParameter("code_challenge_method");
                        if (queryParameter6 == null) {
                            queryParameter6 = "-1";
                        }
                        String queryParameter7 = uri.getQueryParameter("redirect_uri");
                        str2 = queryParameter7 != null ? queryParameter7 : "-1";
                        C0070g4 c0070g4Mo71a = c0038d3.f261d.mo71a();
                        if (c0070g4Mo71a == null || (str = c0070g4Mo71a.f440f) == null) {
                            C0170q4 c0170q4Mo77b = c0038d3.f261d.mo77b();
                            if (c0170q4Mo77b == null) {
                                Intrinsics.m151744j(c0038d3, "<this>");
                                Intrinsics.m151744j("Merch package cannot be empty", PglCryptUtils.KEY_MESSAGE);
                                throw new Exception("Merch package cannot be empty");
                            }
                            str = c0170q4Mo77b.f930g;
                        }
                        Uri uri2 = SberIDLoginManager.INSTANCE.m167339d().m167341b(queryParameter).m167346g(queryParameter2).m167347h(queryParameter3).m167344e(queryParameter4).m167345f(str2).m167342c(queryParameter5).m167343d(queryParameter6).m167340a().buildUpon().appendQueryParameter("package", str).build();
                        f259y = true;
                        C0125m c0125m3 = c0038d3.f275s;
                        EnumC0095j enumC0095j3 = EnumC0095j.f524H;
                        c0125m3.getClass();
                        C0125m.m115a(enumC0095j3, uri2);
                        C0125m.m115a(EnumC0095j.f530f, null);
                        Intrinsics.m151743i(uri2, "uri");
                        mutableStateFlow2.setValue(new C0002a0(new AbstractC0238x2.f(uri2)));
                    } else if (abstractC0172q6 instanceof AbstractC0172q6.j) {
                        Timber.Companion companion2 = Timber.INSTANCE;
                        StringBuilder sb2 = new StringBuilder("PAY RESULT RESPONSE : ");
                        AbstractC0172q6.j jVar = (AbstractC0172q6.j) abstractC0172q6;
                        sb2.append(jVar.f953a);
                        companion2.mo168040g(sb2.toString(), new Object[0]);
                        c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                        AbstractC0064f8 abstractC0064f8 = jVar.f953a;
                        if (abstractC0064f8 instanceof AbstractC0064f8.c) {
                            Function1<PaymentResult, Unit> paymentCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                            if (paymentCallback$SPaySDK_release != null) {
                                paymentCallback$SPaySDK_release.invoke(new PaymentResult.Success());
                            }
                            c0125m2 = c0038d3.f275s;
                            enumC0095j2 = EnumC0095j.f534j;
                        } else if (abstractC0064f8 instanceof AbstractC0064f8.a) {
                            Function1<PaymentResult, Unit> paymentCallback$SPaySDK_release2 = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                            if (paymentCallback$SPaySDK_release2 != null) {
                                SPayApiError sPayApiError = ((AbstractC0064f8.a) abstractC0064f8).f408a;
                                if (sPayApiError != null && (description = sPayApiError.getDescription()) != null) {
                                    str2 = description;
                                }
                                paymentCallback$SPaySDK_release2.invoke(new PaymentResult.Error(new MerchantError.SPayApiError(str2)));
                            }
                            c0125m2 = c0038d3.f275s;
                            enumC0095j2 = EnumC0095j.f535k;
                        } else {
                            if (abstractC0064f8 instanceof AbstractC0064f8.b) {
                                Function1<PaymentResult, Unit> paymentCallback$SPaySDK_release3 = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                                if (paymentCallback$SPaySDK_release3 != null) {
                                    paymentCallback$SPaySDK_release3.invoke(new PaymentResult.Processing());
                                }
                                c0125m2 = c0038d3.f275s;
                                enumC0095j2 = EnumC0095j.f541q;
                            }
                            c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(abstractC0064f8)));
                        }
                        c0125m2.getClass();
                        C0125m.m115a(enumC0095j2, null);
                        c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(abstractC0064f8)));
                    } else if (abstractC0172q6 instanceof AbstractC0172q6.l) {
                        Timber.Companion companion3 = Timber.INSTANCE;
                        StringBuilder sb3 = new StringBuilder("SPAY API ERROR : ");
                        AbstractC0172q6.l lVar = (AbstractC0172q6.l) abstractC0172q6;
                        sb3.append(lVar.f955a);
                        companion3.mo168038a(sb3.toString(), new Object[0]);
                        c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                        c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(new AbstractC0064f8.a(null))));
                        paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                        if (paymentTokenCallback$SPaySDK_release != null) {
                            error = new PaymentResult.Error(new MerchantError.SPayApiError(lVar.f955a.getDescription()));
                            paymentTokenCallback$SPaySDK_release.invoke(error);
                        }
                    } else if (abstractC0172q6 instanceof AbstractC0172q6.o) {
                        Timber.Companion companion4 = Timber.INSTANCE;
                        StringBuilder sb4 = new StringBuilder("TIMEOUT EXCEPTION : ");
                        AbstractC0172q6.o oVar = (AbstractC0172q6.o) abstractC0172q6;
                        sb4.append(oVar.f958a);
                        companion4.mo168038a(sb4.toString(), new Object[0]);
                        c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                        c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(new AbstractC0064f8.a(null))));
                        paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                        if (paymentTokenCallback$SPaySDK_release != null) {
                            error = new PaymentResult.Error(new MerchantError.TimeoutException(oVar.f958a));
                            paymentTokenCallback$SPaySDK_release.invoke(error);
                        }
                    } else if (abstractC0172q6 instanceof AbstractC0172q6.d) {
                        Timber.Companion companion5 = Timber.INSTANCE;
                        StringBuilder sb5 = new StringBuilder("UNEXPECTED EXCEPTION : ");
                        AbstractC0172q6.d dVar = (AbstractC0172q6.d) abstractC0172q6;
                        sb5.append(dVar.f947a);
                        companion5.mo168038a(sb5.toString(), new Object[0]);
                        c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                        c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(new AbstractC0064f8.a(null))));
                        paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentCallback$SPaySDK_release();
                        if (paymentTokenCallback$SPaySDK_release != null) {
                            error = new PaymentResult.Error(new MerchantError.UnexpectedError(dVar.f947a));
                            paymentTokenCallback$SPaySDK_release.invoke(error);
                        }
                    } else if (abstractC0172q6 instanceof AbstractC0172q6.k) {
                        Timber.Companion companion6 = Timber.INSTANCE;
                        StringBuilder sb6 = new StringBuilder("PAY TOKEN RESULT : ");
                        AbstractC0172q6.k kVar = (AbstractC0172q6.k) abstractC0172q6;
                        sb6.append(kVar.f954a);
                        companion6.mo168040g(sb6.toString(), new Object[0]);
                        AbstractC0164p8 abstractC0164p8 = kVar.f954a;
                        if (abstractC0164p8 instanceof AbstractC0164p8.b) {
                            if (((AbstractC0164p8.b) abstractC0164p8).f906b) {
                                c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                                mutableStateFlow = c0038d3.f277u;
                                c0002a0 = new C0002a0(AbstractC0238x2.h.f1274a);
                                mutableStateFlow.setValue(c0002a0);
                            }
                        } else if (abstractC0164p8 instanceof AbstractC0164p8.a) {
                            mutableStateFlow = c0038d3.f276t;
                            c0002a0 = new C0002a0(Boxing.m151433a(true));
                            mutableStateFlow.setValue(c0002a0);
                        }
                        AbstractC0164p8 abstractC0164p9 = kVar.f954a;
                        if (abstractC0164p9 instanceof AbstractC0164p8.b) {
                            AbstractC0164p8.b bVar = (AbstractC0164p8.b) abstractC0164p9;
                            c0038d3.f261d.mo76a(bVar.f906b);
                            c0038d3.f261d.mo74a(bVar.f905a.getInitiateBankInvoiceId());
                            C0031c7 c0031c7 = new C0031c7(abstractC0164p9);
                            c0038d3.f280x = c0031c7;
                            if (!bVar.f906b) {
                                c0031c7.invoke();
                            }
                        } else if (abstractC0164p9 instanceof AbstractC0164p8.a) {
                            c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(new AbstractC0064f8.a(null))));
                            paymentTokenCallback$SPaySDK_release = SPayButton.INSTANCE.getPaymentTokenCallback$SPaySDK_release();
                            if (paymentTokenCallback$SPaySDK_release != null) {
                                error = new PaymentTokenResult.Error(new MerchantError.SPayApiError(((AbstractC0164p8.a) abstractC0164p9).f904a.getDescription()));
                                paymentTokenCallback$SPaySDK_release.invoke(error);
                            }
                        }
                    } else {
                        if (abstractC0172q6 instanceof AbstractC0172q6.h) {
                            Timber.Companion companion7 = Timber.INSTANCE;
                            StringBuilder sb7 = new StringBuilder("NO INTERNET CONNECTION : ");
                            AbstractC0172q6.h hVar = (AbstractC0172q6.h) abstractC0172q6;
                            sb7.append(hVar.f951a);
                            companion7.mo168038a(sb7.toString(), new Object[0]);
                            c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                            c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.c(hVar.f951a)));
                            c0125m = c0038d3.f275s;
                            enumC0095j = EnumC0095j.f542r;
                        } else if (abstractC0172q6 instanceof AbstractC0172q6.b) {
                            Timber.INSTANCE.mo168040g("DEVICE CHECKED", new Object[0]);
                            c0038d3.f277u.setValue(new C0002a0(AbstractC0238x2.a.f1267a));
                            c0072g6.f449o = 1;
                            Scenarios scenariosMo101r = c0038d3.f261d.mo101r();
                            if (!Intrinsics.m151739e(scenariosMo101r, Scenarios.ManualPayScenario.INSTANCE) ? !Intrinsics.m151739e(scenariosMo101r, Scenarios.AutoPayScenario.INSTANCE) || (objM37j = c0038d3.m37j(c0072g6)) != IntrinsicsKt.m151432f() : (objM37j = c0038d3.m38n(c0072g6)) != IntrinsicsKt.m151432f()) {
                                objM37j = Unit.f175455a;
                            }
                            if (objM37j == objF) {
                                return objF;
                            }
                        } else if (abstractC0172q6 instanceof AbstractC0172q6.c) {
                            Timber.Companion companion8 = Timber.INSTANCE;
                            StringBuilder sb8 = new StringBuilder("DEVICE CHECK FAILED : ");
                            AbstractC0172q6.c cVar = (AbstractC0172q6.c) abstractC0172q6;
                            sb8.append(cVar.f946a);
                            companion8.mo168038a(sb8.toString(), new Object[0]);
                            c0038d3.f277u.setValue(new C0002a0(new AbstractC0238x2.e(new AbstractC0064f8.a(null))));
                            C0125m c0125m4 = c0038d3.f275s;
                            EnumC0095j enumC0095j4 = EnumC0095j.f545u;
                            Map map = cVar.f946a;
                            c0125m4.getClass();
                            C0125m.m115a(enumC0095j4, map);
                        } else if (abstractC0172q6 instanceof AbstractC0172q6.n) {
                            Timber.Companion companion9 = Timber.INSTANCE;
                            StringBuilder sb9 = new StringBuilder("SESSION_STATUS : ");
                            AbstractC0172q6.n nVar = (AbstractC0172q6.n) abstractC0172q6;
                            sb9.append(nVar.f957a);
                            companion9.mo168040g(sb9.toString(), new Object[0]);
                            AbstractC0185s abstractC0185s = nVar.f957a;
                            if (Intrinsics.m151739e(abstractC0185s, AbstractC0185s.a.f998a)) {
                                BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0038d3), null, null, new C0149o3(c0038d3, null), 3, null);
                                c0125m = c0038d3.f275s;
                                enumC0095j = EnumC0095j.f544t;
                            } else if (abstractC0185s instanceof AbstractC0185s.b) {
                                C0174q8 c0174q8 = c0038d3.f272p;
                                c0072g6.f446l = c0038d3;
                                c0072g6.f449o = 2;
                                Dispatchers.m158454b();
                                ContentResponse contentResponseMo83e = c0174q8.f960a.mo83e();
                                obj = contentResponseMo83e != null ? (SessionIdResponseBody) contentResponseMo83e.getContent() : null;
                                if (obj == objF) {
                                    return objF;
                                }
                                sessionIdResponseBody = (SessionIdResponseBody) obj;
                                if (sessionIdResponseBody != null) {
                                    c0038d3.f279w.setValue(sessionIdResponseBody);
                                    c0023c = c0038d3.f271o;
                                    c0072g6.f446l = c0038d3;
                                    c0072g6.f449o = 3;
                                    Dispatchers.m158454b();
                                    if (c0023c.m19a(c0072g6) == objF) {
                                        return objF;
                                    }
                                    unit = Unit.f175455a;
                                } else {
                                    unit = null;
                                }
                                if (unit == null) {
                                    c0038d3.f260c.mo31a(C0020b7.m16a());
                                }
                                C0125m c0125m5 = c0038d3.f275s;
                                EnumC0095j enumC0095j5 = EnumC0095j.f543s;
                                c0125m5.getClass();
                                C0125m.m115a(enumC0095j5, null);
                            }
                        } else if (abstractC0172q6 instanceof AbstractC0172q6.i) {
                            Timber.Companion companion10 = Timber.INSTANCE;
                            StringBuilder sb10 = new StringBuilder("ORDER_SCREEN_RESPONSE : ");
                            AbstractC0172q6.i iVar = (AbstractC0172q6.i) abstractC0172q6;
                            sb10.append(iVar.f952a);
                            companion10.mo168040g(sb10.toString(), new Object[0]);
                            c0038d3.f261d.mo82d(iVar.f952a);
                            c0038d3.f276t.setValue(new C0002a0(Boxing.m151433a(true)));
                            MutableStateFlow mutableStateFlow3 = c0038d3.f277u;
                            List<PaymentToolInfo> paymentToolInfo = iVar.f952a.getListOfCardsResponseBody().getPaymentToolInfo();
                            if (paymentToolInfo != null && !paymentToolInfo.isEmpty()) {
                                z2 = false;
                            }
                            mutableStateFlow3.setValue(new C0002a0(new AbstractC0238x2.d(z2)));
                        }
                        c0125m.getClass();
                        C0125m.m115a(enumC0095j, null);
                    }
                }
            }
        } else if (i4 != 1) {
            if (i4 == 2) {
                c0038d3 = c0072g6.f446l;
                ResultKt.m150695b(obj);
                sessionIdResponseBody = (SessionIdResponseBody) obj;
                if (sessionIdResponseBody != null) {
                    c0038d3.f279w.setValue(sessionIdResponseBody);
                    c0023c = c0038d3.f271o;
                    c0072g6.f446l = c0038d3;
                    c0072g6.f449o = 3;
                    Dispatchers.m158454b();
                    if (c0023c.m19a(c0072g6) == objF) {
                        return objF;
                    }
                } else {
                    unit = null;
                }
                if (unit == null) {
                    c0038d3.f260c.mo31a(C0020b7.m16a());
                }
                C0125m c0125m6 = c0038d3.f275s;
                EnumC0095j enumC0095j6 = EnumC0095j.f543s;
                c0125m6.getClass();
                C0125m.m115a(enumC0095j6, null);
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0038d3 = c0072g6.f446l;
                ResultKt.m150695b(obj);
            }
            unit = Unit.f175455a;
            if (unit == null) {
                c0038d3.f260c.mo31a(C0020b7.m16a());
            }
            C0125m c0125m7 = c0038d3.f275s;
            EnumC0095j enumC0095j7 = EnumC0095j.f543s;
            c0125m7.getClass();
            C0125m.m115a(enumC0095j7, null);
        } else {
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: h */
    public static final Object m33h(C0038d3 c0038d3, String str, String str2, Continuation continuation) {
        C0090i4 c0090i4;
        c0038d3.getClass();
        if (continuation instanceof C0090i4) {
            c0090i4 = (C0090i4) continuation;
            int i3 = c0090i4.f495n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0090i4.f495n = i3 - Integer.MIN_VALUE;
            } else {
                c0090i4 = new C0090i4(c0038d3, continuation);
            }
        } else {
            c0090i4 = new C0090i4(c0038d3, continuation);
        }
        Object obj = c0090i4.f493l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0090i4.f495n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C0070g4 c0070g4Mo71a = c0038d3.f261d.mo71a();
            if (c0070g4Mo71a != null) {
                ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody = new ListOfCardsWithOrderIdRequestBody(SPayButton.SDK_REDIRECT_URI, str, ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getSessionId(), str2, c0070g4Mo71a.f438c, c0070g4Mo71a.f439d);
                C0127m1 c0127m1 = c0038d3.f274r;
                C0211u5 c0211u5 = new C0211u5(listOfCardsWithOrderIdRequestBody, null, (c0127m1.f673a && c0127m1.f674b && c0127m1.f675c) ? new PaymentBnplPlanRequestBody(SPayButton.SDK_REDIRECT_URI, str, ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getSessionId(), str2, c0070g4Mo71a.f438c, c0070g4Mo71a.f439d) : null, c0070g4Mo71a.f437b, 2);
                c0038d3.f261d.mo84e(c0211u5);
                C0180r4 c0180r4 = c0038d3.f273q;
                c0090i4.f495n = 1;
                if (c0180r4.m133a(c0211u5, Dispatchers.m158454b(), c0090i4) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: i */
    public static final Object m34i(C0038d3 c0038d3, PaymentToolInfo paymentToolInfo, boolean z2, Continuation continuation) {
        C0121l5 c0121l5;
        C0070g4 c0070g4Mo71a;
        C0005a3 c0005a3;
        PaymentToolInfo paymentToolInfo2;
        String str;
        String str2;
        boolean z3;
        C0070g4 c0070g4;
        C0119l3 c0119l3;
        c0038d3.getClass();
        if (continuation instanceof C0121l5) {
            c0121l5 = (C0121l5) continuation;
            int i3 = c0121l5.f663u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0121l5.f663u = i3 - Integer.MIN_VALUE;
            } else {
                c0121l5 = new C0121l5(c0038d3, continuation);
            }
        } else {
            c0121l5 = new C0121l5(c0038d3, continuation);
        }
        Object obj = c0121l5.f661s;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0121l5.f663u;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            c0070g4Mo71a = c0038d3.f261d.mo71a();
            if (c0070g4Mo71a != null) {
                c0005a3 = c0038d3.f264h;
                String str3 = c0070g4Mo71a.f437b;
                String sessionId = ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getSessionId();
                C0142n6 c0142n6 = c0038d3.f268l;
                paymentToolInfo2 = paymentToolInfo;
                c0121l5.f654l = paymentToolInfo2;
                c0121l5.f655m = c0070g4Mo71a;
                c0121l5.f656n = c0070g4Mo71a;
                c0121l5.f657o = sessionId;
                c0121l5.f658p = str3;
                c0121l5.f659q = c0005a3;
                c0121l5.f660r = z2;
                c0121l5.f663u = 1;
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                c0142n6.getClass();
                Object objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, new C0132m6(c0142n6, null), c0121l5);
                if (objM158288g == objF) {
                    return objF;
                }
                str = str3;
                str2 = sessionId;
                z3 = z2;
                obj = objM158288g;
                c0070g4 = c0070g4Mo71a;
                c0119l3 = new C0119l3(str, new PaymentTokenWithOrderIdRequestBody(str2, (String) obj, paymentToolInfo2.getPaymentId(), c0070g4Mo71a.f438c, c0070g4Mo71a.f439d, z3));
                c0121l5.f654l = c0070g4;
                c0121l5.f655m = null;
                c0121l5.f656n = null;
                c0121l5.f657o = null;
                c0121l5.f658p = null;
                c0121l5.f659q = null;
                c0121l5.f663u = 2;
                if (AbstractC0120l4.m113b(c0005a3, c0119l3, false, c0121l5, 6) == objF) {
                    return objF;
                }
            }
        } else if (i4 == 1) {
            boolean z4 = c0121l5.f660r;
            c0005a3 = c0121l5.f659q;
            str = c0121l5.f658p;
            String str4 = c0121l5.f657o;
            c0070g4Mo71a = c0121l5.f656n;
            C0070g4 c0070g5 = c0121l5.f655m;
            PaymentToolInfo paymentToolInfo3 = (PaymentToolInfo) c0121l5.f654l;
            ResultKt.m150695b(obj);
            z3 = z4;
            str2 = str4;
            c0070g4 = c0070g5;
            paymentToolInfo2 = paymentToolInfo3;
            c0119l3 = new C0119l3(str, new PaymentTokenWithOrderIdRequestBody(str2, (String) obj, paymentToolInfo2.getPaymentId(), c0070g4Mo71a.f438c, c0070g4Mo71a.f439d, z3));
            c0121l5.f654l = c0070g4;
            c0121l5.f655m = null;
            c0121l5.f656n = null;
            c0121l5.f657o = null;
            c0121l5.f658p = null;
            c0121l5.f659q = null;
            c0121l5.f663u = 2;
            if (AbstractC0120l4.m113b(c0005a3, c0119l3, false, c0121l5, 6) == objF) {
                return objF;
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: k */
    public static final Object m35k(C0038d3 c0038d3, String str, String str2, Continuation continuation) {
        C0190s4 c0190s4;
        c0038d3.getClass();
        if (continuation instanceof C0190s4) {
            c0190s4 = (C0190s4) continuation;
            int i3 = c0190s4.f1037n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0190s4.f1037n = i3 - Integer.MIN_VALUE;
            } else {
                c0190s4 = new C0190s4(c0038d3, continuation);
            }
        } else {
            c0190s4 = new C0190s4(c0038d3, continuation);
        }
        Object obj = c0190s4.f1035l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0190s4.f1037n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C0170q4 c0170q4Mo77b = c0038d3.f261d.mo77b();
            if (c0170q4Mo77b != null) {
                C0211u5 c0211u5 = new C0211u5(null, new ListOfCardsWithPurchaseRequestBody(SPayButton.SDK_REDIRECT_URI, str, ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getSessionId(), str2, c0170q4Mo77b.f927c, c0170q4Mo77b.f928d), null, c0170q4Mo77b.f926b, 1);
                c0038d3.f261d.mo79c(c0211u5);
                C0180r4 c0180r4 = c0038d3.f273q;
                c0190s4.f1037n = 1;
                if (c0180r4.m133a(c0211u5, Dispatchers.m158454b(), c0190s4) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: l */
    public static final Object m36l(C0038d3 c0038d3, PaymentToolInfo paymentToolInfo, boolean z2, Continuation continuation) {
        C0221v5 c0221v5;
        C0170q4 c0170q4Mo77b;
        C0160p4 c0160p4;
        PaymentToolInfo paymentToolInfo2;
        String str;
        String str2;
        boolean z3;
        C0170q4 c0170q4;
        C0250y4 c0250y4;
        c0038d3.getClass();
        if (continuation instanceof C0221v5) {
            c0221v5 = (C0221v5) continuation;
            int i3 = c0221v5.f1209u;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0221v5.f1209u = i3 - Integer.MIN_VALUE;
            } else {
                c0221v5 = new C0221v5(c0038d3, continuation);
            }
        } else {
            c0221v5 = new C0221v5(c0038d3, continuation);
        }
        Object obj = c0221v5.f1207s;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0221v5.f1209u;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            c0170q4Mo77b = c0038d3.f261d.mo77b();
            if (c0170q4Mo77b != null) {
                c0160p4 = c0038d3.f265i;
                String str3 = c0170q4Mo77b.f926b;
                String sessionId = ((SessionIdResponseBody) FlowKt.m159099c(c0038d3.f279w).getValue()).getSessionId();
                C0142n6 c0142n6 = c0038d3.f268l;
                paymentToolInfo2 = paymentToolInfo;
                c0221v5.f1200l = paymentToolInfo2;
                c0221v5.f1201m = c0170q4Mo77b;
                c0221v5.f1202n = c0170q4Mo77b;
                c0221v5.f1203o = sessionId;
                c0221v5.f1204p = str3;
                c0221v5.f1205q = c0160p4;
                c0221v5.f1206r = z2;
                c0221v5.f1209u = 1;
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                c0142n6.getClass();
                Object objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, new C0132m6(c0142n6, null), c0221v5);
                if (objM158288g == objF) {
                    return objF;
                }
                str = str3;
                str2 = sessionId;
                z3 = z2;
                obj = objM158288g;
                c0170q4 = c0170q4Mo77b;
                c0250y4 = new C0250y4(str, new PaymentTokenWithPurchaseRequestBody(str2, (String) obj, paymentToolInfo2.getPaymentId(), c0170q4Mo77b.f927c, c0170q4Mo77b.f928d, z3));
                c0221v5.f1200l = c0170q4;
                c0221v5.f1201m = null;
                c0221v5.f1202n = null;
                c0221v5.f1203o = null;
                c0221v5.f1204p = null;
                c0221v5.f1205q = null;
                c0221v5.f1209u = 2;
                if (AbstractC0120l4.m113b(c0160p4, c0250y4, false, c0221v5, 6) == objF) {
                    return objF;
                }
            }
        } else if (i4 == 1) {
            boolean z4 = c0221v5.f1206r;
            c0160p4 = c0221v5.f1205q;
            str = c0221v5.f1204p;
            String str4 = c0221v5.f1203o;
            c0170q4Mo77b = c0221v5.f1202n;
            C0170q4 c0170q5 = c0221v5.f1201m;
            PaymentToolInfo paymentToolInfo3 = (PaymentToolInfo) c0221v5.f1200l;
            ResultKt.m150695b(obj);
            z3 = z4;
            str2 = str4;
            c0170q4 = c0170q5;
            paymentToolInfo2 = paymentToolInfo3;
            c0250y4 = new C0250y4(str, new PaymentTokenWithPurchaseRequestBody(str2, (String) obj, paymentToolInfo2.getPaymentId(), c0170q4Mo77b.f927c, c0170q4Mo77b.f928d, z3));
            c0221v5.f1200l = c0170q4;
            c0221v5.f1201m = null;
            c0221v5.f1202n = null;
            c0221v5.f1203o = null;
            c0221v5.f1204p = null;
            c0221v5.f1205q = null;
            c0221v5.f1209u = 2;
            if (AbstractC0120l4.m113b(c0160p4, c0250y4, false, c0221v5, 6) == objF) {
                return objF;
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m37j(Continuation continuation) {
        c cVar;
        C0070g4 c0070g4;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f289o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f289o = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f287m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f289o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C0070g4 c0070g4Mo71a = this.f261d.mo71a();
            if (c0070g4Mo71a != null) {
                C0191s5 c0191s5 = this.f262f;
                C0041d6 c0041d6 = new C0041d6(c0070g4Mo71a.f437b, new SessionIdWithOrderIdRequestBody(SPayButton.SDK_REDIRECT_URI, c0070g4Mo71a.f438c, c0070g4Mo71a.f439d));
                cVar.f286l = c0070g4Mo71a;
                cVar.f289o = 1;
                if (AbstractC0120l4.m113b(c0191s5, c0041d6, false, cVar, 6) == objF) {
                    return objF;
                }
                c0070g4 = c0070g4Mo71a;
            }
            throw new IllegalStateException("Merchant Data is null");
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0070g4 = cVar.f286l;
        ResultKt.m150695b(obj);
        if (c0070g4 != null) {
            return Unit.f175455a;
        }
        throw new IllegalStateException("Merchant Data is null");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m38n(Continuation continuation) {
        d dVar;
        C0170q4 c0170q4;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f293o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f293o = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f291m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f293o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C0170q4 c0170q4Mo77b = this.f261d.mo77b();
            if (c0170q4Mo77b != null) {
                C0262z6 c0262z6 = this.f263g;
                C0103j7 c0103j7 = new C0103j7(c0170q4Mo77b.f926b, new SessionIdWithPurchaseRequestBody(SPayButton.SDK_REDIRECT_URI, c0170q4Mo77b.f927c, c0170q4Mo77b.f928d));
                dVar.f290l = c0170q4Mo77b;
                dVar.f293o = 1;
                if (AbstractC0120l4.m113b(c0262z6, c0103j7, false, dVar, 6) == objF) {
                    return objF;
                }
                c0170q4 = c0170q4Mo77b;
            }
            throw new IllegalStateException("Merchant Data is null");
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0170q4 = dVar.f290l;
        ResultKt.m150695b(obj);
        if (c0170q4 != null) {
            return Unit.f175455a;
        }
        throw new IllegalStateException("Merchant Data is null");
    }
}

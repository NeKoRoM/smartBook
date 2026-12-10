package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27010f;
import ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata.ConfirmationDataResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.confirmationdata.ConfirmationDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.paymentdetails.PaymentDetailsResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.sberpay.SberPayApiKeyResponse;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.Config;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27414t0;
import ru.yoomoney.sdk.kassa.payments.model.SberPayParticipants;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27398g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.v */
/* JADX INFO: loaded from: classes13.dex */
public final class C27065v implements InterfaceC27064u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC27004c f191891a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27010f f191892b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27026e f191893c;

    /* JADX INFO: renamed from: d */
    public boolean f191894d;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.v$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationInteractorImpl", m151441f = "SberPayConfirmationInteractor.kt", m151442l = {98, 99}, m151443m = "handleFail")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27065v f191895l;

        /* JADX INFO: renamed from: m */
        public String f191896m;

        /* JADX INFO: renamed from: n */
        public String f191897n;

        /* JADX INFO: renamed from: o */
        public /* synthetic */ Object f191898o;

        /* JADX INFO: renamed from: q */
        public int f191900q;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191898o = obj;
            this.f191900q |= Integer.MIN_VALUE;
            return C27065v.this.m166936a(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.v$b */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationInteractorImpl", m151441f = "SberPayConfirmationInteractor.kt", m151442l = {49, IronSourceConstants.REGISTER_TRIGGER_FAIL, 58, C13864o6.f102389f, IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, 80, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "loadSberPayInfo")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27065v f191901l;

        /* JADX INFO: renamed from: m */
        public String f191902m;

        /* JADX INFO: renamed from: n */
        public String f191903n;

        /* JADX INFO: renamed from: o */
        public ConfirmationDataResponse.SberPayConfirmationDataResponse f191904o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f191905p;

        /* JADX INFO: renamed from: r */
        public int f191907r;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f191905p = obj;
            this.f191907r |= Integer.MIN_VALUE;
            return C27065v.this.mo166934b(null, null, this);
        }
    }

    public C27065v(InterfaceC27004c paymentsApi, InterfaceC27010f sberPayApi, InterfaceC27026e configRepository) {
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(sberPayApi, "sberPayApi");
        Intrinsics.m151744j(configRepository, "configRepository");
        this.f191891a = paymentsApi;
        this.f191892b = sberPayApi;
        this.f191893c = configRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m166936a(Throwable th, String str, String str2, Continuation continuation) {
        a aVar;
        C27065v c27065v;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f191900q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f191900q = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objMo166934b = aVar.f191898o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f191900q;
        if (i4 != 0) {
            if (i4 == 1) {
                str2 = aVar.f191897n;
                str = aVar.f191896m;
                c27065v = aVar.f191895l;
                ResultKt.m150695b(objMo166934b);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objMo166934b);
            }
        }
        ResultKt.m150695b(objMo166934b);
        if (th instanceof C27368b) {
            C27368b c27368b = (C27368b) th;
            if (c27368b.mo167029a().f192770e != null) {
                Integer num = c27368b.mo167029a().f192770e;
                if (num == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                long jIntValue = num.intValue();
                aVar.f191895l = this;
                aVar.f191896m = str;
                aVar.f191897n = str2;
                aVar.f191900q = 1;
                if (DelayKt.m158438b(jIntValue, aVar) == objF) {
                    return objF;
                }
                c27065v = this;
            }
        }
        return new AbstractC27056m.c(th);
        aVar.f191895l = null;
        aVar.f191896m = null;
        aVar.f191897n = null;
        aVar.f191900q = 2;
        objMo166934b = c27065v.mo166934b(str, str2, aVar);
        return objMo166934b == objF ? objF : objMo166934b;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.InterfaceC27064u
    /* JADX INFO: renamed from: a */
    public final void mo166933a() {
        this.f191894d = false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x011f  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0153  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x017a A[PHI: r11
      0x017a: PHI (r11v40 java.lang.Object) = (r11v35 java.lang.Object), (r11v1 java.lang.Object) binds: [B:69:0x0177, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x017b  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x018d A[PHI: r11
      0x018d: PHI (r11v33 java.lang.Object) = (r11v25 java.lang.Object), (r11v1 java.lang.Object) binds: [B:73:0x018a, B:14:0x0045] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x019d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x019e A[PHI: r11
      0x019e: PHI (r11v23 java.lang.Object) = (r11v17 java.lang.Object), (r11v1 java.lang.Object) binds: [B:77:0x019b, B:16:0x005d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01af A[PHI: r11
      0x01af: PHI (r11v14 java.lang.Object) = (r11v6 java.lang.Object), (r11v1 java.lang.Object) binds: [B:81:0x01ac, B:18:0x0073] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.InterfaceC27064u
    /* JADX INFO: renamed from: b */
    public final Object mo166934b(String str, String shopId, Continuation continuation) {
        b bVar;
        Object objMo166925a;
        C27065v c27065v;
        Throwable thM150688e;
        SberPayParticipants sberPayParticipants;
        Object objM166912f;
        String str2;
        String str3;
        Throwable thM150688e2;
        ConfirmationDetailsResponse confirmationDetailsResponse;
        ConfirmationDataResponse.SberPayConfirmationDataResponse sberPayConfirmationDataResponse;
        Object objM166907a;
        String str4;
        ConfirmationDataResponse.SberPayConfirmationDataResponse sberPayConfirmationDataResponse2;
        C27065v c27065v2;
        String str5;
        Throwable thM150688e3;
        Object objM166923a;
        Throwable thM150688e4;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f191907r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f191907r = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM166936a = bVar.f191905p;
        Object objF = IntrinsicsKt.m151432f();
        boolean z2 = true;
        switch (bVar.f191907r) {
            case 0:
                ResultKt.m150695b(objM166936a);
                InterfaceC27026e interfaceC27026e = this.f191893c;
                bVar.f191901l = this;
                bVar.f191902m = str;
                bVar.f191903n = shopId;
                bVar.f191907r = 1;
                objMo166925a = interfaceC27026e.mo166925a(bVar);
                if (objMo166925a == objF) {
                    return objF;
                }
                c27065v = this;
                thM150688e = Result.m150688e(objMo166925a);
                if (thM150688e == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191907r = 2;
                    objM166936a = c27065v.m166936a(thM150688e, str, shopId, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                sberPayParticipants = ((Config) objMo166925a).getSberPayParticipants();
                Intrinsics.m151744j(shopId, "shopId");
                if ((sberPayParticipants != null || !sberPayParticipants.isOnlyForParticipants() || !sberPayParticipants.getIds().contains(shopId)) && (sberPayParticipants == null || sberPayParticipants.isOnlyForParticipants())) {
                }
                c27065v.f191894d = z2;
                if (!z2) {
                    return AbstractC27056m.e.f191864a;
                }
                InterfaceC27004c interfaceC27004c = c27065v.f191891a;
                bVar.f191901l = c27065v;
                bVar.f191902m = str;
                bVar.f191903n = shopId;
                bVar.f191907r = 3;
                objM166912f = interfaceC27004c.m166912f(str, bVar);
                if (objM166912f == objF) {
                    return objF;
                }
                String str6 = shopId;
                str2 = str;
                str3 = str6;
                thM150688e2 = Result.m150688e(objM166912f);
                if (thM150688e2 != null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191907r = 4;
                    objM166936a = c27065v.m166936a(thM150688e2, str2, str3, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                confirmationDetailsResponse = (ConfirmationDetailsResponse) objM166912f;
                if (!(confirmationDetailsResponse.getConfirmationData() instanceof ConfirmationDataResponse.SberPayConfirmationDataResponse)) {
                    return new AbstractC27056m.c(new ClassCastException());
                }
                sberPayConfirmationDataResponse = (ConfirmationDataResponse.SberPayConfirmationDataResponse) confirmationDetailsResponse.getConfirmationData();
                InterfaceC27004c interfaceC27004c2 = c27065v.f191891a;
                String paymentId = confirmationDetailsResponse.getPaymentId();
                bVar.f191901l = c27065v;
                bVar.f191902m = str2;
                bVar.f191903n = str3;
                bVar.f191904o = sberPayConfirmationDataResponse;
                bVar.f191907r = 5;
                objM166907a = interfaceC27004c2.m166907a(paymentId, bVar);
                if (objM166907a == objF) {
                    return objF;
                }
                String str7 = str2;
                str4 = str3;
                sberPayConfirmationDataResponse2 = sberPayConfirmationDataResponse;
                c27065v2 = c27065v;
                str5 = str7;
                thM150688e3 = Result.m150688e(objM166907a);
                if (thM150688e3 == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191904o = null;
                    bVar.f191907r = 6;
                    objM166936a = c27065v2.m166936a(thM150688e3, str5, str4, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                if (C27398g.m167039a((PaymentDetailsResponse) objM166907a).f192814c == EnumC27414t0.FINISHED) {
                    return AbstractC27056m.a.f191858a;
                }
                InterfaceC27010f interfaceC27010f = c27065v2.f191892b;
                bVar.f191901l = c27065v2;
                bVar.f191902m = str5;
                bVar.f191903n = str4;
                bVar.f191904o = sberPayConfirmationDataResponse2;
                bVar.f191907r = 7;
                objM166923a = interfaceC27010f.m166923a(bVar);
                if (objM166923a == objF) {
                    return objF;
                }
                thM150688e4 = Result.m150688e(objM166923a);
                if (thM150688e4 == null) {
                    return new AbstractC27056m.d(((SberPayApiKeyResponse) objM166923a).getKey(), sberPayConfirmationDataResponse2.getMerchantLogin(), sberPayConfirmationDataResponse2.getOrderId());
                }
                bVar.f191901l = null;
                bVar.f191902m = null;
                bVar.f191903n = null;
                bVar.f191904o = null;
                bVar.f191907r = 8;
                objM166936a = c27065v2.m166936a(thM150688e4, str5, str4, bVar);
                if (objM166936a == objF) {
                    return objF;
                }
                return objM166936a;
            case 1:
                shopId = bVar.f191903n;
                str = bVar.f191902m;
                c27065v = bVar.f191901l;
                ResultKt.m150695b(objM166936a);
                objMo166925a = ((Result) objM166936a).getValue();
                thM150688e = Result.m150688e(objMo166925a);
                if (thM150688e == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191907r = 2;
                    objM166936a = c27065v.m166936a(thM150688e, str, shopId, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                sberPayParticipants = ((Config) objMo166925a).getSberPayParticipants();
                Intrinsics.m151744j(shopId, "shopId");
                z2 = sberPayParticipants != null ? false : false;
                c27065v.f191894d = z2;
                if (!z2) {
                    return AbstractC27056m.e.f191864a;
                }
                InterfaceC27004c interfaceC27004c3 = c27065v.f191891a;
                bVar.f191901l = c27065v;
                bVar.f191902m = str;
                bVar.f191903n = shopId;
                bVar.f191907r = 3;
                objM166912f = interfaceC27004c3.m166912f(str, bVar);
                if (objM166912f == objF) {
                    return objF;
                }
                String str8 = shopId;
                str2 = str;
                str3 = str8;
                thM150688e2 = Result.m150688e(objM166912f);
                if (thM150688e2 != null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191907r = 4;
                    objM166936a = c27065v.m166936a(thM150688e2, str2, str3, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                confirmationDetailsResponse = (ConfirmationDetailsResponse) objM166912f;
                if (!(confirmationDetailsResponse.getConfirmationData() instanceof ConfirmationDataResponse.SberPayConfirmationDataResponse)) {
                    return new AbstractC27056m.c(new ClassCastException());
                }
                sberPayConfirmationDataResponse = (ConfirmationDataResponse.SberPayConfirmationDataResponse) confirmationDetailsResponse.getConfirmationData();
                InterfaceC27004c interfaceC27004c4 = c27065v.f191891a;
                String paymentId2 = confirmationDetailsResponse.getPaymentId();
                bVar.f191901l = c27065v;
                bVar.f191902m = str2;
                bVar.f191903n = str3;
                bVar.f191904o = sberPayConfirmationDataResponse;
                bVar.f191907r = 5;
                objM166907a = interfaceC27004c4.m166907a(paymentId2, bVar);
                if (objM166907a == objF) {
                    return objF;
                }
                String str9 = str2;
                str4 = str3;
                sberPayConfirmationDataResponse2 = sberPayConfirmationDataResponse;
                c27065v2 = c27065v;
                str5 = str9;
                thM150688e3 = Result.m150688e(objM166907a);
                if (thM150688e3 == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191904o = null;
                    bVar.f191907r = 6;
                    objM166936a = c27065v2.m166936a(thM150688e3, str5, str4, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                if (C27398g.m167039a((PaymentDetailsResponse) objM166907a).f192814c == EnumC27414t0.FINISHED) {
                    return AbstractC27056m.a.f191858a;
                }
                InterfaceC27010f interfaceC27010f2 = c27065v2.f191892b;
                bVar.f191901l = c27065v2;
                bVar.f191902m = str5;
                bVar.f191903n = str4;
                bVar.f191904o = sberPayConfirmationDataResponse2;
                bVar.f191907r = 7;
                objM166923a = interfaceC27010f2.m166923a(bVar);
                if (objM166923a == objF) {
                    return objF;
                }
                thM150688e4 = Result.m150688e(objM166923a);
                if (thM150688e4 == null) {
                    return new AbstractC27056m.d(((SberPayApiKeyResponse) objM166923a).getKey(), sberPayConfirmationDataResponse2.getMerchantLogin(), sberPayConfirmationDataResponse2.getOrderId());
                }
                bVar.f191901l = null;
                bVar.f191902m = null;
                bVar.f191903n = null;
                bVar.f191904o = null;
                bVar.f191907r = 8;
                objM166936a = c27065v2.m166936a(thM150688e4, str5, str4, bVar);
                if (objM166936a == objF) {
                    return objF;
                }
                return objM166936a;
            case 2:
                ResultKt.m150695b(objM166936a);
                return objM166936a;
            case 3:
                str3 = bVar.f191903n;
                str2 = bVar.f191902m;
                c27065v = bVar.f191901l;
                ResultKt.m150695b(objM166936a);
                objM166912f = ((Result) objM166936a).getValue();
                thM150688e2 = Result.m150688e(objM166912f);
                if (thM150688e2 != null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191907r = 4;
                    objM166936a = c27065v.m166936a(thM150688e2, str2, str3, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                confirmationDetailsResponse = (ConfirmationDetailsResponse) objM166912f;
                if (!(confirmationDetailsResponse.getConfirmationData() instanceof ConfirmationDataResponse.SberPayConfirmationDataResponse)) {
                    return new AbstractC27056m.c(new ClassCastException());
                }
                sberPayConfirmationDataResponse = (ConfirmationDataResponse.SberPayConfirmationDataResponse) confirmationDetailsResponse.getConfirmationData();
                InterfaceC27004c interfaceC27004c5 = c27065v.f191891a;
                String paymentId3 = confirmationDetailsResponse.getPaymentId();
                bVar.f191901l = c27065v;
                bVar.f191902m = str2;
                bVar.f191903n = str3;
                bVar.f191904o = sberPayConfirmationDataResponse;
                bVar.f191907r = 5;
                objM166907a = interfaceC27004c5.m166907a(paymentId3, bVar);
                if (objM166907a == objF) {
                    return objF;
                }
                String str10 = str2;
                str4 = str3;
                sberPayConfirmationDataResponse2 = sberPayConfirmationDataResponse;
                c27065v2 = c27065v;
                str5 = str10;
                thM150688e3 = Result.m150688e(objM166907a);
                if (thM150688e3 == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191904o = null;
                    bVar.f191907r = 6;
                    objM166936a = c27065v2.m166936a(thM150688e3, str5, str4, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                if (C27398g.m167039a((PaymentDetailsResponse) objM166907a).f192814c == EnumC27414t0.FINISHED) {
                    return AbstractC27056m.a.f191858a;
                }
                InterfaceC27010f interfaceC27010f3 = c27065v2.f191892b;
                bVar.f191901l = c27065v2;
                bVar.f191902m = str5;
                bVar.f191903n = str4;
                bVar.f191904o = sberPayConfirmationDataResponse2;
                bVar.f191907r = 7;
                objM166923a = interfaceC27010f3.m166923a(bVar);
                if (objM166923a == objF) {
                    return objF;
                }
                thM150688e4 = Result.m150688e(objM166923a);
                if (thM150688e4 == null) {
                    return new AbstractC27056m.d(((SberPayApiKeyResponse) objM166923a).getKey(), sberPayConfirmationDataResponse2.getMerchantLogin(), sberPayConfirmationDataResponse2.getOrderId());
                }
                bVar.f191901l = null;
                bVar.f191902m = null;
                bVar.f191903n = null;
                bVar.f191904o = null;
                bVar.f191907r = 8;
                objM166936a = c27065v2.m166936a(thM150688e4, str5, str4, bVar);
                if (objM166936a == objF) {
                    return objF;
                }
                return objM166936a;
            case 4:
                ResultKt.m150695b(objM166936a);
                return objM166936a;
            case 5:
                sberPayConfirmationDataResponse2 = bVar.f191904o;
                str4 = bVar.f191903n;
                str5 = bVar.f191902m;
                c27065v2 = bVar.f191901l;
                ResultKt.m150695b(objM166936a);
                objM166907a = ((Result) objM166936a).getValue();
                thM150688e3 = Result.m150688e(objM166907a);
                if (thM150688e3 == null) {
                    bVar.f191901l = null;
                    bVar.f191902m = null;
                    bVar.f191903n = null;
                    bVar.f191904o = null;
                    bVar.f191907r = 6;
                    objM166936a = c27065v2.m166936a(thM150688e3, str5, str4, bVar);
                    if (objM166936a == objF) {
                        return objF;
                    }
                    return objM166936a;
                }
                if (C27398g.m167039a((PaymentDetailsResponse) objM166907a).f192814c == EnumC27414t0.FINISHED) {
                    return AbstractC27056m.a.f191858a;
                }
                InterfaceC27010f interfaceC27010f4 = c27065v2.f191892b;
                bVar.f191901l = c27065v2;
                bVar.f191902m = str5;
                bVar.f191903n = str4;
                bVar.f191904o = sberPayConfirmationDataResponse2;
                bVar.f191907r = 7;
                objM166923a = interfaceC27010f4.m166923a(bVar);
                if (objM166923a == objF) {
                    return objF;
                }
                thM150688e4 = Result.m150688e(objM166923a);
                if (thM150688e4 == null) {
                    return new AbstractC27056m.d(((SberPayApiKeyResponse) objM166923a).getKey(), sberPayConfirmationDataResponse2.getMerchantLogin(), sberPayConfirmationDataResponse2.getOrderId());
                }
                bVar.f191901l = null;
                bVar.f191902m = null;
                bVar.f191903n = null;
                bVar.f191904o = null;
                bVar.f191907r = 8;
                objM166936a = c27065v2.m166936a(thM150688e4, str5, str4, bVar);
                if (objM166936a == objF) {
                    return objF;
                }
                return objM166936a;
            case 6:
                ResultKt.m150695b(objM166936a);
                return objM166936a;
            case 7:
                sberPayConfirmationDataResponse2 = bVar.f191904o;
                str4 = bVar.f191903n;
                str5 = bVar.f191902m;
                c27065v2 = bVar.f191901l;
                ResultKt.m150695b(objM166936a);
                objM166923a = ((Result) objM166936a).getValue();
                thM150688e4 = Result.m150688e(objM166923a);
                if (thM150688e4 == null) {
                    return new AbstractC27056m.d(((SberPayApiKeyResponse) objM166923a).getKey(), sberPayConfirmationDataResponse2.getMerchantLogin(), sberPayConfirmationDataResponse2.getOrderId());
                }
                bVar.f191901l = null;
                bVar.f191902m = null;
                bVar.f191903n = null;
                bVar.f191904o = null;
                bVar.f191907r = 8;
                objM166936a = c27065v2.m166936a(thM150688e4, str5, str4, bVar);
                if (objM166936a == objF) {
                    return objF;
                }
                return objM166936a;
            case 8:
                ResultKt.m150695b(objM166936a);
                return objM166936a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.InterfaceC27064u
    /* JADX INFO: renamed from: b */
    public final boolean mo166935b() {
        return this.f191894d;
    }
}

package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.InstrumentType;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.PaymentMethodTypeNetwork;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.CardRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ConfirmationRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataBankCardRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataGooglePayRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataSBPRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataSberbankRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataYooMoneyLinkedBankCardRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.PaymentMethodDataYooMoneyWalletRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.ProfilingDataResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentInstrumentId;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentMethodData;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensRequestPaymentMethodId;
import ru.yoomoney.sdk.kassa.payments.api.model.tokens.TokensResponse;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27375e0;
import ru.yoomoney.sdk.kassa.payments.model.C27377f0;
import ru.yoomoney.sdk.kassa.payments.model.C27389l0;
import ru.yoomoney.sdk.kassa.payments.model.C27391m0;
import ru.yoomoney.sdk.kassa.payments.model.C27402n0;
import ru.yoomoney.sdk.kassa.payments.model.C27409r;
import ru.yoomoney.sdk.kassa.payments.model.C27411s;
import ru.yoomoney.sdk.kassa.payments.model.C27415u;
import ru.yoomoney.sdk.kassa.payments.model.C27416u0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27400i;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C27519a implements InterfaceC27525g {

    /* JADX INFO: renamed from: a */
    public final C27729a f193122a;

    /* JADX INFO: renamed from: b */
    public final YooProfiler f193123b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27004c f193124c;

    /* JADX INFO: renamed from: d */
    public final String f193125d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC27561g1 f193126e;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.a$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.ApiV3TokenizeRepository", m151441f = "ApiV3TokenizeRepository.kt", m151442l = {75}, m151443m = "getToken")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27519a f193127l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193128m;

        /* JADX INFO: renamed from: o */
        public int f193130o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193128m = obj;
            this.f193130o |= Integer.MIN_VALUE;
            return C27519a.this.mo167076c(null, null, null, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.a$b */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.ApiV3TokenizeRepository", m151441f = "ApiV3TokenizeRepository.kt", m151442l = {104}, m151443m = "getToken")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27519a f193131l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193132m;

        /* JADX INFO: renamed from: o */
        public int f193134o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193132m = obj;
            this.f193134o |= Integer.MIN_VALUE;
            return C27519a.this.mo167075b(null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.a$c */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.tokenize.ApiV3TokenizeRepository", m151441f = "ApiV3TokenizeRepository.kt", m151442l = {133}, m151443m = "getToken")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27519a f193135l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193136m;

        /* JADX INFO: renamed from: o */
        public int f193138o;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193136m = obj;
            this.f193138o |= Integer.MIN_VALUE;
            return C27519a.this.mo167074a(null, null, null, false, null, null, this);
        }
    }

    public C27519a(C27729a profilingSessionIdStorage, YooProfiler profiler, InterfaceC27004c paymentsApi, String str, InterfaceC27561g1 paymentAuthTokenRepository) {
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        this.f193122a = profilingSessionIdStorage;
        this.f193123b = profiler;
        this.f193124c = paymentsApi;
        this.f193125d = str;
        this.f193126e = paymentAuthTokenRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: a */
    public final Object mo167074a(AbstractC27367a0 abstractC27367a0, C27421y c27421y, Amount amount, boolean z2, String str, AbstractC27384j abstractC27384j, Continuation continuation) {
        c cVar;
        String strConcat;
        Object objM166914h;
        C27519a c27519a;
        Object aVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f193138o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f193138o = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f193136m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f193138o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String strM167077d = m167077d(abstractC27367a0);
            String strMo167095f = this.f193126e.mo167095f();
            Intrinsics.m151744j(amount, "<this>");
            String string = amount.getValue().toString();
            Intrinsics.m151743i(string, "value.toString()");
            TokensRequestPaymentInstrumentId tokensRequestPaymentInstrumentId = new TokensRequestPaymentInstrumentId(new ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount(string, amount.getCurrency()), strM167077d, C27400i.m167040a(abstractC27384j), Boxing.m151433a(z2), c27421y.f192815b, str);
            InterfaceC27004c interfaceC27004c = this.f193124c;
            if (strMo167095f != null) {
                Intrinsics.m151744j(strMo167095f, "<this>");
                strConcat = "Bearer ".concat(strMo167095f);
            } else {
                strConcat = null;
            }
            cVar.f193135l = this;
            cVar.f193138o = 1;
            objM166914h = interfaceC27004c.m166914h(strConcat, tokensRequestPaymentInstrumentId, cVar);
            if (objM166914h == objF) {
                return objF;
            }
            c27519a = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27519a = cVar.f193135l;
            ResultKt.m150695b(obj);
            objM166914h = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166914h);
        if (thM150688e == null) {
            TokensResponse tokensResponse = (TokensResponse) objM166914h;
            c27519a.getClass();
            Intrinsics.m151744j(tokensResponse, "<this>");
            String paymentToken = tokensResponse.getPaymentToken();
            ProfilingDataResponse profilingData = tokensResponse.getProfilingData();
            aVar = new AbstractC27387k0.b(new C27375e0(paymentToken, new C27377f0(profilingData != null ? profilingData.getPublicCardId() : null)));
        } else {
            aVar = new AbstractC27387k0.a(thM150688e);
        }
        c27519a.f193122a.f193783a = null;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: b */
    public final Object mo167075b(Amount amount, AbstractC27367a0 abstractC27367a0, boolean z2, AbstractC27384j abstractC27384j, String str, String str2, Continuation continuation) {
        b bVar;
        String strConcat;
        Object objM166909c;
        C27519a c27519a;
        Object aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193134o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193134o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f193132m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f193134o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String strM167077d = m167077d(abstractC27367a0);
            String strMo167095f = this.f193126e.mo167095f();
            Intrinsics.m151744j(amount, "<this>");
            String string = amount.getValue().toString();
            Intrinsics.m151743i(string, "value.toString()");
            TokensRequestPaymentMethodId tokensRequestPaymentMethodId = new TokensRequestPaymentMethodId(new ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount(string, amount.getCurrency()), strM167077d, C27400i.m167040a(abstractC27384j), Boxing.m151433a(z2), str, str2);
            InterfaceC27004c interfaceC27004c = this.f193124c;
            if (strMo167095f != null) {
                Intrinsics.m151744j(strMo167095f, "<this>");
                strConcat = "Bearer ".concat(strMo167095f);
            } else {
                strConcat = null;
            }
            bVar.f193131l = this;
            bVar.f193134o = 1;
            objM166909c = interfaceC27004c.m166909c(strConcat, tokensRequestPaymentMethodId, bVar);
            if (objM166909c == objF) {
                return objF;
            }
            c27519a = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27519a = bVar.f193131l;
            ResultKt.m150695b(obj);
            objM166909c = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166909c);
        if (thM150688e == null) {
            TokensResponse tokensResponse = (TokensResponse) objM166909c;
            c27519a.getClass();
            Intrinsics.m151744j(tokensResponse, "<this>");
            String paymentToken = tokensResponse.getPaymentToken();
            ProfilingDataResponse profilingData = tokensResponse.getProfilingData();
            aVar = new AbstractC27387k0.b(new C27375e0(paymentToken, new C27377f0(profilingData != null ? profilingData.getPublicCardId() : null)));
        } else {
            aVar = new AbstractC27387k0.a(thM150688e);
        }
        c27519a.f193122a.f193783a = null;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:57:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g
    /* JADX INFO: renamed from: c */
    public final Object mo167076c(Amount amount, AbstractC27367a0 paymentOption, AbstractC27369b0 abstractC27369b0, boolean z2, boolean z3, AbstractC27384j abstractC27384j, Continuation continuation) {
        a aVar;
        Object obj;
        PaymentMethodDataRequest paymentMethodDataGooglePayRequest;
        PaymentMethodDataRequest paymentMethodDataSberbankRequest;
        PaymentMethodDataRequest paymentMethodDataSBPRequest;
        PaymentMethodDataRequest paymentMethodDataRequest;
        boolean z4;
        Boolean boolM151433a;
        String str;
        String strConcat;
        Object objM166913g;
        Object obj2;
        C27519a c27519a;
        Object aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f193130o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f193130o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj3 = aVar.f193128m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f193130o;
        if (i4 == 0) {
            ResultKt.m150695b(obj3);
            String strM167077d = m167077d(paymentOption);
            String strMo167095f = this.f193126e.mo167095f();
            Intrinsics.m151744j(amount, "<this>");
            String string = amount.getValue().toString();
            Intrinsics.m151743i(string, "value.toString()");
            ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount amount2 = new ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount(string, amount.getCurrency());
            ConfirmationRequest confirmationRequestM167040a = C27400i.m167040a(abstractC27384j);
            Intrinsics.m151744j(abstractC27369b0, "<this>");
            Intrinsics.m151744j(paymentOption, "paymentOption");
            if (abstractC27369b0 instanceof C27415u) {
                C27415u c27415u = (C27415u) abstractC27369b0;
                obj = objF;
                paymentMethodDataSberbankRequest = new PaymentMethodDataBankCardRequest(PaymentMethodTypeNetwork.BANK_CARD, new CardRequest(c27415u.f192807b, c27415u.f192809d, c27415u.f192808c, c27415u.f192810f, null));
            } else {
                obj = objF;
                if (abstractC27369b0 instanceof C27416u0) {
                    paymentMethodDataSBPRequest = new PaymentMethodDataYooMoneyWalletRequest(PaymentMethodTypeNetwork.YOO_MONEY, InstrumentType.WALLET);
                } else {
                    if (abstractC27369b0 instanceof C27411s) {
                        paymentMethodDataGooglePayRequest = new PaymentMethodDataYooMoneyLinkedBankCardRequest(((LinkedCard) paymentOption).getCardId(), PaymentMethodTypeNetwork.YOO_MONEY, InstrumentType.LINKED_BANK_CARD, ((C27411s) abstractC27369b0).f192801b);
                    } else if (abstractC27369b0 instanceof C27391m0) {
                        paymentMethodDataSBPRequest = new PaymentMethodDataSberbankRequest(PaymentMethodTypeNetwork.SBERBANK, null);
                    } else if (abstractC27369b0 instanceof C27389l0) {
                        paymentMethodDataSBPRequest = new PaymentMethodDataSBPRequest(PaymentMethodTypeNetwork.SBP);
                    } else if (abstractC27369b0 instanceof C27402n0) {
                        PaymentMethodTypeNetwork paymentMethodTypeNetwork = PaymentMethodTypeNetwork.SBERBANK;
                        String str2 = ((C27402n0) abstractC27369b0).f192790b;
                        StringBuilder sb = new StringBuilder();
                        int length = str2.length();
                        for (int i5 = 0; i5 < length; i5++) {
                            char cCharAt = str2.charAt(i5);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        String string2 = sb.toString();
                        Intrinsics.m151743i(string2, "filterTo(StringBuilder(), predicate).toString()");
                        paymentMethodDataSberbankRequest = new PaymentMethodDataSberbankRequest(paymentMethodTypeNetwork, string2);
                    } else {
                        if (!(abstractC27369b0 instanceof C27409r)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        paymentMethodDataGooglePayRequest = new PaymentMethodDataGooglePayRequest(PaymentMethodTypeNetwork.GOOGLE_PAY, ((C27409r) abstractC27369b0).f192798b);
                    }
                    paymentMethodDataRequest = paymentMethodDataGooglePayRequest;
                    z4 = paymentOption instanceof BankCardPaymentOption;
                    if (z4) {
                        boolM151433a = Boxing.m151433a(z3);
                    } else {
                        boolM151433a = null;
                    }
                    if (z4) {
                        str = this.f193125d;
                    } else {
                        str = null;
                    }
                    TokensRequestPaymentMethodData tokensRequestPaymentMethodData = new TokensRequestPaymentMethodData(amount2, strM167077d, confirmationRequestM167040a, Boxing.m151433a(z2), paymentMethodDataRequest, str, boolM151433a);
                    InterfaceC27004c interfaceC27004c = this.f193124c;
                    if (strMo167095f != null) {
                        Intrinsics.m151744j(strMo167095f, "<this>");
                        strConcat = "Bearer ".concat(strMo167095f);
                    } else {
                        strConcat = null;
                    }
                    aVar.f193127l = this;
                    aVar.f193130o = 1;
                    objM166913g = interfaceC27004c.m166913g(strConcat, tokensRequestPaymentMethodData, aVar);
                    obj2 = obj;
                    if (objM166913g == obj2) {
                        return obj2;
                    }
                    c27519a = this;
                }
                paymentMethodDataRequest = paymentMethodDataSBPRequest;
                z4 = paymentOption instanceof BankCardPaymentOption;
                if (z4) {
                    boolM151433a = Boxing.m151433a(z3);
                } else {
                    boolM151433a = null;
                }
                if (z4) {
                    str = this.f193125d;
                } else {
                    str = null;
                }
                TokensRequestPaymentMethodData tokensRequestPaymentMethodData2 = new TokensRequestPaymentMethodData(amount2, strM167077d, confirmationRequestM167040a, Boxing.m151433a(z2), paymentMethodDataRequest, str, boolM151433a);
                InterfaceC27004c interfaceC27004c2 = this.f193124c;
                if (strMo167095f != null) {
                    Intrinsics.m151744j(strMo167095f, "<this>");
                    strConcat = "Bearer ".concat(strMo167095f);
                } else {
                    strConcat = null;
                }
                aVar.f193127l = this;
                aVar.f193130o = 1;
                objM166913g = interfaceC27004c2.m166913g(strConcat, tokensRequestPaymentMethodData2, aVar);
                obj2 = obj;
                if (objM166913g == obj2) {
                    return obj2;
                }
                c27519a = this;
            }
            paymentMethodDataRequest = paymentMethodDataSberbankRequest;
            z4 = paymentOption instanceof BankCardPaymentOption;
            if (z4) {
                boolM151433a = Boxing.m151433a(z3);
            } else {
                boolM151433a = null;
            }
            if (z4) {
                str = this.f193125d;
            } else {
                str = null;
            }
            TokensRequestPaymentMethodData tokensRequestPaymentMethodData3 = new TokensRequestPaymentMethodData(amount2, strM167077d, confirmationRequestM167040a, Boxing.m151433a(z2), paymentMethodDataRequest, str, boolM151433a);
            InterfaceC27004c interfaceC27004c3 = this.f193124c;
            if (strMo167095f != null) {
                Intrinsics.m151744j(strMo167095f, "<this>");
                strConcat = "Bearer ".concat(strMo167095f);
            } else {
                strConcat = null;
            }
            aVar.f193127l = this;
            aVar.f193130o = 1;
            objM166913g = interfaceC27004c3.m166913g(strConcat, tokensRequestPaymentMethodData3, aVar);
            obj2 = obj;
            if (objM166913g == obj2) {
                return obj2;
            }
            c27519a = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27519a = aVar.f193127l;
            ResultKt.m150695b(obj3);
            objM166913g = ((Result) obj3).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166913g);
        if (thM150688e == null) {
            TokensResponse tokensResponse = (TokensResponse) objM166913g;
            c27519a.getClass();
            Intrinsics.m151744j(tokensResponse, "<this>");
            String paymentToken = tokensResponse.getPaymentToken();
            ProfilingDataResponse profilingData = tokensResponse.getProfilingData();
            aVar2 = new AbstractC27387k0.b(new C27375e0(paymentToken, new C27377f0(profilingData != null ? profilingData.getPublicCardId() : null)));
        } else {
            aVar2 = new AbstractC27387k0.a(thM150688e);
        }
        c27519a.f193122a.f193783a = null;
        return aVar2;
    }

    /* JADX INFO: renamed from: d */
    public final String m167077d(AbstractC27367a0 abstractC27367a0) {
        ProfileEventType profileEventType;
        String str;
        boolean z2 = true;
        if (abstractC27367a0 instanceof AbstractC27418v0) {
            str = this.f193122a.f193783a;
            profileEventType = ProfileEventType.LOGIN;
        } else {
            if (abstractC27367a0 instanceof SberBank ? true : abstractC27367a0 instanceof SBP) {
                return "profilingSessionId";
            }
            profileEventType = ProfileEventType.PAYMENT;
            str = null;
        }
        ProfileEventType profileEventType2 = profileEventType;
        if (str != null && str.length() != 0) {
            z2 = false;
        }
        if (!z2) {
            return str;
        }
        YooProfiler.Result resultProfile$default = YooProfiler.DefaultImpls.profile$default(this.f193123b, profileEventType2, null, null, 6, null);
        if (resultProfile$default instanceof YooProfiler.Result.Success) {
            YooProfiler.Result.Success success = (YooProfiler.Result.Success) resultProfile$default;
            this.f193122a.f193783a = success.getSessionId();
            return success.getSessionId();
        }
        if (resultProfile$default instanceof YooProfiler.Result.Fail) {
            return ((YooProfiler.Result.Fail) resultProfile$default).getDescription();
        }
        throw new NoWhenBranchMatchedException();
    }
}

package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import android.os.Build;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27008d;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthCheckRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthCheckResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthContextGetRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthContextGetResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthContextTypesResult;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthPaymentState;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthSessionGenerateRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthSessionGenerateResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthTypeStateResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.AuthTypes;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.PaymentUsageLimit;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueExecuteRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueExecuteResponse;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueInitRequest;
import ru.yoomoney.sdk.kassa.payments.api.model.authpayments.TokenIssueInitResponse;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27387k0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.C27370c;
import ru.yoomoney.sdk.kassa.payments.model.C27390m;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27372d;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27401n;
import ru.yoomoney.sdk.kassa.payments.model.mapper.C27393b;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.yooprofiler.ProfileEventType;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C27530b implements InterfaceC27564h1, InterfaceC27573k1 {

    /* JADX INFO: renamed from: a */
    public final C27729a f193186a;

    /* JADX INFO: renamed from: b */
    public final YooProfiler f193187b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193188c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC27008d f193189d;

    /* JADX INFO: renamed from: e */
    public String f193190e;

    /* JADX INFO: renamed from: f */
    public String f193191f;

    /* JADX INFO: renamed from: g */
    public EnumC27372d f193192g;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f193193a;

        static {
            int[] iArr = new int[EnumC27401n.values().length];
            try {
                iArr[18] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f193193a = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$b */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {97}, m151443m = "authCheck")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193194l;

        /* JADX INFO: renamed from: n */
        public int f193196n;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193194l = obj;
            this.f193196n |= Integer.MIN_VALUE;
            return C27530b.this.m167085d(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$c */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {207}, m151443m = "authSessionGenerate")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193197l;

        /* JADX INFO: renamed from: n */
        public int f193199n;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193197l = obj;
            this.f193199n |= Integer.MIN_VALUE;
            return C27530b.this.m167086e(this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$d */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {190}, m151443m = "getAuthContextGet")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27530b f193200l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193201m;

        /* JADX INFO: renamed from: o */
        public int f193203o;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193201m = obj;
            this.f193203o |= Integer.MIN_VALUE;
            return C27530b.this.m167088g(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$e */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {67, 68}, m151443m = "getPaymentAuthToken")
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27530b f193204l;

        /* JADX INFO: renamed from: m */
        public String f193205m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f193206n;

        /* JADX INFO: renamed from: p */
        public int f193208p;

        public e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193206n = obj;
            this.f193208p |= Integer.MIN_VALUE;
            return C27530b.this.mo167083b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$f */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "getPaymentAuthToken")
    public static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193209l;

        /* JADX INFO: renamed from: n */
        public int f193211n;

        public f(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193209l = obj;
            this.f193211n |= Integer.MIN_VALUE;
            return C27530b.this.m167090i(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$g */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {145, 151}, m151443m = "handleAuthRequired")
    public static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C27530b f193212l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f193213m;

        /* JADX INFO: renamed from: o */
        public int f193215o;

        public g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193213m = obj;
            this.f193215o |= Integer.MIN_VALUE;
            return C27530b.this.m167087f(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b$h */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {105}, m151443m = "tokenIssueExecute")
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f193216l;

        /* JADX INFO: renamed from: n */
        public int f193218n;

        public h(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f193216l = obj;
            this.f193218n |= Integer.MIN_VALUE;
            return C27530b.this.m167091j(null, this);
        }
    }

    public C27530b(C27729a profilingSessionIdStorage, YooProfiler profiler, C27591q1 selectAppropriateAuthType, InterfaceC27008d paymentsAuthApi) {
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(selectAppropriateAuthType, "selectAppropriateAuthType");
        Intrinsics.m151744j(paymentsAuthApi, "paymentsAuthApi");
        this.f193186a = profilingSessionIdStorage;
        this.f193187b = profiler;
        this.f193188c = selectAppropriateAuthType;
        this.f193189d = paymentsAuthApi;
        this.f193192g = EnumC27372d.UNKNOWN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27564h1
    /* JADX INFO: renamed from: a */
    public final Object mo167082a(Continuation continuation, Amount amount, boolean z2) {
        C27533c c27533c;
        C27530b c27530b;
        if (continuation instanceof C27533c) {
            c27533c = (C27533c) continuation;
            int i3 = c27533c.f193228o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c27533c.f193228o = i3 - Integer.MIN_VALUE;
            } else {
                c27533c = new C27533c(this, continuation);
            }
        } else {
            c27533c = new C27533c(this, continuation);
        }
        Object objM167089h = c27533c.f193226m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c27533c.f193228o;
        if (i4 != 0) {
            if (i4 == 1) {
                c27530b = c27533c.f193225l;
                ResultKt.m150695b(objM167089h);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM167089h);
            }
        }
        ResultKt.m150695b(objM167089h);
        this.f193190e = null;
        this.f193191f = null;
        this.f193192g = EnumC27372d.UNKNOWN;
        c27533c.f193225l = this;
        c27533c.f193228o = 1;
        objM167089h = m167089h(c27533c, amount, z2);
        if (objM167089h == objF) {
            return objF;
        }
        c27530b = this;
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objM167089h;
        if (!(abstractC27387k0 instanceof AbstractC27387k0.b)) {
            if (abstractC27387k0 instanceof AbstractC27387k0.a) {
                return abstractC27387k0;
            }
            throw new NoWhenBranchMatchedException();
        }
        c27533c.f193225l = null;
        c27533c.f193228o = 2;
        c27530b.getClass();
        Object obj = ((AbstractC27387k0.b) abstractC27387k0).f192764a;
        AbstractC27556f abstractC27556f = (AbstractC27556f) obj;
        if (abstractC27556f instanceof AbstractC27556f.b) {
            c27530b.f193190e = ((AbstractC27556f.b) obj).f193284a;
            objM167089h = new AbstractC27387k0.b(AbstractC27374e.b.f192724a);
        } else {
            if (!(abstractC27556f instanceof AbstractC27556f.a)) {
                throw new NoWhenBranchMatchedException();
            }
            objM167089h = c27530b.m167087f((AbstractC27556f.a) obj, c27533c);
        }
        return objM167089h == objF ? objF : objM167089h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1
    /* JADX INFO: renamed from: b */
    public final Object mo167083b(AbstractC27388l abstractC27388l, String str, Continuation continuation) {
        e eVar;
        C27530b c27530b;
        String str2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.f193208p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.f193208p = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objM167090i = eVar.f193206n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = eVar.f193208p;
        if (i4 != 0) {
            if (i4 == 1) {
                str2 = eVar.f193205m;
                c27530b = eVar.f193204l;
                ResultKt.m150695b(objM167090i);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM167090i);
            }
            return (AbstractC27387k0) objM167090i;
        }
        ResultKt.m150695b(objM167090i);
        String str3 = this.f193190e;
        if (str3 == null) {
            return new AbstractC27387k0.a(new IllegalStateException());
        }
        eVar.f193204l = this;
        eVar.f193205m = str3;
        eVar.f193208p = 1;
        Object objM167085d = m167085d(str, eVar);
        if (objM167085d == objF) {
            return objF;
        }
        c27530b = this;
        objM167090i = objM167085d;
        str2 = str3;
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objM167090i;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            eVar.f193204l = null;
            eVar.f193205m = null;
            eVar.f193208p = 2;
            objM167090i = c27530b.m167090i(str2, eVar);
            if (objM167090i == objF) {
                return objF;
            }
            return (AbstractC27387k0) objM167090i;
        }
        if (!(abstractC27387k0 instanceof AbstractC27387k0.a)) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27387k0.a aVar = (AbstractC27387k0.a) abstractC27387k0;
        Throwable th = aVar.f192763a;
        if (!(th instanceof C27370c)) {
            return abstractC27387k0;
        }
        if (a.f193193a[((C27370c) th).f192704c.f192766a.ordinal()] != 1) {
            return abstractC27387k0;
        }
        AbstractC27374e abstractC27374e = ((C27370c) aVar.f192763a).f192705d;
        Intrinsics.m151741g(abstractC27374e);
        return new AbstractC27387k0.b(new C27567i1(abstractC27374e));
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1
    /* JADX INFO: renamed from: c */
    public final Object mo167084c(AbstractC27388l abstractC27388l, Continuation continuation) {
        String str = this.f193190e;
        return str == null ? new AbstractC27387k0.a(new IllegalStateException()) : m167090i(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m167085d(String str, Continuation continuation) {
        b bVar;
        AuthTypes authTypes;
        Object objM166919c;
        AbstractC27387k0.a aVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f193196n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f193196n = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f193194l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f193196n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            EnumC27372d enumC27372d = this.f193192g;
            if (enumC27372d == EnumC27372d.UNKNOWN) {
                throw new IllegalStateException("Check failed.");
            }
            String str2 = this.f193191f;
            if (str2 == null) {
                return new AbstractC27387k0.a(new IllegalStateException());
            }
            Intrinsics.m151744j(enumC27372d, "<this>");
            switch (enumC27372d) {
                case SMS:
                    authTypes = AuthTypes.SMS;
                    break;
                case TOTP:
                    authTypes = AuthTypes.TOTP;
                    break;
                case SECURE_PASSWORD:
                    authTypes = AuthTypes.SECURE_PASSWORD;
                    break;
                case EMERGENCY:
                    authTypes = AuthTypes.EMERGENCY;
                    break;
                case PUSH:
                    authTypes = AuthTypes.PUSH;
                    break;
                case OAUTH_TOKEN:
                    authTypes = AuthTypes.OAUTH_TOKEN;
                    break;
                case PUSH_CODE:
                    authTypes = AuthTypes.PUSH_CODE;
                    break;
                case UNKNOWN:
                    authTypes = AuthTypes.UNKNOWN;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            AuthCheckRequest authCheckRequest = new AuthCheckRequest(str2, authTypes, str);
            InterfaceC27008d interfaceC27008d = this.f193189d;
            bVar.f193196n = 1;
            objM166919c = interfaceC27008d.m166919c(authCheckRequest, bVar);
            if (objM166919c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166919c = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166919c);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        AuthCheckResponse authCheckResponse = (AuthCheckResponse) objM166919c;
        Intrinsics.m151744j(authCheckResponse, "<this>");
        if (authCheckResponse.getStatus() == AuthPaymentState.SUCCESS) {
            return new AbstractC27387k0.b(Unit.f175455a);
        }
        if (authCheckResponse.getStatus() == AuthPaymentState.REFUSED && authCheckResponse.getError() != null) {
            C27390m c27390m = new C27390m(C27393b.m167034b(authCheckResponse.getError()), null, 30);
            AuthTypeStateResponse result = authCheckResponse.getResult();
            aVar = new AbstractC27387k0.a(new C27370c(c27390m, result != null ? C27393b.m167033a(result) : null));
        } else {
            if (authCheckResponse.getStatus() != AuthPaymentState.UNKNOWN || authCheckResponse.getError() == null) {
                return new AbstractC27387k0.a(new C27368b());
            }
            aVar = new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(authCheckResponse.getError()), null, 30)));
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m167086e(Continuation continuation) {
        c cVar;
        String str;
        AuthTypes authTypes;
        Object objM166920d;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f193199n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f193199n = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f193197l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f193199n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            EnumC27372d enumC27372d = this.f193192g;
            if (enumC27372d == EnumC27372d.UNKNOWN) {
                enumC27372d = null;
            }
            if (enumC27372d != null && (str = this.f193191f) != null) {
                Intrinsics.m151744j(enumC27372d, "<this>");
                switch (enumC27372d) {
                    case SMS:
                        authTypes = AuthTypes.SMS;
                        break;
                    case TOTP:
                        authTypes = AuthTypes.TOTP;
                        break;
                    case SECURE_PASSWORD:
                        authTypes = AuthTypes.SECURE_PASSWORD;
                        break;
                    case EMERGENCY:
                        authTypes = AuthTypes.EMERGENCY;
                        break;
                    case PUSH:
                        authTypes = AuthTypes.PUSH;
                        break;
                    case OAUTH_TOKEN:
                        authTypes = AuthTypes.OAUTH_TOKEN;
                        break;
                    case PUSH_CODE:
                        authTypes = AuthTypes.PUSH_CODE;
                        break;
                    case UNKNOWN:
                        authTypes = AuthTypes.UNKNOWN;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                AuthSessionGenerateRequest authSessionGenerateRequest = new AuthSessionGenerateRequest(str, authTypes);
                InterfaceC27008d interfaceC27008d = this.f193189d;
                cVar.f193199n = 1;
                objM166920d = interfaceC27008d.m166920d(authSessionGenerateRequest, cVar);
                if (objM166920d == objF) {
                    return objF;
                }
            }
            return new AbstractC27387k0.a(new IllegalStateException());
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        objM166920d = ((Result) obj).getValue();
        Throwable thM150688e = Result.m150688e(objM166920d);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        AuthSessionGenerateResponse authSessionGenerateResponse = (AuthSessionGenerateResponse) objM166920d;
        Intrinsics.m151744j(authSessionGenerateResponse, "<this>");
        if (authSessionGenerateResponse.getStatus() == AuthPaymentState.SUCCESS && authSessionGenerateResponse.getResult() != null) {
            return new AbstractC27387k0.b(C27393b.m167033a(authSessionGenerateResponse.getResult()));
        }
        if (authSessionGenerateResponse.getStatus() != AuthPaymentState.REFUSED || authSessionGenerateResponse.getError() == null) {
            return (authSessionGenerateResponse.getStatus() != AuthPaymentState.UNKNOWN || authSessionGenerateResponse.getError() == null) ? new AbstractC27387k0.a(new C27368b()) : new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(authSessionGenerateResponse.getError()), null, 30)));
        }
        return new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(authSessionGenerateResponse.getError()), null, 30)));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m167087f(AbstractC27556f.a aVar, Continuation continuation) {
        g gVar;
        C27530b c27530b;
        AbstractC27387k0 abstractC27387k0;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i3 = gVar.f193215o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar.f193215o = i3 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objM167088g = gVar.f193213m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = gVar.f193215o;
        if (i4 != 0) {
            if (i4 == 1) {
                c27530b = gVar.f193212l;
                ResultKt.m150695b(objM167088g);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c27530b = gVar.f193212l;
                ResultKt.m150695b(objM167088g);
            }
            abstractC27387k0 = (AbstractC27387k0) objM167088g;
            if (abstractC27387k0 instanceof AbstractC27387k0.b) {
                return abstractC27387k0;
            }
            AbstractC27374e abstractC27374e = (AbstractC27374e) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
            c27530b.f193192g = abstractC27374e.m167030a();
            return new AbstractC27387k0.b(abstractC27374e);
        }
        ResultKt.m150695b(objM167088g);
        this.f193190e = aVar.f193283b;
        String str = aVar.f193282a;
        this.f193191f = str;
        if (str == null) {
            return new AbstractC27387k0.a(new IllegalStateException());
        }
        gVar.f193212l = this;
        gVar.f193215o = 1;
        objM167088g = m167088g(str, gVar);
        if (objM167088g == objF) {
            return objF;
        }
        c27530b = this;
        AbstractC27387k0 abstractC27387k1 = (AbstractC27387k0) objM167088g;
        if (!(abstractC27387k1 instanceof AbstractC27387k0.b)) {
            if (abstractC27387k1 instanceof AbstractC27387k0.a) {
                return abstractC27387k1;
            }
            throw new NoWhenBranchMatchedException();
        }
        c27530b.f193192g = ((AbstractC27374e) ((AbstractC27387k0.b) abstractC27387k1).f192764a).m167030a();
        gVar.f193212l = c27530b;
        gVar.f193215o = 2;
        objM167088g = c27530b.m167086e(gVar);
        if (objM167088g == objF) {
            return objF;
        }
        abstractC27387k0 = (AbstractC27387k0) objM167088g;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            return abstractC27387k0;
        }
        AbstractC27374e abstractC27374e2 = (AbstractC27374e) ((AbstractC27387k0.b) abstractC27387k0).f192764a;
        c27530b.f193192g = abstractC27374e2.m167030a();
        return new AbstractC27387k0.b(abstractC27374e2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m167088g(String str, Continuation continuation) {
        d dVar;
        Object objM166918b;
        C27530b c27530b;
        AbstractC27387k0 aVar;
        AbstractC27387k0 aVar2;
        AbstractC27374e[] abstractC27374eArr;
        EnumC27372d enumC27372d;
        AuthTypes defaultAuthType;
        List<AuthTypeStateResponse> authTypes;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f193203o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f193203o = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f193201m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f193203o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            AuthContextGetRequest authContextGetRequest = new AuthContextGetRequest(str);
            InterfaceC27008d interfaceC27008d = this.f193189d;
            dVar.f193200l = this;
            dVar.f193203o = 1;
            objM166918b = interfaceC27008d.m166918b(authContextGetRequest, dVar);
            if (objM166918b == objF) {
                return objF;
            }
            c27530b = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c27530b = dVar.f193200l;
            ResultKt.m150695b(obj);
            objM166918b = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166918b);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        AuthContextGetResponse authContextGetResponse = (AuthContextGetResponse) objM166918b;
        Intrinsics.m151744j(authContextGetResponse, "<this>");
        if (authContextGetResponse.getStatus() == AuthPaymentState.SUCCESS) {
            AuthContextTypesResult result = authContextGetResponse.getResult();
            if (result == null || (authTypes = result.getAuthTypes()) == null) {
                abstractC27374eArr = new AbstractC27374e[0];
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : authTypes) {
                    if (Intrinsics.m151739e(((AuthTypeStateResponse) obj2).getEnabled(), Boolean.TRUE)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(C27393b.m167033a((AuthTypeStateResponse) it.next()));
                }
                abstractC27374eArr = (AbstractC27374e[]) arrayList2.toArray(new AbstractC27374e[0]);
                if (abstractC27374eArr == null) {
                    abstractC27374eArr = new AbstractC27374e[0];
                }
            }
            AuthContextTypesResult result2 = authContextGetResponse.getResult();
            if (result2 == null || (defaultAuthType = result2.getDefaultAuthType()) == null) {
                enumC27372d = EnumC27372d.UNKNOWN;
            } else {
                Intrinsics.m151744j(defaultAuthType, "<this>");
                switch (C27393b.a.f192772a[defaultAuthType.ordinal()]) {
                    case 1:
                        enumC27372d = EnumC27372d.SMS;
                        break;
                    case 2:
                        enumC27372d = EnumC27372d.EMERGENCY;
                        break;
                    case 3:
                        enumC27372d = EnumC27372d.TOTP;
                        break;
                    case 4:
                        enumC27372d = EnumC27372d.SECURE_PASSWORD;
                        break;
                    case 5:
                        enumC27372d = EnumC27372d.PUSH;
                        break;
                    case 6:
                        enumC27372d = EnumC27372d.OAUTH_TOKEN;
                        break;
                    case 7:
                        enumC27372d = EnumC27372d.PUSH_CODE;
                        break;
                    case 8:
                        enumC27372d = EnumC27372d.UNKNOWN;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            aVar = new AbstractC27387k0.b(new C27553e(enumC27372d, abstractC27374eArr));
        } else {
            if (authContextGetResponse.getStatus() == AuthPaymentState.REFUSED && authContextGetResponse.getError() != null) {
                aVar2 = new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(authContextGetResponse.getError()), null, 30)));
            } else if (authContextGetResponse.getStatus() != AuthPaymentState.UNKNOWN || authContextGetResponse.getError() == null) {
                aVar = new AbstractC27387k0.a(new C27368b());
            } else {
                aVar2 = new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(authContextGetResponse.getError()), null, 30)));
            }
            aVar = aVar2;
        }
        if (aVar instanceof AbstractC27387k0.b) {
            C27553e c27553e = (C27553e) ((AbstractC27387k0.b) aVar).f192764a;
            return new AbstractC27387k0.b((AbstractC27374e) c27530b.f193188c.invoke(c27553e.f193277b, c27553e.f193276a));
        }
        if (aVar instanceof AbstractC27387k0.a) {
            return new AbstractC27387k0.a(((AbstractC27387k0.a) aVar).f192763a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: h */
    public final Object m167089h(Continuation continuation, Amount amount, boolean z2) {
        C27536d c27536d;
        ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount amount2;
        Object objM166921e;
        if (continuation instanceof C27536d) {
            c27536d = (C27536d) continuation;
            int i3 = c27536d.f193233n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c27536d.f193233n = i3 - Integer.MIN_VALUE;
            } else {
                c27536d = new C27536d(this, continuation);
            }
        } else {
            c27536d = new C27536d(this, continuation);
        }
        Object obj = c27536d.f193231l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c27536d.f193233n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String str = Build.MANUFACTURER + ", " + Build.MODEL;
            if (z2) {
                amount2 = null;
            } else {
                Intrinsics.m151744j(amount, "<this>");
                String string = amount.getValue().toString();
                Intrinsics.m151743i(string, "value.toString()");
                amount2 = new ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount(string, amount.getCurrency());
            }
            PaymentUsageLimit paymentUsageLimit = z2 ? PaymentUsageLimit.MULTIPLE : PaymentUsageLimit.SINGLE;
            String description = this.f193186a.f193783a;
            if (description == null || description.length() == 0) {
                YooProfiler.Result resultProfile$default = YooProfiler.DefaultImpls.profile$default(this.f193187b, ProfileEventType.LOGIN, null, null, 6, null);
                if (resultProfile$default instanceof YooProfiler.Result.Success) {
                    description = ((YooProfiler.Result.Success) resultProfile$default).getSessionId();
                } else {
                    if (!(resultProfile$default instanceof YooProfiler.Result.Fail)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    description = ((YooProfiler.Result.Fail) resultProfile$default).getDescription();
                }
            }
            TokenIssueInitRequest tokenIssueInitRequest = new TokenIssueInitRequest(description, str, amount2, paymentUsageLimit);
            InterfaceC27008d interfaceC27008d = this.f193189d;
            c27536d.f193233n = 1;
            objM166921e = interfaceC27008d.m166921e(tokenIssueInitRequest, c27536d);
            if (objM166921e == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166921e = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166921e);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        TokenIssueInitResponse tokenIssueInitResponse = (TokenIssueInitResponse) objM166921e;
        Intrinsics.m151744j(tokenIssueInitResponse, "<this>");
        if (tokenIssueInitResponse.getStatus() == AuthPaymentState.SUCCESS && tokenIssueInitResponse.getResult() != null) {
            return new AbstractC27387k0.b(new AbstractC27556f.b(tokenIssueInitResponse.getResult().getProcessId()));
        }
        if (tokenIssueInitResponse.getStatus() != AuthPaymentState.AUTH_REQUIRED || tokenIssueInitResponse.getResult() == null) {
            return (tokenIssueInitResponse.getStatus() != AuthPaymentState.UNKNOWN || tokenIssueInitResponse.getError() == null) ? new AbstractC27387k0.a(new C27368b()) : new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(tokenIssueInitResponse.getError()), null, 30)));
        }
        return new AbstractC27387k0.b(new AbstractC27556f.a(tokenIssueInitResponse.getResult().getAuthContextId(), tokenIssueInitResponse.getResult().getProcessId()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m167090i(String str, Continuation continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i3 = fVar.f193211n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fVar.f193211n = i3 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objM167091j = fVar.f193209l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = fVar.f193211n;
        if (i4 == 0) {
            ResultKt.m150695b(objM167091j);
            fVar.f193211n = 1;
            objM167091j = m167091j(str, fVar);
            if (objM167091j == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM167091j);
        }
        AbstractC27387k0 abstractC27387k0 = (AbstractC27387k0) objM167091j;
        if (abstractC27387k0 instanceof AbstractC27387k0.b) {
            return new AbstractC27387k0.b(new C27558f1((String) ((AbstractC27387k0.b) abstractC27387k0).f192764a));
        }
        if (abstractC27387k0 instanceof AbstractC27387k0.a) {
            return abstractC27387k0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m167091j(String str, Continuation continuation) {
        h hVar;
        Object objM166917a;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i3 = hVar.f193218n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hVar.f193218n = i3 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.f193216l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = hVar.f193218n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            TokenIssueExecuteRequest tokenIssueExecuteRequest = new TokenIssueExecuteRequest(str);
            InterfaceC27008d interfaceC27008d = this.f193189d;
            hVar.f193218n = 1;
            objM166917a = interfaceC27008d.m166917a(tokenIssueExecuteRequest, hVar);
            if (objM166917a == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM166917a = ((Result) obj).getValue();
        }
        Throwable thM150688e = Result.m150688e(objM166917a);
        if (thM150688e != null) {
            return new AbstractC27387k0.a(thM150688e);
        }
        TokenIssueExecuteResponse tokenIssueExecuteResponse = (TokenIssueExecuteResponse) objM166917a;
        Intrinsics.m151744j(tokenIssueExecuteResponse, "<this>");
        if (tokenIssueExecuteResponse.getStatus() != AuthPaymentState.SUCCESS || tokenIssueExecuteResponse.getResult() == null) {
            return tokenIssueExecuteResponse.getError() != null ? new AbstractC27387k0.a(new C27368b(new C27390m(C27393b.m167034b(tokenIssueExecuteResponse.getError()), null, 30))) : new AbstractC27387k0.a(new C27368b());
        }
        return new AbstractC27387k0.b(tokenIssueExecuteResponse.getResult().getAccessToken());
    }
}

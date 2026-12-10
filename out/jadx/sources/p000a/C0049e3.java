package p000a;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import timber.log.Timber;

/* JADX INFO: renamed from: a.e3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0049e3 implements InterfaceC0208u2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0146o0 f333a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0087i1 f334b;

    /* JADX INFO: renamed from: a.e3$a */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {190}, m151443m = "getBnplPayPlan")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0049e3 f335l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f336m;

        /* JADX INFO: renamed from: o */
        public int f338o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f336m = obj;
            this.f338o |= Integer.MIN_VALUE;
            return C0049e3.this.mo50j(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$b */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {100}, m151443m = "getListOfCardsWithOrderId")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0049e3 f339l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f340m;

        /* JADX INFO: renamed from: o */
        public int f342o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f340m = obj;
            this.f342o |= Integer.MIN_VALUE;
            return C0049e3.this.mo48h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$c */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {123}, m151443m = "getListOfCardsWithPurchase")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0049e3 f343l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f344m;

        /* JADX INFO: renamed from: o */
        public int f346o;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f344m = obj;
            this.f346o |= Integer.MIN_VALUE;
            return C0049e3.this.mo45e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$d */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {156}, m151443m = "getPaymentOrder")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f347l;

        /* JADX INFO: renamed from: n */
        public int f349n;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f347l = obj;
            this.f349n |= Integer.MIN_VALUE;
            return C0049e3.this.mo44d(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$e */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "getPaymentTokenWithOrderId")
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f350l;

        /* JADX INFO: renamed from: n */
        public int f352n;

        public e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f350l = obj;
            this.f352n |= Integer.MIN_VALUE;
            return C0049e3.this.mo47g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$f */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {147}, m151443m = "getPaymentTokenWithPurchase")
    public static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f353l;

        /* JADX INFO: renamed from: n */
        public int f355n;

        public f(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f353l = obj;
            this.f355n |= Integer.MIN_VALUE;
            return C0049e3.this.mo43c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$g */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "getSessionIdWithOrderId")
    public static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0049e3 f356l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f357m;

        /* JADX INFO: renamed from: o */
        public int f359o;

        public g(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f357m = obj;
            this.f359o |= Integer.MIN_VALUE;
            return C0049e3.this.mo46f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.e3$h */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryImpl", m151441f = "SPayRepositoryImpl.kt", m151442l = {77}, m151443m = "getSessionIdWithPurchase")
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0049e3 f360l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f361m;

        /* JADX INFO: renamed from: o */
        public int f363o;

        public h(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f361m = obj;
            this.f363o |= Integer.MIN_VALUE;
            return C0049e3.this.mo49i(null, null, this);
        }
    }

    public C0049e3(InterfaceC0146o0 sPayApi, InterfaceC0087i1 sPayDataContract) {
        Intrinsics.m151744j(sPayApi, "sPayApi");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        this.f333a = sPayApi;
        this.f334b = sPayDataContract;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: a */
    public final Object mo42a(String str, Continuation continuation) {
        C0059f3 c0059f3;
        C0049e3 c0049e3;
        if (continuation instanceof C0059f3) {
            c0059f3 = (C0059f3) continuation;
            int i3 = c0059f3.f397o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0059f3.f397o = i3 - Integer.MIN_VALUE;
            } else {
                c0059f3 = new C0059f3(this, continuation);
            }
        } else {
            c0059f3 = new C0059f3(this, continuation);
        }
        Object objM118b = c0059f3.f395m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c0059f3.f397o;
        if (i4 == 0) {
            ResultKt.m150695b(objM118b);
            if (str == null) {
                str = this.f334b.mo95l();
            }
            String strMo94k = this.f334b.mo94k();
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            c0059f3.f394l = this;
            c0059f3.f397o = 1;
            objM118b = interfaceC0146o0.m118b(str, strMo94k, c0059f3);
            if (objM118b == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = c0059f3.f394l;
            ResultKt.m150695b(objM118b);
        }
        Response response = (Response) objM118b;
        if (!response.m165521e()) {
            c0049e3.f334b.mo73a(InterfaceC0087i1.a.ALL_RESPONSES);
        }
        return new ContentResponse(null, null, response.m165519b(), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: c */
    public final Object mo43c(String str, PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody, Continuation continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i3 = fVar.f355n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fVar.f355n = i3 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objM119c = fVar.f353l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = fVar.f355n;
        if (i4 == 0) {
            ResultKt.m150695b(objM119c);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            fVar.f355n = 1;
            objM119c = interfaceC0146o0.m119c(str, paymentTokenWithPurchaseRequestBody, fVar);
            if (objM119c == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM119c);
        }
        return C0074g8.m58a((Response) objM119c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: d */
    public final Object mo44d(String str, PaymentOrderRequestBody paymentOrderRequestBody, Continuation continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f349n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f349n = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objM120d = dVar.f347l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f349n;
        if (i4 == 0) {
            ResultKt.m150695b(objM120d);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            dVar.f349n = 1;
            objM120d = interfaceC0146o0.m120d(str, paymentOrderRequestBody, dVar);
            if (objM120d == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM120d);
        }
        return C0074g8.m58a((Response) objM120d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: e */
    public final Object mo45e(String str, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, Continuation continuation) {
        c cVar;
        C0049e3 c0049e3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f346o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f346o = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objM121e = cVar.f344m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f346o;
        if (i4 == 0) {
            ResultKt.m150695b(objM121e);
            ContentResponse contentResponseMo97n = this.f334b.mo97n();
            if (contentResponseMo97n != null) {
                Timber.INSTANCE.mo168040g("Используем кэшированные данные", new Object[0]);
                return contentResponseMo97n;
            }
            Timber.INSTANCE.mo168040g("Кэшированные данные отсутствуют. Обращение в сеть.", new Object[0]);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            cVar.f343l = this;
            cVar.f346o = 1;
            objM121e = interfaceC0146o0.m121e(str, listOfCardsWithPurchaseRequestBody, cVar);
            if (objM121e == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = cVar.f343l;
            ResultKt.m150695b(objM121e);
        }
        ContentResponse contentResponseM58a = C0074g8.m58a((Response) objM121e);
        if (contentResponseM58a.isContentSuccess()) {
            c0049e3.f334b.mo90h(contentResponseM58a);
        }
        return contentResponseM58a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: f */
    public final Object mo46f(String str, SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody, Continuation continuation) {
        g gVar;
        C0049e3 c0049e3;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i3 = gVar.f359o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar.f359o = i3 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objM122f = gVar.f357m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = gVar.f359o;
        if (i4 == 0) {
            ResultKt.m150695b(objM122f);
            ContentResponse contentResponseMo83e = this.f334b.mo83e();
            if (contentResponseMo83e != null) {
                Timber.INSTANCE.mo168040g("Используем кэшированные данные", new Object[0]);
                return contentResponseMo83e;
            }
            Timber.INSTANCE.mo168040g("Кэшированные данные отсутствуют. Обращение в сеть.", new Object[0]);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            gVar.f356l = this;
            gVar.f359o = 1;
            objM122f = interfaceC0146o0.m122f(str, sessionIdWithOrderIdRequestBody, gVar);
            if (objM122f == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = gVar.f356l;
            ResultKt.m150695b(objM122f);
        }
        ContentResponse contentResponseM58a = C0074g8.m58a((Response) objM122f);
        if (contentResponseM58a.isContentSuccess()) {
            c0049e3.f334b.mo78b(contentResponseM58a);
        }
        return contentResponseM58a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: g */
    public final Object mo47g(String str, PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody, Continuation continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.f352n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.f352n = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objM123g = eVar.f350l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = eVar.f352n;
        if (i4 == 0) {
            ResultKt.m150695b(objM123g);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            eVar.f352n = 1;
            objM123g = interfaceC0146o0.m123g(str, paymentTokenWithOrderIdRequestBody, eVar);
            if (objM123g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM123g);
        }
        return C0074g8.m58a((Response) objM123g);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: h */
    public final Object mo48h(String str, ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, Continuation continuation) {
        b bVar;
        C0049e3 c0049e3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f342o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f342o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM124h = bVar.f340m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f342o;
        if (i4 == 0) {
            ResultKt.m150695b(objM124h);
            ContentResponse contentResponseMo97n = this.f334b.mo97n();
            if (contentResponseMo97n != null) {
                Timber.INSTANCE.mo168040g("Используем кэшированные данные", new Object[0]);
                return contentResponseMo97n;
            }
            Timber.INSTANCE.mo168040g("Кэшированные данные отсутствуют. Обращение в сеть.", new Object[0]);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            bVar.f339l = this;
            bVar.f342o = 1;
            objM124h = interfaceC0146o0.m124h(str, listOfCardsWithOrderIdRequestBody, bVar);
            if (objM124h == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = bVar.f339l;
            ResultKt.m150695b(objM124h);
        }
        ContentResponse contentResponseM58a = C0074g8.m58a((Response) objM124h);
        if (contentResponseM58a.isContentSuccess()) {
            c0049e3.f334b.mo90h(contentResponseM58a);
        }
        return contentResponseM58a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: i */
    public final Object mo49i(String str, SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody, Continuation continuation) {
        h hVar;
        C0049e3 c0049e3;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i3 = hVar.f363o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hVar.f363o = i3 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objM125i = hVar.f361m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = hVar.f363o;
        if (i4 == 0) {
            ResultKt.m150695b(objM125i);
            ContentResponse contentResponseMo83e = this.f334b.mo83e();
            if (contentResponseMo83e != null) {
                Timber.INSTANCE.mo168040g("Используем кэшированные данные", new Object[0]);
                return contentResponseMo83e;
            }
            Timber.INSTANCE.mo168040g("Кэшированные данные отсутствуют. Обращение в сеть.", new Object[0]);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            hVar.f360l = this;
            hVar.f363o = 1;
            objM125i = interfaceC0146o0.m125i(str, sessionIdWithPurchaseRequestBody, hVar);
            if (objM125i == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = hVar.f360l;
            ResultKt.m150695b(objM125i);
        }
        ContentResponse contentResponseM58a = C0074g8.m58a((Response) objM125i);
        if (contentResponseM58a.isContentSuccess()) {
            c0049e3.f334b.mo78b(contentResponseM58a);
        }
        return contentResponseM58a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: j */
    public final Object mo50j(String str, PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, Continuation continuation) {
        a aVar;
        C0049e3 c0049e3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f338o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f338o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM126j = aVar.f336m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f338o;
        if (i4 == 0) {
            ResultKt.m150695b(objM126j);
            ContentResponse contentResponseMo89h = this.f334b.mo89h();
            if (contentResponseMo89h != null) {
                Timber.INSTANCE.mo168040g("Используем кэшированные данные", new Object[0]);
                return contentResponseMo89h;
            }
            Timber.INSTANCE.mo168040g("Кэшированные данные отсутствуют. Обращение в сеть.", new Object[0]);
            InterfaceC0146o0 interfaceC0146o0 = this.f333a;
            aVar.f335l = this;
            aVar.f338o = 1;
            objM126j = interfaceC0146o0.m126j(str, paymentBnplPlanRequestBody, aVar);
            if (objM126j == objF) {
                return objF;
            }
            c0049e3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0049e3 = aVar.f335l;
            ResultKt.m150695b(objM126j);
        }
        ContentResponse contentResponseM58a = C0074g8.m58a((Response) objM126j);
        if (contentResponseM58a.isContentSuccess()) {
            c0049e3.f334b.mo91i(contentResponseM58a);
        }
        return contentResponseM58a;
    }
}

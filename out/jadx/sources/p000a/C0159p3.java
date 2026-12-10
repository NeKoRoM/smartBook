package p000a;

import android.content.Context;
import com.google.gson.Gson;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.DelayKt;
import okio.Segment;
import retrofit2.Response;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.request.PaymentOrderRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithOrderIdRequestBody;
import spay.sdk.domain.model.request.PaymentTokenWithPurchaseRequestBody;
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;
import timber.log.Timber;

/* JADX INFO: renamed from: a.p3 */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C0159p3 implements InterfaceC0208u2 {

    /* JADX INFO: renamed from: a */
    public final Context f868a;

    /* JADX INFO: renamed from: a.p3$a */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {166}, m151443m = "getBnplPayPlan")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f869l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f870m;

        /* JADX INFO: renamed from: o */
        public int f872o;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f870m = obj;
            this.f872o |= Integer.MIN_VALUE;
            return C0159p3.this.mo50j(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.p3$b */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {94}, m151443m = "getListOfCardsWithOrderId")
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f873l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f874m;

        /* JADX INFO: renamed from: o */
        public int f876o;

        public b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f874m = obj;
            this.f876o |= Integer.MIN_VALUE;
            return C0159p3.this.mo48h(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.p3$c */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {106}, m151443m = "getListOfCardsWithPurchase")
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f877l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f878m;

        /* JADX INFO: renamed from: o */
        public int f880o;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f878m = obj;
            this.f880o |= Integer.MIN_VALUE;
            return C0159p3.this.mo45e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.p3$d */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {IronSourceConstants.USING_CACHE_FOR_INIT_EVENT}, m151443m = "getPaymentOrder")
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f881l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f882m;

        /* JADX INFO: renamed from: o */
        public int f884o;

        public d(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f882m = obj;
            this.f884o |= Integer.MIN_VALUE;
            return C0159p3.this.mo44d(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.p3$e */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS}, m151443m = "getSessionIdWithOrderId")
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f885l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f886m;

        /* JADX INFO: renamed from: o */
        public int f888o;

        public e(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f886m = obj;
            this.f888o |= Integer.MIN_VALUE;
            return C0159p3.this.mo46f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: a.p3$f */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.data.repository.SPayRepositoryMock", m151441f = "SPayRepositoryMock.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "getSessionIdWithPurchase")
    public static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public C0159p3 f889l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f890m;

        /* JADX INFO: renamed from: o */
        public int f892o;

        public f(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f890m = obj;
            this.f892o |= Integer.MIN_VALUE;
            return C0159p3.this.mo49i(null, null, this);
        }
    }

    public C0159p3(Context context) {
        Intrinsics.m151744j(context, "context");
        this.f868a = context;
    }

    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: a */
    public final Object mo42a(String str, Continuation continuation) {
        Response responseM165516h = Response.m165516h(Unit.f175455a);
        Intrinsics.m151743i(responseM165516h, "success(Unit)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX INFO: renamed from: b */
    public final String m128b(String str) throws Throwable {
        String strM151523e;
        Throwable th;
        try {
            InputStream inputStreamOpen = this.f868a.getAssets().open(str);
            Intrinsics.m151743i(inputStreamOpen, "context.assets.open(filenamePath)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), Segment.SIZE);
            try {
                strM151523e = TextStreamsKt.m151523e(bufferedReader);
                try {
                    bufferedReader.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    bufferedReader.close();
                } catch (Throwable th4) {
                    ExceptionsKt.m150662a(th3, th4);
                }
                th = th3;
                strM151523e = null;
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.m151741g(strM151523e);
            if (strM151523e != null) {
                return strM151523e;
            }
            Intrinsics.m151734B("jsonString");
            return null;
        } catch (IOException e3) {
            Timber.INSTANCE.m168042m("MOCK_REP").mo168039b(e3);
            strM151523e = null;
        }
    }

    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: c */
    public final Object mo43c(String str, PaymentTokenWithPurchaseRequestBody paymentTokenWithPurchaseRequestBody, Continuation continuation) {
        Response responseM165516h = Response.m165516h((C0136n0) new Gson().m87082m(m128b("payment_token.json"), C0136n0.class));
        Intrinsics.m151743i(responseM165516h, "success(paymentTokenDto)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: d */
    public final Object mo44d(String str, PaymentOrderRequestBody paymentOrderRequestBody, Continuation continuation) {
        d dVar;
        C0159p3 c0159p3;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i3 = dVar.f884o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.f884o = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f882m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = dVar.f884o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            dVar.f881l = this;
            dVar.f884o = 1;
            if (DelayKt.m158438b(1000L, dVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = dVar.f881l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0264z8) new Gson().m87082m(c0159p3.m128b("payment_order_sdk.json"), C0264z8.class));
        Intrinsics.m151743i(responseM165516h, "success(paymentOrderResponseDto)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: e */
    public final Object mo45e(String str, ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody, Continuation continuation) {
        c cVar;
        C0159p3 c0159p3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.f880o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.f880o = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f878m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = cVar.f880o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            cVar.f877l = this;
            cVar.f880o = 1;
            if (DelayKt.m158438b(2000L, cVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = cVar.f877l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0167q1) new Gson().m87082m(c0159p3.m128b("list_cards.json"), C0167q1.class));
        Intrinsics.m151743i(responseM165516h, "success(listOfCardsResponseBodyDto)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: f */
    public final Object mo46f(String str, SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody, Continuation continuation) {
        e eVar;
        C0159p3 c0159p3;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i3 = eVar.f888o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.f888o = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.f886m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = eVar.f888o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            eVar.f885l = this;
            eVar.f888o = 1;
            if (DelayKt.m158438b(2000L, eVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = eVar.f885l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0022b9) new Gson().m87082m(c0159p3.m128b("auth.json"), C0022b9.class));
        Intrinsics.m151743i(responseM165516h, "success(sessionIdResponseBodyDto)");
        return C0074g8.m58a(responseM165516h);
    }

    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: g */
    public final Object mo47g(String str, PaymentTokenWithOrderIdRequestBody paymentTokenWithOrderIdRequestBody, Continuation continuation) {
        Response responseM165516h = Response.m165516h((C0136n0) new Gson().m87082m(m128b("payment_token.json"), C0136n0.class));
        Intrinsics.m151743i(responseM165516h, "success(successfulResponseBody)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: h */
    public final Object mo48h(String str, ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody, Continuation continuation) {
        b bVar;
        C0159p3 c0159p3;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.f876o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bVar.f876o = i3 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f874m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bVar.f876o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            bVar.f873l = this;
            bVar.f876o = 1;
            if (DelayKt.m158438b(2000L, bVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = bVar.f873l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0167q1) new Gson().m87082m(c0159p3.m128b("list_cards.json"), C0167q1.class));
        Intrinsics.m151743i(responseM165516h, "success(listOfCardsResponseBodyDto)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: i */
    public final Object mo49i(String str, SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody, Continuation continuation) {
        f fVar;
        C0159p3 c0159p3;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i3 = fVar.f892o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fVar.f892o = i3 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.f890m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = fVar.f892o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            fVar.f889l = this;
            fVar.f892o = 1;
            if (DelayKt.m158438b(2000L, fVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = fVar.f889l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0022b9) new Gson().m87082m(c0159p3.m128b("auth.json"), C0022b9.class));
        Intrinsics.m151743i(responseM165516h, "success(sessionIdResponseBodyDto)");
        return C0074g8.m58a(responseM165516h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000a.InterfaceC0208u2
    /* JADX INFO: renamed from: j */
    public final Object mo50j(String str, PaymentBnplPlanRequestBody paymentBnplPlanRequestBody, Continuation continuation) {
        a aVar;
        C0159p3 c0159p3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f872o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f872o = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f870m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f872o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            aVar.f869l = this;
            aVar.f872o = 1;
            if (DelayKt.m158438b(1000L, aVar) == objF) {
                return objF;
            }
            c0159p3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0159p3 = aVar.f869l;
            ResultKt.m150695b(obj);
        }
        Response responseM165516h = Response.m165516h((C0165q) new Gson().m87082m(c0159p3.m128b("payment_bnpl_plan.json"), C0165q.class));
        Intrinsics.m151743i(responseM165516h, "success(paymentPlanBnplResponseBodyDto)");
        return C0074g8.m58a(responseM165516h);
    }
}

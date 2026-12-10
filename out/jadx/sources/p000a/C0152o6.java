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
import spay.sdk.C27904a;
import spay.sdk.SPaySdkApp;
import spay.sdk.domain.model.request.SessionIdWithPurchaseRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.SPayApiError;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.o6 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithPurchaseUseCase$invoke$2", m151441f = "GetSessionIdWithPurchaseUseCase.kt", m151442l = {49}, m151443m = "invokeSuspend")
public final class C0152o6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0096j0.a<SessionIdResponseBody>>, Object> {

    /* JADX INFO: renamed from: l */
    public int f835l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0262z6 f836m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0103j7 f837n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ CoroutineDispatcher f838o;

    /* JADX INFO: renamed from: a.o6$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithPurchaseUseCase$invoke$2$handledData$1", m151441f = "GetSessionIdWithPurchaseUseCase.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<SessionIdResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f839l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0262z6 f840m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0103j7 f841n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0262z6 c0262z6, C0103j7 c0103j7, Continuation continuation) {
            super(1, continuation);
            this.f840m = c0262z6;
            this.f841n = c0103j7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f840m, this.f841n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f839l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f840m.f1337a;
                C0103j7 c0103j7 = this.f841n;
                String str = c0103j7.f569a;
                SessionIdWithPurchaseRequestBody sessionIdWithPurchaseRequestBody = c0103j7.f570b;
                this.f839l = 1;
                obj = interfaceC0208u2.mo49i(str, sessionIdWithPurchaseRequestBody, this);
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

    /* JADX INFO: renamed from: a.o6$b */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithPurchaseUseCase$invoke$2$handledData$2", m151441f = "GetSessionIdWithPurchaseUseCase.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f842l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0262z6 f843m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0103j7 f844n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f845o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0262z6 c0262z6, C0103j7 c0103j7, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f843m = c0262z6;
            this.f844n = c0103j7;
            this.f845o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f843m, this.f844n, this.f845o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f842l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0262z6 c0262z6 = this.f843m;
                C0103j7 c0103j7 = this.f844n;
                CoroutineDispatcher coroutineDispatcher = this.f845o;
                this.f842l = 1;
                if (AbstractC0120l4.m112a(c0262z6, c0103j7, coroutineDispatcher, this) == objF) {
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
    public C0152o6(C0262z6 c0262z6, C0103j7 c0103j7, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f836m = c0262z6;
        this.f837n = c0103j7;
        this.f838o = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0152o6(this.f836m, this.f837n, this.f838o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0152o6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C27904a.c cVarM167463c;
        AbstractC0172q6 abstractC0172q6M16a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f835l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC0029c5 interfaceC0029c5 = this.f836m.f1338b;
            C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
            String text = (config == null || (cVarM167463c = config.m167463c()) == null) ? null : cVarM167463c.m167470a();
            if (text == null) {
                text = "";
            }
            Intrinsics.m151744j(text, "text");
            interfaceC0029c5.mo31a(new AbstractC0172q6.g(new C0129m3(new InterfaceC0153o7.b(text), "TransitionToBankLoading")));
            C0262z6 c0262z6 = this.f836m;
            C0096j0 c0096j0 = c0262z6.f1340d;
            a aVar = new a(c0262z6, this.f837n, null);
            b bVar = new b(this.f836m, this.f837n, this.f838o, null);
            this.f835l = 1;
            obj = c0096j0.m105a(aVar, bVar, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        C0096j0.a aVar2 = (C0096j0.a) obj;
        C0262z6 c0262z7 = this.f836m;
        ContentResponse contentResponse = aVar2.f552a;
        if (contentResponse == null) {
            abstractC0172q6M16a = aVar2.f553b;
            if (abstractC0172q6M16a == null) {
                abstractC0172q6M16a = C0020b7.m16a();
            }
        } else if (contentResponse.isContentSuccess()) {
            Object content = aVar2.f552a.getContent();
            Intrinsics.m151741g(content);
            SessionIdResponseBody sessionIdResponseBody = (SessionIdResponseBody) content;
            C0127m1 c0127m1 = c0262z7.f1339c;
            Boolean boolIsBnplEnabled = sessionIdResponseBody.isBnplEnabled();
            c0127m1.f675c = boolIsBnplEnabled != null ? boolIsBnplEnabled.booleanValue() : false;
            abstractC0172q6M16a = new AbstractC0172q6.m(sessionIdResponseBody);
        } else if (aVar2.f552a.isError()) {
            SPayApiError errorResponse = aVar2.f552a.getErrorResponse();
            Intrinsics.m151741g(errorResponse);
            abstractC0172q6M16a = new AbstractC0172q6.l(errorResponse);
        } else {
            abstractC0172q6M16a = C0020b7.m17b();
        }
        c0262z7.f1338b.mo31a(abstractC0172q6M16a);
        return aVar2;
    }
}

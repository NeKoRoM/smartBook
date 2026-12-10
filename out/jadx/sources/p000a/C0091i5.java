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
import spay.sdk.domain.model.request.SessionIdWithOrderIdRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.SPayApiError;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.i5 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithOrderIdUseCase$invoke$2", m151441f = "GetSessionIdWithOrderIdUseCase.kt", m151442l = {49}, m151443m = "invokeSuspend")
public final class C0091i5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0096j0.a<SessionIdResponseBody>>, Object> {

    /* JADX INFO: renamed from: l */
    public int f496l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0191s5 f497m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0041d6 f498n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ CoroutineDispatcher f499o;

    /* JADX INFO: renamed from: a.i5$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithOrderIdUseCase$invoke$2$handledData$1", m151441f = "GetSessionIdWithOrderIdUseCase.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<SessionIdResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f500l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0191s5 f501m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0041d6 f502n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0191s5 c0191s5, C0041d6 c0041d6, Continuation continuation) {
            super(1, continuation);
            this.f501m = c0191s5;
            this.f502n = c0041d6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f501m, this.f502n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f500l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f501m.f1038a;
                C0041d6 c0041d6 = this.f502n;
                String str = c0041d6.f304a;
                SessionIdWithOrderIdRequestBody sessionIdWithOrderIdRequestBody = c0041d6.f305b;
                this.f500l = 1;
                obj = interfaceC0208u2.mo46f(str, sessionIdWithOrderIdRequestBody, this);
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

    /* JADX INFO: renamed from: a.i5$b */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionIdWithOrderIdUseCase$invoke$2$handledData$2", m151441f = "GetSessionIdWithOrderIdUseCase.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f503l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0191s5 f504m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0041d6 f505n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f506o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0191s5 c0191s5, C0041d6 c0041d6, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f504m = c0191s5;
            this.f505n = c0041d6;
            this.f506o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f504m, this.f505n, this.f506o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f503l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0191s5 c0191s5 = this.f504m;
                C0041d6 c0041d6 = this.f505n;
                CoroutineDispatcher coroutineDispatcher = this.f506o;
                this.f503l = 1;
                if (AbstractC0120l4.m112a(c0191s5, c0041d6, coroutineDispatcher, this) == objF) {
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
    public C0091i5(C0191s5 c0191s5, C0041d6 c0041d6, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f497m = c0191s5;
        this.f498n = c0041d6;
        this.f499o = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0091i5(this.f497m, this.f498n, this.f499o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0091i5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C27904a.c cVarM167463c;
        AbstractC0172q6 abstractC0172q6M16a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f496l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC0029c5 interfaceC0029c5 = this.f497m.f1039b;
            C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
            String text = (config == null || (cVarM167463c = config.m167463c()) == null) ? null : cVarM167463c.m167470a();
            if (text == null) {
                text = "";
            }
            Intrinsics.m151744j(text, "text");
            interfaceC0029c5.mo31a(new AbstractC0172q6.g(new C0129m3(new InterfaceC0153o7.b(text), "TransitionToBankLoading")));
            C0191s5 c0191s5 = this.f497m;
            C0096j0 c0096j0 = c0191s5.f1041d;
            a aVar = new a(c0191s5, this.f498n, null);
            b bVar = new b(this.f497m, this.f498n, this.f499o, null);
            this.f496l = 1;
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
        C0191s5 c0191s6 = this.f497m;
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
            C0127m1 c0127m1 = c0191s6.f1040c;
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
        c0191s6.f1039b.mo31a(abstractC0172q6M16a);
        return aVar2;
    }
}

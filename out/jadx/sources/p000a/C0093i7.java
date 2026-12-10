package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.response.ContentResponse;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.i7 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetListOfCardsWithOrderIdUseCase$invoke$2", m151441f = "GetListOfCardsWithOrderIdUseCase.kt", m151442l = {33, 41, 59}, m151443m = "invokeSuspend")
public final class C0093i7 extends SuspendLambda implements Function2<FlowCollector<? super AbstractC0172q6>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f508l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f509m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0193s7 f510n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0032c8 f511o;

    /* JADX INFO: renamed from: a.i7$a */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetListOfCardsWithOrderIdUseCase$invoke$2$handledData$1", m151441f = "GetListOfCardsWithOrderIdUseCase.kt", m151442l = {43}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<ListOfCardsResponseBody>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f512l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0193s7 f513m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0032c8 f514n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0193s7 c0193s7, C0032c8 c0032c8, Continuation continuation) {
            super(1, continuation);
            this.f513m = c0193s7;
            this.f514n = c0032c8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f513m, this.f514n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f512l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f513m.f1042a;
                C0032c8 c0032c8 = this.f514n;
                String str = c0032c8.f252a;
                ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody = c0032c8.f253b;
                this.f512l = 1;
                obj = interfaceC0208u2.mo48h(str, listOfCardsWithOrderIdRequestBody, this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0093i7(C0193s7 c0193s7, C0032c8 c0032c8, Continuation continuation) {
        super(2, continuation);
        this.f510n = c0193s7;
        this.f511o = c0032c8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0093i7 c0093i7 = new C0093i7(this.f510n, this.f511o, continuation);
        c0093i7.f509m = obj;
        return c0093i7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0093i7) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        C0096j0.a aVar;
        ContentResponse contentResponse;
        Object objM16a;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f508l;
        if (i3 != 0) {
            if (i3 == 1) {
                flowCollector = (FlowCollector) this.f509m;
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                flowCollector = (FlowCollector) this.f509m;
                ResultKt.m150695b(obj);
                aVar = (C0096j0.a) obj;
                contentResponse = aVar.f552a;
                if (contentResponse != null) {
                    objM16a = aVar.f553b;
                    if (objM16a == null) {
                        objM16a = C0020b7.m16a();
                    }
                } else if (contentResponse.isContentSuccess()) {
                    Object content = aVar.f552a.getContent();
                    Intrinsics.m151741g(content);
                    objM16a = new AbstractC0172q6.f((ListOfCardsResponseBody) content);
                } else if (aVar.f552a.isError()) {
                    SPayApiError errorResponse = aVar.f552a.getErrorResponse();
                    Intrinsics.m151741g(errorResponse);
                    objM16a = new AbstractC0172q6.l(errorResponse);
                } else {
                    objM16a = C0020b7.m17b();
                }
                this.f509m = aVar;
                this.f508l = 3;
                if (flowCollector.emit(objM16a, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        FlowCollector flowCollector2 = (FlowCollector) this.f509m;
        AbstractC0172q6.g gVar = new AbstractC0172q6.g(new C0129m3(C0253y7.m156a(R.string.f191532r), "ListOfCardsLoading"));
        this.f509m = flowCollector2;
        this.f508l = 1;
        if (flowCollector2.emit(gVar, this) == objF) {
            return objF;
        }
        flowCollector = flowCollector2;
        C0193s7 c0193s7 = this.f510n;
        C0096j0 c0096j0 = c0193s7.f1043b;
        a aVar2 = new a(c0193s7, this.f511o, null);
        this.f509m = flowCollector;
        this.f508l = 2;
        obj = c0096j0.m105a(aVar2, null, this);
        if (obj == objF) {
            return objF;
        }
        aVar = (C0096j0.a) obj;
        contentResponse = aVar.f552a;
        if (contentResponse != null) {
            objM16a = aVar.f553b;
            if (objM16a == null) {
                objM16a = C0020b7.m16a();
            }
        } else if (contentResponse.isContentSuccess()) {
            Object content2 = aVar.f552a.getContent();
            Intrinsics.m151741g(content2);
            objM16a = new AbstractC0172q6.f((ListOfCardsResponseBody) content2);
        } else if (aVar.f552a.isError()) {
            SPayApiError errorResponse2 = aVar.f552a.getErrorResponse();
            Intrinsics.m151741g(errorResponse2);
            objM16a = new AbstractC0172q6.l(errorResponse2);
        } else {
            objM16a = C0020b7.m17b();
        }
        this.f509m = aVar;
        this.f508l = 3;
        if (flowCollector.emit(objM16a, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}

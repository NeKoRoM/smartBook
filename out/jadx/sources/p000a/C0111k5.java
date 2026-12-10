package p000a;

import com.json.InterfaceC13347c3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import spay.sdk.domain.model.request.PaymentBnplPlanRequestBody;
import spay.sdk.domain.model.response.OrderScreenDataResponse;
import timber.log.Timber;

/* JADX INFO: renamed from: a.k5 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor$zipAndSubscribeWithBnpl$2", m151441f = "OrderScreenInteractor.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "invokeSuspend")
public final class C0111k5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0211u5>, Object> {

    /* JADX INFO: renamed from: l */
    public C0211u5 f623l;

    /* JADX INFO: renamed from: m */
    public C0180r4 f624m;

    /* JADX INFO: renamed from: n */
    public CoroutineDispatcher f625n;

    /* JADX INFO: renamed from: o */
    public C0211u5 f626o;

    /* JADX INFO: renamed from: p */
    public Flow f627p;

    /* JADX INFO: renamed from: q */
    public int f628q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f629r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0211u5 f630s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Flow f631t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ C0180r4 f632u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ CoroutineDispatcher f633v;

    /* JADX INFO: renamed from: a.k5$a */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor$zipAndSubscribeWithBnpl$2$1$2", m151441f = "OrderScreenInteractor.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function3<AbstractC0172q6, AbstractC0172q6, Continuation<? super AbstractC0172q6>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ AbstractC0172q6 f634l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ AbstractC0172q6 f635m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0180r4 f636n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ C0211u5 f637o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ CoroutineDispatcher f638p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0180r4 c0180r4, C0211u5 c0211u5, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(3, continuation);
            this.f636n = c0180r4;
            this.f637o = c0211u5;
            this.f638p = coroutineDispatcher;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            a aVar = new a(this.f636n, this.f637o, this.f638p, (Continuation) obj3);
            aVar.f634l = (AbstractC0172q6) obj;
            aVar.f635m = (AbstractC0172q6) obj2;
            return aVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OrderScreenDataResponse orderScreenDataResponse;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            AbstractC0172q6 abstractC0172q6 = this.f634l;
            AbstractC0172q6 abstractC0172q7 = this.f635m;
            C0180r4 c0180r4 = this.f636n;
            C0211u5 c0211u5 = this.f637o;
            CoroutineDispatcher coroutineDispatcher = this.f638p;
            c0180r4.getClass();
            boolean z2 = abstractC0172q6 instanceof AbstractC0172q6.f;
            if (z2 && (abstractC0172q7 instanceof AbstractC0172q6.a)) {
                AbstractC0172q6.a aVar = (AbstractC0172q6.a) abstractC0172q7;
                if (aVar.f944a.isBnplEnabled()) {
                    orderScreenDataResponse = new OrderScreenDataResponse(((AbstractC0172q6.f) abstractC0172q6).f949a, aVar.f944a);
                } else {
                    Timber.INSTANCE.mo168038a("BNPL disabled for user", new Object[0]);
                    orderScreenDataResponse = new OrderScreenDataResponse(((AbstractC0172q6.f) abstractC0172q6).f949a, null);
                }
                c0180r4.f981e.mo82d(orderScreenDataResponse);
                return new AbstractC0172q6.i(orderScreenDataResponse);
            }
            if ((abstractC0172q7 instanceof AbstractC0172q6.g) || (abstractC0172q6 instanceof AbstractC0172q6.g)) {
                return abstractC0172q6;
            }
            if ((abstractC0172q6 instanceof AbstractC0172q6.h) || (abstractC0172q7 instanceof AbstractC0172q6.h)) {
                return new AbstractC0172q6.h(new C0007a5(c0180r4, c0211u5, coroutineDispatcher, null));
            }
            if (!z2) {
                return abstractC0172q6;
            }
            Timber.INSTANCE.mo168038a("Something wrong with BNPL response:  " + abstractC0172q7, new Object[0]);
            OrderScreenDataResponse orderScreenDataResponse2 = new OrderScreenDataResponse(((AbstractC0172q6.f) abstractC0172q6).f949a, null);
            c0180r4.f981e.mo82d(orderScreenDataResponse2);
            return new AbstractC0172q6.i(orderScreenDataResponse2);
        }
    }

    /* JADX INFO: renamed from: a.k5$b */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor$zipAndSubscribeWithBnpl$2$1$3", m151441f = "OrderScreenInteractor.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<AbstractC0172q6, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f639l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0180r4 f640m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0180r4 c0180r4, Continuation continuation) {
            super(2, continuation);
            this.f640m = c0180r4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(this.f640m, continuation);
            bVar.f639l = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((b) create((AbstractC0172q6) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            this.f640m.f980d.mo31a((AbstractC0172q6) this.f639l);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0111k5(C0211u5 c0211u5, Flow flow, C0180r4 c0180r4, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f630s = c0211u5;
        this.f631t = flow;
        this.f632u = c0180r4;
        this.f633v = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0111k5 c0111k5 = new C0111k5(this.f630s, this.f631t, this.f632u, this.f633v, continuation);
        c0111k5.f629r = obj;
        return c0111k5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0111k5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        C0211u5 c0211u5;
        Flow flow;
        C0180r4 c0180r4;
        CoroutineDispatcher coroutineDispatcher;
        C0211u5 c0211u6;
        Flow flow2;
        Flow flowM159074F;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f628q;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            coroutineScope = (CoroutineScope) this.f629r;
            c0211u5 = this.f630s;
            flow = this.f631t;
            c0180r4 = this.f632u;
            CoroutineDispatcher coroutineDispatcher2 = this.f633v;
            PaymentBnplPlanRequestBody paymentBnplPlanRequestBody = c0211u5.f1114c;
            if (paymentBnplPlanRequestBody != null) {
                C0157p1 c0157p1 = c0180r4.f979c;
                C0257z1 c0257z1 = new C0257z1(c0211u5.f1115d, paymentBnplPlanRequestBody);
                this.f629r = coroutineScope;
                this.f623l = c0211u5;
                this.f624m = c0180r4;
                this.f625n = coroutineDispatcher2;
                this.f626o = c0211u5;
                this.f627p = flow;
                this.f628q = 1;
                Dispatchers.m158454b();
                c0157p1.getClass();
                Flow flowM159074F2 = FlowKt.m159074F(new C0047e1(c0157p1, c0257z1, null));
                if (flowM159074F2 == objF) {
                    return objF;
                }
                flow2 = flow;
                obj = flowM159074F2;
                coroutineDispatcher = coroutineDispatcher2;
                c0211u6 = c0211u5;
            } else {
                coroutineDispatcher = coroutineDispatcher2;
                c0211u6 = c0211u5;
            }
            c0180r4.getClass();
            flow2 = flow;
            flowM159074F = FlowKt.m159074F(new C0080h4(null));
            FlowKt.m159080L(FlowKt.m159085Q(FlowKt.m159077I(FlowKt.m159104e0(flow2, flowM159074F, new a(c0180r4, c0211u5, coroutineDispatcher, null)), coroutineDispatcher), new b(c0180r4, null)), coroutineScope);
            return c0211u6;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        flow2 = this.f627p;
        c0211u5 = this.f626o;
        coroutineDispatcher = this.f625n;
        c0180r4 = this.f624m;
        c0211u6 = this.f623l;
        coroutineScope = (CoroutineScope) this.f629r;
        ResultKt.m150695b(obj);
        flowM159074F = (Flow) obj;
        if (flowM159074F == null) {
            flow = flow2;
            c0180r4.getClass();
            flow2 = flow;
            flowM159074F = FlowKt.m159074F(new C0080h4(null));
        }
        FlowKt.m159080L(FlowKt.m159085Q(FlowKt.m159077I(FlowKt.m159104e0(flow2, flowM159074F, new a(c0180r4, c0211u5, coroutineDispatcher, null)), coroutineDispatcher), new b(c0180r4, null)), coroutineScope);
        return c0211u6;
    }
}

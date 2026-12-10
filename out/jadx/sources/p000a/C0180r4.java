package p000a;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import spay.sdk.domain.model.request.ListOfCardsWithOrderIdRequestBody;
import spay.sdk.domain.model.request.ListOfCardsWithPurchaseRequestBody;
import timber.log.Timber;

/* JADX INFO: renamed from: a.r4 */
/* JADX INFO: loaded from: classes7.dex */
public final class C0180r4 {

    /* JADX INFO: renamed from: a */
    public final C0193s7 f977a;

    /* JADX INFO: renamed from: b */
    public final C0234w8 f978b;

    /* JADX INFO: renamed from: c */
    public final C0157p1 f979c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0029c5 f980d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0087i1 f981e;

    /* JADX INFO: renamed from: a.r4$a */
    /* JADX INFO: loaded from: classes11.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.interactor.OrderScreenInteractor", m151441f = "OrderScreenInteractor.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, 76, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "getOrderScreenData$SPaySDK_release")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        public Object f982l;

        /* JADX INFO: renamed from: m */
        public Object f983m;

        /* JADX INFO: renamed from: n */
        public Object f984n;

        /* JADX INFO: renamed from: o */
        public Object f985o;

        /* JADX INFO: renamed from: p */
        public C0211u5 f986p;

        /* JADX INFO: renamed from: q */
        public C0180r4 f987q;

        /* JADX INFO: renamed from: r */
        public /* synthetic */ Object f988r;

        /* JADX INFO: renamed from: t */
        public int f990t;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f988r = obj;
            this.f990t |= Integer.MIN_VALUE;
            return C0180r4.this.m133a(null, null, this);
        }
    }

    public C0180r4(C0193s7 getListOfCardsWithOrderIdUseCase, C0234w8 getListOfCardsWithPurchaseUseCase, C0157p1 getPaymentPlanBnplUseCase, InterfaceC0029c5 sPayStorage, InterfaceC0087i1 sPayDataContract) {
        Intrinsics.m151744j(getListOfCardsWithOrderIdUseCase, "getListOfCardsWithOrderIdUseCase");
        Intrinsics.m151744j(getListOfCardsWithPurchaseUseCase, "getListOfCardsWithPurchaseUseCase");
        Intrinsics.m151744j(getPaymentPlanBnplUseCase, "getPaymentPlanBnplUseCase");
        Intrinsics.m151744j(sPayStorage, "sPayStorage");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        this.f977a = getListOfCardsWithOrderIdUseCase;
        this.f978b = getListOfCardsWithPurchaseUseCase;
        this.f979c = getPaymentPlanBnplUseCase;
        this.f980d = sPayStorage;
        this.f981e = sPayDataContract;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0115  */
    /* JADX WARN: Code duplicated, block: B:40:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0150  */
    /* JADX WARN: Code duplicated, block: B:46:0x0182  */
    /* JADX WARN: Code duplicated, block: B:48:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public final Object m133a(C0211u5 c0211u5, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        a aVar;
        C0180r4 c0180r4;
        C0180r4 c0180r5;
        C0211u5 c0211u6;
        CoroutineDispatcher coroutineDispatcher2;
        C0211u5 c0211u7;
        CoroutineDispatcher coroutineDispatcher3;
        Object obj;
        C0211u5 c0211u8;
        Flow flowM159074F;
        CoroutineDispatcher coroutineDispatcher4;
        C0211u5 c0211u9;
        C0211u5 c0211u10;
        C0180r4 c0180r6;
        Flow flow;
        C0211u5 c0211u11;
        CoroutineDispatcher coroutineDispatcher5;
        C0180r4 c0180r7;
        Flow flow2;
        Object objM158413g;
        C0211u5 c0211u12 = c0211u5;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i3 = aVar.f990t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aVar.f990t = i3 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f988r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = aVar.f990t;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            ListOfCardsWithOrderIdRequestBody listOfCardsWithOrderIdRequestBody = c0211u12.f1112a;
            if (listOfCardsWithOrderIdRequestBody == null && c0211u12.f1113b == null) {
                Timber.INSTANCE.mo168038a(ListOfCardsWithOrderIdRequestBody.class + " and " + ListOfCardsWithPurchaseRequestBody.class + " is null", new Object[0]);
            } else if (listOfCardsWithOrderIdRequestBody == null || c0211u12.f1113b == null) {
                if (listOfCardsWithOrderIdRequestBody != null) {
                    C0193s7 c0193s7 = this.f977a;
                    C0032c8 c0032c8 = new C0032c8(c0211u12.f1115d, listOfCardsWithOrderIdRequestBody);
                    aVar.f982l = this;
                    aVar.f983m = c0211u12;
                    coroutineDispatcher3 = coroutineDispatcher;
                    aVar.f984n = coroutineDispatcher3;
                    aVar.f985o = c0211u12;
                    aVar.f986p = c0211u12;
                    aVar.f987q = this;
                    aVar.f990t = 1;
                    Dispatchers.m158454b();
                    c0193s7.getClass();
                    Flow flowM159074F2 = FlowKt.m159074F(new C0093i7(c0193s7, c0032c8, null));
                    if (flowM159074F2 == objF) {
                        return objF;
                    }
                    c0180r4 = this;
                    c0180r5 = c0180r4;
                    c0211u6 = c0211u12;
                    obj = flowM159074F2;
                    c0211u8 = c0211u6;
                    flow = (Flow) obj;
                    if (flow == null) {
                        CoroutineDispatcher coroutineDispatcher6 = coroutineDispatcher3;
                        c0211u7 = c0211u12;
                        c0211u12 = c0211u8;
                        coroutineDispatcher2 = coroutineDispatcher6;
                    } else {
                        c0211u11 = c0211u12;
                        coroutineDispatcher5 = coroutineDispatcher3;
                        c0180r7 = c0180r4;
                        flow2 = flow;
                    }
                    aVar.f982l = c0211u6;
                    aVar.f983m = null;
                    aVar.f984n = null;
                    aVar.f985o = null;
                    aVar.f986p = null;
                    aVar.f987q = null;
                    aVar.f990t = 3;
                    c0180r7.getClass();
                    objM158413g = CoroutineScopeKt.m158413g(new C0111k5(c0211u11, flow2, c0180r7, coroutineDispatcher5, null), aVar);
                    if (objM158413g != IntrinsicsKt.m151432f()) {
                        objM158413g = Unit.f175455a;
                    }
                    if (objM158413g == objF) {
                        return objF;
                    }
                } else {
                    c0180r4 = this;
                    c0180r5 = c0180r4;
                    c0211u6 = c0211u12;
                    coroutineDispatcher2 = coroutineDispatcher;
                    c0211u7 = c0211u6;
                }
                C0234w8 c0234w8 = c0180r5.f978b;
                String str = c0211u12.f1115d;
                ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody = c0211u12.f1113b;
                Intrinsics.m151741g(listOfCardsWithPurchaseRequestBody);
                C0045e c0045e = new C0045e(str, listOfCardsWithPurchaseRequestBody);
                aVar.f982l = c0211u7;
                aVar.f983m = coroutineDispatcher2;
                aVar.f984n = c0211u6;
                aVar.f985o = c0180r4;
                aVar.f986p = null;
                aVar.f987q = null;
                aVar.f990t = 2;
                Dispatchers.m158454b();
                c0234w8.getClass();
                flowM159074F = FlowKt.m159074F(new C0134m8(c0234w8, c0045e, null));
                if (flowM159074F == objF) {
                    return objF;
                }
                coroutineDispatcher4 = coroutineDispatcher2;
                c0211u9 = c0211u6;
                c0211u10 = c0211u7;
                obj2 = flowM159074F;
                c0180r6 = c0180r4;
                c0180r7 = c0180r6;
                coroutineDispatcher5 = coroutineDispatcher4;
                c0211u11 = c0211u10;
                flow2 = (Flow) obj2;
                c0211u6 = c0211u9;
                aVar.f982l = c0211u6;
                aVar.f983m = null;
                aVar.f984n = null;
                aVar.f985o = null;
                aVar.f986p = null;
                aVar.f987q = null;
                aVar.f990t = 3;
                c0180r7.getClass();
                objM158413g = CoroutineScopeKt.m158413g(new C0111k5(c0211u11, flow2, c0180r7, coroutineDispatcher5, null), aVar);
                if (objM158413g != IntrinsicsKt.m151432f()) {
                    objM158413g = Unit.f175455a;
                }
                if (objM158413g == objF) {
                    return objF;
                }
            } else {
                Timber.INSTANCE.mo168038a(ListOfCardsWithOrderIdRequestBody.class + " and " + ListOfCardsWithPurchaseRequestBody.class + " both are not null", new Object[0]);
            }
            this.f980d.mo31a(C0020b7.m16a());
        } else if (i4 == 1) {
            C0180r4 c0180r8 = aVar.f987q;
            c0211u8 = aVar.f986p;
            c0211u6 = (C0211u5) aVar.f985o;
            CoroutineDispatcher coroutineDispatcher7 = (CoroutineDispatcher) aVar.f984n;
            C0211u5 c0211u13 = (C0211u5) aVar.f983m;
            c0180r5 = (C0180r4) aVar.f982l;
            ResultKt.m150695b(obj2);
            c0180r4 = c0180r8;
            c0211u12 = c0211u13;
            obj = obj2;
            coroutineDispatcher3 = coroutineDispatcher7;
            flow = (Flow) obj;
            if (flow == null) {
                CoroutineDispatcher coroutineDispatcher8 = coroutineDispatcher3;
                c0211u7 = c0211u12;
                c0211u12 = c0211u8;
                coroutineDispatcher2 = coroutineDispatcher8;
                C0234w8 c0234w9 = c0180r5.f978b;
                String str2 = c0211u12.f1115d;
                ListOfCardsWithPurchaseRequestBody listOfCardsWithPurchaseRequestBody2 = c0211u12.f1113b;
                Intrinsics.m151741g(listOfCardsWithPurchaseRequestBody2);
                C0045e c0045e2 = new C0045e(str2, listOfCardsWithPurchaseRequestBody2);
                aVar.f982l = c0211u7;
                aVar.f983m = coroutineDispatcher2;
                aVar.f984n = c0211u6;
                aVar.f985o = c0180r4;
                aVar.f986p = null;
                aVar.f987q = null;
                aVar.f990t = 2;
                Dispatchers.m158454b();
                c0234w9.getClass();
                flowM159074F = FlowKt.m159074F(new C0134m8(c0234w9, c0045e2, null));
                if (flowM159074F == objF) {
                    return objF;
                }
                coroutineDispatcher4 = coroutineDispatcher2;
                c0211u9 = c0211u6;
                c0211u10 = c0211u7;
                obj2 = flowM159074F;
                c0180r6 = c0180r4;
                c0180r7 = c0180r6;
                coroutineDispatcher5 = coroutineDispatcher4;
                c0211u11 = c0211u10;
                flow2 = (Flow) obj2;
                c0211u6 = c0211u9;
            } else {
                c0211u11 = c0211u12;
                coroutineDispatcher5 = coroutineDispatcher3;
                c0180r7 = c0180r4;
                flow2 = flow;
            }
            aVar.f982l = c0211u6;
            aVar.f983m = null;
            aVar.f984n = null;
            aVar.f985o = null;
            aVar.f986p = null;
            aVar.f987q = null;
            aVar.f990t = 3;
            c0180r7.getClass();
            objM158413g = CoroutineScopeKt.m158413g(new C0111k5(c0211u11, flow2, c0180r7, coroutineDispatcher5, null), aVar);
            if (objM158413g != IntrinsicsKt.m151432f()) {
                objM158413g = Unit.f175455a;
            }
            if (objM158413g == objF) {
                return objF;
            }
        } else if (i4 == 2) {
            c0180r6 = (C0180r4) aVar.f985o;
            c0211u9 = (C0211u5) aVar.f984n;
            coroutineDispatcher4 = (CoroutineDispatcher) aVar.f983m;
            c0211u10 = (C0211u5) aVar.f982l;
            ResultKt.m150695b(obj2);
            c0180r7 = c0180r6;
            coroutineDispatcher5 = coroutineDispatcher4;
            c0211u11 = c0211u10;
            flow2 = (Flow) obj2;
            c0211u6 = c0211u9;
            aVar.f982l = c0211u6;
            aVar.f983m = null;
            aVar.f984n = null;
            aVar.f985o = null;
            aVar.f986p = null;
            aVar.f987q = null;
            aVar.f990t = 3;
            c0180r7.getClass();
            objM158413g = CoroutineScopeKt.m158413g(new C0111k5(c0211u11, flow2, c0180r7, coroutineDispatcher5, null), aVar);
            if (objM158413g != IntrinsicsKt.m151432f()) {
                objM158413g = Unit.f175455a;
            }
            if (objM158413g == objF) {
                return objF;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj2);
        }
        return Unit.f175455a;
    }
}

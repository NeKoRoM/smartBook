package p000a;

import androidx.p504lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import p012b.AbstractC3742q;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.OrderAmount;
import spay.sdk.domain.model.response.OrderScreenDataResponse;
import spay.sdk.domain.model.response.PaymentPlanBnplResponseBody;
import spay.sdk.domain.model.response.bnpl.BnplPayment;
import spay.sdk.domain.model.response.bnpl.GraphBnpl;

/* JADX INFO: renamed from: a.x */
/* JADX INFO: loaded from: classes11.dex */
public final class C0235x extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final C0127m1 f1236h;

    /* JADX INFO: renamed from: i */
    public final C0081h5 f1237i;

    /* JADX INFO: renamed from: j */
    public final StateFlow f1238j;

    /* JADX INFO: renamed from: k */
    public final StateFlow f1239k;

    /* JADX INFO: renamed from: l */
    public final StateFlow f1240l;

    /* JADX INFO: renamed from: m */
    public final StateFlow f1241m;

    /* JADX INFO: renamed from: n */
    public final MutableStateFlow f1242n;

    /* JADX INFO: renamed from: o */
    public final StateFlow f1243o;

    /* JADX INFO: renamed from: a.x$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7 f1244a;

        /* JADX INFO: renamed from: b */
        public final long f1245b;

        /* JADX INFO: renamed from: c */
        public final String f1246c;

        /* JADX INFO: renamed from: d */
        public final boolean f1247d;

        /* JADX INFO: renamed from: e */
        public final boolean f1248e;

        public a(InterfaceC0153o7 title, long j3, String currency, boolean z2, boolean z3) {
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(currency, "currency");
            this.f1244a = title;
            this.f1245b = j3;
            this.f1246c = currency;
            this.f1247d = z2;
            this.f1248e = z3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f1244a, aVar.f1244a) && this.f1245b == aVar.f1245b && Intrinsics.m151739e(this.f1246c, aVar.f1246c) && this.f1247d == aVar.f1247d && this.f1248e == aVar.f1248e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public final int hashCode() {
            int iM152a = C0239x3.m152a(this.f1246c, (AbstractC3742q.m42684a(this.f1245b) + (this.f1244a.hashCode() * 31)) * 31);
            boolean z2 = this.f1247d;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = (iM152a + r2) * 31;
            boolean z3 = this.f1248e;
            return i3 + (z3 ? 1 : z3);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BnplGraphStep(title=");
            sb.append(this.f1244a);
            sb.append(", amount=");
            sb.append(this.f1245b);
            sb.append(", currency=");
            sb.append(this.f1246c);
            sb.append(", isBold=");
            sb.append(this.f1247d);
            sb.append(", isLast=");
            return C0225w.m145a(sb, this.f1248e, ')');
        }
    }

    /* JADX INFO: renamed from: a.x$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f1249a;

        /* JADX INFO: renamed from: b */
        public final String f1250b;

        public b(long j3, String str) {
            this.f1249a = j3;
            this.f1250b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f1249a == bVar.f1249a && Intrinsics.m151739e(this.f1250b, bVar.f1250b);
        }

        public final int hashCode() {
            int iM42684a = AbstractC3742q.m42684a(this.f1249a) * 31;
            String str = this.f1250b;
            return iM42684a + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BnplSum(sum=");
            sb.append(this.f1249a);
            sb.append(", currency=");
            return C0245y.m153a(sb, this.f1250b, ')');
        }
    }

    /* JADX INFO: renamed from: a.x$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class c {

        /* JADX INFO: renamed from: a.x$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public final String f1251a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String uri) {
                super(0);
                Intrinsics.m151744j(uri, "uri");
                this.f1251a = uri;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.m151739e(this.f1251a, ((a) obj).f1251a);
            }

            public final int hashCode() {
                return this.f1251a.hashCode();
            }

            public final String toString() {
                return C0245y.m153a(new StringBuilder("BnplAgreementScreen(uri="), this.f1251a, ')');
            }
        }

        /* JADX INFO: renamed from: a.x$c$b */
        /* JADX INFO: loaded from: classes10.dex */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f1252a = new b();

            public b() {
                super(0);
            }
        }

        public c() {
        }

        public /* synthetic */ c(int i3) {
            this();
        }
    }

    /* JADX INFO: renamed from: a.x$d */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$agreementConditions$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {78}, m151443m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<PaymentPlanBnplResponseBody, Continuation<? super C0223v7>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1253l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f1254m;

        public d(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            d dVar = C0235x.this.new d(continuation);
            dVar.f1254m = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((d) create((PaymentPlanBnplResponseBody) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String offerText;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1253l;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0223v7 c0223v7 = (C0223v7) this.f1254m;
                ResultKt.m150695b(obj);
                return c0223v7;
            }
            ResultKt.m150695b(obj);
            PaymentPlanBnplResponseBody paymentPlanBnplResponseBody = (PaymentPlanBnplResponseBody) this.f1254m;
            C0223v7 c0223v7M51a = (paymentPlanBnplResponseBody == null || (offerText = paymentPlanBnplResponseBody.getOfferText()) == null) ? null : C0053e7.m51a(offerText);
            if (c0223v7M51a != null) {
                C0081h5 c0081h5 = C0235x.this.f1237i;
                C0181r5 c0181r5 = new C0181r5(c0223v7M51a.f1212b);
                this.f1254m = c0223v7M51a;
                this.f1253l = 1;
                if (AbstractC0120l4.m113b(c0081h5, c0181r5, false, this, 6) == objF) {
                    return objF;
                }
            }
            return c0223v7M51a;
        }
    }

    /* JADX INFO: renamed from: a.x$e */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$currency$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<OrderScreenDataResponse, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f1256l;

        public e(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            e eVar = new e(continuation);
            eVar.f1256l = obj;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((e) create((OrderScreenDataResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ListOfCardsResponseBody listOfCardsResponseBody;
            OrderAmount orderAmount;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            OrderScreenDataResponse orderScreenDataResponse = (OrderScreenDataResponse) this.f1256l;
            if (orderScreenDataResponse == null || (listOfCardsResponseBody = orderScreenDataResponse.getListOfCardsResponseBody()) == null || (orderAmount = listOfCardsResponseBody.getOrderAmount()) == null) {
                return null;
            }
            return orderAmount.getCurrency();
        }
    }

    /* JADX INFO: renamed from: a.x$f */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$graphBnplTotal$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<List<? extends a>, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f1257l;

        public f(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            f fVar = new f(continuation);
            fVar.f1257l = obj;
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((f) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            List list = (List) this.f1257l;
            return String.valueOf(list != null ? Boxing.m151437e(list.size()) : null);
        }
    }

    /* JADX INFO: renamed from: a.x$g */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$paymentPlan$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function2<OrderScreenDataResponse, Continuation<? super PaymentPlanBnplResponseBody>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f1258l;

        public g(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            g gVar = new g(continuation);
            gVar.f1258l = obj;
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((g) create((OrderScreenDataResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            OrderScreenDataResponse orderScreenDataResponse = (OrderScreenDataResponse) this.f1258l;
            if (orderScreenDataResponse != null) {
                return orderScreenDataResponse.getPaymentPlanBnplResponseBody();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a.x$h */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$paymentsList$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class h extends SuspendLambda implements Function2<PaymentPlanBnplResponseBody, Continuation<? super List<? extends a>>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f1259l;

        public h(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            h hVar = new h(continuation);
            hVar.f1259l = obj;
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((h) create((PaymentPlanBnplResponseBody) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GraphBnpl graphBnpl;
            List<BnplPayment> payments;
            InterfaceC0153o7 bVar;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            PaymentPlanBnplResponseBody paymentPlanBnplResponseBody = (PaymentPlanBnplResponseBody) this.f1259l;
            if (paymentPlanBnplResponseBody == null || (graphBnpl = paymentPlanBnplResponseBody.getGraphBnpl()) == null || (payments = graphBnpl.getPayments()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(payments, 10));
            int i3 = 0;
            for (Object obj2 : payments) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                BnplPayment bnplPayment = (BnplPayment) obj2;
                if (i3 == 0) {
                    bVar = C0253y7.m156a(R.string.f191516j);
                } else {
                    String text = bnplPayment.getDate();
                    Intrinsics.m151744j(text, "text");
                    bVar = new InterfaceC0153o7.b(text);
                }
                arrayList.add(new a(bVar, bnplPayment.getAmount(), bnplPayment.getCurrencyCode(), i3 == 0, i3 == paymentPlanBnplResponseBody.getGraphBnpl().getPayments().size() - 1));
                i3 = i4;
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: a.x$i */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$paymentsTotalSum$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class i extends SuspendLambda implements Function2<List<? extends a>, Continuation<? super Long>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f1260l;

        public i(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            i iVar = new i(continuation);
            iVar.f1260l = obj;
            return iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((i) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            List list = (List) this.f1260l;
            if (list == null) {
                return null;
            }
            Iterator it = list.iterator();
            long j3 = 0;
            while (it.hasNext()) {
                j3 += ((a) it.next()).f1245b;
            }
            return Boxing.m151438f(j3);
        }
    }

    /* JADX INFO: renamed from: a.x$j */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.BnplBottomSheetViewModel$totalSum$1", m151441f = "BnplBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function3<Long, String, Continuation<? super b>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Long f1261l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ String f1262m;

        public j(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            j jVar = new j((Continuation) obj3);
            jVar.f1261l = (Long) obj;
            jVar.f1262m = (String) obj2;
            return jVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            Long l2 = this.f1261l;
            String str = this.f1262m;
            if (l2 != null) {
                return new b(l2.longValue(), str);
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0235x(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0127m1 bnplHandler, C0081h5 getAgreementLinksTitlesUseCase) {
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        Intrinsics.m151744j(getAgreementLinksTitlesUseCase, "getAgreementLinksTitlesUseCase");
        this.f1236h = bnplHandler;
        this.f1237i = getAgreementLinksTitlesUseCase;
        StateFlow stateFlowMo85f = sPayDataContract.mo85f();
        Flow flowM159081M = FlowKt.m159081M(stateFlowMo85f, new g(null));
        CoroutineScope coroutineScopeM31475a = ViewModelKt.m31475a(this);
        SharingStarted.Companion companion = SharingStarted.INSTANCE;
        StateFlow stateFlowM159094Z = FlowKt.m159094Z(flowM159081M, coroutineScopeM31475a, SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f1238j = stateFlowM159094Z;
        StateFlow stateFlowM159094Z2 = FlowKt.m159094Z(FlowKt.m159081M(stateFlowM159094Z, new h(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f1239k = stateFlowM159094Z2;
        StateFlow stateFlowM159094Z3 = FlowKt.m159094Z(FlowKt.m159081M(stateFlowM159094Z2, new i(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        FlowKt.m159094Z(FlowKt.m159081M(stateFlowM159094Z2, new f(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f1240l = FlowKt.m159094Z(FlowKt.m159081M(stateFlowM159094Z, new d(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f1241m = FlowKt.m159094Z(FlowKt.m159111l(stateFlowM159094Z3, FlowKt.m159094Z(FlowKt.m159081M(stateFlowMo85f, new e(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null), new j(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f1242n = mutableStateFlowM159308a;
        this.f1243o = FlowKt.m159099c(mutableStateFlowM159308a);
        AbstractC0058f2.m52i(this, EnumC0095j.f546v);
    }
}

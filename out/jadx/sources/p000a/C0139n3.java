package p000a;

import androidx.p504lifecycle.ViewModelKt;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.C27904a;
import spay.sdk.SPaySdkApp;
import spay.sdk.domain.model.response.ListOfCardsResponseBody;
import spay.sdk.domain.model.response.OrderAmount;
import spay.sdk.domain.model.response.OrderScreenDataResponse;
import spay.sdk.domain.model.response.PaymentPlanBnplResponseBody;
import spay.sdk.domain.model.response.PaymentToolInfo;
import spay.sdk.domain.model.response.UserInfo;
import spay.sdk.domain.model.response.bnpl.BnplPayment;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;
import spay.sdk.domain.model.response.bnpl.GraphBnpl;

/* JADX INFO: renamed from: a.n3 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C0139n3 extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final C0127m1 f755h;

    /* JADX INFO: renamed from: i */
    public final MutableStateFlow f756i;

    /* JADX INFO: renamed from: j */
    public final StateFlow f757j;

    /* JADX INFO: renamed from: k */
    public final StateFlow f758k;

    /* JADX INFO: renamed from: l */
    public final StateFlow f759l;

    /* JADX INFO: renamed from: m */
    public final StateFlow f760m;

    /* JADX INFO: renamed from: n */
    public final StateFlow f761n;

    /* JADX INFO: renamed from: o */
    public final StateFlow f762o;

    /* JADX INFO: renamed from: p */
    public final StateFlow f763p;

    /* JADX INFO: renamed from: q */
    public final StateFlow f764q;

    /* JADX INFO: renamed from: r */
    public final StateFlow f765r;

    /* JADX INFO: renamed from: s */
    public final MutableStateFlow f766s;

    /* JADX INFO: renamed from: t */
    public final StateFlow f767t;

    /* JADX INFO: renamed from: u */
    public final MutableStateFlow f768u;

    /* JADX INFO: renamed from: v */
    public final StateFlow f769v;

    /* JADX INFO: renamed from: a.n3$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7 f770a;

        /* JADX INFO: renamed from: b */
        public final String f771b;

        /* JADX INFO: renamed from: c */
        public final Long f772c;

        /* JADX INFO: renamed from: d */
        public final Boolean f773d;

        /* JADX INFO: renamed from: e */
        public final boolean f774e;

        /* JADX INFO: renamed from: f */
        public final ButtonBnpl f775f;

        public /* synthetic */ a(InterfaceC0153o7.a aVar, String str, Long l2, Boolean bool, ButtonBnpl buttonBnpl, int i3) {
            this((i3 & 1) != 0 ? null : aVar, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : l2, (i3 & 8) != 0 ? null : bool, (i3 & 16) != 0, (i3 & 32) != 0 ? null : buttonBnpl);
        }

        public a(InterfaceC0153o7.a aVar, String str, Long l2, Boolean bool, boolean z2, ButtonBnpl buttonBnpl) {
            this.f770a = aVar;
            this.f771b = str;
            this.f772c = l2;
            this.f773d = bool;
            this.f774e = z2;
            this.f775f = buttonBnpl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f770a, aVar.f770a) && Intrinsics.m151739e(this.f771b, aVar.f771b) && Intrinsics.m151739e(this.f772c, aVar.f772c) && Intrinsics.m151739e(this.f773d, aVar.f773d) && this.f774e == aVar.f774e && Intrinsics.m151739e(this.f775f, aVar.f775f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r2v10, types: [int] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v16 */
        public final int hashCode() {
            InterfaceC0153o7 interfaceC0153o7 = this.f770a;
            int iHashCode = (interfaceC0153o7 == null ? 0 : interfaceC0153o7.hashCode()) * 31;
            String str = this.f771b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l2 = this.f772c;
            int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Boolean bool = this.f773d;
            int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
            boolean z2 = this.f774e;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = (iHashCode4 + r2) * 31;
            ButtonBnpl buttonBnpl = this.f775f;
            return i3 + (buttonBnpl != null ? buttonBnpl.hashCode() : 0);
        }

        public final String toString() {
            return "BnplButtonData(totalAmount=" + this.f770a + ", numOfPayments=" + this.f771b + ", payment=" + this.f772c + ", isButtonEnable=" + this.f773d + ", isButtonVisible=" + this.f774e + ", bnplButton=" + this.f775f + ')';
        }
    }

    /* JADX INFO: renamed from: a.n3$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7.b f776a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0153o7.a f777b;

        /* JADX INFO: renamed from: c */
        public final String f778c;

        public b(InterfaceC0153o7.b name, InterfaceC0153o7.a number, String str) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(number, "number");
            this.f776a = name;
            this.f777b = number;
            this.f778c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f776a, bVar.f776a) && Intrinsics.m151739e(this.f777b, bVar.f777b) && Intrinsics.m151739e(this.f778c, bVar.f778c);
        }

        public final int hashCode() {
            int iHashCode = (this.f777b.hashCode() + (this.f776a.f848a.hashCode() * 31)) * 31;
            String str = this.f778c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CardData(name=");
            sb.append(this.f776a);
            sb.append(", number=");
            sb.append(this.f777b);
            sb.append(", image=");
            return C0245y.m153a(sb, this.f778c, ')');
        }
    }

    /* JADX INFO: renamed from: a.n3$c */
    /* JADX INFO: loaded from: classes4.dex */
    public enum c {
        ONE_CARD,
        SEVERAL_CARDS
    }

    /* JADX INFO: renamed from: a.n3$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7.a f782a;

        /* JADX INFO: renamed from: b */
        public final int f783b;

        public d(InterfaceC0153o7.a name, int i3) {
            Intrinsics.m151744j(name, "name");
            this.f782a = name;
            this.f783b = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f782a, dVar.f782a) && this.f783b == dVar.f783b;
        }

        public final int hashCode() {
            return this.f783b + (this.f782a.hashCode() * 31);
        }

        public final String toString() {
            return "ClientData(name=" + this.f782a + ", icon=" + this.f783b + ')';
        }
    }

    /* JADX INFO: renamed from: a.n3$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7.b f784a;

        /* JADX INFO: renamed from: b */
        public final String f785b;

        public e(InterfaceC0153o7.b name, String str) {
            Intrinsics.m151744j(name, "name");
            this.f784a = name;
            this.f785b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.m151739e(this.f784a, eVar.f784a) && Intrinsics.m151739e(this.f785b, eVar.f785b);
        }

        public final int hashCode() {
            int iHashCode = this.f784a.f848a.hashCode() * 31;
            String str = this.f785b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MerchantData(name=");
            sb.append(this.f784a);
            sb.append(", logo=");
            return C0245y.m153a(sb, this.f785b, ')');
        }
    }

    /* JADX INFO: renamed from: a.n3$f */
    /* JADX INFO: loaded from: classes.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$bnplPaymentPlan$1", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<OrderScreenDataResponse, Continuation<? super PaymentPlanBnplResponseBody>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f786l;

        public f(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            f fVar = new f(continuation);
            fVar.f786l = obj;
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((f) create((OrderScreenDataResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            OrderScreenDataResponse orderScreenDataResponse = (OrderScreenDataResponse) this.f786l;
            if (orderScreenDataResponse != null) {
                return orderScreenDataResponse.getPaymentPlanBnplResponseBody();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a.n3$g */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$cardData$1", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function3<ListOfCardsResponseBody, Integer, Continuation<? super b>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ ListOfCardsResponseBody f787l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Integer f788m;

        public g(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            g gVar = new g((Continuation) obj3);
            gVar.f787l = (ListOfCardsResponseBody) obj;
            gVar.f788m = (Integer) obj2;
            return gVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<PaymentToolInfo> paymentToolInfo;
            PaymentToolInfo paymentToolInfo2;
            List<PaymentToolInfo> paymentToolInfo3;
            PaymentToolInfo paymentToolInfo4;
            List<PaymentToolInfo> paymentToolInfo5;
            PaymentToolInfo paymentToolInfo6;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            ListOfCardsResponseBody listOfCardsResponseBody = this.f787l;
            Integer num = this.f788m;
            String cardLogoUrl = null;
            if (num == null) {
                return null;
            }
            String text = (listOfCardsResponseBody == null || (paymentToolInfo5 = listOfCardsResponseBody.getPaymentToolInfo()) == null || (paymentToolInfo6 = paymentToolInfo5.get(num.intValue())) == null) ? null : paymentToolInfo6.getPaymentSystemType();
            if (text == null) {
                text = "";
            }
            Intrinsics.m151744j(text, "text");
            InterfaceC0153o7.b bVar = new InterfaceC0153o7.b(text);
            int i3 = R.string.f191524n;
            String cardNumber = (listOfCardsResponseBody == null || (paymentToolInfo3 = listOfCardsResponseBody.getPaymentToolInfo()) == null || (paymentToolInfo4 = paymentToolInfo3.get(num.intValue())) == null) ? null : paymentToolInfo4.getCardNumber();
            Object[] args = {cardNumber != null ? cardNumber : ""};
            Intrinsics.m151744j(args, "args");
            InterfaceC0153o7.a aVar = new InterfaceC0153o7.a(i3, ArraysKt.m151013y1(args));
            if (listOfCardsResponseBody != null && (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) != null && (paymentToolInfo2 = paymentToolInfo.get(num.intValue())) != null) {
                cardLogoUrl = paymentToolInfo2.getCardLogoUrl();
            }
            return new b(bVar, aVar, cardLogoUrl);
        }
    }

    /* JADX INFO: renamed from: a.n3$h */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$listOfCards$1", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<OrderScreenDataResponse, Continuation<? super ListOfCardsResponseBody>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f789l;

        public h(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            h hVar = new h(continuation);
            hVar.f789l = obj;
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((h) create((OrderScreenDataResponse) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            OrderScreenDataResponse orderScreenDataResponse = (OrderScreenDataResponse) this.f789l;
            if (orderScreenDataResponse != null) {
                return orderScreenDataResponse.getListOfCardsResponseBody();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a.n3$i */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class i implements Flow<d> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Flow f790b;

        /* JADX INFO: renamed from: a.n3$i$a */
        /* JADX INFO: loaded from: classes7.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f791b;

            /* JADX INFO: renamed from: a.n3$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes11.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$special$$inlined$map$1$2", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28205a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f792l;

                /* JADX INFO: renamed from: m */
                public int f793m;

                public C28205a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f792l = obj;
                    this.f793m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector) {
                this.f791b = flowCollector;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28205a c28205a;
                int i3;
                if (continuation instanceof C28205a) {
                    c28205a = (C28205a) continuation;
                    int i4 = c28205a.f793m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c28205a.f793m = i4 - Integer.MIN_VALUE;
                    } else {
                        c28205a = new C28205a(continuation);
                    }
                } else {
                    c28205a = new C28205a(continuation);
                }
                Object obj2 = c28205a.f792l;
                Object objF = IntrinsicsKt.m151432f();
                int i5 = c28205a.f793m;
                if (i5 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f791b;
                    ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) obj;
                    UserInfo userInfo = listOfCardsResponseBody.getUserInfo();
                    int i6 = R.string.f191546y;
                    Object[] args = {userInfo.getFirstName(), userInfo.getLastName()};
                    Intrinsics.m151744j(args, "args");
                    InterfaceC0153o7.a aVar = new InterfaceC0153o7.a(i6, ArraysKt.m151013y1(args));
                    Integer gender = listOfCardsResponseBody.getUserInfo().getGender();
                    if (gender != null && gender.intValue() == 1) {
                        i3 = R.drawable.f191199h;
                    } else {
                        i3 = (gender != null && gender.intValue() == 2) ? R.drawable.f191197g : R.drawable.f191201i;
                    }
                    d dVar = new d(aVar, i3);
                    c28205a.f793m = 1;
                    if (flowCollector.emit(dVar, c28205a) == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        public i(Flow flow) {
            this.f790b = flow;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f790b.collect(new a(flowCollector), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.n3$j */
    /* JADX INFO: loaded from: classes4.dex */
    @SourceDebugExtension
    public static final class j implements Flow<Boolean> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StateFlow f795b;

        /* JADX INFO: renamed from: a.n3$j$a */
        /* JADX INFO: loaded from: classes14.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f796b;

            /* JADX INFO: renamed from: a.n3$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes12.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$special$$inlined$map$2$2", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28206a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f797l;

                /* JADX INFO: renamed from: m */
                public int f798m;

                public C28206a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f797l = obj;
                    this.f798m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector) {
                this.f796b = flowCollector;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28206a c28206a;
                List<PaymentToolInfo> paymentToolInfo;
                if (continuation instanceof C28206a) {
                    c28206a = (C28206a) continuation;
                    int i3 = c28206a.f798m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c28206a.f798m = i3 - Integer.MIN_VALUE;
                    } else {
                        c28206a = new C28206a(continuation);
                    }
                } else {
                    c28206a = new C28206a(continuation);
                }
                Object obj2 = c28206a.f797l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = c28206a.f798m;
                if (i4 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f796b;
                    ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) obj;
                    Boolean boolM151433a = Boxing.m151433a(((listOfCardsResponseBody == null || (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) == null) ? 0 : paymentToolInfo.size()) > 1);
                    c28206a.f798m = 1;
                    if (flowCollector.emit(boolM151433a, c28206a) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        public j(StateFlow stateFlow) {
            this.f795b = stateFlow;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f795b.collect(new a(flowCollector), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.n3$k */
    @SourceDebugExtension
    public static final class k implements Flow<c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StateFlow f800b;

        /* JADX INFO: renamed from: a.n3$k$a */
        /* JADX INFO: loaded from: classes5.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f801b;

            /* JADX INFO: renamed from: a.n3$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$special$$inlined$map$3$2", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28207a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f802l;

                /* JADX INFO: renamed from: m */
                public int f803m;

                public C28207a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f802l = obj;
                    this.f803m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector) {
                this.f801b = flowCollector;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28207a c28207a;
                c cVar;
                List<PaymentToolInfo> paymentToolInfo;
                if (continuation instanceof C28207a) {
                    c28207a = (C28207a) continuation;
                    int i3 = c28207a.f803m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c28207a.f803m = i3 - Integer.MIN_VALUE;
                    } else {
                        c28207a = new C28207a(continuation);
                    }
                } else {
                    c28207a = new C28207a(continuation);
                }
                Object obj2 = c28207a.f802l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = c28207a.f803m;
                if (i4 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f801b;
                    ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) obj;
                    int size = (listOfCardsResponseBody == null || (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) == null) ? 0 : paymentToolInfo.size();
                    if (size == 1) {
                        cVar = c.ONE_CARD;
                    } else {
                        cVar = size > 1 ? c.SEVERAL_CARDS : null;
                    }
                    c28207a.f803m = 1;
                    if (flowCollector.emit(cVar, c28207a) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        public k(StateFlow stateFlow) {
            this.f800b = stateFlow;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f800b.collect(new a(flowCollector), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.n3$l */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    public static final class l implements Flow<e> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Flow f805b;

        /* JADX INFO: renamed from: a.n3$l$a */
        /* JADX INFO: loaded from: classes12.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f806b;

            /* JADX INFO: renamed from: a.n3$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes2.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$special$$inlined$map$4$2", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28208a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f807l;

                /* JADX INFO: renamed from: m */
                public int f808m;

                public C28208a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f807l = obj;
                    this.f808m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector) {
                this.f806b = flowCollector;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28208a c28208a;
                if (continuation instanceof C28208a) {
                    c28208a = (C28208a) continuation;
                    int i3 = c28208a.f808m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c28208a.f808m = i3 - Integer.MIN_VALUE;
                    } else {
                        c28208a = new C28208a(continuation);
                    }
                } else {
                    c28208a = new C28208a(continuation);
                }
                Object obj2 = c28208a.f807l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = c28208a.f808m;
                if (i4 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f806b;
                    ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) obj;
                    String text = listOfCardsResponseBody.getMerchantName();
                    if (text == null) {
                        text = "";
                    }
                    Intrinsics.m151744j(text, "text");
                    e eVar = new e(new InterfaceC0153o7.b(text), listOfCardsResponseBody.getMerchantLogoUrl());
                    c28208a.f808m = 1;
                    if (flowCollector.emit(eVar, c28208a) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        public l(Flow flow) {
            this.f805b = flow;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f805b.collect(new a(flowCollector), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.n3$m */
    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    public static final class m implements Flow<a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StateFlow f810b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C0139n3 f811c;

        /* JADX INFO: renamed from: a.n3$m$a */
        /* JADX INFO: loaded from: classes5.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f812b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C0139n3 f813c;

            /* JADX INFO: renamed from: a.n3$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes6.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.OrderBottomSheetViewModel$special$$inlined$map$5$2", m151441f = "OrderBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28209a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f814l;

                /* JADX INFO: renamed from: m */
                public int f815m;

                public C28209a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f814l = obj;
                    this.f815m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector, C0139n3 c0139n3) {
                this.f812b = flowCollector;
                this.f813c = c0139n3;
            }

            /* JADX WARN: Code duplicated, block: B:49:0x014d  */
            /* JADX WARN: Code duplicated, block: B:53:0x015a  */
            /* JADX WARN: Code duplicated, block: B:7:0x001a  */
            /* JADX WARN: Code duplicated, block: B:82:0x022a  */
            /* JADX WARN: Code duplicated, block: B:84:0x0248  */
            /* JADX WARN: Code duplicated, block: B:89:0x025c  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28209a c28209a;
                String count;
                ListOfCardsResponseBody listOfCardsResponseBody;
                long jIntValue;
                a aVar;
                OrderAmount orderAmount;
                Integer amount;
                OrderAmount orderAmount2;
                OrderAmount orderAmount3;
                Integer amount2;
                GraphBnpl graphBnpl;
                OrderAmount orderAmount4;
                GraphBnpl graphBnpl2;
                OrderAmount orderAmount5;
                if (continuation instanceof C28209a) {
                    c28209a = (C28209a) continuation;
                    int i3 = c28209a.f815m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c28209a.f815m = i3 - Integer.MIN_VALUE;
                    } else {
                        c28209a = new C28209a(continuation);
                    }
                } else {
                    c28209a = new C28209a(continuation);
                }
                Object obj2 = c28209a.f814l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = c28209a.f815m;
                if (i4 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f812b;
                    PaymentPlanBnplResponseBody paymentPlanBnplResponseBody = (PaymentPlanBnplResponseBody) obj;
                    ListOfCardsResponseBody listOfCardsResponseBody2 = (ListOfCardsResponseBody) this.f813c.f758k.getValue();
                    String currency = (listOfCardsResponseBody2 == null || (orderAmount5 = listOfCardsResponseBody2.getOrderAmount()) == null) ? null : orderAmount5.getCurrency();
                    if (currency == null) {
                        currency = "";
                    }
                    if (((paymentPlanBnplResponseBody == null || (graphBnpl2 = paymentPlanBnplResponseBody.getGraphBnpl()) == null) ? null : graphBnpl2.getCount()) == null || paymentPlanBnplResponseBody.getGraphBnpl().getPayments() == null) {
                        if (paymentPlanBnplResponseBody != null || (graphBnpl = paymentPlanBnplResponseBody.getGraphBnpl()) == null) {
                            count = null;
                        } else {
                            count = graphBnpl.getCount();
                        }
                        if (count != null || paymentPlanBnplResponseBody.getGraphBnpl().getPayments() == null) {
                            c28209a = c28209a;
                            this.f813c.f766s.setValue(C0253y7.m156a(R.string.f191540v));
                            C0139n3 c0139n3 = this.f813c;
                            MutableStateFlow mutableStateFlow = c0139n3.f768u;
                            int i5 = R.string.f191526o;
                            listOfCardsResponseBody = (ListOfCardsResponseBody) c0139n3.f758k.getValue();
                            if (listOfCardsResponseBody != null || (orderAmount = listOfCardsResponseBody.getOrderAmount()) == null || (amount = orderAmount.getAmount()) == null) {
                                jIntValue = 0;
                            } else {
                                jIntValue = amount.intValue();
                            }
                            Object[] args = {C0004a2.m14a(jIntValue), currency};
                            Intrinsics.m151744j(args, "args");
                            mutableStateFlow.setValue(new InterfaceC0153o7.a(i5, ArraysKt.m151013y1(args)));
                            aVar = new a((InterfaceC0153o7.a) null, (String) null, (Long) null, (Boolean) null, (ButtonBnpl) null, 47);
                        } else {
                            C0139n3 c0139n4 = this.f813c;
                            if (c0139n4.f755h.f676d) {
                                c28209a = c28209a;
                                this.f813c.f766s.setValue(C0253y7.m156a(R.string.f191540v));
                                C0139n3 c0139n5 = this.f813c;
                                MutableStateFlow mutableStateFlow2 = c0139n5.f768u;
                                int i6 = R.string.f191526o;
                                listOfCardsResponseBody = (ListOfCardsResponseBody) c0139n5.f758k.getValue();
                                if (listOfCardsResponseBody != null) {
                                    jIntValue = 0;
                                } else {
                                    jIntValue = 0;
                                }
                                Object[] args2 = {C0004a2.m14a(jIntValue), currency};
                                Intrinsics.m151744j(args2, "args");
                                mutableStateFlow2.setValue(new InterfaceC0153o7.a(i6, ArraysKt.m151013y1(args2)));
                                aVar = new a((InterfaceC0153o7.a) null, (String) null, (Long) null, (Boolean) null, (ButtonBnpl) null, 47);
                            } else {
                                c0139n4.f766s.setValue(C0253y7.m156a(R.string.f191540v));
                                C0139n3 c0139n6 = this.f813c;
                                MutableStateFlow mutableStateFlow3 = c0139n6.f768u;
                                int i7 = R.string.f191526o;
                                ListOfCardsResponseBody listOfCardsResponseBody3 = (ListOfCardsResponseBody) c0139n6.f758k.getValue();
                                Object[] args3 = {C0004a2.m14a((listOfCardsResponseBody3 == null || (orderAmount3 = listOfCardsResponseBody3.getOrderAmount()) == null || (amount2 = orderAmount3.getAmount()) == null) ? 0L : amount2.intValue()), currency};
                                Intrinsics.m151744j(args3, "args");
                                mutableStateFlow3.setValue(new InterfaceC0153o7.a(i7, ArraysKt.m151013y1(args3)));
                                int i8 = R.string.f191528p;
                                Iterator<T> it = paymentPlanBnplResponseBody.getGraphBnpl().getPayments().iterator();
                                long amount3 = 0;
                                while (it.hasNext()) {
                                    amount3 = ((BnplPayment) it.next()).getAmount() + amount3;
                                }
                                Long lM151438f = Boxing.m151438f(amount3);
                                ListOfCardsResponseBody listOfCardsResponseBody4 = (ListOfCardsResponseBody) this.f813c.f758k.getValue();
                                String currency2 = (listOfCardsResponseBody4 == null || (orderAmount2 = listOfCardsResponseBody4.getOrderAmount()) == null) ? null : orderAmount2.getCurrency();
                                Object[] args4 = {lM151438f, currency2 != null ? currency2 : ""};
                                Intrinsics.m151744j(args4, "args");
                                aVar = new a(new InterfaceC0153o7.a(i8, ArraysKt.m151013y1(args4)), (String) null, (Long) null, Boxing.m151433a(false), paymentPlanBnplResponseBody.getButtonBnpl(), 22);
                            }
                        }
                        c28209a = c28209a;
                    } else {
                        C0139n3 c0139n7 = this.f813c;
                        if (c0139n7.f755h.f676d) {
                            c0139n7.f766s.setValue(C0253y7.m156a(R.string.f191536t));
                            MutableStateFlow mutableStateFlow4 = this.f813c.f768u;
                            int i9 = R.string.f191526o;
                            Object[] args5 = {C0004a2.m14a(paymentPlanBnplResponseBody.getGraphBnpl().getPayments().get(0).getAmount()), currency};
                            Intrinsics.m151744j(args5, "args");
                            mutableStateFlow4.setValue(new InterfaceC0153o7.a(i9, ArraysKt.m151013y1(args5)));
                            int i10 = R.string.f191528p;
                            Iterator<T> it2 = paymentPlanBnplResponseBody.getGraphBnpl().getPayments().iterator();
                            long amount4 = 0;
                            while (it2.hasNext()) {
                                amount4 += ((BnplPayment) it2.next()).getAmount();
                            }
                            String strM14a = C0004a2.m14a(amount4);
                            ListOfCardsResponseBody listOfCardsResponseBody5 = (ListOfCardsResponseBody) this.f813c.f758k.getValue();
                            String currency3 = (listOfCardsResponseBody5 == null || (orderAmount4 = listOfCardsResponseBody5.getOrderAmount()) == null) ? null : orderAmount4.getCurrency();
                            Object[] args6 = {strM14a, currency3 != null ? currency3 : ""};
                            Intrinsics.m151744j(args6, "args");
                            aVar = new a(new InterfaceC0153o7.a(i10, ArraysKt.m151013y1(args6)), String.valueOf(paymentPlanBnplResponseBody.getGraphBnpl().getPayments().size()), Boxing.m151438f(paymentPlanBnplResponseBody.getGraphBnpl().getPayments().get(0).getAmount()), Boxing.m151433a(true), paymentPlanBnplResponseBody.getButtonBnpl(), 16);
                        } else {
                            if (paymentPlanBnplResponseBody != null) {
                                count = null;
                            } else {
                                count = null;
                            }
                            if (count != null) {
                                c28209a = c28209a;
                                this.f813c.f766s.setValue(C0253y7.m156a(R.string.f191540v));
                                C0139n3 c0139n8 = this.f813c;
                                MutableStateFlow mutableStateFlow5 = c0139n8.f768u;
                                int i11 = R.string.f191526o;
                                listOfCardsResponseBody = (ListOfCardsResponseBody) c0139n8.f758k.getValue();
                                if (listOfCardsResponseBody != null) {
                                    jIntValue = 0;
                                } else {
                                    jIntValue = 0;
                                }
                                Object[] args7 = {C0004a2.m14a(jIntValue), currency};
                                Intrinsics.m151744j(args7, "args");
                                mutableStateFlow5.setValue(new InterfaceC0153o7.a(i11, ArraysKt.m151013y1(args7)));
                                aVar = new a((InterfaceC0153o7.a) null, (String) null, (Long) null, (Boolean) null, (ButtonBnpl) null, 47);
                            } else {
                                c28209a = c28209a;
                                this.f813c.f766s.setValue(C0253y7.m156a(R.string.f191540v));
                                C0139n3 c0139n9 = this.f813c;
                                MutableStateFlow mutableStateFlow6 = c0139n9.f768u;
                                int i12 = R.string.f191526o;
                                listOfCardsResponseBody = (ListOfCardsResponseBody) c0139n9.f758k.getValue();
                                if (listOfCardsResponseBody != null) {
                                    jIntValue = 0;
                                } else {
                                    jIntValue = 0;
                                }
                                Object[] args8 = {C0004a2.m14a(jIntValue), currency};
                                Intrinsics.m151744j(args8, "args");
                                mutableStateFlow6.setValue(new InterfaceC0153o7.a(i12, ArraysKt.m151013y1(args8)));
                                aVar = new a((InterfaceC0153o7.a) null, (String) null, (Long) null, (Boolean) null, (ButtonBnpl) null, 47);
                            }
                            c28209a = c28209a;
                        }
                    }
                    c28209a.f815m = 1;
                    if (flowCollector.emit(aVar, c28209a) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        public m(StateFlow stateFlow, C0139n3 c0139n3) {
            this.f810b = stateFlow;
            this.f811c = c0139n3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f810b.collect(new a(flowCollector, this.f811c), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0139n3(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0127m1 bnplHandler) {
        C27904a.b bVarM167462b;
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(bnplHandler, "bnplHandler");
        this.f755h = bnplHandler;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f756i = mutableStateFlowM159308a;
        StateFlow stateFlowM159099c = FlowKt.m159099c(mutableStateFlowM159308a);
        this.f757j = stateFlowM159099c;
        StateFlow stateFlowMo85f = sPayDataContract.mo85f();
        Flow flowM159081M = FlowKt.m159081M(stateFlowMo85f, new h(null));
        CoroutineScope coroutineScopeM31475a = ViewModelKt.m31475a(this);
        SharingStarted.Companion companion = SharingStarted.INSTANCE;
        StateFlow stateFlowM159094Z = FlowKt.m159094Z(flowM159081M, coroutineScopeM31475a, companion.m159297c(), null);
        this.f758k = stateFlowM159094Z;
        StateFlow stateFlowM159094Z2 = FlowKt.m159094Z(FlowKt.m159081M(stateFlowMo85f, new f(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f759l = FlowKt.m159094Z(new i(FlowKt.m159125z(stateFlowM159094Z)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f760m = FlowKt.m159094Z(FlowKt.m159111l(stateFlowM159094Z, stateFlowM159099c, new g(null)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f761n = FlowKt.m159094Z(new j(stateFlowM159094Z), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), Boolean.FALSE);
        C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
        this.f762o = FlowKt.m159099c(StateFlowKt.m159308a((config == null || (bVarM167462b = config.m167462b()) == null) ? null : bVarM167462b.m167469b()));
        this.f763p = FlowKt.m159094Z(new k(stateFlowM159094Z), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f764q = FlowKt.m159094Z(new l(FlowKt.m159125z(stateFlowM159094Z)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        this.f765r = FlowKt.m159094Z(new m(stateFlowM159094Z2, this), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(null);
        this.f766s = mutableStateFlowM159308a2;
        this.f767t = FlowKt.m159099c(mutableStateFlowM159308a2);
        MutableStateFlow mutableStateFlowM159308a3 = StateFlowKt.m159308a(null);
        this.f768u = mutableStateFlowM159308a3;
        this.f769v = FlowKt.m159099c(mutableStateFlowM159308a3);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: g */
    public final void mo53g(AbstractC0058f2.a aVar) {
        List<PaymentToolInfo> paymentToolInfo;
        MutableStateFlow mutableStateFlow = this.f756i;
        Integer numMo81d = this.f383d.mo81d();
        if (numMo81d == null) {
            ListOfCardsResponseBody listOfCardsResponseBody = (ListOfCardsResponseBody) this.f758k.getValue();
            if (listOfCardsResponseBody == null || (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) == null) {
                numMo81d = null;
            } else {
                Iterator<PaymentToolInfo> it = paymentToolInfo.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (it.next().getPriorityCard()) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 == -1) {
                    numMo81d = null;
                } else {
                    numMo81d = Integer.valueOf(i3);
                }
            }
            if (numMo81d == null) {
                numMo81d = 0;
            }
        }
        mutableStateFlow.setValue(numMo81d);
        AbstractC0058f2.m52i(this, EnumC0095j.f531g);
    }
}

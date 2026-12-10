package p000a;

import androidx.p504lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import spay.sdk.domain.model.response.PaymentToolInfo;
import spay.sdk.domain.model.response.UserInfo;

/* JADX INFO: renamed from: a.v4 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C0220v4 extends AbstractC0058f2 {

    /* JADX INFO: renamed from: h */
    public final MutableStateFlow f1183h;

    /* JADX INFO: renamed from: i */
    public final StateFlow f1184i;

    /* JADX INFO: renamed from: j */
    public final MutableStateFlow f1185j;

    /* JADX INFO: renamed from: k */
    public final StateFlow f1186k;

    /* JADX INFO: renamed from: l */
    public final StateFlow f1187l;

    /* JADX INFO: renamed from: m */
    public final MutableStateFlow f1188m;

    /* JADX INFO: renamed from: a.v4$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a implements AbstractC0058f2.a {

        /* JADX INFO: renamed from: a */
        public final ListOfCardsResponseBody f1189a;

        /* JADX INFO: renamed from: b */
        public final Integer f1190b;

        public a(ListOfCardsResponseBody listOfCardsResponseBody, Integer num) {
            this.f1189a = listOfCardsResponseBody;
            this.f1190b = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f1189a, aVar.f1189a) && Intrinsics.m151739e(this.f1190b, aVar.f1190b);
        }

        public final int hashCode() {
            ListOfCardsResponseBody listOfCardsResponseBody = this.f1189a;
            int iHashCode = (listOfCardsResponseBody == null ? 0 : listOfCardsResponseBody.hashCode()) * 31;
            Integer num = this.f1190b;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public final String toString() {
            return "CardSelectionArgs(data=" + this.f1189a + ", selectedCardIndex=" + this.f1190b + ')';
        }
    }

    /* JADX INFO: renamed from: a.v4$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0153o7.a f1191a;

        /* JADX INFO: renamed from: b */
        public final int f1192b;

        public b(InterfaceC0153o7.a name, int i3) {
            Intrinsics.m151744j(name, "name");
            this.f1191a = name;
            this.f1192b = i3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f1191a, bVar.f1191a) && this.f1192b == bVar.f1192b;
        }

        public final int hashCode() {
            return this.f1192b + (this.f1191a.hashCode() * 31);
        }

        public final String toString() {
            return "UserData(name=" + this.f1191a + ", icon=" + this.f1192b + ')';
        }
    }

    /* JADX INFO: renamed from: a.v4$c */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.CardSelectionBottomSheetViewModel$cardsList$1", m151441f = "CardSelectionBottomSheetViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function3<ListOfCardsResponseBody, Integer, Continuation<? super List<? extends C0217v1>>, Object> {

        /* JADX INFO: renamed from: l */
        public /* synthetic */ ListOfCardsResponseBody f1193l;

        public c(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            c cVar = C0220v4.this.new c((Continuation) obj3);
            cVar.f1193l = (ListOfCardsResponseBody) obj;
            return cVar.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<PaymentToolInfo> paymentToolInfo;
            List<PaymentToolInfo> paymentToolInfo2;
            List<PaymentToolInfo> paymentToolInfo3;
            IntrinsicsKt.m151432f();
            ResultKt.m150695b(obj);
            ListOfCardsResponseBody listOfCardsResponseBody = this.f1193l;
            if (listOfCardsResponseBody == null || (paymentToolInfo = listOfCardsResponseBody.getPaymentToolInfo()) == null) {
                return CollectionsKt.m151042n();
            }
            C0220v4 c0220v4 = C0220v4.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(paymentToolInfo, 10));
            for (PaymentToolInfo paymentToolInfo4 : paymentToolInfo) {
                ListOfCardsResponseBody listOfCardsResponseBody2 = (ListOfCardsResponseBody) c0220v4.f1184i.getValue();
                Integer numValueOf = null;
                int i3 = Intrinsics.m151739e((listOfCardsResponseBody2 == null || (paymentToolInfo3 = listOfCardsResponseBody2.getPaymentToolInfo()) == null) ? null : Integer.valueOf(paymentToolInfo3.indexOf(paymentToolInfo4)), c0220v4.f1185j.getValue()) ? R.color.f191137i : R.color.f191138j;
                ListOfCardsResponseBody listOfCardsResponseBody3 = (ListOfCardsResponseBody) c0220v4.f1184i.getValue();
                if (listOfCardsResponseBody3 != null && (paymentToolInfo2 = listOfCardsResponseBody3.getPaymentToolInfo()) != null) {
                    numValueOf = Integer.valueOf(paymentToolInfo2.indexOf(paymentToolInfo4));
                }
                int i4 = Intrinsics.m151739e(numValueOf, c0220v4.f1185j.getValue()) ? R.drawable.f191193e : R.drawable.f191195f;
                String paymentSystemType = paymentToolInfo4.getPaymentSystemType();
                String str = "";
                String str2 = paymentSystemType == null ? "" : paymentSystemType;
                String cardLogoUrl = paymentToolInfo4.getCardLogoUrl();
                int i5 = R.string.f191524n;
                String cardNumber = paymentToolInfo4.getCardNumber();
                if (cardNumber != null) {
                    str = cardNumber;
                }
                Object[] args = {str};
                Intrinsics.m151744j(args, "args");
                arrayList.add(new C0217v1(i3, i4, str2, cardLogoUrl, new InterfaceC0153o7.a(i5, ArraysKt.m151013y1(args))));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: a.v4$d */
    @SourceDebugExtension
    public static final class d implements Flow<b> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Flow f1195b;

        /* JADX INFO: renamed from: a.v4$d$a */
        /* JADX INFO: loaded from: classes9.dex */
        @SourceDebugExtension
        public static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FlowCollector f1196b;

            /* JADX INFO: renamed from: a.v4$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes13.dex */
            @DebugMetadata(m151440c = "spay.sdk.presentation.viewmodel.CardSelectionBottomSheetViewModel$special$$inlined$map$1$2", m151441f = "CardSelectionBottomSheetViewModel.kt", m151442l = {223}, m151443m = "emit")
            @SourceDebugExtension
            public static final class C28217a extends ContinuationImpl {

                /* JADX INFO: renamed from: l */
                public /* synthetic */ Object f1197l;

                /* JADX INFO: renamed from: m */
                public int f1198m;

                public C28217a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f1197l = obj;
                    this.f1198m |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(FlowCollector flowCollector) {
                this.f1196b = flowCollector;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C28217a c28217a;
                int i3;
                if (continuation instanceof C28217a) {
                    c28217a = (C28217a) continuation;
                    int i4 = c28217a.f1198m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c28217a.f1198m = i4 - Integer.MIN_VALUE;
                    } else {
                        c28217a = new C28217a(continuation);
                    }
                } else {
                    c28217a = new C28217a(continuation);
                }
                Object obj2 = c28217a.f1197l;
                Object objF = IntrinsicsKt.m151432f();
                int i5 = c28217a.f1198m;
                if (i5 == 0) {
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector = this.f1196b;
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
                    b bVar = new b(aVar, i3);
                    c28217a.f1198m = 1;
                    if (flowCollector.emit(bVar, c28217a) == objF) {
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

        public d(Flow flow) {
            this.f1195b = flow;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objCollect = this.f1195b.collect(new a(flowCollector), continuation);
            return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0220v4(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract) {
        C27904a.b bVarM167462b;
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        String strM167469b = null;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f1183h = mutableStateFlowM159308a;
        StateFlow stateFlowM159099c = FlowKt.m159099c(mutableStateFlowM159308a);
        this.f1184i = stateFlowM159099c;
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(null);
        this.f1185j = mutableStateFlowM159308a2;
        Flow flowM159111l = FlowKt.m159111l(stateFlowM159099c, mutableStateFlowM159308a2, new c(null));
        CoroutineScope coroutineScopeM31475a = ViewModelKt.m31475a(this);
        SharingStarted.Companion companion = SharingStarted.INSTANCE;
        this.f1186k = FlowKt.m159094Z(flowM159111l, coroutineScopeM31475a, SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), CollectionsKt.m151042n());
        this.f1187l = FlowKt.m159094Z(new d(FlowKt.m159125z(stateFlowM159099c)), ViewModelKt.m31475a(this), SharingStarted.Companion.m159295b(companion, 0L, 0L, 3, null), null);
        C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
        if (config != null && (bVarM167462b = config.m167462b()) != null) {
            strM167469b = bVarM167462b.m167469b();
        }
        this.f1188m = StateFlowKt.m159308a(strM167469b);
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: g */
    public final void mo53g(AbstractC0058f2.a aVar) {
        if (aVar == null) {
            return;
        }
        Unit unit = null;
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        if (aVar2 != null) {
            this.f1183h.setValue(aVar2.f1189a);
            this.f1185j.setValue(aVar2.f1190b);
            unit = Unit.f175455a;
        }
        if (unit != null) {
            return;
        }
        throw new IllegalStateException("No arguments passed to " + C0139n3.class.getSimpleName() + ": " + aVar);
    }
}

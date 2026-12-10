package p000a;

import androidx.p504lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: renamed from: a.i2 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0088i2 extends AbstractC0058f2 implements InterfaceC0195t {

    /* JADX INFO: renamed from: h */
    public final C0174q8 f479h;

    /* JADX INFO: renamed from: i */
    public final MutableStateFlow f480i;

    /* JADX INFO: renamed from: j */
    public final StateFlow f481j;

    /* JADX INFO: renamed from: k */
    public CountDownTimerC0086i0 f482k;

    /* JADX INFO: renamed from: l */
    public long f483l;

    /* JADX INFO: renamed from: m */
    public final long f484m;

    /* JADX INFO: renamed from: n */
    public final b f485n;

    /* JADX INFO: renamed from: o */
    public final a f486o;

    /* JADX INFO: renamed from: a.i2$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C0088i2 c0088i2 = C0088i2.this;
            c0088i2.getClass();
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(c0088i2), null, null, new C0168q2(c0088i2, null), 3, null);
            AbstractC0227w1.a aVar = C0088i2.this.f384f;
            if (aVar != null) {
                aVar.invoke();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.i2$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends Lambda implements Function1<Long, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            C0088i2.this.f483l = ((Number) obj).longValue();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0088i2(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0174q8 restoreSessionIdUseCase) {
        super(dynatraceUtil, sPayDataContract);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(restoreSessionIdUseCase, "restoreSessionIdUseCase");
        this.f479h = restoreSessionIdUseCase;
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.f480i = mutableStateFlowM159308a;
        this.f481j = FlowKt.m159099c(mutableStateFlowM159308a);
        this.f483l = 4000L;
        this.f484m = 1000L;
        this.f485n = new b();
        this.f486o = new a();
    }

    @Override // p000a.InterfaceC0195t
    /* JADX INFO: renamed from: a */
    public final Function1 mo102a() {
        return this.f485n;
    }

    @Override // p000a.InterfaceC0195t
    /* JADX INFO: renamed from: b */
    public final Function0 mo103b() {
        return this.f486o;
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: h */
    public final void mo54h(AbstractC0058f2.b viewState) {
        Intrinsics.m151744j(viewState, "event");
        super.mo54h(viewState);
        Intrinsics.m151744j(viewState, "viewState");
        int iOrdinal = viewState.ordinal();
        if (iOrdinal == 2) {
            CountDownTimerC0086i0 countDownTimerC0086i0 = new CountDownTimerC0086i0(this.f483l, this.f484m, new C0033c9(this), new C0085i(this));
            Intrinsics.m151744j(countDownTimerC0086i0, "<set-?>");
            this.f482k = countDownTimerC0086i0;
            return;
        }
        CountDownTimerC0086i0 countDownTimerC0086i1 = null;
        if (iOrdinal == 3) {
            CountDownTimerC0086i0 countDownTimerC0086i2 = this.f482k;
            if (countDownTimerC0086i2 != null) {
                countDownTimerC0086i1 = countDownTimerC0086i2;
            } else {
                Intrinsics.m151734B("timer");
            }
            countDownTimerC0086i1.start();
            return;
        }
        if (iOrdinal != 4) {
            return;
        }
        CountDownTimerC0086i0 countDownTimerC0086i3 = this.f482k;
        if (countDownTimerC0086i3 != null) {
            countDownTimerC0086i1 = countDownTimerC0086i3;
        } else {
            Intrinsics.m151734B("timer");
        }
        countDownTimerC0086i1.cancel();
    }
}

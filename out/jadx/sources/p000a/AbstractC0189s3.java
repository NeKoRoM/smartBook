package p000a;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a.s3 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC0189s3 extends AbstractC0079h3 implements InterfaceC0195t {

    /* JADX INFO: renamed from: i */
    public CountDownTimerC0086i0 f1028i;

    /* JADX INFO: renamed from: j */
    public long f1029j;

    /* JADX INFO: renamed from: k */
    public final long f1030k;

    /* JADX INFO: renamed from: l */
    public final b f1031l;

    /* JADX INFO: renamed from: m */
    public final a f1032m;

    /* JADX INFO: renamed from: a.s3$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AbstractC0189s3 abstractC0189s3 = AbstractC0189s3.this;
            CountDownTimerC0086i0 countDownTimerC0086i0 = abstractC0189s3.f1028i;
            if (countDownTimerC0086i0 == null) {
                Intrinsics.m151734B("timer");
                countDownTimerC0086i0 = null;
            }
            countDownTimerC0086i0.cancel();
            AbstractC0227w1.a aVar = abstractC0189s3.f384f;
            if (aVar != null) {
                aVar.invoke();
            }
            AbstractC0189s3.this.mo55j();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a.s3$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends Lambda implements Function1<Long, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC0189s3.this.f1029j = ((Number) obj).longValue();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0189s3(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0112k6 clearSdkUtil) {
        super(dynatraceUtil, sPayDataContract, clearSdkUtil);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(clearSdkUtil, "clearSdkUtil");
        this.f1029j = 4000L;
        this.f1030k = 1000L;
        this.f1031l = new b();
        this.f1032m = new a();
    }

    @Override // p000a.InterfaceC0195t
    /* JADX INFO: renamed from: a */
    public final Function1 mo102a() {
        return this.f1031l;
    }

    @Override // p000a.InterfaceC0195t
    /* JADX INFO: renamed from: b */
    public final Function0 mo103b() {
        return this.f1032m;
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: h */
    public final void mo54h(AbstractC0058f2.b viewState) {
        Intrinsics.m151744j(viewState, "event");
        super.mo54h(viewState);
        Intrinsics.m151744j(viewState, "viewState");
        int iOrdinal = viewState.ordinal();
        if (iOrdinal == 2) {
            CountDownTimerC0086i0 countDownTimerC0086i0 = new CountDownTimerC0086i0(this.f1029j, this.f1030k, new C0033c9(this), new C0085i(this));
            Intrinsics.m151744j(countDownTimerC0086i0, "<set-?>");
            this.f1028i = countDownTimerC0086i0;
            return;
        }
        CountDownTimerC0086i0 countDownTimerC0086i1 = null;
        if (iOrdinal == 3) {
            CountDownTimerC0086i0 countDownTimerC0086i2 = this.f1028i;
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
        CountDownTimerC0086i0 countDownTimerC0086i3 = this.f1028i;
        if (countDownTimerC0086i3 != null) {
            countDownTimerC0086i1 = countDownTimerC0086i3;
        } else {
            Intrinsics.m151734B("timer");
        }
        countDownTimerC0086i1.cancel();
    }
}

package p000a;

import android.os.CountDownTimer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.i0 */
/* JADX INFO: loaded from: classes4.dex */
public final class CountDownTimerC0086i0 extends CountDownTimer {

    /* JADX INFO: renamed from: a */
    public final C0033c9 f474a;

    /* JADX INFO: renamed from: b */
    public final C0085i f475b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC0086i0(long j3, long j4, C0033c9 c0033c9, C0085i onFinishTimerAction) {
        super(j3, j4);
        Intrinsics.m151744j(onFinishTimerAction, "onFinishTimerAction");
        this.f474a = c0033c9;
        this.f475b = onFinishTimerAction;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        this.f475b.invoke();
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j3) {
        C0033c9 c0033c9 = this.f474a;
        if (c0033c9 != null) {
            c0033c9.invoke(Long.valueOf(j3));
        }
    }
}

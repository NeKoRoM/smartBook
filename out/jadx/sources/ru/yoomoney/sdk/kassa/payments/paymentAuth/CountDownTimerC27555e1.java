package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import android.os.CountDownTimer;
import ru.yoomoney.sdk.kassa.payments.R;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.e1 */
/* JADX INFO: loaded from: classes10.dex */
public final class CountDownTimerC27555e1 extends CountDownTimer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C27610y0 f193281a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC27555e1(C27610y0 c27610y0, long j3) {
        super(j3, 1000L);
        this.f193281a = c27610y0;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        C27610y0 c27610y0 = this.f193281a;
        int i3 = C27610y0.f193418k;
        c27610y0.m167102Q().f192302g.setText(this.f193281a.getString(R.string.f191513h0));
        this.f193281a.m167102Q().f192302g.setEnabled(true);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j3) {
        String strValueOf;
        String strValueOf2;
        if (this.f193281a.isVisible()) {
            long j4 = j3 / ((long) 1000);
            long j5 = 60;
            long j6 = j4 / j5;
            if (j6 < 10) {
                strValueOf = "0" + j6;
            } else {
                strValueOf = String.valueOf(j6);
            }
            long j7 = j4 % j5;
            if (j7 < 10) {
                strValueOf2 = "0" + j7;
            } else {
                strValueOf2 = String.valueOf(j7);
            }
            this.f193281a.m167102Q().f192302g.setText(this.f193281a.getString(R.string.f191484M, strValueOf + ':' + strValueOf2));
        }
    }
}

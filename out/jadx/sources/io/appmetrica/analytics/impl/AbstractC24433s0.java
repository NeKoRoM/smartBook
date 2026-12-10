package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s0 */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC24433s0 {
    /* JADX INFO: renamed from: a */
    public static C23345Af m145786a(C23663Nh c23663Nh, C24291me c24291me, Handler handler) {
        return new C23345Af(c23663Nh, c24291me, handler, c24291me.m145506s());
    }

    /* JADX INFO: renamed from: a */
    public static ResultReceiverC23361B6 m145787a(Handler handler, C24407r0 c24407r0) {
        return new ResultReceiverC23361B6(handler, c24407r0);
    }

    /* JADX INFO: renamed from: a */
    public static C23372Bh m145788a(Context context, C23755Re c23755Re, C23663Nh c23663Nh, Handler handler, C23714Pk c23714Pk) {
        return new C23372Bh(context, c23755Re, c23663Nh, handler, c23714Pk);
    }

    /* JADX INFO: renamed from: a */
    public static C23663Nh m145789a(C23755Re c23755Re, Context context, ICommonExecutor iCommonExecutor) {
        C24118g0 c24118g0 = new C24118g0(context, iCommonExecutor, C24385q4.m145682i().m145688d());
        return new C23663Nh(c24118g0, new C23692Om(new C24129gb()), new C23793T4(c23755Re), new C24270lj(context, c24118g0));
    }

    /* JADX INFO: renamed from: a */
    public static C23714Pk m145790a(Context context, C23663Nh c23663Nh, C24291me c24291me, Handler handler) {
        return new C23714Pk(c23663Nh, new C23905Xk(context, c24291me), handler);
    }

    /* JADX INFO: renamed from: a */
    public static C23755Re m145791a(Context context, ResultReceiverC23361B6 resultReceiverC23361B6) {
        return new C23755Re(context, resultReceiverC23361B6);
    }
}

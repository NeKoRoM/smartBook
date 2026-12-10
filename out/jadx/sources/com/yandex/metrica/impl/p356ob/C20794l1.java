package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l1 */
/* JADX INFO: loaded from: classes7.dex */
class C20794l1 {

    /* JADX INFO: renamed from: a */
    private final Handler f148109a;

    /* JADX INFO: renamed from: b */
    private final AbstractC20068J f148110b;

    /* JADX INFO: renamed from: c */
    private final RunnableC20821m1 f148111c;

    C20794l1(Handler handler, AbstractC20068J abstractC20068J) {
        this.f148109a = handler;
        this.f148110b = abstractC20068J;
        this.f148111c = new RunnableC20821m1(handler, abstractC20068J);
    }

    /* JADX INFO: renamed from: a */
    static void m132530a(Handler handler, AbstractC20068J abstractC20068J, Runnable runnable) {
        handler.removeCallbacks(runnable, abstractC20068J.f145419b.m131342b().m129857c());
        String strM129857c = abstractC20068J.f145419b.m131342b().m129857c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        Integer numM129851T = abstractC20068J.f145419b.m131342b().m129851T();
        if (numM129851T == null) {
            numM129851T = 10;
        }
        handler.postAtTime(runnable, strM129857c, jUptimeMillis + ((long) (numM129851T.intValue() * UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)));
    }

    /* JADX INFO: renamed from: a */
    void m132531a() {
        this.f148109a.removeCallbacks(this.f148111c, this.f148110b.f145419b.m131342b().m129857c());
    }

    /* JADX INFO: renamed from: b */
    void m132532b() {
        m132530a(this.f148109a, this.f148110b, this.f148111c);
    }
}

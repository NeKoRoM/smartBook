package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m1 */
/* JADX INFO: loaded from: classes14.dex */
class RunnableC20821m1 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final WeakReference<Handler> f148194a;

    /* JADX INFO: renamed from: b */
    private final WeakReference<AbstractC20068J> f148195b;

    RunnableC20821m1(Handler handler, AbstractC20068J abstractC20068J) {
        this.f148194a = new WeakReference<>(handler);
        this.f148195b = new WeakReference<>(abstractC20068J);
    }

    @Override // java.lang.Runnable
    public void run() {
        Handler handler = this.f148194a.get();
        AbstractC20068J abstractC20068J = this.f148195b.get();
        if (handler == null || abstractC20068J == null || !abstractC20068J.m130563e()) {
            return;
        }
        C20794l1.m132530a(handler, abstractC20068J, this);
    }
}

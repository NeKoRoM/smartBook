package com.yandex.metrica.impl.p356ob;

import androidx.annotation.WorkerThread;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Tg */
/* JADX INFO: loaded from: classes11.dex */
class RunnableC20334Tg implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC20434Xg f146362a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Throwable f146363b;

    RunnableC20334Tg(C20309Sg c20309Sg, InterfaceC20434Xg interfaceC20434Xg, Throwable th) {
        this.f146362a = interfaceC20434Xg;
        this.f146363b = th;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        this.f146362a.mo130964a(this.f146363b);
    }
}

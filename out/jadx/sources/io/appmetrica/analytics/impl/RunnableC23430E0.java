package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.E0 */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC23430E0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f163143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163144b;

    public RunnableC23430E0(C24173i1 c24173i1, Intent intent) {
        this.f163144b = c24173i1;
        this.f163143a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24622z7 c24622z7 = this.f163144b.m145310d().f164202b;
        Intent intent = this.f163143a;
        c24622z7.getClass();
        if (intent != null) {
            c24622z7.m145987a(intent.getDataString(), false);
        }
    }
}

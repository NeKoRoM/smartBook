package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.C0 */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC23380C0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f163018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163019b;

    public RunnableC23380C0(C24173i1 c24173i1, Intent intent) {
        this.f163019b = c24173i1;
        this.f163018a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24622z7 c24622z7 = this.f163019b.m145310d().f164202b;
        Intent intent = this.f163018a;
        c24622z7.getClass();
        if (intent != null) {
            c24622z7.m145987a(intent.getDataString(), false);
        }
    }
}

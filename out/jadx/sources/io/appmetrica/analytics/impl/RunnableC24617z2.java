package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z2 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC24617z2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f166046a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f166047b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23332A2 f166048c;

    public RunnableC24617z2(C23332A2 c23332a2, Context context, Intent intent) {
        this.f166048c = c23332a2;
        this.f166046a = context;
        this.f166047b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f166048c.f162935a.consume(this.f166046a, this.f166047b);
    }
}

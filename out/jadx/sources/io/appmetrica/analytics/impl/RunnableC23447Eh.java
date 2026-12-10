package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Eh */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC23447Eh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f163198a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23495Gh f163199b;

    public RunnableC23447Eh(C23495Gh c23495Gh, Context context) {
        this.f163199b = c23495Gh;
        this.f163198a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f163199b.f163282b;
        Context context = this.f163198a;
        c24329o0.getClass();
        C24303n0.m145517a(context, false);
    }
}

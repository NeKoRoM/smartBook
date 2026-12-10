package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.M0 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23622M0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24173i1 f163551a;

    public RunnableC23622M0(C24173i1 c24173i1) {
        this.f163551a = c24173i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f163551a).sendEventsBuffer();
    }
}

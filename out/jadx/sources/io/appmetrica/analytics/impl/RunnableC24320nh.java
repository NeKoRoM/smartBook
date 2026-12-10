package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nh */
/* JADX INFO: loaded from: classes10.dex */
public final class RunnableC24320nh implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ModuleEvent f165426a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24606yh f165427b;

    public RunnableC24320nh(C24606yh c24606yh, ModuleEvent moduleEvent) {
        this.f165427b = c24606yh;
        this.f165426a = moduleEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24606yh c24606yh = this.f165427b;
        C24606yh.m145974a(c24606yh.f165998a, c24606yh.f166001d, c24606yh.f166002e).reportEvent(this.f165426a);
    }
}

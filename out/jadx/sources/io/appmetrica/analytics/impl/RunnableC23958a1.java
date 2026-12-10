package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a1 */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC23958a1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ExternalAttribution f164332a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f164333b;

    public RunnableC23958a1(C24173i1 c24173i1, ExternalAttribution externalAttribution) {
        this.f164333b = c24173i1;
        this.f164332a = externalAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164333b).mo144154a(this.f164332a);
    }
}

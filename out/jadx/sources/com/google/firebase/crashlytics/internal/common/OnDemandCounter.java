package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class OnDemandCounter {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f89278a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f89279b = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public void m82957a() {
        this.f89279b.getAndIncrement();
    }

    /* JADX INFO: renamed from: b */
    public void m82958b() {
        this.f89278a.getAndIncrement();
    }

    /* JADX INFO: renamed from: c */
    public void m82959c() {
        this.f89279b.set(0);
    }
}

package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.j */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC24198j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f165077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24250l f165078b;

    public RunnableC24198j(C24250l c24250l, Activity activity) {
        this.f165078b = c24250l;
        this.f165077a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f165078b.m145414a(this.f165077a);
    }
}

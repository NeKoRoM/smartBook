package com.google.firebase.analytics;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
final class zzc implements Callable<String> {

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ FirebaseAnalytics f88856b;

    zzc(FirebaseAnalytics firebaseAnalytics) {
        this.f88856b = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() {
        return this.f88856b.f88809a.zze();
    }
}

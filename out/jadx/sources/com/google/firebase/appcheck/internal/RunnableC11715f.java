package com.google.firebase.appcheck.internal;

/* JADX INFO: renamed from: com.google.firebase.appcheck.internal.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC11715f implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DefaultTokenRefresher f88905b;

    public /* synthetic */ RunnableC11715f(DefaultTokenRefresher defaultTokenRefresher) {
        this.f88905b = defaultTokenRefresher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f88905b.m82410f();
    }
}

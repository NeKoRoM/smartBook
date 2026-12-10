package com.yandex.mobile.ads.impl;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sk */
/* JADX INFO: loaded from: classes5.dex */
final class RunnableC22450sk implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ kj1 f158379b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C22506tk f158380c;

    RunnableC22450sk(C22506tk c22506tk, kj1 kj1Var) {
        this.f158380c = c22506tk;
        this.f158379b = kj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f158380c.f158818c.put(this.f158379b);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}

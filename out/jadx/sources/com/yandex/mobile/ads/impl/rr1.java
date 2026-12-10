package com.yandex.mobile.ads.impl;

import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes6.dex */
final class rr1 extends Thread {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ConditionVariable f157959b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ sr1 f157960c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    rr1(sr1 sr1Var, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f157960c = sr1Var;
        this.f157959b = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f157960c) {
            this.f157959b.open();
            this.f157960c.m140820b();
            this.f157960c.f158439b.getClass();
        }
    }
}

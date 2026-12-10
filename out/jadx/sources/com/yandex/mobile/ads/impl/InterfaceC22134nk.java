package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nk */
/* JADX INFO: loaded from: classes14.dex */
public interface InterfaceC22134nk {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nk$a */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }

        public a(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nk$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo139184a(C21281al c21281al);

        /* JADX INFO: renamed from: a */
        void mo139185a(InterfaceC22134nk interfaceC22134nk, C21281al c21281al);

        /* JADX INFO: renamed from: a */
        void mo139186a(InterfaceC22134nk interfaceC22134nk, C21281al c21281al, C21281al c21281al2);
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    File mo139173a(String str, long j3, long j4) throws a;

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo139174a(C21281al c21281al);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo139175a(File file, long j3) throws a;

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo139176a(String str);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo139177a(String str, C22456sp c22456sp) throws a;

    /* JADX INFO: renamed from: b */
    long mo139178b(String str, long j3, long j4);

    /* JADX INFO: renamed from: b */
    C22789xw mo139179b(String str);

    /* JADX INFO: renamed from: b */
    void mo139180b(C21281al c21281al);

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: c */
    C21281al mo139181c(String str, long j3, long j4) throws a;

    /* JADX INFO: renamed from: d */
    long mo139182d(String str, long j3, long j4);

    @WorkerThread
    /* JADX INFO: renamed from: e */
    C21281al mo139183e(String str, long j3, long j4) throws InterruptedException, a;
}

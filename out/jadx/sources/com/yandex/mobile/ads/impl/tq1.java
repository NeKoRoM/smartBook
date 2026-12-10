package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes9.dex */
public interface tq1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tq1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22518a<T extends tq1> {
        /* JADX INFO: renamed from: a */
        void mo133766a(T t2);
    }

    boolean continueLoading(long j3);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j3);
}

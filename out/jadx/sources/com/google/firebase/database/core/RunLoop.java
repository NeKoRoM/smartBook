package com.google.firebase.database.core;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes7.dex */
public interface RunLoop {
    /* JADX INFO: renamed from: a */
    void mo84297a();

    /* JADX INFO: renamed from: b */
    void mo84298b(Runnable runnable);

    /* JADX INFO: renamed from: c */
    ScheduledFuture mo84299c(Runnable runnable, long j3);

    void shutdown();
}

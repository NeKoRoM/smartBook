package com.google.firebase.messaging.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes13.dex */
public interface ExecutorFactory {
    /* JADX INFO: renamed from: a */
    ExecutorService mo85589a(ThreadFactory threadFactory, ThreadPriority threadPriority);
}

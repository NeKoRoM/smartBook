package com.bykv.p040vk.openvk.preload.geckox.utils;

import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.utils.e */
/* JADX INFO: loaded from: classes14.dex */
public class ExecutorC5661e implements Executor {

    /* JADX INFO: renamed from: a */
    private static volatile ExecutorC5661e f62892a;

    /* JADX INFO: renamed from: a */
    public static ExecutorC5661e m56127a() {
        if (f62892a == null) {
            synchronized (ExecutorC5661e.class) {
                try {
                    if (f62892a == null) {
                        f62892a = new ExecutorC5661e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62892a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C5598b.m56022c().execute(runnable);
    }
}

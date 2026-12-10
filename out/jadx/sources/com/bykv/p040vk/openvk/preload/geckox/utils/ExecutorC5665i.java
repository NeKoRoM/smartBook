package com.bykv.p040vk.openvk.preload.geckox.utils;

import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.utils.i */
/* JADX INFO: loaded from: classes5.dex */
public class ExecutorC5665i implements Executor {

    /* JADX INFO: renamed from: a */
    private static volatile ExecutorC5665i f62895a;

    /* JADX INFO: renamed from: a */
    public static ExecutorC5665i m56131a() {
        if (f62895a == null) {
            synchronized (ExecutorC5665i.class) {
                try {
                    if (f62895a == null) {
                        f62895a = new ExecutorC5665i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f62895a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C5598b.m56022c().execute(runnable);
    }
}

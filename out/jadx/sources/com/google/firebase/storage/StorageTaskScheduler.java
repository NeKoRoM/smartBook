package com.google.firebase.storage;

import androidx.annotation.RestrictTo;
import com.google.firebase.concurrent.FirebaseExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class StorageTaskScheduler {

    /* JADX INFO: renamed from: a */
    public static StorageTaskScheduler f92463a = new StorageTaskScheduler();

    /* JADX INFO: renamed from: b */
    private static Executor f92464b;

    /* JADX INFO: renamed from: c */
    private static Executor f92465c;

    /* JADX INFO: renamed from: d */
    private static Executor f92466d;

    /* JADX INFO: renamed from: e */
    private static Executor f92467e;

    /* JADX INFO: renamed from: f */
    private static Executor f92468f;

    /* JADX INFO: renamed from: a */
    public static StorageTaskScheduler m86963a() {
        return f92463a;
    }

    /* JADX INFO: renamed from: c */
    public static void m86964c(Executor executor, Executor executor2) {
        f92464b = FirebaseExecutors.m82624b(executor, 5);
        f92466d = FirebaseExecutors.m82624b(executor, 3);
        f92465c = FirebaseExecutors.m82624b(executor, 2);
        f92467e = FirebaseExecutors.m82625c(executor);
        f92468f = executor2;
    }

    /* JADX INFO: renamed from: b */
    public Executor m86965b() {
        return f92468f;
    }

    /* JADX INFO: renamed from: d */
    public void m86966d(Runnable runnable) {
        f92467e.execute(runnable);
    }

    /* JADX INFO: renamed from: e */
    public void m86967e(Runnable runnable) {
        f92464b.execute(runnable);
    }
}

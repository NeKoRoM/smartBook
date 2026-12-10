package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public class MLTaskExecutor {

    /* JADX INFO: renamed from: b */
    private static final Object f93315b = new Object();

    /* JADX INFO: renamed from: c */
    private static MLTaskExecutor f93316c;

    /* JADX INFO: renamed from: a */
    private final Handler f93317a;

    private MLTaskExecutor(Looper looper) {
        this.f93317a = new com.google.android.gms.internal.mlkit_common.zza(looper);
    }

    /* JADX INFO: renamed from: b */
    public static MLTaskExecutor m87742b() {
        MLTaskExecutor mLTaskExecutor;
        synchronized (f93315b) {
            try {
                if (f93316c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f93316c = new MLTaskExecutor(handlerThread.getLooper());
                }
                mLTaskExecutor = f93316c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mLTaskExecutor;
    }

    /* JADX INFO: renamed from: f */
    public static Executor m87743f() {
        return zzh.f93442b;
    }

    /* JADX INFO: renamed from: a */
    public Handler m87745a() {
        return this.f93317a;
    }

    /* JADX INFO: renamed from: c */
    public Task m87746c(final Callable callable) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m87747d(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzf
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                try {
                    taskCompletionSource2.setResult(callable2.call());
                } catch (MlKitException e3) {
                    taskCompletionSource2.setException(e3);
                } catch (Exception e4) {
                    taskCompletionSource2.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e4));
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: d */
    public void m87747d(Runnable runnable) {
        m87743f().execute(runnable);
    }

    /* JADX INFO: renamed from: e */
    public void m87748e(Runnable runnable, long j3) {
        this.f93317a.postDelayed(runnable, j3);
    }
}

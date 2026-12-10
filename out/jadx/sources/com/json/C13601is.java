package com.json;

import android.os.Handler;
import android.os.HandlerThread;
import com.json.mediationsdk.logger.C13779d;

/* JADX INFO: renamed from: com.ironsource.is */
/* JADX INFO: loaded from: classes14.dex */
public class C13601is extends Thread {

    /* JADX INFO: renamed from: b */
    private static C13601is f100746b;

    /* JADX INFO: renamed from: a */
    private a f100747a;

    /* JADX INFO: renamed from: com.ironsource.is$a */
    /* JADX INFO: loaded from: classes.dex */
    private class a extends HandlerThread {

        /* JADX INFO: renamed from: a */
        private Handler f100748a;

        a(String str) {
            super(str);
            setUncaughtExceptionHandler(new C13779d());
        }

        /* JADX INFO: renamed from: a */
        Handler m95409a() {
            return this.f100748a;
        }

        /* JADX INFO: renamed from: b */
        void m95410b() {
            this.f100748a = new Handler(getLooper());
        }
    }

    private C13601is() {
        a aVar = new a(getClass().getSimpleName());
        this.f100747a = aVar;
        aVar.start();
        this.f100747a.m95410b();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C13601is m95407a() {
        try {
            if (f100746b == null) {
                f100746b = new C13601is();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f100746b;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m95408a(Runnable runnable) {
        a aVar = this.f100747a;
        if (aVar == null) {
            return;
        }
        Handler handlerM95409a = aVar.m95409a();
        if (handlerM95409a != null) {
            handlerM95409a.post(runnable);
        }
    }
}

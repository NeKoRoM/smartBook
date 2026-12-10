package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e */
/* JADX INFO: loaded from: classes8.dex */
public final class C24063e {

    /* JADX INFO: renamed from: g */
    public static final long f164618g = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: h */
    public static final String f164619h = "WatchDog-" + ThreadFactoryC24024cd.f164520a.incrementAndGet();

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f164620a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f164621b;

    /* JADX INFO: renamed from: c */
    public final Handler f164622c;

    /* JADX INFO: renamed from: d */
    public C24037d f164623d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f164624e;

    /* JADX INFO: renamed from: f */
    public final Runnable f164625f;

    public C24063e(C24574xb c24574xb) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f164620a = copyOnWriteArrayList;
        this.f164621b = new AtomicInteger();
        this.f164622c = new Handler(Looper.getMainLooper());
        this.f164624e = new AtomicBoolean();
        this.f164625f = new Runnable() { // from class: io.appmetrica.analytics.impl.so
            @Override // java.lang.Runnable
            public final void run() {
                this.f165724b.m145050a();
            }
        };
        copyOnWriteArrayList.add(c24574xb);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m145050a() {
        this.f164624e.set(true);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145051a(int i3) {
        AtomicInteger atomicInteger = this.f164621b;
        int i4 = 5;
        if (i3 >= 5) {
            i4 = i3;
        }
        atomicInteger.set(i4);
        if (this.f164623d == null) {
            C24037d c24037d = new C24037d(this);
            this.f164623d = c24037d;
            try {
                c24037d.setName(f164619h);
            } catch (SecurityException unused) {
            }
            this.f164623d.start();
            PublicLogger.getAnonymousInstance().info("Start ANR monitoring with timeout: %s seconds", Integer.valueOf(i3));
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145052b() {
        C24037d c24037d = this.f164623d;
        if (c24037d != null) {
            c24037d.f164565a.set(false);
            this.f164623d = null;
            PublicLogger.getAnonymousInstance().info("Stop ANR monitoring", new Object[0]);
        }
    }
}

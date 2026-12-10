package com.dynatrace.android.agent;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
public class TimeLineProvider {

    /* JADX INFO: renamed from: c */
    private static final long f68530c = System.currentTimeMillis() - SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: d */
    public static TimeLineProvider f68531d = new TimeLineProvider();

    /* JADX INFO: renamed from: a */
    private final long f68532a;

    /* JADX INFO: renamed from: b */
    private final long f68533b;

    public TimeLineProvider() {
        this(f68530c);
    }

    public TimeLineProvider(long j3) {
        this.f68532a = j3;
        this.f68533b = TimeUnit.MILLISECONDS.toNanos(j3);
    }

    /* JADX INFO: renamed from: a */
    public static long m61057a() {
        return f68531d.m61059c();
    }

    /* JADX INFO: renamed from: b */
    public static long m61058b() {
        return f68531d.m61060d();
    }

    /* JADX INFO: renamed from: c */
    public long m61059c() {
        return this.f68532a + SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: d */
    public long m61060d() {
        return this.f68533b + SystemClock.elapsedRealtimeNanos();
    }
}

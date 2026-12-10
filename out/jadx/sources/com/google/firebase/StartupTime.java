package com.google.firebase;

import android.os.SystemClock;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes11.dex */
@AutoValue
public abstract class StartupTime {
    /* JADX INFO: renamed from: a */
    public static StartupTime m82311a(long j3, long j4, long j5) {
        return new AutoValue_StartupTime(j3, j4, j5);
    }

    /* JADX INFO: renamed from: e */
    public static StartupTime m82312e() {
        return m82311a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo82257b();

    /* JADX INFO: renamed from: c */
    public abstract long mo82258c();

    /* JADX INFO: renamed from: d */
    public abstract long mo82259d();
}

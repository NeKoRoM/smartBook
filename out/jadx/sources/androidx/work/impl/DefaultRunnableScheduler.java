package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.core.os.HandlerCompat;
import androidx.work.RunnableScheduler;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class DefaultRunnableScheduler implements RunnableScheduler {

    /* JADX INFO: renamed from: a */
    private final Handler f48811a = HandlerCompat.m27433a(Looper.getMainLooper());

    @Override // androidx.work.RunnableScheduler
    /* JADX INFO: renamed from: a */
    public void mo41931a(Runnable runnable) {
        this.f48811a.removeCallbacks(runnable);
    }

    @Override // androidx.work.RunnableScheduler
    /* JADX INFO: renamed from: b */
    public void mo41932b(long j3, Runnable runnable) {
        this.f48811a.postDelayed(runnable, j3);
    }
}

package com.google.firebase.appcheck.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultTokenRefresher {

    /* JADX INFO: renamed from: a */
    private final DefaultFirebaseAppCheck f88878a;

    /* JADX INFO: renamed from: b */
    private final Executor f88879b;

    /* JADX INFO: renamed from: c */
    private final ScheduledExecutorService f88880c;

    /* JADX INFO: renamed from: d */
    private volatile ScheduledFuture f88881d;

    /* JADX INFO: renamed from: e */
    private volatile long f88882e = -1;

    DefaultTokenRefresher(DefaultFirebaseAppCheck defaultFirebaseAppCheck, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f88878a = (DefaultFirebaseAppCheck) Preconditions.checkNotNull(defaultFirebaseAppCheck);
        this.f88879b = executor;
        this.f88880c = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: d */
    private long m82408d() {
        if (this.f88882e == -1) {
            return 30L;
        }
        if (this.f88882e * 2 < 960) {
            return this.f88882e * 2;
        }
        return 960L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m82409e(Exception exc) {
        m82411h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m82410f() {
        this.f88878a.m82404h().addOnFailureListener(this.f88879b, new OnFailureListener() { // from class: com.google.firebase.appcheck.internal.g
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f88906a.m82409e(exc);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private void m82411h() {
        m82412c();
        this.f88882e = m82408d();
        this.f88881d = this.f88880c.schedule(new RunnableC11715f(this), this.f88882e, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: c */
    public void m82412c() {
        if (this.f88881d == null || this.f88881d.isDone()) {
            return;
        }
        this.f88881d.cancel(false);
    }

    /* JADX INFO: renamed from: g */
    public void m82413g(long j3) {
        m82412c();
        this.f88882e = -1L;
        this.f88881d = this.f88880c.schedule(new RunnableC11715f(this), Math.max(0L, j3), TimeUnit.MILLISECONDS);
    }
}

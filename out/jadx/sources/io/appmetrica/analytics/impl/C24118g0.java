package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24118g0 {

    /* JADX INFO: renamed from: j */
    public static final long f164820j = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    public final Context f164821a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f164822b;

    /* JADX INFO: renamed from: e */
    public CountDownLatch f164825e;

    /* JADX INFO: renamed from: g */
    public final C23479G1 f164827g;

    /* JADX INFO: renamed from: d */
    public IAppMetricaService f164824d = null;

    /* JADX INFO: renamed from: f */
    public final Object f164826f = new Object();

    /* JADX INFO: renamed from: h */
    public final RunnableC24064e0 f164828h = new RunnableC24064e0(this);

    /* JADX INFO: renamed from: i */
    public final ServiceConnectionC24091f0 f164829i = new ServiceConnectionC24091f0(this);

    /* JADX INFO: renamed from: c */
    public boolean f164823c = false;

    public C24118g0(Context context, ICommonExecutor iCommonExecutor, C23479G1 c23479g1) {
        this.f164821a = context.getApplicationContext();
        this.f164822b = iCommonExecutor;
        this.f164827g = c23479g1;
    }

    /* JADX INFO: renamed from: a */
    public final void m145154a(Long l2) {
        try {
            synchronized (this) {
                try {
                    CountDownLatch countDownLatch = this.f164825e;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.await(l2.longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m145155a() {
        return this.f164824d != null;
    }

    /* JADX INFO: renamed from: b */
    public final void m145156b() {
        synchronized (this.f164826f) {
            this.f164822b.remove(this.f164828h);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m145157c() {
        ICommonExecutor iCommonExecutor = this.f164822b;
        synchronized (this.f164826f) {
            try {
                iCommonExecutor.remove(this.f164828h);
                if (!this.f164823c) {
                    iCommonExecutor.executeDelayed(this.f164828h, f164820j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

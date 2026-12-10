package io.appmetrica.analytics.coreutils.internal.services;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.impl.RunnableC23297l;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: loaded from: classes4.dex */
public class WaitForActivationDelayBarrier implements ActivationBarrier {

    /* JADX INFO: renamed from: a */
    private long f162842a;

    /* JADX INFO: renamed from: b */
    private final SystemTimeProvider f162843b;

    /* JADX INFO: loaded from: classes9.dex */
    public static class ActivationBarrierHelper {

        /* JADX INFO: renamed from: a */
        private boolean f162844a = false;

        /* JADX INFO: renamed from: b */
        private final C23300a f162845b;

        /* JADX INFO: renamed from: c */
        private final WaitForActivationDelayBarrier f162846c;

        public ActivationBarrierHelper(@NonNull Runnable runnable, @NonNull WaitForActivationDelayBarrier waitForActivationDelayBarrier) {
            this.f162845b = new C23300a(this, runnable);
            this.f162846c = waitForActivationDelayBarrier;
        }

        public void subscribeIfNeeded(long j3, @NonNull ICommonExecutor iCommonExecutor) {
            if (this.f162844a) {
                iCommonExecutor.execute(new RunnableC23301b(this));
            } else {
                this.f162846c.subscribe(j3, iCommonExecutor, this.f162845b);
            }
        }
    }

    public WaitForActivationDelayBarrier() {
        this(new SystemTimeProvider());
    }

    WaitForActivationDelayBarrier(SystemTimeProvider systemTimeProvider) {
        this.f162843b = systemTimeProvider;
    }

    public void activate() {
        this.f162842a = this.f162843b.currentTimeMillis();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier
    public void subscribe(long j3, @NonNull ICommonExecutor iCommonExecutor, @NonNull ActivationBarrierCallback activationBarrierCallback) {
        iCommonExecutor.executeDelayed(new RunnableC23297l(activationBarrierCallback), Math.max(j3 - (this.f162843b.currentTimeMillis() - this.f162842a), 0L));
    }
}

package io.reactivex.internal.subscriptions;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public class SubscriptionArbiter extends AtomicInteger implements Subscription {

    /* JADX INFO: renamed from: b */
    Subscription f175025b;

    /* JADX INFO: renamed from: c */
    long f175026c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f175027d = new AtomicReference();

    /* JADX INFO: renamed from: f */
    final AtomicLong f175028f = new AtomicLong();

    /* JADX INFO: renamed from: g */
    final AtomicLong f175029g = new AtomicLong();

    /* JADX INFO: renamed from: h */
    final boolean f175030h;

    /* JADX INFO: renamed from: i */
    volatile boolean f175031i;

    /* JADX INFO: renamed from: j */
    protected boolean f175032j;

    public SubscriptionArbiter(boolean z2) {
        this.f175030h = z2;
    }

    /* JADX INFO: renamed from: a */
    final void m150413a() {
        if (getAndIncrement() != 0) {
            return;
        }
        m150414d();
    }

    public void cancel() {
        if (this.f175031i) {
            return;
        }
        this.f175031i = true;
        m150413a();
    }

    /* JADX INFO: renamed from: d */
    final void m150414d() {
        int iAddAndGet = 1;
        long jM150440c = 0;
        Subscription subscription = null;
        do {
            Subscription subscription2 = (Subscription) this.f175027d.get();
            if (subscription2 != null) {
                subscription2 = (Subscription) this.f175027d.getAndSet(null);
            }
            long andSet = this.f175028f.get();
            if (andSet != 0) {
                andSet = this.f175028f.getAndSet(0L);
            }
            long andSet2 = this.f175029g.get();
            if (andSet2 != 0) {
                andSet2 = this.f175029g.getAndSet(0L);
            }
            Subscription subscription3 = this.f175025b;
            if (this.f175031i) {
                if (subscription3 != null) {
                    subscription3.cancel();
                    this.f175025b = null;
                }
                if (subscription2 != null) {
                    subscription2.cancel();
                }
            } else {
                long jM150440c2 = this.f175026c;
                if (jM150440c2 != Long.MAX_VALUE) {
                    jM150440c2 = BackpressureHelper.m150440c(jM150440c2, andSet);
                    if (jM150440c2 != Long.MAX_VALUE) {
                        jM150440c2 -= andSet2;
                        if (jM150440c2 < 0) {
                            SubscriptionHelper.m150422d(jM150440c2);
                            jM150440c2 = 0;
                        }
                    }
                    this.f175026c = jM150440c2;
                }
                if (subscription2 != null) {
                    if (subscription3 != null && this.f175030h) {
                        subscription3.cancel();
                    }
                    this.f175025b = subscription2;
                    if (jM150440c2 != 0) {
                        jM150440c = BackpressureHelper.m150440c(jM150440c, jM150440c2);
                        subscription = subscription2;
                    }
                } else if (subscription3 != null && andSet != 0) {
                    jM150440c = BackpressureHelper.m150440c(jM150440c, andSet);
                    subscription = subscription3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jM150440c != 0) {
            subscription.request(jM150440c);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m150415f() {
        return this.f175031i;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m150416g() {
        return this.f175032j;
    }

    /* JADX INFO: renamed from: i */
    public final void m150417i(long j3) {
        if (this.f175032j) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            BackpressureHelper.m150438a(this.f175029g, j3);
            m150413a();
            return;
        }
        long j4 = this.f175026c;
        if (j4 != Long.MAX_VALUE) {
            long j5 = j4 - j3;
            if (j5 < 0) {
                SubscriptionHelper.m150422d(j5);
                j5 = 0;
            }
            this.f175026c = j5;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        m150414d();
    }

    /* JADX INFO: renamed from: j */
    public final void m150418j(Subscription subscription) {
        if (this.f175031i) {
            subscription.cancel();
            return;
        }
        ObjectHelper.m149532d(subscription, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            Subscription subscription2 = (Subscription) this.f175027d.getAndSet(subscription);
            if (subscription2 != null && this.f175030h) {
                subscription2.cancel();
            }
            m150413a();
            return;
        }
        Subscription subscription3 = this.f175025b;
        if (subscription3 != null && this.f175030h) {
            subscription3.cancel();
        }
        this.f175025b = subscription;
        long j3 = this.f175026c;
        if (decrementAndGet() != 0) {
            m150414d();
        }
        if (j3 != 0) {
            subscription.request(j3);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j3) {
        if (!SubscriptionHelper.m150426j(j3) || this.f175032j) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            BackpressureHelper.m150438a(this.f175028f, j3);
            m150413a();
            return;
        }
        long j4 = this.f175026c;
        if (j4 != Long.MAX_VALUE) {
            long jM150440c = BackpressureHelper.m150440c(j4, j3);
            this.f175026c = jM150440c;
            if (jM150440c == Long.MAX_VALUE) {
                this.f175032j = true;
            }
        }
        Subscription subscription = this.f175025b;
        if (decrementAndGet() != 0) {
            m150414d();
        }
        if (subscription != null) {
            subscription.request(j3);
        }
    }
}

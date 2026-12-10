package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C17180v {

    /* JADX INFO: renamed from: a */
    private volatile ThreadPoolExecutor f125693a;

    /* JADX INFO: renamed from: e */
    private final int f125697e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC17146b f125698f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC17158n f125699g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC17182x f125700h;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f125694b = new AtomicInteger();

    /* JADX INFO: renamed from: c */
    private final Set<AbstractC17179u<?>> f125695c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final PriorityBlockingQueue<AbstractC17179u<?>> f125696d = new PriorityBlockingQueue<>();

    /* JADX INFO: renamed from: i */
    private final List<a> f125701i = new ArrayList();

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.v$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m114805a(AbstractC17179u<?> abstractC17179u, int i3);
    }

    public C17180v(InterfaceC17158n interfaceC17158n, InterfaceC17182x interfaceC17182x, int i3, InterfaceC17146b interfaceC17146b) {
        this.f125697e = i3;
        this.f125698f = interfaceC17146b;
        this.f125699g = interfaceC17158n;
        this.f125700h = interfaceC17182x;
    }

    /* JADX INFO: renamed from: a */
    private void m114796a(int i3) {
        if (this.f125693a != null) {
            return;
        }
        try {
            m114798b(i3);
            if (this.f125693a == null) {
                return;
            }
        } catch (Throwable unused) {
            try {
                m114798b(5);
            } catch (Exception unused2) {
            } catch (Throwable th) {
                if (this.f125693a != null) {
                    this.f125693a.allowCoreThreadTimeOut(true);
                }
                throw th;
            }
            if (this.f125693a == null) {
                return;
            }
        }
        this.f125693a.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: b */
    private void m114798b(int i3) {
        this.f125693a = new ThreadPoolExecutor(i3, i3, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.tracker.network.v.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "NetworkDispatcher");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* JADX INFO: renamed from: a */
    public final <T> AbstractC17179u<T> m114801a(AbstractC17179u<T> abstractC17179u) {
        abstractC17179u.m114757a(this);
        synchronized (this.f125695c) {
            this.f125695c.add(abstractC17179u);
        }
        abstractC17179u.m114765c(this.f125694b.incrementAndGet());
        m114803a(abstractC17179u, 0);
        this.f125696d.add(abstractC17179u);
        if (this.f125693a == null) {
            m114796a(this.f125697e);
        }
        this.f125693a.execute(new Runnable() { // from class: com.mbridge.msdk.tracker.network.v.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    new RunnableC17159o(C17180v.this.f125696d, C17180v.this.f125699g, C17180v.this.f125698f, C17180v.this.f125700h).run();
                } catch (Throwable unused) {
                }
            }
        });
        return abstractC17179u;
    }

    /* JADX INFO: renamed from: a */
    public final void m114802a() {
        this.f125693a = null;
        m114796a(this.f125697e);
    }

    /* JADX INFO: renamed from: a */
    final void m114803a(AbstractC17179u<?> abstractC17179u, int i3) {
        synchronized (this.f125701i) {
            try {
                Iterator<a> it = this.f125701i.iterator();
                while (it.hasNext()) {
                    it.next().m114805a(abstractC17179u, i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final <T> void m114804b(AbstractC17179u<T> abstractC17179u) {
        synchronized (this.f125695c) {
            this.f125695c.remove(abstractC17179u);
        }
        m114803a(abstractC17179u, 5);
    }
}

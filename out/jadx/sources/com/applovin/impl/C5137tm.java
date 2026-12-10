package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.tm */
/* JADX INFO: loaded from: classes2.dex */
public class C5137tm {

    /* JADX INFO: renamed from: o */
    private static final ExecutorService f59268o = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: a */
    private final C5018j f59269a;

    /* JADX INFO: renamed from: b */
    private final C5030n f59270b;

    /* JADX INFO: renamed from: c */
    private final ScheduledThreadPoolExecutor f59271c;

    /* JADX INFO: renamed from: d */
    private final ScheduledThreadPoolExecutor f59272d;

    /* JADX INFO: renamed from: e */
    private final ScheduledThreadPoolExecutor f59273e;

    /* JADX INFO: renamed from: f */
    private final ScheduledThreadPoolExecutor f59274f;

    /* JADX INFO: renamed from: g */
    private final ScheduledThreadPoolExecutor f59275g;

    /* JADX INFO: renamed from: h */
    private final ScheduledThreadPoolExecutor f59276h;

    /* JADX INFO: renamed from: i */
    private final ScheduledThreadPoolExecutor f59277i;

    /* JADX INFO: renamed from: j */
    private final Map f59278j = new HashMap();

    /* JADX INFO: renamed from: k */
    private final List f59279k = new ArrayList(5);

    /* JADX INFO: renamed from: l */
    private final Object f59280l = new Object();

    /* JADX INFO: renamed from: m */
    private boolean f59281m;

    /* JADX INFO: renamed from: n */
    private boolean f59282n;

    /* JADX INFO: renamed from: com.applovin.impl.tm$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f59283a;

        static {
            int[] iArr = new int[b.values().length];
            f59283a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59283a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59283a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59283a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.tm$b */
    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    /* JADX INFO: renamed from: com.applovin.impl.tm$c */
    /* JADX INFO: loaded from: classes10.dex */
    private class c implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final String f59290a;

        /* JADX INFO: renamed from: com.applovin.impl.tm$c$a */
        /* JADX INFO: loaded from: classes3.dex */
        class a implements Thread.UncaughtExceptionHandler {
            a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                C5030n unused = C5137tm.this.f59270b;
                if (C5030n.m52216a()) {
                    C5137tm.this.f59270b.m52228a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        c(String str) {
            this.f59290a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.f59290a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) C5137tm.this.f59269a.m52027a(C5097sj.f58849S)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.tm$d */
    /* JADX INFO: loaded from: classes13.dex */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C5018j f59293a;

        /* JADX INFO: renamed from: b */
        private final String f59294b;

        /* JADX INFO: renamed from: c */
        private final C5030n f59295c;

        /* JADX INFO: renamed from: d */
        private final AbstractRunnableC5321yl f59296d;

        /* JADX INFO: renamed from: f */
        private final b f59297f;

        public d(C5018j c5018j, AbstractRunnableC5321yl abstractRunnableC5321yl, b bVar) {
            this.f59293a = c5018j;
            this.f59295c = c5018j.m52003I();
            this.f59294b = abstractRunnableC5321yl.m54189c();
            this.f59296d = abstractRunnableC5321yl;
            this.f59297f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC5340z3.m54344a();
                if (!this.f59293a.m52090v0() || this.f59296d.m54190d()) {
                    ScheduledFuture scheduledFutureM54188b = this.f59296d.m54188b(Thread.currentThread(), ((Long) this.f59293a.m52027a(C5097sj.f59094y)).longValue());
                    this.f59296d.run();
                    if (scheduledFutureM54188b != null) {
                        scheduledFutureM54188b.cancel(false);
                    }
                } else {
                    if (C5030n.m52216a()) {
                        this.f59295c.m52231d(this.f59294b, "Task re-scheduled...");
                    }
                    this.f59293a.m52066i0().m52700a(this.f59296d, this.f59297f, 2000L);
                }
                if (C5030n.m52216a()) {
                    this.f59295c.m52231d(this.f59294b, this.f59297f + " queue finished task " + this.f59296d.m54189c());
                }
            } catch (Throwable th) {
                try {
                    if (C5030n.m52216a()) {
                        this.f59295c.m52228a(this.f59294b, "Task failed execution", th);
                    }
                    this.f59296d.m54185a(th);
                } finally {
                    if (C5030n.m52216a()) {
                        this.f59295c.m52231d(this.f59294b, this.f59297f + " queue finished task " + this.f59296d.m54189c());
                    }
                }
            }
        }
    }

    public C5137tm(C5018j c5018j) {
        this.f59269a = c5018j;
        this.f59270b = c5018j.m52003I();
        this.f59282n = ((Boolean) c5018j.m52027a(C5097sj.f58870V)).booleanValue();
        this.f59271c = m52691b("auxiliary_operations", ((Integer) c5018j.m52027a(C5097sj.f58835Q)).intValue());
        this.f59272d = m52691b("shared_thread_pool", ((Integer) c5018j.m52027a(C5097sj.f58828P)).intValue());
        this.f59273e = m52691b("core", ((Integer) c5018j.m52027a(C5097sj.f58877W)).intValue());
        this.f59275g = m52691b("caching", ((Integer) c5018j.m52027a(C5097sj.f58884X)).intValue());
        this.f59276h = m52691b("mediation", ((Integer) c5018j.m52027a(C5097sj.f58891Y)).intValue());
        this.f59274f = m52691b("timeout", ((Integer) c5018j.m52027a(C5097sj.f58898Z)).intValue());
        this.f59277i = m52691b("other", ((Integer) c5018j.m52027a(C5097sj.f58905a0)).intValue());
    }

    /* JADX INFO: renamed from: a */
    private ScheduledThreadPoolExecutor m52687a(d dVar) {
        int i3 = a.f59283a[dVar.f59297f.ordinal()];
        if (i3 == 1) {
            return this.f59273e;
        }
        if (i3 == 2) {
            return this.f59275g;
        }
        if (i3 != 3) {
            return i3 != 4 ? this.f59277i : this.f59274f;
        }
        return this.f59276h;
    }

    /* JADX INFO: renamed from: a */
    private void m52688a(final d dVar, long j3, boolean z2) {
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM52687a = this.f59282n ? m52687a(dVar) : this.f59272d;
        if (j3 <= 0) {
            scheduledThreadPoolExecutorM52687a.submit(dVar);
        } else if (z2) {
            C5264x1.m53663a(j3, this.f59269a, new Runnable() { // from class: com.applovin.impl.m60
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledThreadPoolExecutorM52687a.execute(dVar);
                }
            });
        } else {
            scheduledThreadPoolExecutorM52687a.schedule(dVar, j3, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: b */
    private ScheduledThreadPoolExecutor m52691b(String str, int i3) {
        return new ScheduledThreadPoolExecutor(i3, new c(str));
    }

    /* JADX INFO: renamed from: b */
    private boolean m52693b(d dVar) {
        if (dVar.f59296d.m54190d()) {
            return false;
        }
        synchronized (this.f59280l) {
            try {
                if (this.f59281m) {
                    return false;
                }
                this.f59279k.add(dVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public List m52694a(List list, ExecutorService executorService) {
        try {
            if (C5030n.m52216a()) {
                this.f59270b.m52227a("TaskManager", "Awaiting " + list.size() + " tasks...");
            }
            return executorService.invokeAll(list);
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return null;
            }
            this.f59270b.m52228a("TaskManager", "Awaiting tasks were interrupted", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m52695a() {
        return this.f59282n ? this.f59277i : this.f59271c;
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m52696a(String str, int i3) {
        return Executors.newFixedThreadPool(i3, new c(str));
    }

    /* JADX INFO: renamed from: a */
    public void m52697a(AbstractRunnableC5321yl abstractRunnableC5321yl) {
        if (abstractRunnableC5321yl == null) {
            throw new IllegalArgumentException("No task specified");
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f59282n ? this.f59273e : this.f59272d;
        try {
            if (AbstractC5325yp.m54279h()) {
                scheduledThreadPoolExecutor.submit(new d(this.f59269a, abstractRunnableC5321yl, b.CORE));
                return;
            }
            ScheduledFuture scheduledFutureM54188b = abstractRunnableC5321yl.m54188b(Thread.currentThread(), ((Long) this.f59269a.m52027a(C5097sj.f59094y)).longValue());
            abstractRunnableC5321yl.run();
            if (scheduledFutureM54188b != null) {
                scheduledFutureM54188b.cancel(false);
            }
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f59270b.m52228a(abstractRunnableC5321yl.m54189c(), "Task failed execution", th);
            }
            abstractRunnableC5321yl.m54185a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52698a(AbstractRunnableC5321yl abstractRunnableC5321yl, C4793oe c4793oe) {
        String strM50511b = c4793oe.m50511b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM52691b = (ScheduledThreadPoolExecutor) this.f59278j.get(strM50511b);
        if (scheduledThreadPoolExecutorM52691b == null) {
            scheduledThreadPoolExecutorM52691b = m52691b(strM50511b, 1);
            this.f59278j.put(strM50511b, scheduledThreadPoolExecutorM52691b);
        }
        scheduledThreadPoolExecutorM52691b.submit(new d(this.f59269a, abstractRunnableC5321yl, b.MEDIATION));
    }

    /* JADX INFO: renamed from: a */
    public void m52699a(AbstractRunnableC5321yl abstractRunnableC5321yl, b bVar) {
        m52700a(abstractRunnableC5321yl, bVar, 0L);
    }

    /* JADX INFO: renamed from: a */
    public void m52700a(AbstractRunnableC5321yl abstractRunnableC5321yl, b bVar, long j3) {
        m52701a(abstractRunnableC5321yl, bVar, j3, false);
    }

    /* JADX INFO: renamed from: a */
    public void m52701a(AbstractRunnableC5321yl abstractRunnableC5321yl, b bVar, long j3, boolean z2) {
        if (abstractRunnableC5321yl == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j3 < 0) {
            throw new IllegalArgumentException("Invalid delay (millis) specified: " + j3);
        }
        d dVar = new d(this.f59269a, abstractRunnableC5321yl, bVar);
        if (!m52693b(dVar)) {
            m52688a(dVar, j3, z2);
        } else if (C5030n.m52216a()) {
            this.f59270b.m52231d(abstractRunnableC5321yl.m54189c(), "Task execution delayed until after init");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52702a(Runnable runnable, b bVar) {
        if (!this.f59282n) {
            this.f59271c.submit(runnable);
            return;
        }
        C5018j c5018j = this.f59269a;
        d dVar = new d(c5018j, new C4516jn(c5018j, "auxiliaryOperation", runnable), bVar);
        m52687a(dVar).submit(dVar);
    }

    /* JADX INFO: renamed from: b */
    public ExecutorService m52703b() {
        return this.f59282n ? this.f59275g : f59268o;
    }

    /* JADX INFO: renamed from: b */
    public ScheduledFuture m52704b(AbstractRunnableC5321yl abstractRunnableC5321yl, b bVar, long j3) {
        return this.f59282n ? m52687a(new d(this.f59269a, abstractRunnableC5321yl, bVar)).schedule(abstractRunnableC5321yl, j3, TimeUnit.MILLISECONDS) : this.f59271c.schedule(abstractRunnableC5321yl, j3, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: c */
    public Executor m52705c() {
        return this.f59282n ? this.f59273e : this.f59272d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m52706d() {
        return this.f59281m;
    }

    /* JADX INFO: renamed from: e */
    public void m52707e() {
        synchronized (this.f59280l) {
            try {
                this.f59281m = true;
                for (d dVar : this.f59279k) {
                    m52699a(dVar.f59296d, dVar.f59297f);
                }
                this.f59279k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m52708f() {
        synchronized (this.f59280l) {
            this.f59281m = false;
        }
    }
}

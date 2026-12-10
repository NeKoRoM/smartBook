package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ix1 {

    /* JADX INFO: renamed from: h */
    @JvmField
    @NotNull
    public static final ix1 f153966h = new ix1(new C21822c(v12.m141842a(v12.f159688g + " TaskRunner", true)));

    /* JADX INFO: renamed from: i */
    @NotNull
    private static final Logger f153967i;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21820a f153968a;

    /* JADX INFO: renamed from: b */
    private int f153969b;

    /* JADX INFO: renamed from: c */
    private boolean f153970c;

    /* JADX INFO: renamed from: d */
    private long f153971d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ArrayList f153972e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ArrayList f153973f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final jx1 f153974g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ix1$a */
    /* JADX INFO: loaded from: classes11.dex */
    public interface InterfaceC21820a {
        /* JADX INFO: renamed from: a */
        long mo137626a();

        /* JADX INFO: renamed from: a */
        void mo137627a(@NotNull ix1 ix1Var);

        /* JADX INFO: renamed from: a */
        void mo137628a(@NotNull ix1 ix1Var, long j3);

        void execute(@NotNull Runnable runnable);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ix1$b */
    public static final class C21821b {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static Logger m137629a() {
            return ix1.f153967i;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ix1$c */
    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static final class C21822c implements InterfaceC21820a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ThreadPoolExecutor f153975a;

        public C21822c(@NotNull ThreadFactory threadFactory) {
            Intrinsics.m151744j(threadFactory, "threadFactory");
            this.f153975a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // com.yandex.mobile.ads.impl.ix1.InterfaceC21820a
        /* JADX INFO: renamed from: a */
        public final long mo137626a() {
            return System.nanoTime();
        }

        @Override // com.yandex.mobile.ads.impl.ix1.InterfaceC21820a
        /* JADX INFO: renamed from: a */
        public final void mo137627a(@NotNull ix1 taskRunner) {
            Intrinsics.m151744j(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // com.yandex.mobile.ads.impl.ix1.InterfaceC21820a
        /* JADX INFO: renamed from: a */
        public final void mo137628a(@NotNull ix1 taskRunner, long j3) throws InterruptedException {
            Intrinsics.m151744j(taskRunner, "taskRunner");
            long j4 = j3 / 1000000;
            long j5 = j3 - (1000000 * j4);
            if (j4 > 0 || j3 > 0) {
                taskRunner.wait(j4, (int) j5);
            }
        }

        @Override // com.yandex.mobile.ads.impl.ix1.InterfaceC21820a
        public final void execute(@NotNull Runnable runnable) {
            Intrinsics.m151744j(runnable, "runnable");
            this.f153975a.execute(runnable);
        }
    }

    static {
        Logger logger = Logger.getLogger(ix1.class.getName());
        Intrinsics.m151743i(logger, "getLogger(...)");
        f153967i = logger;
    }

    public ix1(@NotNull C21822c backend) {
        Intrinsics.m151744j(backend, "backend");
        this.f153968a = backend;
        this.f153969b = 10000;
        this.f153972e = new ArrayList();
        this.f153973f = new ArrayList();
        this.f153974g = new jx1(this);
    }

    /* JADX INFO: renamed from: a */
    private final void m137617a(ex1 ex1Var) {
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        ex1Var.m136024a(-1L);
        hx1 hx1VarM136029d = ex1Var.m136029d();
        Intrinsics.m151741g(hx1VarM136029d);
        hx1VarM136029d.m137115e().remove(ex1Var);
        this.f153973f.remove(hx1VarM136029d);
        hx1VarM136029d.m137109a(ex1Var);
        this.f153972e.add(hx1VarM136029d);
    }

    /* JADX INFO: renamed from: a */
    private final void m137618a(ex1 ex1Var, long j3) {
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        hx1 hx1VarM136029d = ex1Var.m136029d();
        Intrinsics.m151741g(hx1VarM136029d);
        if (hx1VarM136029d.m137113c() != ex1Var) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zM137114d = hx1VarM136029d.m137114d();
        hx1VarM136029d.m137119i();
        hx1VarM136029d.m137109a(null);
        this.f153972e.remove(hx1VarM136029d);
        if (j3 != -1 && !zM137114d && !hx1VarM136029d.m137117g()) {
            hx1VarM136029d.m137111a(ex1Var, j3, true);
        }
        if (hx1VarM136029d.m137115e().isEmpty()) {
            return;
        }
        this.f153973f.add(hx1VarM136029d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m137620b(ex1 ex1Var) {
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(ex1Var.m136027b());
        try {
            long jMo135431e = ex1Var.mo135431e();
            synchronized (this) {
                m137618a(ex1Var, jMo135431e);
                Unit unit = Unit.f175455a;
            }
        } finally {
            synchronized (this) {
                m137618a(ex1Var, -1L);
                Unit unit2 = Unit.f175455a;
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137621a(@NotNull hx1 taskQueue) {
        Intrinsics.m151744j(taskQueue, "taskQueue");
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.m137113c() == null) {
            if (taskQueue.m137115e().isEmpty()) {
                this.f153973f.remove(taskQueue);
            } else {
                v12.m141845a(this.f153973f, taskQueue);
            }
        }
        if (this.f153970c) {
            this.f153968a.mo137627a(this);
        } else {
            this.f153968a.execute(this.f153974g);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final ex1 m137622b() {
        boolean z2;
        if (v12.f159687f && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f153973f.isEmpty()) {
            long jMo137626a = this.f153968a.mo137626a();
            Iterator it = this.f153973f.iterator();
            long jMin = Long.MAX_VALUE;
            ex1 ex1Var = null;
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                ex1 ex1Var2 = (ex1) ((hx1) it.next()).m137115e().get(0);
                long jMax = Math.max(0L, ex1Var2.m136028c() - jMo137626a);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (ex1Var != null) {
                        z2 = true;
                        break;
                    }
                    ex1Var = ex1Var2;
                }
            }
            if (ex1Var != null) {
                m137617a(ex1Var);
                if (z2 || (!this.f153970c && !this.f153973f.isEmpty())) {
                    this.f153968a.execute(this.f153974g);
                }
                return ex1Var;
            }
            if (this.f153970c) {
                if (jMin < this.f153971d - jMo137626a) {
                    this.f153968a.mo137627a(this);
                }
                return null;
            }
            this.f153970c = true;
            this.f153971d = jMo137626a + jMin;
            try {
                try {
                    this.f153968a.mo137628a(this, jMin);
                } catch (InterruptedException unused) {
                    m137623c();
                }
                this.f153970c = false;
            } catch (Throwable th) {
                this.f153970c = false;
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m137623c() {
        int size = this.f153972e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((hx1) this.f153972e.get(size)).m137112b();
            }
        }
        for (int size2 = this.f153973f.size() - 1; -1 < size2; size2--) {
            hx1 hx1Var = (hx1) this.f153973f.get(size2);
            hx1Var.m137112b();
            if (hx1Var.m137115e().isEmpty()) {
                this.f153973f.remove(size2);
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC21820a m137624d() {
        return this.f153968a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final hx1 m137625e() {
        int i3;
        synchronized (this) {
            i3 = this.f153969b;
            this.f153969b = i3 + 1;
        }
        return new hx1(this, "Q" + i3);
    }
}

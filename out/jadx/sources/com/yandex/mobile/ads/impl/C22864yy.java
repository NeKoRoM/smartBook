package com.yandex.mobile.ads.impl;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yy */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C22864yy {

    /* JADX INFO: renamed from: a */
    @Nullable
    private ThreadPoolExecutor f161706a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayDeque<oh1.RunnableC22187a> f161707b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ArrayDeque<oh1.RunnableC22187a> f161708c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ArrayDeque<oh1> f161709d = new ArrayDeque<>();

    /* JADX INFO: renamed from: a */
    private final void m143446a(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.f175455a;
        }
        m143447b();
    }

    /* JADX INFO: renamed from: b */
    private final void m143447b() {
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator<oh1.RunnableC22187a> it = this.f161707b.iterator();
                Intrinsics.m151743i(it, "iterator(...)");
                while (it.hasNext()) {
                    oh1.RunnableC22187a next = it.next();
                    if (this.f161708c.size() >= 64) {
                        break;
                    }
                    if (next.m139465b().get() < 5) {
                        it.remove();
                        next.m139465b().incrementAndGet();
                        Intrinsics.m151741g(next);
                        arrayList.add(next);
                        this.f161708c.add(next);
                    }
                }
                m143453c();
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((oh1.RunnableC22187a) arrayList.get(i3)).m139464a(m143448a());
        }
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized ExecutorService m143448a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.f161706a == null) {
                this.f161706a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), v12.m141842a(v12.f159688g + " Dispatcher", false));
            }
            threadPoolExecutor = this.f161706a;
            Intrinsics.m151741g(threadPoolExecutor);
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m143449a(@NotNull oh1.RunnableC22187a call) {
        oh1.RunnableC22187a next;
        Intrinsics.m151744j(call, "call");
        synchronized (this) {
            try {
                this.f161707b.add(call);
                if (!call.m139462a().m139453f()) {
                    String strM139466c = call.m139466c();
                    Iterator<oh1.RunnableC22187a> it = this.f161708c.iterator();
                    do {
                        if (!it.hasNext()) {
                            Iterator<oh1.RunnableC22187a> it2 = this.f161707b.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.m151739e(next.m139466c(), strM139466c));
                        } else {
                            next = it.next();
                        }
                    } while (!Intrinsics.m151739e(next.m139466c(), strM139466c));
                    if (next != null) {
                        call.m139463a(next);
                    }
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        m143447b();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m143450a(@NotNull oh1 call) {
        Intrinsics.m151744j(call, "call");
        this.f161709d.add(call);
    }

    /* JADX INFO: renamed from: b */
    public final void m143451b(@NotNull oh1.RunnableC22187a call) {
        Intrinsics.m151744j(call, "call");
        call.m139465b().decrementAndGet();
        m143446a(this.f161708c, call);
    }

    /* JADX INFO: renamed from: b */
    public final void m143452b(@NotNull oh1 call) {
        Intrinsics.m151744j(call, "call");
        m143446a(this.f161709d, call);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized int m143453c() {
        return this.f161709d.size() + this.f161708c.size();
    }
}

package com.yandex.mobile.ads.impl;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class rh1 {

    /* JADX INFO: renamed from: a */
    private final int f157750a;

    /* JADX INFO: renamed from: b */
    private final long f157751b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hx1 f157752c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qh1 f157753d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ConcurrentLinkedQueue<ph1> f157754e;

    public rh1(@NotNull ix1 taskRunner, @NotNull TimeUnit timeUnit) {
        Intrinsics.m151744j(taskRunner, "taskRunner");
        Intrinsics.m151744j(timeUnit, "timeUnit");
        this.f157750a = 5;
        this.f157751b = timeUnit.toNanos(5L);
        this.f157752c = taskRunner.m137625e();
        this.f157753d = new qh1(this, v12.f159688g + " ConnectionPool");
        this.f157754e = new ConcurrentLinkedQueue<>();
    }

    /* JADX INFO: renamed from: a */
    private final int m140335a(ph1 ph1Var, long j3) {
        if (v12.f159687f && !Thread.holdsLock(ph1Var)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + ph1Var);
        }
        ArrayList arrayListM139818b = ph1Var.m139818b();
        int i3 = 0;
        while (i3 < arrayListM139818b.size()) {
            Reference reference = (Reference) arrayListM139818b.get(i3);
            if (reference.get() != null) {
                i3++;
            } else {
                Intrinsics.m151742h(reference, "null cannot be cast to non-null type com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.internal.connection.RealCall.CallReference");
                String str = "A connection to " + ph1Var.m139827k().m136764a().m141964k() + " was leaked. Did you forget to close a response body?";
                int i4 = qb1.f157239c;
                qb1.C22308a.m140023a().mo134309a(((oh1.C22188b) reference).m139467a(), str);
                arrayListM139818b.remove(i3);
                ph1Var.m139828l();
                if (arrayListM139818b.isEmpty()) {
                    ph1Var.m139814a(j3 - this.f157751b);
                    return 0;
                }
            }
        }
        return arrayListM139818b.size();
    }

    /* JADX INFO: renamed from: a */
    public final long m140336a(long j3) {
        int i3 = 0;
        long j4 = Long.MIN_VALUE;
        ph1 ph1Var = null;
        int i4 = 0;
        for (ph1 ph1Var2 : this.f157754e) {
            Intrinsics.m151741g(ph1Var2);
            synchronized (ph1Var2) {
                if (m140335a(ph1Var2, j3) > 0) {
                    i4++;
                } else {
                    i3++;
                    long jM139819c = j3 - ph1Var2.m139819c();
                    if (jM139819c > j4) {
                        ph1Var = ph1Var2;
                        j4 = jM139819c;
                    }
                    Unit unit = Unit.f175455a;
                }
            }
        }
        long j5 = this.f157751b;
        if (j4 < j5 && i3 <= this.f157750a) {
            if (i3 > 0) {
                return j5 - j4;
            }
            if (i4 > 0) {
                return j5;
            }
            return -1L;
        }
        Intrinsics.m151741g(ph1Var);
        synchronized (ph1Var) {
            if (!ph1Var.m139818b().isEmpty()) {
                return 0L;
            }
            if (ph1Var.m139819c() + j4 != j3) {
                return 0L;
            }
            ph1Var.m139828l();
            this.f157754e.remove(ph1Var);
            v12.m141844a(ph1Var.m139829m());
            if (this.f157754e.isEmpty()) {
                this.f157752c.m137108a();
            }
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m140337a(@NotNull ph1 connection) {
        Intrinsics.m151744j(connection, "connection");
        if (v12.f159687f && !Thread.holdsLock(connection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
        }
        if (!connection.m139820d() && this.f157750a != 0) {
            this.f157752c.m137110a(this.f157753d, 0L);
            return false;
        }
        connection.m139828l();
        this.f157754e.remove(connection);
        if (this.f157754e.isEmpty()) {
            this.f157752c.m137108a();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0031 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final boolean m140338a(@NotNull C22620v9 address, @NotNull oh1 call, @Nullable List<gm1> list, boolean z2) {
        Intrinsics.m151744j(address, "address");
        Intrinsics.m151744j(call, "call");
        for (ph1 ph1Var : this.f157754e) {
            Intrinsics.m151741g(ph1Var);
            synchronized (ph1Var) {
                if (z2) {
                    try {
                        if (ph1Var.m139824h()) {
                            if (ph1Var.m139816a(address, list)) {
                                call.m139444a(ph1Var);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (ph1Var.m139816a(address, list)) {
                    call.m139444a(ph1Var);
                    return true;
                }
                Unit unit = Unit.f175455a;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m140339b(@NotNull ph1 connection) {
        Intrinsics.m151744j(connection, "connection");
        if (!v12.f159687f || Thread.holdsLock(connection)) {
            this.f157754e.add(connection);
            this.f157752c.m137110a(this.f157753d, 0L);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }
}

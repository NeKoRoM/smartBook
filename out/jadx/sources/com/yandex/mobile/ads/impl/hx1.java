package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class hx1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ix1 f153358a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f153359b;

    /* JADX INFO: renamed from: c */
    private boolean f153360c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private ex1 f153361d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ArrayList f153362e;

    /* JADX INFO: renamed from: f */
    private boolean f153363f;

    public hx1(@NotNull ix1 taskRunner, @NotNull String name) {
        Intrinsics.m151744j(taskRunner, "taskRunner");
        Intrinsics.m151744j(name, "name");
        this.f153358a = taskRunner;
        this.f153359b = name;
        this.f153362e = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m137108a() {
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f153358a) {
            try {
                if (m137112b()) {
                    this.f153358a.m137621a(this);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137109a(@Nullable ex1 ex1Var) {
        this.f153361d = ex1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m137110a(@NotNull ex1 task, long j3) {
        Intrinsics.m151744j(task, "task");
        synchronized (this.f153358a) {
            if (!this.f153360c) {
                if (m137111a(task, j3, false)) {
                    this.f153358a.m137621a(this);
                }
                Unit unit = Unit.f175455a;
            } else if (task.m136026a()) {
                if (ix1.f153967i.isLoggable(Level.FINE)) {
                    fx1.m136484b(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (ix1.f153967i.isLoggable(Level.FINE)) {
                    fx1.m136484b(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137111a(@NotNull ex1 task, long j3, boolean z2) {
        String str;
        Intrinsics.m151744j(task, "task");
        task.m136025a(this);
        long jMo137626a = this.f153358a.m137624d().mo137626a();
        long j4 = jMo137626a + j3;
        int iIndexOf = this.f153362e.indexOf(task);
        if (iIndexOf != -1) {
            if (task.m136028c() <= j4) {
                ix1 ix1Var = ix1.f153966h;
                if (ix1.C21821b.m137629a().isLoggable(Level.FINE)) {
                    fx1.m136484b(task, this, "already scheduled");
                }
                return false;
            }
            this.f153362e.remove(iIndexOf);
        }
        task.m136024a(j4);
        ix1 ix1Var2 = ix1.f153966h;
        if (ix1.C21821b.m137629a().isLoggable(Level.FINE)) {
            if (z2) {
                str = "run again after " + fx1.m136482a(j4 - jMo137626a);
            } else {
                str = "scheduled after " + fx1.m136482a(j4 - jMo137626a);
            }
            fx1.m136484b(task, this, str);
        }
        Iterator it = this.f153362e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((ex1) it.next()).m136028c() - jMo137626a > j3) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f153362e.size();
        }
        this.f153362e.add(size, task);
        return size == 0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m137112b() {
        ex1 ex1Var = this.f153361d;
        if (ex1Var != null) {
            Intrinsics.m151741g(ex1Var);
            if (ex1Var.m136026a()) {
                this.f153363f = true;
            }
        }
        boolean z2 = false;
        for (int size = this.f153362e.size() - 1; -1 < size; size--) {
            if (((ex1) this.f153362e.get(size)).m136026a()) {
                ex1 ex1Var2 = (ex1) this.f153362e.get(size);
                if (ix1.f153967i.isLoggable(Level.FINE)) {
                    fx1.m136484b(ex1Var2, this, "canceled");
                }
                this.f153362e.remove(size);
                z2 = true;
            }
        }
        return z2;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final ex1 m137113c() {
        return this.f153361d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m137114d() {
        return this.f153363f;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final ArrayList m137115e() {
        return this.f153362e;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m137116f() {
        return this.f153359b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m137117g() {
        return this.f153360c;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final ix1 m137118h() {
        return this.f153358a;
    }

    /* JADX INFO: renamed from: i */
    public final void m137119i() {
        this.f153363f = false;
    }

    /* JADX INFO: renamed from: j */
    public final void m137120j() {
        if (v12.f159687f && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f153358a) {
            try {
                this.f153360c = true;
                if (m137112b()) {
                    this.f153358a.m137621a(this);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final String toString() {
        return this.f153359b;
    }
}

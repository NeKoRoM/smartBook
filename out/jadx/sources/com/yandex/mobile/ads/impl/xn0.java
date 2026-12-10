package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class xn0 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final Object f161005d = new Object();

    /* JADX INFO: renamed from: e */
    @Nullable
    private static volatile xn0 f161006e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f161007f = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ez0 f161008a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f161009b;

    /* JADX INFO: renamed from: c */
    private int f161010c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xn0$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class C22772a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static xn0 m142805a() {
            xn0 xn0Var;
            xn0 xn0Var2 = xn0.f161006e;
            if (xn0Var2 != null) {
                return xn0Var2;
            }
            synchronized (xn0.f161005d) {
                xn0Var = xn0.f161006e;
                if (xn0Var == null) {
                    xn0Var = new xn0();
                    xn0.f161006e = xn0Var;
                }
            }
            return xn0Var;
        }
    }

    /* synthetic */ xn0() {
        this(new ez0(ez0.f152213c));
    }

    private xn0(ez0 ez0Var) {
        this.f161008a = ez0Var;
        this.f161009b = new ArrayList();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Executor m142804c() {
        Executor executorNewSingleThreadExecutor;
        synchronized (f161005d) {
            try {
                if (this.f161009b.size() < 4) {
                    executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(this.f161008a);
                    Intrinsics.m151743i(executorNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
                    this.f161009b.add(executorNewSingleThreadExecutor);
                } else {
                    ArrayList arrayList = this.f161009b;
                    int i3 = this.f161010c;
                    this.f161010c = i3 + 1;
                    executorNewSingleThreadExecutor = (Executor) arrayList.get(i3);
                    if (this.f161010c == 4) {
                        this.f161010c = 0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorNewSingleThreadExecutor;
    }
}

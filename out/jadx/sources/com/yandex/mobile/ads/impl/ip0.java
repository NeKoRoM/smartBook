package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ip0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f153881b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile ip0 f153882c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f153883d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final WeakHashMap f153884a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ip0$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C21810a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ip0 m137567a() {
            if (ip0.f153882c == null) {
                synchronized (ip0.f153881b) {
                    try {
                        if (ip0.f153882c == null) {
                            ip0.f153882c = new ip0(0);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ip0 ip0Var = ip0.f153882c;
            if (ip0Var != null) {
                return ip0Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    private ip0() {
        this.f153884a = new WeakHashMap();
    }

    public /* synthetic */ ip0(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final cp0 m137564a(@NotNull a40 view) {
        cp0 cp0Var;
        Intrinsics.m151744j(view, "view");
        synchronized (f153881b) {
            cp0Var = (cp0) this.f153884a.get(view);
        }
        return cp0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m137565a(@NotNull a40 view, @NotNull cp0 presenter) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(presenter, "presenter");
        synchronized (f153881b) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137566a(@NotNull cp0 presenter) {
        boolean z2;
        Intrinsics.m151744j(presenter, "presenter");
        synchronized (f153881b) {
            Iterator it = this.f153884a.entrySet().iterator();
            z2 = false;
            while (it.hasNext()) {
                if (Intrinsics.m151739e(presenter, (cp0) ((Map.Entry) it.next()).getValue())) {
                    it.remove();
                    z2 = true;
                }
            }
        }
        return z2;
    }
}

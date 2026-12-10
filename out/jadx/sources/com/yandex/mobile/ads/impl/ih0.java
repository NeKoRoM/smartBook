package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ih0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f153779b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile ih0 f153780c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f153781d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final WeakHashMap<View, C22517tq> f153782a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ih0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C21797a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ih0 m137486a() {
            if (ih0.f153780c == null) {
                synchronized (ih0.f153779b) {
                    try {
                        if (ih0.f153780c == null) {
                            ih0.f153780c = new ih0(0);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ih0 ih0Var = ih0.f153780c;
            if (ih0Var != null) {
                return ih0Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    private ih0() {
        this.f153782a = new WeakHashMap<>();
    }

    public /* synthetic */ ih0(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22517tq m137483a(@NotNull View view) {
        C22517tq c22517tq;
        Intrinsics.m151744j(view, "view");
        synchronized (f153779b) {
            c22517tq = this.f153782a.get(view);
        }
        return c22517tq;
    }

    /* JADX INFO: renamed from: a */
    public final void m137484a(@NotNull View view, @NotNull C22517tq instreamAdBinder) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(instreamAdBinder, "instreamAdBinder");
        synchronized (f153779b) {
            this.f153782a.put(view, instreamAdBinder);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m137485a(@NotNull C22517tq instreamAdBinder) {
        boolean z2;
        Intrinsics.m151744j(instreamAdBinder, "instreamAdBinder");
        synchronized (f153779b) {
            Set<Map.Entry<View, C22517tq>> setEntrySet = this.f153782a.entrySet();
            Intrinsics.m151743i(setEntrySet, "<get-entries>(...)");
            Iterator<Map.Entry<View, C22517tq>> it = setEntrySet.iterator();
            z2 = false;
            while (it.hasNext()) {
                if (instreamAdBinder == it.next().getValue()) {
                    it.remove();
                    z2 = true;
                }
            }
        }
        return z2;
    }
}

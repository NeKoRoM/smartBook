package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class nw0 {

    /* JADX INFO: renamed from: b */
    @Nullable
    private static nw0 f156044b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f156045c = new Object();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f156046d = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayDeque<mw0> f156047a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nw0$a */
    @SourceDebugExtension
    public static final class C22149a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static nw0 m139259a() {
            nw0 nw0Var;
            nw0 nw0Var2 = nw0.f156044b;
            if (nw0Var2 != null) {
                return nw0Var2;
            }
            synchronized (nw0.f156045c) {
                nw0Var = nw0.f156044b;
                if (nw0Var == null) {
                    nw0Var = new nw0(0);
                    nw0.f156044b = nw0Var;
                }
            }
            return nw0Var;
        }
    }

    private nw0() {
        this.f156047a = new ArrayDeque<>();
    }

    public /* synthetic */ nw0(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m139256a(long j3, @NotNull String requestMethod, @NotNull String requestUrl, @Nullable Map<String, String> map, @Nullable String str, @Nullable Integer num, @Nullable Map<String, String> map2, @Nullable String str2) {
        Intrinsics.m151744j(requestMethod, "requestMethod");
        Intrinsics.m151744j(requestUrl, "requestUrl");
        if (lw0.f155242a.m138663a()) {
            mw0 mw0Var = new mw0(new ow0(j3, requestMethod, requestUrl, map, str), (num == null || map2 == null || str2 == null) ? null : new pw0(System.currentTimeMillis(), num, map2, str2));
            synchronized (f156045c) {
                try {
                    if (this.f156047a.size() > 100) {
                        this.f156047a.removeFirst();
                    }
                    this.f156047a.add(mw0Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m139257c() {
        synchronized (f156045c) {
            this.f156047a.clear();
            Unit unit = Unit.f175455a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<mw0> m139258d() {
        List<mw0> listO1;
        synchronized (f156045c) {
            listO1 = CollectionsKt.m151137o1(this.f156047a);
        }
        return listO1;
    }
}

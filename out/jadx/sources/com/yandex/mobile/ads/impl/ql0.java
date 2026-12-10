package com.yandex.mobile.ads.impl;

import androidx.annotation.VisibleForTesting;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ql0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f157344c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static ql0 f157345d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f157346e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ve1<v90, InterfaceC21292ar> f157347a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final w90 f157348b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ql0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C22324a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ql0 m140095a() {
            if (ql0.f157345d == null) {
                synchronized (ql0.f157344c) {
                    try {
                        if (ql0.f157345d == null) {
                            ql0.f157345d = new ql0(new ve1(), new w90());
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ql0 ql0Var = ql0.f157345d;
            if (ql0Var != null) {
                return ql0Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @VisibleForTesting
    public ql0(@NotNull ve1<v90, InterfaceC21292ar> preloadingCache, @NotNull w90 cacheParamsMapper) {
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(cacheParamsMapper, "cacheParamsMapper");
        this.f157347a = preloadingCache;
        this.f157348b = cacheParamsMapper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC21292ar m140092a(@NotNull C22422s6 adRequestData) {
        ve1<v90, InterfaceC21292ar> ve1Var;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        ve1Var = this.f157347a;
        this.f157348b.getClass();
        return (InterfaceC21292ar) ve1Var.m141990a(w90.m142359a(adRequestData));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m140093a(@NotNull C22422s6 adRequestData, @NotNull InterfaceC21292ar item) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(item, "item");
        ve1<v90, InterfaceC21292ar> ve1Var = this.f157347a;
        this.f157348b.getClass();
        ve1Var.m141991a(w90.m142359a(adRequestData), item);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m140094c() {
        return this.f157347a.m141992b();
    }
}

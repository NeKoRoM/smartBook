package com.yandex.mobile.ads.impl;

import androidx.annotation.VisibleForTesting;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class dm1 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f151608c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static dm1 f151609d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f151610e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ve1<v90, InterfaceC22519tr> f151611a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final w90 f151612b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dm1$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21488a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static dm1 m135510a() {
            if (dm1.f151609d == null) {
                synchronized (dm1.f151608c) {
                    try {
                        if (dm1.f151609d == null) {
                            dm1.f151609d = new dm1(new ve1(), new w90());
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            dm1 dm1Var = dm1.f151609d;
            if (dm1Var != null) {
                return dm1Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @VisibleForTesting
    public dm1(@NotNull ve1<v90, InterfaceC22519tr> preloadingCache, @NotNull w90 cacheParamsMapper) {
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(cacheParamsMapper, "cacheParamsMapper");
        this.f151611a = preloadingCache;
        this.f151612b = cacheParamsMapper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC22519tr m135507a(@NotNull C22422s6 adRequestData) {
        ve1<v90, InterfaceC22519tr> ve1Var;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        ve1Var = this.f151611a;
        this.f151612b.getClass();
        return (InterfaceC22519tr) ve1Var.m141990a(w90.m142359a(adRequestData));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m135508a(@NotNull C22422s6 adRequestData, @NotNull InterfaceC22519tr item) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(item, "item");
        ve1<v90, InterfaceC22519tr> ve1Var = this.f151611a;
        this.f151612b.getClass();
        ve1Var.m141991a(w90.m142359a(adRequestData), item);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m135509c() {
        return this.f151611a.m141992b();
    }
}

package com.yandex.mobile.ads.impl;

import androidx.annotation.VisibleForTesting;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee */
/* JADX INFO: loaded from: classes6.dex */
public final class C21538ee {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f151914c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static C21538ee f151915d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f151916e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ve1<v90, InterfaceC21811iq> f151917a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final w90 f151918b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ee$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C21538ee m135776a() {
            if (C21538ee.f151915d == null) {
                synchronized (C21538ee.f151914c) {
                    try {
                        if (C21538ee.f151915d == null) {
                            C21538ee.f151915d = new C21538ee(new ve1(), new w90());
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C21538ee c21538ee = C21538ee.f151915d;
            if (c21538ee != null) {
                return c21538ee;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @VisibleForTesting
    public C21538ee(@NotNull ve1<v90, InterfaceC21811iq> preloadingCache, @NotNull w90 cacheParamsMapper) {
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(cacheParamsMapper, "cacheParamsMapper");
        this.f151917a = preloadingCache;
        this.f151918b = cacheParamsMapper;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC21811iq m135773a(@NotNull C22422s6 adRequestData) {
        ve1<v90, InterfaceC21811iq> ve1Var;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        ve1Var = this.f151917a;
        this.f151918b.getClass();
        return (InterfaceC21811iq) ve1Var.m141990a(w90.m142359a(adRequestData));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m135774a(@NotNull C22422s6 adRequestData, @NotNull InterfaceC21811iq item) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(item, "item");
        ve1<v90, InterfaceC21811iq> ve1Var = this.f151917a;
        this.f151918b.getClass();
        ve1Var.m141991a(w90.m142359a(adRequestData), item);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m135775c() {
        return this.f151917a.m141992b();
    }
}

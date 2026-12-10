package com.yandex.mobile.ads.impl;

import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class yh0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C22840a f161438c = new C22840a(0);

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile yh0 f161439d;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f161440a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<InterfaceC22776xq, y02> f161441b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yh0$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class C22840a {
        private C22840a() {
        }

        public /* synthetic */ C22840a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final yh0 m143248a() {
            yh0 yh0Var = yh0.f161439d;
            if (yh0Var == null) {
                synchronized (this) {
                    yh0Var = yh0.f161439d;
                    if (yh0Var == null) {
                        yh0Var = new yh0(0);
                        yh0.f161439d = yh0Var;
                    }
                }
            }
            return yh0Var;
        }
    }

    private yh0() {
        this.f161440a = new Object();
        this.f161441b = new WeakHashMap<>();
    }

    public /* synthetic */ yh0(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final y02 m143245a(@NotNull InterfaceC22776xq instreamAdPlayer) {
        y02 y02Var;
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        synchronized (this.f161440a) {
            y02Var = this.f161441b.get(instreamAdPlayer);
        }
        return y02Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m143246a(@NotNull InterfaceC22776xq instreamAdPlayer, @NotNull y02 adBinder) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        Intrinsics.m151744j(adBinder, "adBinder");
        synchronized (this.f161440a) {
            this.f161441b.put(instreamAdPlayer, adBinder);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143247b(@NotNull InterfaceC22776xq instreamAdPlayer) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        synchronized (this.f161440a) {
            this.f161441b.remove(instreamAdPlayer);
        }
    }
}

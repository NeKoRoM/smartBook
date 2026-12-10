package com.yandex.mobile.ads.impl;

import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class bk0 {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21349a f150457c = new C21349a(0);

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile bk0 f150458d;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f150459a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakHashMap<InterfaceC22905zr, C22517tq> f150460b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bk0$a */
    /* JADX INFO: loaded from: classes4.dex */
    @SourceDebugExtension
    public static final class C21349a {
        private C21349a() {
        }

        public /* synthetic */ C21349a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final bk0 m134526a() {
            bk0 bk0Var = bk0.f150458d;
            if (bk0Var == null) {
                synchronized (this) {
                    bk0Var = bk0.f150458d;
                    if (bk0Var == null) {
                        bk0Var = new bk0(0);
                        bk0.f150458d = bk0Var;
                    }
                }
            }
            return bk0Var;
        }
    }

    private bk0() {
        this.f150459a = new Object();
        this.f150460b = new WeakHashMap<>();
    }

    public /* synthetic */ bk0(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22517tq m134523a(@NotNull InterfaceC22905zr videoPlayer) {
        C22517tq c22517tq;
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        synchronized (this.f150459a) {
            c22517tq = this.f150460b.get(videoPlayer);
        }
        return c22517tq;
    }

    /* JADX INFO: renamed from: a */
    public final void m134524a(@NotNull InterfaceC22905zr videoPlayer, @NotNull C22517tq adBinder) {
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        Intrinsics.m151744j(adBinder, "adBinder");
        synchronized (this.f150459a) {
            this.f150460b.put(videoPlayer, adBinder);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m134525b(@NotNull InterfaceC22905zr videoPlayer) {
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        synchronized (this.f150459a) {
            this.f150460b.remove(videoPlayer);
        }
    }
}

package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ck0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22517tq f151049a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bk0 f151050b;

    public ck0(@NotNull C22517tq instreamAdBinder) {
        Intrinsics.m151744j(instreamAdBinder, "instreamAdBinder");
        this.f151049a = instreamAdBinder;
        this.f151050b = bk0.f150457c.m134526a();
    }

    /* JADX INFO: renamed from: a */
    public final void m134959a(@NotNull InterfaceC22905zr player) {
        Intrinsics.m151744j(player, "player");
        C22517tq c22517tqM134523a = this.f151050b.m134523a(player);
        if (Intrinsics.m151739e(this.f151049a, c22517tqM134523a)) {
            return;
        }
        if (c22517tqM134523a != null) {
            c22517tqM134523a.m141154a();
        }
        this.f151050b.m134524a(player, this.f151049a);
    }

    /* JADX INFO: renamed from: b */
    public final void m134960b(@NotNull InterfaceC22905zr player) {
        Intrinsics.m151744j(player, "player");
        this.f151050b.m134525b(player);
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v2 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22601v2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21764i2 f159689a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l82 f159690b;

    public C22601v2(@NotNull Context context, @NotNull C21764i2 adBreak) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        this.f159689a = adBreak;
        this.f159690b = new l82(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m141858a() {
        this.f159690b.m138497a(this.f159689a, "breakEnd");
    }

    /* JADX INFO: renamed from: b */
    public final void m141859b() {
        this.f159690b.m138497a(this.f159689a, "error");
    }

    /* JADX INFO: renamed from: c */
    public final void m141860c() {
        this.f159690b.m138497a(this.f159689a, "breakStart");
    }
}

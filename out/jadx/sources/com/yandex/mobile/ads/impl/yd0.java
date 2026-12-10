package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class yd0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final pm1 f161397a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ew0 f161398b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f161399c;

    public yd0(@NotNull Context context, @NotNull qm1 sslSocketFactoryCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sslSocketFactoryCreator, "sslSocketFactoryCreator");
        this.f161397a = sslSocketFactoryCreator;
        this.f161398b = zd0.m143537a(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f161399c = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ae0 m143179a() {
        return new ae0(this.f161398b.m135998a(this.f161397a.mo139842a(this.f161399c)), C22119nb.m139094a());
    }
}

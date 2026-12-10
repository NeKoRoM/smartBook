package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nx */
/* JADX INFO: loaded from: classes5.dex */
public final class C22151nx {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f156049a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f156050b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21976l7<?> f156051c;

    public C22151nx(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f156049a = context;
        this.f156050b = adConfiguration;
        this.f156051c = adResponse;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final p30 m139262a() {
        return new x20(this.f156049a, this.f156051c, this.f156050b).m142600a();
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class qe0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b20 f157272a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21648g4 f157273b;

    public qe0(@NotNull b20 environmentConfiguration, @NotNull C21648g4 adHostConfigurator) {
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        Intrinsics.m151744j(adHostConfigurator, "adHostConfigurator");
        this.f157272a = environmentConfiguration;
        this.f157273b = adHostConfigurator;
    }

    /* JADX INFO: renamed from: a */
    public final void m140041a(@NotNull Context context, @NotNull pe0 identifiers) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(identifiers, "identifiers");
        C21785id c21785idM139778a = identifiers.m139778a();
        String strM139780c = identifiers.m139780c();
        this.f157272a.m134158a(this.f157273b.m136586a(context, c21785idM139778a, identifiers.m139779b()));
        this.f157272a.m134160b(c21785idM139778a.m137426b());
        this.f157272a.m134164d(c21785idM139778a.m137427c());
        this.f157272a.m134162c(strM139780c);
    }
}

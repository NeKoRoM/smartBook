package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class uz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f159647a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f159648b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f159649c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private r21 f159650d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ uz0(Context context, C21645g3 c21645g3, C21976l7 c21976l7) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, c21645g3, c21976l7, applicationContext);
    }

    public uz0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull Context appContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(appContext, "appContext");
        this.f159647a = adConfiguration;
        this.f159648b = adResponse;
        this.f159649c = appContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22634vm m141803a(@NotNull String assetName, @NotNull String clickType) {
        Intrinsics.m151744j(assetName, "assetName");
        Intrinsics.m151744j(clickType, "clickType");
        return new C22634vm(this.f159649c, this.f159648b, this.f159647a, new vz0(assetName, clickType, this.f159650d));
    }

    /* JADX INFO: renamed from: a */
    public final void m141804a(@Nullable r21 r21Var) {
        this.f159650d = r21Var;
    }
}

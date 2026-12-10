package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lc */
/* JADX INFO: loaded from: classes7.dex */
public final class C21985lc implements InterfaceC21920kc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f155036a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xn1 f155037b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21448d2 f155038c;

    /* JADX INFO: renamed from: d */
    private final Context f155039d;

    public C21985lc(@NotNull Context context, @NotNull wp1 sdkSettings, @NotNull xn1 sdkConfigurationExpiredDateValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(sdkConfigurationExpiredDateValidator, "sdkConfigurationExpiredDateValidator");
        this.f155036a = sdkSettings;
        this.f155037b = sdkConfigurationExpiredDateValidator;
        this.f155038c = new C21448d2(context);
        this.f155039d = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21920kc
    /* JADX INFO: renamed from: a */
    public final boolean mo138120a() {
        if (this.f155038c.m135201a().m134156d()) {
            wp1 wp1Var = this.f155036a;
            Context context = this.f155039d;
            Intrinsics.m151743i(context, "context");
            un1 un1VarM142488a = wp1Var.m142488a(context);
            if (un1VarM142488a == null || !un1VarM142488a.m141504I() || this.f155037b.m142806a(un1VarM142488a)) {
                return true;
            }
        }
        return false;
    }
}

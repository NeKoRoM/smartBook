package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.monetization.ads.core.identifiers.p343ad.huawei.ServiceConnectionC17563a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class rb0 implements InterfaceC21531eb {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tm1 f157626a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f157627b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tb0 f157628c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ub0 f157629d;

    public /* synthetic */ rb0(Context context) {
        this(context, new tm1());
    }

    public rb0(@NotNull Context context, @NotNull tm1 safePackageManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(safePackageManager, "safePackageManager");
        this.f157626a = safePackageManager;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f157627b = applicationContext;
        this.f157628c = new tb0();
        this.f157629d = new ub0();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21531eb
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za mo135737a() {
        ResolveInfo resolveInfoResolveService;
        this.f157629d.getClass();
        Intent intent = ub0.m141383a();
        tm1 tm1Var = this.f157626a;
        Context context = this.f157627b;
        tm1Var.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(intent, "intent");
        C22881za c22881za = null;
        try {
            resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            resolveInfoResolveService = null;
        }
        if (resolveInfoResolveService != null) {
            try {
                ServiceConnectionC17563a serviceConnectionC17563a = new ServiceConnectionC17563a();
                if (this.f157627b.bindService(intent, serviceConnectionC17563a, 1)) {
                    C22881za c22881zaM141039a = this.f157628c.m141039a(serviceConnectionC17563a);
                    this.f157627b.unbindService(serviceConnectionC17563a);
                    c22881za = c22881zaM141039a;
                } else {
                    dl0.m135495a(new Object[0]);
                }
            } catch (Throwable unused2) {
                dl0.m135498c(new Object[0]);
            }
        }
        return c22881za;
    }
}

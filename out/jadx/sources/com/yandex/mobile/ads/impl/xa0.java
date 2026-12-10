package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class xa0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tm1 f160814a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f160815b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ya0 f160816c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final za0 f160817d;

    public /* synthetic */ xa0(Context context) {
        this(context, new tm1());
    }

    public xa0(@NotNull Context context, @NotNull tm1 safePackageManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(safePackageManager, "safePackageManager");
        this.f160814a = safePackageManager;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160815b = applicationContext;
        this.f160816c = new ya0();
        this.f160817d = new za0();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za m142694a() {
        ResolveInfo resolveInfoResolveService;
        this.f160817d.getClass();
        Intent intent = za0.m143532a();
        tm1 tm1Var = this.f160814a;
        Context context = this.f160815b;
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
                ua0 ua0Var = new ua0();
                if (this.f160815b.bindService(intent, ua0Var, 1)) {
                    C22881za c22881zaM143117a = this.f160816c.m143117a(ua0Var);
                    this.f160815b.unbindService(ua0Var);
                    c22881za = c22881zaM143117a;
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

package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class no0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo0 f155973a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final va1 f155974b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private mo0 f155975c;

    public /* synthetic */ no0(Context context, String str) {
        this(context, str, new lo0(context, str), new va1(context), null);
    }

    public no0(@NotNull Context context, @NotNull String locationServicesClassName, @NotNull lo0 locationServices, @NotNull va1 permissionExtractor, @Nullable mo0 mo0Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(locationServicesClassName, "locationServicesClassName");
        Intrinsics.m151744j(locationServices, "locationServices");
        Intrinsics.m151744j(permissionExtractor, "permissionExtractor");
        this.f155973a = locationServices;
        this.f155974b = permissionExtractor;
        this.f155975c = mo0Var;
    }

    /* JADX INFO: renamed from: a */
    private final mo0 m139211a() {
        ga0 ga0VarM138623a = this.f155973a.m138623a();
        if (ga0VarM138623a != null) {
            boolean zM141967a = this.f155974b.m141967a();
            boolean zM141968b = this.f155974b.m141968b();
            if (zM141967a || zM141968b) {
                return ga0VarM138623a.m136628a();
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final mo0 m139212b() {
        mo0 mo0Var = this.f155975c;
        return mo0Var != null ? mo0Var : m139211a();
    }

    /* JADX INFO: renamed from: c */
    public final void m139213c() {
        this.f155975c = m139211a();
        this.f155975c = m139211a();
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class lo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155199a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yh1 f155200b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f155201c;

    public /* synthetic */ lo0(Context context, String str) {
        this(context, str, new yh1());
    }

    public lo0(@NotNull Context context, @NotNull String locationServicesClassName, @NotNull yh1 reflectHelper) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(locationServicesClassName, "locationServicesClassName");
        Intrinsics.m151744j(reflectHelper, "reflectHelper");
        this.f155199a = locationServicesClassName;
        this.f155200b = reflectHelper;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f155201c = applicationContext;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ga0 m138623a() {
        Class<?> cls;
        yh1 yh1Var = this.f155200b;
        String className = this.f155199a;
        yh1Var.getClass();
        Intrinsics.m151744j(className, "className");
        try {
            cls = Class.forName(className);
        } catch (Throwable unused) {
            dl0.m135498c(className);
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        yh1 yh1Var2 = this.f155200b;
        Object[] objArr = {this.f155201c};
        yh1Var2.getClass();
        Object objM143249a = yh1.m143249a(cls, "getFusedLocationProviderClient", objArr);
        if (objM143249a != null) {
            return new ga0(objM143249a);
        }
        return null;
    }
}

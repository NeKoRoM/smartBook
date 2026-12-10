package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.UserManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class hr1 {
    /* JADX INFO: renamed from: a */
    public static SharedPreferences m137089a(hr1 hr1Var, Context context, String prefName) {
        Object objM150685b;
        hr1Var.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefName, "prefName");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("user");
            Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.os.UserManager");
            objM150685b = Result.m150685b(Boolean.valueOf(((UserManager) systemService).isUserUnlocked()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m150690g(objM150685b)) {
            objM150685b = bool;
        }
        if (((Boolean) objM150685b).booleanValue() || Build.VERSION.SDK_INT < 24) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(prefName, 0);
            Intrinsics.m151741g(sharedPreferences);
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.createDeviceProtectedStorageContext().getSharedPreferences(prefName, 0);
        Intrinsics.m151741g(sharedPreferences2);
        return sharedPreferences2;
    }
}

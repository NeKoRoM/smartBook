package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.f1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C21580f1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f152253b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String f152254c;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22724x0 f152255a = new C22724x0();

    static {
        String str = "com.yandex.mobile.ads.common.AdActivity";
        f152253b = str;
        f152254c = "There is no presence of " + str + " activity in AndroidManifest file.";
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public final void m136062a(@NotNull Context context) throws nk0 {
        Intrinsics.m151744j(context, "context");
        try {
            ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), f152253b), 0);
            Intrinsics.m151743i(activityInfo, "getActivityInfo(...)");
            this.f152255a.getClass();
            C22724x0.m142594a(activityInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            String str = f152254c;
            throw new nk0(str, str);
        }
    }
}

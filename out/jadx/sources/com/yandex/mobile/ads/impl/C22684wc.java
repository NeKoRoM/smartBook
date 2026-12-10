package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wc */
/* JADX INFO: loaded from: classes12.dex */
public final class C22684wc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160483a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22344qy f160484b;

    public C22684wc(@NotNull Context context, @NotNull C22344qy deviceInfoProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(deviceInfoProvider, "deviceInfoProvider");
        this.f160483a = context;
        this.f160484b = deviceInfoProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21885ju m142394a() {
        PackageManager packageManager = this.f160483a.getPackageManager();
        int i3 = Build.VERSION.SDK_INT;
        PackageInfo packageInfo = i3 >= 33 ? packageManager.getPackageInfo(this.f160483a.getPackageName(), PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(this.f160483a.getPackageName(), 0);
        this.f160484b.getClass();
        String strM140199b = C22344qy.m140199b();
        if (strM140199b == null) {
            strM140199b = "Undefined";
        }
        String str = "Android " + strM140199b;
        String str2 = "API " + i3;
        String packageName = packageInfo.packageName;
        Intrinsics.m151743i(packageName, "packageName");
        String versionName = packageInfo.versionName;
        Intrinsics.m151743i(versionName, "versionName");
        return new C21885ju(packageName, versionName, str, str2);
    }
}

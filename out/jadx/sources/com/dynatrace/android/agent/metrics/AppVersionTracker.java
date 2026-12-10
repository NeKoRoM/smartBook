package com.dynatrace.android.agent.metrics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.SdkVersionProvider;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class AppVersionTracker {

    /* JADX INFO: renamed from: c */
    private static final String f68908c = Global.f68522a + "AppVersionTracker";

    /* JADX INFO: renamed from: a */
    private final Context f68909a;

    /* JADX INFO: renamed from: b */
    private final SdkVersionProvider f68910b;

    public AppVersionTracker(Context context, SdkVersionProvider sdkVersionProvider) {
        this.f68909a = context;
        this.f68910b = sdkVersionProvider;
    }

    /* JADX INFO: renamed from: a */
    public AppVersion m61484a() {
        try {
            PackageInfo packageInfo = this.f68910b.mo61491a() >= 33 ? this.f68909a.getPackageManager().getPackageInfo(this.f68909a.getPackageName(), PackageManager.PackageInfoFlags.of(0L)) : this.f68909a.getPackageManager().getPackageInfo(this.f68909a.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return AppVersion.m61481a(this.f68910b.mo61491a() >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, packageInfo.versionName);
        } catch (PackageManager.NameNotFoundException e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68908c, "Failed to determine app version from PackageInfo", e3);
            }
            return null;
        }
    }
}

package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppData {

    /* JADX INFO: renamed from: a */
    public final String f89130a;

    /* JADX INFO: renamed from: b */
    public final String f89131b;

    /* JADX INFO: renamed from: c */
    public final List f89132c;

    /* JADX INFO: renamed from: d */
    public final String f89133d;

    /* JADX INFO: renamed from: e */
    public final String f89134e;

    /* JADX INFO: renamed from: f */
    public final String f89135f;

    /* JADX INFO: renamed from: g */
    public final String f89136g;

    /* JADX INFO: renamed from: h */
    public final DevelopmentPlatformProvider f89137h;

    public AppData(String str, String str2, List list, String str3, String str4, String str5, String str6, DevelopmentPlatformProvider developmentPlatformProvider) {
        this.f89130a = str;
        this.f89131b = str2;
        this.f89132c = list;
        this.f89133d = str3;
        this.f89134e = str4;
        this.f89135f = str5;
        this.f89136g = str6;
        this.f89137h = developmentPlatformProvider;
    }

    /* JADX INFO: renamed from: a */
    public static AppData m82724a(Context context, IdManager idManager, String str, String str2, List list, DevelopmentPlatformProvider developmentPlatformProvider) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strM82947g = idManager.m82947g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strM82725b = m82725b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new AppData(str, str2, list, strM82947g, packageName, strM82725b, str3, developmentPlatformProvider);
    }

    /* JADX INFO: renamed from: b */
    private static String m82725b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}

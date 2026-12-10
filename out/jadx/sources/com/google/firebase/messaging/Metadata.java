package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
class Metadata {

    /* JADX INFO: renamed from: a */
    private final Context f91200a;

    /* JADX INFO: renamed from: b */
    private String f91201b;

    /* JADX INFO: renamed from: c */
    private String f91202c;

    /* JADX INFO: renamed from: d */
    private int f91203d;

    /* JADX INFO: renamed from: e */
    private int f91204e = 0;

    Metadata(Context context) {
        this.f91200a = context;
    }

    /* JADX INFO: renamed from: c */
    static String m85401c(FirebaseApp firebaseApp) {
        String strM82309e = firebaseApp.m82281n().m82309e();
        if (strM82309e != null) {
            return strM82309e;
        }
        String strM82307c = firebaseApp.m82281n().m82307c();
        if (!strM82307c.startsWith("1:")) {
            return strM82307c;
        }
        String[] strArrSplit = strM82307c.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    private PackageInfo m85402f(String str) {
        try {
            return this.f91200a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e3) {
            Log.w("FirebaseMessaging", "Failed to find package " + e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m85403h() {
        PackageInfo packageInfoM85402f = m85402f(this.f91200a.getPackageName());
        if (packageInfoM85402f != null) {
            this.f91201b = Integer.toString(packageInfoM85402f.versionCode);
            this.f91202c = packageInfoM85402f.versionName;
        }
    }

    /* JADX INFO: renamed from: a */
    synchronized String m85404a() {
        try {
            if (this.f91201b == null) {
                m85403h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f91201b;
    }

    /* JADX INFO: renamed from: b */
    synchronized String m85405b() {
        try {
            if (this.f91202c == null) {
                m85403h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f91202c;
    }

    /* JADX INFO: renamed from: d */
    synchronized int m85406d() {
        PackageInfo packageInfoM85402f;
        try {
            if (this.f91203d == 0 && (packageInfoM85402f = m85402f("com.google.android.gms")) != null) {
                this.f91203d = packageInfoM85402f.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f91203d;
    }

    /* JADX INFO: renamed from: e */
    synchronized int m85407e() {
        int i3 = this.f91204e;
        if (i3 != 0) {
            return i3;
        }
        PackageManager packageManager = this.f91200a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f91204e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f91204e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (PlatformVersion.isAtLeastO()) {
            this.f91204e = 2;
        } else {
            this.f91204e = 1;
        }
        return this.f91204e;
    }

    /* JADX INFO: renamed from: g */
    boolean m85408g() {
        return m85407e() != 0;
    }
}

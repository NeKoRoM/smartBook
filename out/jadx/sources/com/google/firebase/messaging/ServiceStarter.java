package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes7.dex */
@KeepForSdk
public class ServiceStarter {

    /* JADX INFO: renamed from: e */
    private static ServiceStarter f91211e;

    /* JADX INFO: renamed from: a */
    private String f91212a = null;

    /* JADX INFO: renamed from: b */
    private Boolean f91213b = null;

    /* JADX INFO: renamed from: c */
    private Boolean f91214c = null;

    /* JADX INFO: renamed from: d */
    private final Queue f91215d = new ArrayDeque();

    private ServiceStarter() {
    }

    /* JADX INFO: renamed from: a */
    private int m85459a(Context context, Intent intent) {
        ComponentName componentNameStartService;
        String strM85461f = m85461f(context, intent);
        if (strM85461f != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Restricting intent to a specific service: " + strM85461f);
            }
            intent.setClassName(context.getPackageName(), strM85461f);
        }
        try {
            if (m85464e(context)) {
                componentNameStartService = WakeLockHolder.m85534h(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
                Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameStartService != null) {
                return -1;
            }
            Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
            return 404;
        } catch (IllegalStateException e3) {
            Log.e("FirebaseMessaging", "Failed to start service while in background: " + e3);
            return 402;
        } catch (SecurityException e4) {
            Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e4);
            return 401;
        }
    }

    /* JADX INFO: renamed from: b */
    static synchronized ServiceStarter m85460b() {
        try {
            if (f91211e == null) {
                f91211e = new ServiceStarter();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91211e;
    }

    /* JADX INFO: renamed from: f */
    private synchronized String m85461f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.f91212a;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        this.f91212a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f91212a = serviceInfo.name;
                    }
                    return this.f91212a;
                }
                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + serviceInfo.name);
                return null;
            }
            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    Intent m85462c() {
        return (Intent) this.f91215d.poll();
    }

    /* JADX INFO: renamed from: d */
    boolean m85463d(Context context) {
        if (this.f91214c == null) {
            this.f91214c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f91213b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f91214c.booleanValue();
    }

    /* JADX INFO: renamed from: e */
    boolean m85464e(Context context) {
        if (this.f91213b == null) {
            this.f91213b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f91213b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f91213b.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public int m85465g(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Starting service");
        }
        this.f91215d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return m85459a(context, intent2);
    }
}

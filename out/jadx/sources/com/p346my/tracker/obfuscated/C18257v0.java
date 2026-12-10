package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.v0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18257v0 {

    /* JADX INFO: renamed from: a */
    final Context f130298a;

    /* JADX INFO: renamed from: b */
    final C18251u f130299b;

    /* JADX INFO: renamed from: c */
    final C18161c f130300c;

    private C18257v0(C18226p c18226p, Context context) {
        this.f130299b = C18251u.m119028a(c18226p, context);
        this.f130300c = C18161c.m118521a(c18226p, C18237r0.m118877a(context), context);
        this.f130298a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C18257v0 m119069a(C18226p c18226p, Context context) {
        return new C18257v0(c18226p, context);
    }

    /* JADX INFO: renamed from: a */
    public void m119070a() {
        this.f130299b.m119033a();
        C18161c c18161c = this.f130300c;
        if (c18161c == null) {
            C18276z0.m119114a("PurchaseHandler: can't init appGalleryPurchaseHandler, appGallery purchases dependency not implemented");
        } else {
            c18161c.m118526a();
        }
    }

    /* JADX INFO: renamed from: a */
    void m119071a(int i3, Intent intent) {
        C18161c c18161c = this.f130300c;
        if (c18161c == null) {
            C18276z0.m119114a("PurchaseHandler: can't do appGalleryPurchaseHandler.onActivityResult(), appGallery purchases dependency not implemented");
        } else {
            c18161c.m118527a(i3, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119072a(int i3, List<Object> list) {
        this.f130299b.m119035a(i3, list);
    }

    /* JADX INFO: renamed from: a */
    public void m119073a(Object obj, String str, String str2, String str3, Map<String, String> map) {
        C18161c c18161c = this.f130300c;
        if (c18161c == null) {
            C18276z0.m119114a("PurchaseHandler: can't trackAppGalleryPurchase, appGallery purchases dependency not implemented");
        } else {
            c18161c.m118529b(obj, str, str2, str3, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119074a(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        this.f130299b.m119037a(jSONObject, jSONObject2, str, map);
    }

    /* JADX INFO: renamed from: b */
    public void m119075b(int i3, Intent intent) {
        String installingPackageName;
        PackageManager packageManager = this.f130298a.getPackageManager();
        try {
            String packageName = this.f130298a.getPackageName();
            installingPackageName = Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(packageName).getInstallingPackageName() : packageManager.getInstallerPackageName(packageName);
        } catch (Throwable th) {
            C18276z0.m119114a("PurchaseHandler: can't detect installer package –" + th.getMessage());
            installingPackageName = "";
        }
        C18276z0.m119114a("PurchaseHandler: installer package is " + installingPackageName);
        installingPackageName.hashCode();
        if (installingPackageName.equals("com.huawei.appmarket")) {
            C18276z0.m119114a("PurchaseHandler: appGalleryMarket detected");
        } else if (installingPackageName.equals("com.android.vending")) {
            C18276z0.m119114a("PurchaseHandler: googleStore detected");
            this.f130299b.m119034a(i3, intent);
            return;
        } else {
            C18276z0.m119114a("PurchaseHandler: store not detected");
            this.f130299b.m119034a(i3, intent);
        }
        m119071a(i3, intent);
    }
}

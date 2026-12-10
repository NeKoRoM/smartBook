package com.group_ib.sdk;

import android.content.SharedPreferences;
import java.security.SecureRandom;
import java.util.HashMap;

/* JADX INFO: renamed from: com.group_ib.sdk.v0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C12603v0 {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f94468a;

    /* JADX INFO: renamed from: b */
    public final HashMap f94469b;

    /* JADX INFO: renamed from: c */
    public final String f94470c;

    /* JADX INFO: renamed from: d */
    public final SecureRandom f94471d;

    public C12603v0(MobileSdkService mobileSdkService) {
        this.f94468a = null;
        HashMap map = new HashMap();
        this.f94469b = map;
        this.f94470c = C12508a0.m88981b(5);
        this.f94471d = new SecureRandom();
        try {
            SharedPreferences sharedPreferences = mobileSdkService.getApplicationContext().getSharedPreferences(C12610x.m89184l() + ".GIBSDK", 0);
            this.f94468a = sharedPreferences;
            if (sharedPreferences != null) {
                String strM89186n = C12610x.m89186n();
                String string = sharedPreferences.getString("cfids" + strM89186n, null);
                String string2 = sharedPreferences.getString("gssc" + strM89186n, null);
                if (string != null) {
                    map.put("cfids" + strM89186n, string);
                }
                if (string2 != null) {
                    map.put("gssc" + strM89186n, string2);
                }
            }
        } catch (Exception e3) {
            C12572n1.m89095i("CookieManager", "failed to access shared preferences", e3);
        }
        this.f94469b.put("__gsac_" + C12610x.m89186n(), C12610x.m89188p());
    }

    /* JADX INFO: renamed from: a */
    public final synchronized HashMap m89165a() {
        try {
            String str = (String) this.f94469b.get("gssc" + C12610x.f94479a);
            if (str == null || str.isEmpty()) {
                C12572n1.m89089c(2, 2, "CookieManager", "failed to get gssc");
            }
            if (str != null) {
                String hexString = Long.toHexString(System.currentTimeMillis() + Math.abs(this.f94471d.nextLong()));
                if (hexString.length() < 4) {
                    C12572n1.m89094h("CookieManager", "failed to get cookies: invalid prefix");
                    return null;
                }
                String strSubstring = hexString.substring(hexString.length() - 4);
                try {
                    byte[] bArrM89051h = C12548i0.m89051h((this.f94470c + str + strSubstring).getBytes());
                    HashMap map = this.f94469b;
                    StringBuilder sb = new StringBuilder("fgssc");
                    sb.append(C12610x.f94479a);
                    map.put(sb.toString(), strSubstring + C12548i0.m89045b(bArrM89051h).substring(4));
                } catch (Exception e3) {
                    C12572n1.m89092f("CookieManager", "failed to get cookies", e3);
                }
            }
            return this.f94469b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m89166b(String str, String str2) {
        if (str != null && str2 != null) {
            SharedPreferences sharedPreferences = this.f94468a;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, str2);
                editorEdit.apply();
                this.f94469b.put(str, str2);
            }
        }
    }
}

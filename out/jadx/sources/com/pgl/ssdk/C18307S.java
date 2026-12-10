package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.json.C12918ad;
import com.json.C14170v8;
import com.pgl.ssdk.ces.C18316a;
import com.pgl.ssdk.ces.C18318c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.S */
/* JADX INFO: loaded from: classes14.dex */
public class C18307S {

    /* JADX INFO: renamed from: a */
    public static int f130472a = 504;

    /* JADX INFO: renamed from: b */
    public static String f130473b = null;

    /* JADX INFO: renamed from: c */
    public static String f130474c = "";

    /* JADX INFO: renamed from: d */
    private static Context f130475d;

    /* JADX INFO: renamed from: a */
    public static synchronized Object m119241a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return C18316a.meta(302, f130475d, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static String m119242a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject.put("version", "6.3.0.0.overseas-rc.4");
            String str = f130474c;
            if (str == null || str.length() <= 0) {
                try {
                    jSONObject.put("token_id", m119244b());
                } catch (Throwable unused) {
                    jSONObject.put("token_id", "");
                }
            } else {
                jSONObject.put("token_id", f130474c);
            }
            jSONObject.put("code", f130472a);
            return Base64.encodeToString(jSONObject.toString().getBytes(), 2);
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119243a(Context context, String str) {
        if (f130475d == null) {
            f130475d = context;
        }
        int i3 = f130472a;
        if (i3 == 102 || i3 == 202 || i3 == 200) {
            return;
        }
        System.currentTimeMillis();
        f130473b = str;
        f130472a = 102;
        AbstractC18315c.m119253a(new RunnableC18308T(context, null));
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m119244b() {
        try {
            if (TextUtils.isEmpty(f130474c)) {
                f130474c = (String) C18316a.meta(303, f130475d, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f130474c;
    }

    /* JADX INFO: renamed from: c */
    public static void m119245c() {
        Context context = f130475d;
        if (context != null) {
            f130472a = 102;
            AbstractC18315c.m119253a(new RunnableC18308T(context, null));
            C18318c.m119260g().m119263a();
            C18340v.m119334a();
        }
    }
}

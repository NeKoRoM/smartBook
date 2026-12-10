package com.applovin.impl.sdk;

import android.text.TextUtils;
import android.util.Log;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4828pc;
import com.applovin.impl.C5097sj;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.applovin.impl.sdk.n */
/* JADX INFO: loaded from: classes11.dex */
public class C5030n {

    /* JADX INFO: renamed from: b */
    private static boolean f58419b;

    /* JADX INFO: renamed from: a */
    private final C5018j f58420a;

    C5030n(C5018j c5018j) {
        this.f58420a = c5018j;
        m52214a("SDK Session Begin");
    }

    /* JADX INFO: renamed from: a */
    private void m52214a(String str) {
        C4828pc c4828pc = new C4828pc();
        c4828pc.m50660a().m50666a(str).m50660a();
        m52222g("AppLovinSdk", c4828pc.toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m52215a(boolean z2) {
        f58419b = z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52216a() {
        return m52217a(C5018j.f58287u0);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52217a(C5018j c5018j) {
        return c5018j != null && c5018j.m52061g0().m52662c();
    }

    /* JADX INFO: renamed from: b */
    public static void m52218b(String str, String str2, Throwable th) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j == null) {
            return;
        }
        c5018j.m52003I();
        if (m52216a()) {
            C5018j.f58287u0.m52003I().m52228a(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m52219c(String str, String str2) {
        m52218b(str, str2, null);
    }

    /* JADX INFO: renamed from: c */
    public static void m52220c(String str, String str2, Throwable th) {
        if (!f58419b || m52216a()) {
            Log.e("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m52221e(String str, String str2) {
        m52222g(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public static void m52222g(String str, String str2) {
        if (!f58419b || m52216a()) {
            Log.d("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m52223h(String str, String str2) {
        m52220c(str, str2, null);
    }

    /* JADX INFO: renamed from: i */
    public static void m52224i(String str, String str2) {
        if (!f58419b || m52216a()) {
            Log.i("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m52225j(String str, String str2) {
        if (!f58419b || m52216a()) {
            Log.w("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m52226l(String str, String str2) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j == null) {
            return;
        }
        c5018j.m52003I();
        if (m52216a()) {
            C5018j.f58287u0.m52003I().m52234k(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52227a(String str, String str2) {
        Log.d("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2);
    }

    /* JADX INFO: renamed from: a */
    public void m52228a(String str, String str2, Throwable th) {
        Log.e("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2, th);
    }

    /* JADX INFO: renamed from: a */
    public void m52229a(String str, Throwable th) {
        if (AbstractC5340z3.m54351e()) {
            for (Throwable th2 : th.getSuppressed()) {
                m52230b(str, th2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m52230b(String str, String str2) {
        m52228a(str, str2, null);
    }

    /* JADX INFO: renamed from: d */
    public void m52231d(String str, String str2) {
        Log.i("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2);
    }

    /* JADX INFO: renamed from: d */
    public void m52232d(String str, String str2, Throwable th) {
        Log.w("AppLovinSdk", C14170v8.i.f104246d + str + "] " + str2, th);
    }

    /* JADX INFO: renamed from: f */
    public void m52233f(String str, String str2) {
        int iIntValue;
        if (m52217a(this.f58420a) && !TextUtils.isEmpty(str2) && (iIntValue = ((Integer) this.f58420a.m52027a(C5097sj.f59054t)).intValue()) > 0) {
            int length = str2.length();
            int i3 = ((length + iIntValue) - 1) / iIntValue;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = i4 * iIntValue;
                m52227a(str, str2.substring(i5, Math.min(length, i5 + iIntValue)));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m52234k(String str, String str2) {
        m52232d(str, str2, null);
    }
}

package com.apm.insight.p033k;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.apm.insight.C3944i;
import com.apm.insight.entity.C3927b;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C3999a;
import com.apm.insight.runtime.C4015e;
import com.apm.insight.runtime.C4026p;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.k.k */
/* JADX INFO: loaded from: classes6.dex */
public class C3963k {

    /* JADX INFO: renamed from: a */
    private static File f52226a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f52227b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f52228c = false;

    /* JADX INFO: renamed from: d */
    private static String f52229d = "exception_modules";

    /* JADX INFO: renamed from: e */
    private static String f52230e = "npth";

    /* JADX INFO: renamed from: f */
    private static Map<String, String> f52231f;

    /* JADX INFO: renamed from: a */
    public static void m44878a(String str) {
        if (f52231f == null) {
            f52231f = new HashMap();
        }
        f52231f.put(str, String.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: a */
    public static void m44879a(boolean z2, JSONArray jSONArray) {
        try {
            C3973h.m44943a(new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/configCrash/configFile"), jSONArray, false);
        } catch (IOException unused) {
        }
        try {
            C3973h.m44942a(m44887g(), f52231f);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m44880a() {
        return f52227b;
    }

    /* JADX INFO: renamed from: a */
    static boolean m44881a(boolean z2) {
        File fileM44887g = m44887g();
        try {
            Map<String, String> mapM44962e = f52231f;
            if (mapM44962e == null) {
                mapM44962e = C3973h.m44962e(fileM44887g);
            }
            f52231f = mapM44962e;
            if (mapM44962e == null) {
                f52231f = new HashMap();
                return true;
            }
            if (mapM44962e.size() < C3927b.m44627c()) {
                return true;
            }
            Iterator<String> it = C3927b.m44628d().iterator();
            while (it.hasNext()) {
                if (!f52231f.containsKey(it.next())) {
                    return true;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z3 = false;
            for (Map.Entry<String, String> entry : f52231f.entrySet()) {
                try {
                    if (jCurrentTimeMillis - Long.decode(entry.getValue()).longValue() > C4015e.m45328e(entry.getKey())) {
                        z3 = true;
                    }
                } catch (Throwable th) {
                    C3981p.m45046a(th);
                }
            }
            C3981p.m45041a((Object) (z3 ? "config should be updated" : "config should not be updated"));
            return z3;
        } catch (Throwable th2) {
            Log.e("npth", NotificationCompat.CATEGORY_ERROR, th2);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    static boolean m44882b() {
        return f52228c;
    }

    /* JADX INFO: renamed from: c */
    static void m44883c() {
        if (f52227b) {
            return;
        }
        f52228c = true;
        File file = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/configCrash/configFile");
        if (file.exists()) {
            try {
                C3999a.m45208a(new JSONArray(C3973h.m44956c(file)), false);
                f52227b = true;
            } catch (Throwable unused) {
                C3999a.m45208a((JSONArray) null, false);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m44884d() {
        m44883c();
        if (m44881a(false)) {
            C3953a.m44785a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m44885e() {
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.k.k.1
            @Override // java.lang.Runnable
            public void run() {
                if (C3963k.m44881a(false)) {
                    C3953a.m44785a();
                }
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m44886f() {
        Map<String, String> map = f52231f;
        if (map != null) {
            map.clear();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    private static File m44887g() {
        if (f52226a == null) {
            f52226a = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/configCrash/configInvalid");
        }
        return f52226a;
    }
}

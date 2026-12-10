package com.p346my.target;

import android.content.Context;
import android.content.SharedPreferences;
import com.json.C12918ad;

/* JADX INFO: renamed from: com.my.target.a8 */
/* JADX INFO: loaded from: classes14.dex */
public class C17702a8 {

    /* JADX INFO: renamed from: b */
    public static volatile C17702a8 f127855b;

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f127856a;

    public C17702a8(SharedPreferences sharedPreferences) {
        this.f127856a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public static C17702a8 m116432a(Context context) {
        C17702a8 c17702a8 = f127855b;
        if (c17702a8 == null) {
            synchronized (C17702a8.class) {
                try {
                    c17702a8 = f127855b;
                    if (c17702a8 == null) {
                        f127855b = new C17702a8(context.getSharedPreferences("mytarget_prefs", 0));
                        c17702a8 = f127855b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c17702a8;
    }

    /* JADX INFO: renamed from: a */
    public final int m116433a(String str) {
        try {
            return this.f127856a.getInt(str, -1);
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("PrefsCache exception - " + th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m116434a() {
        return m116439b(C12918ad.f95488u0);
    }

    /* JADX INFO: renamed from: a */
    public void m116435a(int i3) {
        m116436a("asis", i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m116436a(String str, int i3) {
        try {
            SharedPreferences.Editor editorEdit = this.f127856a.edit();
            editorEdit.putInt(str, i3);
            editorEdit.commit();
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("PrefsCache exception - " + th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116437a(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.f127856a.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("PrefsCache exception - " + th);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m116438b() {
        return m116433a("asis");
    }

    /* JADX INFO: renamed from: b */
    public final String m116439b(String str) {
        try {
            String string = this.f127856a.getString(str, null);
            return string != null ? string : "";
        } catch (Throwable th) {
            AbstractC17864ja.m117090c("PrefsCache exception - " + th);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116440b(int i3) {
        m116436a("sdk_flags", i3);
    }

    /* JADX INFO: renamed from: c */
    public int m116441c() {
        return m116433a("sdk_flags");
    }

    /* JADX INFO: renamed from: c */
    public void m116442c(String str) {
        m116437a(C12918ad.f95488u0, str);
    }

    /* JADX INFO: renamed from: d */
    public String m116443d() {
        return m116439b("hlimit");
    }

    /* JADX INFO: renamed from: d */
    public void m116444d(String str) {
        m116437a("hoaid", str);
    }

    /* JADX INFO: renamed from: e */
    public String m116445e() {
        return m116439b("hoaid");
    }

    /* JADX INFO: renamed from: e */
    public void m116446e(String str) {
        m116437a("hlimit", str);
    }

    /* JADX INFO: renamed from: f */
    public String m116447f() {
        return m116439b("hosts");
    }

    /* JADX INFO: renamed from: f */
    public void m116448f(String str) {
        m116437a("hosts", str);
    }

    /* JADX INFO: renamed from: g */
    public String m116449g() {
        return m116439b("instanceId");
    }

    /* JADX INFO: renamed from: g */
    public void m116450g(String str) {
        m116437a("instanceId", str);
    }
}

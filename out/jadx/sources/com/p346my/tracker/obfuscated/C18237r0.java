package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.SharedPreferences;
import com.json.C14170v8;
import com.json.C14207w8;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.r0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C18237r0 {

    /* JADX INFO: renamed from: b */
    private static volatile C18237r0 f130065b;

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f130066a;

    private C18237r0(SharedPreferences sharedPreferences) {
        this.f130066a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public static C18237r0 m118877a(Context context) {
        C18237r0 c18237r0 = f130065b;
        if (c18237r0 == null) {
            synchronized (C18237r0.class) {
                try {
                    c18237r0 = f130065b;
                    if (c18237r0 == null) {
                        c18237r0 = new C18237r0(context.getSharedPreferences("mytracker_prefs", 0));
                        f130065b = c18237r0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c18237r0;
    }

    /* JADX INFO: renamed from: a */
    public String m118878a() {
        return m118889c(C14170v8.i.f104237W);
    }

    /* JADX INFO: renamed from: a */
    public void m118879a(int i3) {
        m118881a("appSetIdScope", i3);
    }

    /* JADX INFO: renamed from: a */
    public void m118880a(long j3) {
        m118881a("appGalleryTrackedTime", j3);
    }

    /* JADX INFO: renamed from: a */
    void m118881a(String str, long j3) {
        try {
            this.f130066a.edit().putLong(str, j3).commit();
        } catch (Throwable th) {
            C18276z0.m119115a("PrefsCache error: ", th);
        }
    }

    /* JADX INFO: renamed from: a */
    void m118882a(String str, String str2) {
        try {
            this.f130066a.edit().putString(str, str2).commit();
        } catch (Throwable th) {
            C18276z0.m119115a("PrefsCache error: ", th);
        }
    }

    /* JADX INFO: renamed from: a */
    void m118883a(String str, boolean z2) {
        try {
            this.f130066a.edit().putBoolean(str, z2).commit();
        } catch (Throwable th) {
            C18276z0.m119115a("PrefsCache error: ", th);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m118884a(String str) {
        try {
            return this.f130066a.getBoolean(str, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public long m118885b() {
        return m118886b("appGalleryTrackedTime");
    }

    /* JADX INFO: renamed from: b */
    long m118886b(String str) {
        try {
            return this.f130066a.getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118887b(long j3) {
        m118881a("installTimestamp", j3);
    }

    /* JADX INFO: renamed from: c */
    public String m118888c() {
        return m118889c("appId");
    }

    /* JADX INFO: renamed from: c */
    String m118889c(String str) {
        try {
            return this.f130066a.getString(str, "");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118890c(long j3) {
        m118881a("lastUpdateTimestamp", j3);
    }

    /* JADX INFO: renamed from: d */
    public String m118891d() {
        return m118889c("appSetId");
    }

    /* JADX INFO: renamed from: d */
    public void m118892d(long j3) {
        m118881a("lastStopTimeStampSec", j3);
    }

    /* JADX INFO: renamed from: d */
    public void m118893d(String str) {
        m118882a(C14170v8.i.f104237W, str);
    }

    /* JADX INFO: renamed from: e */
    public String m118894e() {
        return m118889c("appVersionName");
    }

    /* JADX INFO: renamed from: e */
    public void m118895e(String str) {
        m118882a("appId", str);
    }

    /* JADX INFO: renamed from: f */
    public String m118896f() {
        return m118889c("appsHash");
    }

    /* JADX INFO: renamed from: f */
    public void m118897f(String str) {
        m118882a("appSetId", str);
    }

    /* JADX INFO: renamed from: g */
    public String m118898g() {
        return m118889c(C14207w8.f104428c);
    }

    /* JADX INFO: renamed from: g */
    public void m118899g(String str) {
        m118882a("appVersionName", str);
    }

    /* JADX INFO: renamed from: h */
    public String m118900h() {
        return m118889c("firebaseAppInstanceId");
    }

    /* JADX INFO: renamed from: h */
    public void m118901h(String str) {
        m118882a("appsHash", str);
    }

    /* JADX INFO: renamed from: i */
    public long m118902i() {
        return m118886b("installTimestamp");
    }

    /* JADX INFO: renamed from: i */
    public void m118903i(String str) {
        m118882a(C14207w8.f104428c, str);
    }

    /* JADX INFO: renamed from: j */
    public String m118904j() {
        return m118889c("instanceId");
    }

    /* JADX INFO: renamed from: j */
    public void m118905j(String str) {
        m118882a("firebaseAppInstanceId", str);
    }

    /* JADX INFO: renamed from: k */
    public long m118906k() {
        return m118886b("lastUpdateTimestamp");
    }

    /* JADX INFO: renamed from: k */
    public void m118907k(String str) {
        m118882a("instanceId", str);
    }

    /* JADX INFO: renamed from: l */
    public String m118908l() {
        return m118889c("referrer");
    }

    /* JADX INFO: renamed from: l */
    public void m118909l(String str) {
        m118882a("referrer", str);
    }

    /* JADX INFO: renamed from: m */
    public long m118910m() {
        long jM118886b = m118886b("lastStopTimeStampSec");
        m118881a("lastStopTimeStampSec", 0L);
        return jM118886b;
    }

    /* JADX INFO: renamed from: n */
    public boolean m118911n() {
        return m118884a("apiReferrerSent");
    }

    /* JADX INFO: renamed from: o */
    public boolean m118912o() {
        return m118884a("huaweiApiReferrerSent");
    }

    /* JADX INFO: renamed from: p */
    public boolean m118913p() {
        return m118884a("preinstallRead");
    }

    /* JADX INFO: renamed from: q */
    public boolean m118914q() {
        return m118884a("referrerSent");
    }

    /* JADX INFO: renamed from: r */
    public void m118915r() {
        m118883a("apiReferrerSent", true);
    }

    /* JADX INFO: renamed from: s */
    public void m118916s() {
        m118883a("huaweiApiReferrerSent", true);
    }

    /* JADX INFO: renamed from: t */
    public void m118917t() {
        m118883a("preinstallRead", true);
    }

    /* JADX INFO: renamed from: u */
    public void m118918u() {
        m118883a("referrerSent", true);
    }
}

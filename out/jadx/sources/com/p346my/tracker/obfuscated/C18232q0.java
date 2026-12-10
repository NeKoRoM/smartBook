package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.json.C14170v8;
import java.io.BufferedReader;
import java.io.FileReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.q0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18232q0 {

    /* JADX INFO: renamed from: a */
    final C18226p f130047a;

    /* JADX INFO: renamed from: b */
    final C18153a1 f130048b;

    /* JADX INFO: renamed from: c */
    final Context f130049c;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.q0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f130050a;

        /* JADX INFO: renamed from: b */
        public final String f130051b;

        /* JADX INFO: renamed from: c */
        public final String f130052c;

        a(int i3, String str, String str2) {
            this.f130050a = i3;
            this.f130051b = str;
            this.f130052c = str2;
        }
    }

    C18232q0(C18226p c18226p, C18153a1 c18153a1, Context context) {
        this.f130047a = c18226p;
        this.f130048b = c18153a1;
        this.f130049c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    static a m118861a(int i3, String str, String str2) {
        try {
            C18276z0.m119114a("PreInstallHandler: converting raw data to json");
            return new a(i3, new JSONObject(str).toString(), str2);
        } catch (Throwable th) {
            C18276z0.m119115a("PreInstallHandler error: exception when converting raw data to json", th);
            try {
                C18276z0.m119114a("PreInstallHandler: converting raw data to json with pid");
                return new a(i3, new JSONObject().put("pid", str).toString(), str2);
            } catch (Throwable th2) {
                C18276z0.m119119b("PreInstallHandler error: exception when converting raw data to json with pid", th2);
                C18276z0.m119114a("PreInstallHandler: nothing has been found for source: " + i3);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18232q0 m118862a(C18226p c18226p, C18153a1 c18153a1, Context context) {
        return new C18232q0(c18226p, c18153a1, context);
    }

    /* JADX INFO: renamed from: a */
    static String m118863a(Resources resources, String str, String str2) {
        int identifier = resources.getIdentifier(str + "_mytracker", "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    /* JADX INFO: renamed from: a */
    public a m118864a() {
        if (!this.f130048b.m118481r()) {
            C18276z0.m119114a("PreInstallHandler: tracking preinstall is disabled");
            return null;
        }
        a aVarM118867b = m118867b();
        if (aVarM118867b != null) {
            return aVarM118867b;
        }
        a aVarM118865a = m118865a(1);
        if (aVarM118865a != null) {
            return aVarM118865a;
        }
        if (this.f130048b.m118482s()) {
            return m118865a(2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    a m118865a(int i3) {
        String string;
        String str;
        StringBuilder sb;
        String str2;
        if (i3 != 1) {
            if (i3 == 2) {
                str = "ro.appsflyer.preinstall.path";
            } else {
                string = "PreInstallHandler: wrong property property key";
            }
            C18276z0.m119114a(string);
            return null;
        }
        str = "ro.mytracker.preinstall.path";
        String strM119103a = C18267x0.m119103a(str);
        if (TextUtils.isEmpty(strM119103a)) {
            sb = new StringBuilder();
            str2 = "PreInstallHandler: empty path for source: ";
        } else {
            String strM118866a = m118866a(strM119103a);
            if (!TextUtils.isEmpty(strM118866a)) {
                C18276z0.m119114a("PreInstallHandler: raw data for source has been found: " + strM118866a);
                return m118861a(i3, strM118866a, strM119103a);
            }
            sb = new StringBuilder();
            str2 = "PreInstallHandler: empty data for source: ";
        }
        sb.append(str2);
        sb.append(i3);
        string = sb.toString();
        C18276z0.m119114a(string);
        return null;
    }

    /* JADX INFO: renamed from: a */
    String m118866a(String str) {
        BufferedReader bufferedReader;
        try {
            C18276z0.m119114a("PreInstallHandler: searching string in file " + str);
            String str2 = this.f130049c.getPackageName() + C14170v8.i.f104242b;
            int length = str2.length();
            bufferedReader = new BufferedReader(new FileReader(str));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    C18276z0.m119114a("PreInstallHandler: processing string " + line);
                    if (line.startsWith(str2) && line.length() > length) {
                        String strSubstring = line.substring(length);
                        if (!TextUtils.isEmpty(strSubstring)) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                            return strSubstring;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        C18276z0.m119119b("PreInstallHandler error: exception while retrieving data in file" + str, th);
                        if (bufferedReader != null) {
                            break;
                        }
                        return null;
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    a m118867b() {
        String str = String.format("ro.mtpi.%s", this.f130048b.m118470g());
        String strM119103a = C18267x0.m119103a(str);
        if (TextUtils.isEmpty(strM119103a)) {
            C18276z0.m119114a("PreInstallHandler: empty data for source: 3");
            return null;
        }
        C18276z0.m119114a("PreInstallHandler: raw data in SystemProperties has been found: " + strM119103a);
        return m118861a(3, strM119103a, str);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public void m118868c() {
        String strM118476m = this.f130048b.m118476m();
        if (TextUtils.isEmpty(strM118476m)) {
            return;
        }
        C18237r0 c18237r0M118877a = C18237r0.m118877a(this.f130049c);
        if (c18237r0M118877a.m118913p()) {
            return;
        }
        C18276z0.m119114a("PreInstallHandler: checking preinstall");
        try {
            String strM118863a = m118863a(this.f130049c.getPackageManager().getResourcesForApplication(strM118476m), this.f130049c.getPackageName(), strM118476m);
            c18237r0M118877a.m118917t();
            if (TextUtils.isEmpty(strM118863a)) {
                C18276z0.m119114a("PreInstallHandler: referrer is empty");
                return;
            }
            C18276z0.m119114a("PreInstallHandler: referrer " + strM118863a);
            this.f130047a.m118829a(strM118863a, AbstractC18201k.m118670b(this.f130049c), (Runnable) null);
            C18237r0.m118877a(this.f130049c).m118918u();
        } catch (Throwable unused) {
            C18276z0.m119114a("PreInstallHandler: unable to locate vendor app " + strM118476m);
        }
    }
}

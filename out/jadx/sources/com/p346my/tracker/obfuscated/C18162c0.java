package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.c0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C18162c0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m118531a(Context context, C18153a1 c18153a1, C18226p c18226p, C18262w0 c18262w0) {
        String string;
        String str;
        char c3;
        String str2;
        PackageInfo packageInfoM118669a = AbstractC18201k.m118669a(context);
        if (packageInfoM118669a != null) {
            string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfoM118669a.getLongVersionCode()) : Integer.toString(packageInfoM118669a.versionCode);
            str = packageInfoM118669a.versionName;
        } else {
            string = "";
            str = string;
        }
        C18237r0 c18237r0M118877a = C18237r0.m118877a(context);
        String strM118878a = c18237r0M118877a.m118878a();
        String strM118470g = c18153a1.m118470g();
        if (!strM118470g.equals(c18237r0M118877a.m118888c())) {
            C18276z0.m119114a("InstallHandler: tracking install");
            long jM119106b = packageInfoM118669a != null ? C18272y0.m119106b(packageInfoM118669a.firstInstallTime) : 0L;
            C18232q0 c18232q0M118862a = C18232q0.m118862a(c18226p, c18153a1, context);
            C18232q0.a aVarM118864a = c18232q0M118862a.m118864a();
            c18226p.m118821a(jM119106b, AbstractC18201k.m118670b(context), aVarM118864a);
            if (aVarM118864a == null) {
                c18232q0M118862a.m118868c();
            }
            c18237r0M118877a.m118895e(strM118470g);
            c3 = 1;
        } else if (string.equals(strM118878a)) {
            c3 = 0;
        } else {
            if (strM118878a.isEmpty()) {
                str2 = "InstallHandler: tracking update";
            } else {
                str2 = "InstallHandler: tracking update from" + strM118878a + " to " + string;
            }
            C18276z0.m119114a(str2);
            c18226p.m118830a(c18237r0M118877a.m118894e(), strM118878a, str, string, AbstractC18201k.m118670b(context));
            c3 = 2;
        }
        long jM118902i = c18237r0M118877a.m118902i();
        long jM119104a = C18272y0.m119104a();
        String strM118454b = c18153a1.m118454b();
        if (!TextUtils.isEmpty(strM118454b)) {
            if (jM119104a - jM118902i < 604800 || jM118902i == 0) {
                C18276z0.m119114a("InstallHandler: tracking apkPreinstallParams");
                c18226p.m118841b(strM118454b);
            } else {
                C18276z0.m119114a("InstallHandler: can't track apkPreinstallParams, tracking period has ended");
            }
        }
        if (c3 == 0) {
            C18276z0.m119114a("InstallHandler: no install/update");
            c18262w0.m119097a(jM118902i);
            return;
        }
        if (c3 == 1) {
            c18237r0M118877a.m118887b(jM119104a);
            c18262w0.m119097a(jM119104a);
        } else if (c3 == 2) {
            c18262w0.m119097a(jM118902i);
        }
        c18237r0M118877a.m118893d(string);
        c18237r0M118877a.m118899g(str);
        c18237r0M118877a.m118890c(jM119104a);
    }

    /* JADX INFO: renamed from: a */
    public static void m118532a(final C18153a1 c18153a1, final C18226p c18226p, final C18262w0 c18262w0, final Context context) {
        C18181g.m118569a(new Runnable() { // from class: com.my.tracker.obfuscated.s1
            @Override // java.lang.Runnable
            public final void run() {
                C18162c0.m118531a(context, c18153a1, c18226p, c18262w0);
            }
        });
    }
}

package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.f */
/* JADX INFO: loaded from: classes10.dex */
public final class C18176f {

    /* JADX INFO: renamed from: b */
    private List<PackageInfo> f129814b;

    /* JADX INFO: renamed from: c */
    private String f129815c;

    /* JADX INFO: renamed from: a */
    private List<a> f129813a = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: d */
    private boolean f129816d = false;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.f$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f129817a;

        /* JADX INFO: renamed from: b */
        public final long f129818b;

        a(String str, long j3) {
            this.f129817a = str;
            this.f129818b = j3;
        }
    }

    C18176f() {
    }

    /* JADX INFO: renamed from: a */
    private static String m118559a(List<a> list) {
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        for (a aVar : list) {
            if (z2) {
                sb.append(StringUtils.COMMA);
            } else {
                z2 = true;
            }
            sb.append(aVar.f129817a);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static List<a> m118560b(List<PackageInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (PackageInfo packageInfo : list) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if ((applicationInfo.flags & 1) == 0) {
                arrayList.add(new a(applicationInfo.packageName, C18272y0.m119106b(packageInfo.firstInstallTime)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m118561a(Context context) {
        String str;
        this.f129816d = false;
        List<PackageInfo> list = this.f129814b;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<a> listM118560b = m118560b(this.f129814b);
        this.f129813a = listM118560b;
        String strM118559a = m118559a(listM118560b);
        if (TextUtils.isEmpty(strM118559a)) {
            return;
        }
        String strM118896f = C18237r0.m118877a(context).m118896f();
        String strM118726a = C18216n.m118726a(strM118559a);
        this.f129815c = strM118726a;
        if (strM118896f.equals(strM118726a)) {
            str = "Apps hash did not changed";
        } else {
            this.f129816d = true;
            str = "Apps hash changed";
        }
        C18276z0.m119114a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m118562a(C18242s0 c18242s0, Context context) {
        if (!this.f129816d || this.f129813a.isEmpty()) {
            return;
        }
        c18242s0.m118940a(this.f129813a);
    }

    /* JADX INFO: renamed from: b */
    public void m118563b(Context context) {
        if (this.f129816d) {
            C18237r0.m118877a(context).m118901h(this.f129815c);
            this.f129816d = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m118564c(List<PackageInfo> list) {
        this.f129814b = list;
    }
}

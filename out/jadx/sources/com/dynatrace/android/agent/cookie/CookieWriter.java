package com.dynatrace.android.agent.cookie;

import android.webkit.CookieManager;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
class CookieWriter {

    /* JADX INFO: renamed from: b */
    private static final String f68728b = Global.f68522a + "CookieWriter";

    /* JADX INFO: renamed from: a */
    private CookieManager f68729a;

    CookieWriter() {
        m61290a();
    }

    /* JADX INFO: renamed from: a */
    private void m61290a() {
        try {
            CookieManager.setAcceptFileSchemeCookies(true);
            if (!CookieManager.getInstance().acceptCookie()) {
                CookieManager.getInstance().setAcceptCookie(true);
            }
            this.f68729a = CookieManager.getInstance();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68728b, "unable to access CookieManager", e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m61291b(Set set, Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(((String) it2.next()) + "=; Max-Age=-1");
            }
        }
        this.f68729a.flush();
        m61292c(set, arrayList, false);
    }

    /* JADX INFO: renamed from: c */
    void m61292c(Set set, Collection collection, boolean z2) {
        if (this.f68729a == null) {
            return;
        }
        if (Global.f68523b) {
            String str = f68728b;
            Utility.m61509r(str, "domains: " + set.toString());
            Utility.m61509r(str, "cookies: " + collection.toString());
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                CookieManager cookieManager = this.f68729a;
                if (z2) {
                    str3 = str3 + "; secure";
                }
                cookieManager.setCookie(str2, str3);
            }
        }
        this.f68729a.flush();
    }
}

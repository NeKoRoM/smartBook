package com.p346my.target;

import android.content.Context;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.URI;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.b6 */
/* JADX INFO: loaded from: classes7.dex */
public final class C17722b6 {

    /* JADX INFO: renamed from: b */
    public static volatile C17722b6 f127886b;

    /* JADX INFO: renamed from: a */
    public final CookieHandler f127887a;

    public C17722b6(CookieManager cookieManager) {
        this.f127887a = cookieManager;
    }

    /* JADX INFO: renamed from: a */
    public static C17722b6 m116499a(Context context) {
        C17722b6 c17722b6 = f127886b;
        if (c17722b6 == null) {
            synchronized (C17722b6.class) {
                try {
                    c17722b6 = f127886b;
                    if (c17722b6 == null) {
                        c17722b6 = new C17722b6(new CookieManager(new C17739c6(context.getApplicationContext()), null));
                        f127886b = c17722b6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c17722b6;
    }

    /* JADX INFO: renamed from: a */
    public void m116500a(URLConnection uRLConnection) {
        try {
            this.f127887a.put(URI.create(uRLConnection.getURL().toString()), uRLConnection.getHeaderFields());
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("MyTargetCookieManager: Unable to set cookies from urlconnection - " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116501a(URLConnection uRLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                uRLConnection.addRequestProperty(str, (String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m116502b(URLConnection uRLConnection) {
        try {
            m116501a(uRLConnection, this.f127887a.get(URI.create(uRLConnection.getURL().toString()), new HashMap()));
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("MyTargetCookieManager: Unable to set cookies to urlconnection - " + th.getMessage());
        }
    }
}

package com.p346my.target;

import android.content.Context;
import android.content.SharedPreferences;
import com.unity3d.services.UnityAdsConstants;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.my.target.c6 */
/* JADX INFO: loaded from: classes7.dex */
public class C17739c6 implements CookieStore {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f127949a;

    /* JADX INFO: renamed from: b */
    public final Map f127950b = new HashMap();

    public C17739c6(Context context) {
        this.f127949a = context.getSharedPreferences("mytarget_httpcookie_prefs", 0);
        m116595a();
    }

    /* JADX INFO: renamed from: a */
    public static URI m116593a(URI uri, HttpCookie httpCookie) {
        if (httpCookie.getDomain() == null) {
            return uri;
        }
        String domain = httpCookie.getDomain();
        if (domain.charAt(0) == '.') {
            domain = domain.substring(1);
        }
        try {
            return new URI(uri.getScheme() == null ? "http" : uri.getScheme(), domain, httpCookie.getPath() == null ? UnityAdsConstants.DefaultUrls.AD_ASSET_PATH : httpCookie.getPath(), null);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("MyTargetCookieStore: Error - " + th.getMessage());
            return uri;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List m116594a(URI uri) {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f127950b.entrySet()) {
            URI uri2 = (URI) entry.getKey();
            if (m116597a(uri2.getHost(), uri.getHost()) && m116600b(uri2.getPath(), uri.getPath())) {
                hashSet.addAll((Collection) entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) it.next();
            if (httpCookie.hasExpired()) {
                arrayList.add(httpCookie);
                it.remove();
            }
        }
        if (!arrayList.isEmpty()) {
            m116596a(uri, arrayList);
        }
        return new ArrayList(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public final void m116595a() {
        for (Map.Entry<String, ?> entry : this.f127949a.getAll().entrySet()) {
            try {
                URI uri = new URI(entry.getKey().split("\\|", 2)[0]);
                HttpCookie httpCookieM116664a = new C17758d6().m116664a((String) entry.getValue());
                Set hashSet = (Set) this.f127950b.get(uri);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f127950b.put(uri, hashSet);
                }
                hashSet.add(httpCookieM116664a);
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("MyTargetCookieStore: Error - " + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116596a(URI uri, List list) {
        SharedPreferences.Editor editorEdit = this.f127949a.edit();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(uri + "|" + ((HttpCookie) it.next()).getName());
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116597a(String str, String str2) {
        if (!str2.equals(str)) {
            if (!str2.endsWith("." + str)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.net.CookieStore
    public synchronized void add(URI uri, HttpCookie httpCookie) {
        try {
            URI uriM116593a = m116593a(uri, httpCookie);
            Set hashSet = (Set) this.f127950b.get(uriM116593a);
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f127950b.put(uriM116593a, hashSet);
            }
            hashSet.remove(httpCookie);
            hashSet.add(httpCookie);
            m116601c(uriM116593a, httpCookie);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m116598b() {
        this.f127949a.edit().clear().apply();
    }

    /* JADX INFO: renamed from: b */
    public final void m116599b(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.f127949a.edit();
        editorEdit.remove(uri + "|" + httpCookie.getName());
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m116600b(String str, String str2) {
        if (str2.equals(str)) {
            return true;
        }
        if (str2.startsWith(str) && str.charAt(str.length() - 1) == '/') {
            return true;
        }
        return str2.startsWith(str) && str2.substring(str.length()).charAt(0) == '/';
    }

    /* JADX INFO: renamed from: c */
    public final void m116601c(URI uri, HttpCookie httpCookie) {
        SharedPreferences.Editor editorEdit = this.f127949a.edit();
        editorEdit.putString(uri + "|" + httpCookie.getName(), new C17758d6().m116663a(httpCookie));
        editorEdit.apply();
    }

    @Override // java.net.CookieStore
    public synchronized List get(URI uri) {
        return m116594a(uri);
    }

    @Override // java.net.CookieStore
    public synchronized List getCookies() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f127950b.keySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(m116594a((URI) it.next()));
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public synchronized List getURIs() {
        return new ArrayList(this.f127950b.keySet());
    }

    @Override // java.net.CookieStore
    public synchronized boolean remove(URI uri, HttpCookie httpCookie) {
        boolean z2;
        try {
            Set set = (Set) this.f127950b.get(uri);
            z2 = set != null && set.remove(httpCookie);
            if (z2) {
                m116599b(uri, httpCookie);
            }
        } catch (Throwable th) {
            throw th;
        }
        return z2;
    }

    @Override // java.net.CookieStore
    public synchronized boolean removeAll() {
        this.f127950b.clear();
        m116598b();
        return true;
    }
}

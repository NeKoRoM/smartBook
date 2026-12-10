package org.jose4j.jwx;

import java.util.LinkedHashMap;
import java.util.Map;
import org.jose4j.base64url.Base64Url;
import org.jose4j.json.JsonUtil;
import org.jose4j.lang.JsonHelp;

/* JADX INFO: loaded from: classes5.dex */
public class Headers {

    /* JADX INFO: renamed from: a */
    protected Base64Url f186455a = new Base64Url();

    /* JADX INFO: renamed from: b */
    private Map f186456b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private String f186457c;

    /* JADX INFO: renamed from: d */
    private String f186458d;

    /* JADX INFO: renamed from: a */
    public String m164012a() {
        if (this.f186458d == null) {
            this.f186458d = this.f186455a.m163819f(m164013b());
        }
        return this.f186458d;
    }

    /* JADX INFO: renamed from: b */
    public String m164013b() {
        if (this.f186457c == null) {
            this.f186457c = JsonUtil.m163844b(this.f186456b);
        }
        return this.f186457c;
    }

    /* JADX INFO: renamed from: c */
    public Object m164014c(String str) {
        return this.f186456b.get(str);
    }

    /* JADX INFO: renamed from: d */
    public String m164015d(String str) {
        return JsonHelp.m164075a(this.f186456b, str);
    }

    /* JADX INFO: renamed from: e */
    void m164016e(String str) {
        this.f186458d = str;
        String strM163816c = this.f186455a.m163816c(str);
        this.f186457c = strM163816c;
        this.f186456b = JsonUtil.m163843a(strM163816c);
    }

    /* JADX INFO: renamed from: f */
    public void m164017f(String str, Object obj) {
        this.f186456b.put(str, obj);
        this.f186457c = null;
        this.f186458d = null;
    }

    /* JADX INFO: renamed from: g */
    public void m164018g(String str, String str2) {
        m164017f(str, str2);
    }
}

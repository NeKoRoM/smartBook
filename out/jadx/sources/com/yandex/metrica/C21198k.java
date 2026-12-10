package com.yandex.metrica;

import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.k */
/* JADX INFO: loaded from: classes4.dex */
public class C21198k {

    /* JADX INFO: renamed from: a */
    private String f149429a;

    /* JADX INFO: renamed from: b */
    private String f149430b;

    /* JADX INFO: renamed from: c */
    private Map f149431c;

    /* JADX INFO: renamed from: a */
    public Map m133580a() {
        return this.f149431c;
    }

    /* JADX INFO: renamed from: b */
    public void m133581b(String str) {
        this.f149430b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m133582c(Map map) {
        this.f149431c = map;
    }

    /* JADX INFO: renamed from: d */
    public String m133583d() {
        return this.f149430b;
    }

    /* JADX INFO: renamed from: e */
    public void m133584e(String str) {
        this.f149429a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21198k.class != obj.getClass()) {
            return false;
        }
        C21198k c21198k = (C21198k) obj;
        String str = this.f149429a;
        if (str == null ? c21198k.f149429a != null : !str.equals(c21198k.f149429a)) {
            return false;
        }
        String str2 = this.f149430b;
        if (str2 == null ? c21198k.f149430b != null : !str2.equals(c21198k.f149430b)) {
            return false;
        }
        Map map = this.f149431c;
        Map map2 = c21198k.f149431c;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    /* JADX INFO: renamed from: f */
    public String m133585f() {
        return this.f149429a;
    }

    public int hashCode() {
        String str = this.f149429a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f149430b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Map map = this.f149431c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }
}

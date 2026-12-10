package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.w0 */
/* JADX INFO: loaded from: classes9.dex */
public class C5226w0 {

    /* JADX INFO: renamed from: a */
    private final Map f59934a;

    /* JADX INFO: renamed from: b */
    private final List f59935b;

    public C5226w0(Map map, List list) {
        this.f59934a = map;
        this.f59935b = list;
    }

    /* JADX INFO: renamed from: a */
    public Map m53293a() {
        return this.f59934a;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m53294a(Object obj) {
        return obj instanceof C5226w0;
    }

    /* JADX INFO: renamed from: b */
    public List m53295b() {
        return this.f59935b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5226w0)) {
            return false;
        }
        C5226w0 c5226w0 = (C5226w0) obj;
        if (!c5226w0.m53294a(this)) {
            return false;
        }
        Map mapM53293a = m53293a();
        Map mapM53293a2 = c5226w0.m53293a();
        if (mapM53293a != null ? !mapM53293a.equals(mapM53293a2) : mapM53293a2 != null) {
            return false;
        }
        List listM53295b = m53295b();
        List listM53295b2 = c5226w0.m53295b();
        return listM53295b != null ? listM53295b.equals(listM53295b2) : listM53295b2 == null;
    }

    public int hashCode() {
        Map mapM53293a = m53293a();
        int iHashCode = mapM53293a == null ? 43 : mapM53293a.hashCode();
        List listM53295b = m53295b();
        return ((iHashCode + 59) * 59) + (listM53295b != null ? listM53295b.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + m53293a() + ", invalidEntries=" + m53295b() + ")";
    }
}

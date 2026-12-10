package com.applovin.impl;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ve */
/* JADX INFO: loaded from: classes6.dex */
public class C5203ve {

    /* JADX INFO: renamed from: b */
    private static final Set f59834b = new HashSet();

    /* JADX INFO: renamed from: c */
    public static final C5203ve f59835c = m53157a("ar");

    /* JADX INFO: renamed from: d */
    public static final C5203ve f59836d = m53157a("ttdasi_ms");

    /* JADX INFO: renamed from: a */
    private String f59837a;

    /* JADX INFO: renamed from: com.applovin.impl.ve$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        Object mo49235a(Object obj);
    }

    private C5203ve(String str) {
        this.f59837a = str;
    }

    /* JADX INFO: renamed from: a */
    private static C5203ve m53157a(String str) {
        Set set = f59834b;
        if (!set.contains(str)) {
            set.add(str);
            return new C5203ve(str);
        }
        throw new IllegalArgumentException("Key has already been used: " + str);
    }

    /* JADX INFO: renamed from: a */
    public String m53158a() {
        return this.f59837a;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m53159a(Object obj) {
        return obj instanceof C5203ve;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5203ve)) {
            return false;
        }
        C5203ve c5203ve = (C5203ve) obj;
        if (!c5203ve.m53159a(this)) {
            return false;
        }
        String strM53158a = m53158a();
        String strM53158a2 = c5203ve.m53158a();
        return strM53158a != null ? strM53158a.equals(strM53158a2) : strM53158a2 == null;
    }

    public int hashCode() {
        String strM53158a = m53158a();
        return (strM53158a == null ? 43 : strM53158a.hashCode()) + 59;
    }

    public String toString() {
        return this.f59837a;
    }
}

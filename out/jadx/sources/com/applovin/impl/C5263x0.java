package com.applovin.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.applovin.impl.x0 */
/* JADX INFO: loaded from: classes14.dex */
public class C5263x0 {

    /* JADX INFO: renamed from: a */
    private final String f60193a;

    /* JADX INFO: renamed from: b */
    private final String f60194b;

    /* JADX INFO: renamed from: c */
    private final String f60195c;

    /* JADX INFO: renamed from: d */
    private final String f60196d;

    /* JADX INFO: renamed from: e */
    private final String f60197e;

    /* JADX INFO: renamed from: f */
    private final int f60198f;

    /* JADX INFO: renamed from: g */
    private final boolean f60199g;

    public C5263x0(String str) {
        this(str, -1);
    }

    public C5263x0(String str, int i3) {
        this.f60197e = str;
        this.f60198f = i3;
        String[] strArrSplit = str.split(StringUtils.COMMA);
        boolean z2 = strArrSplit.length == 3 || strArrSplit.length == 4;
        this.f60199g = z2;
        if (z2) {
            this.f60193a = m53653a(strArrSplit[0]);
            this.f60194b = m53653a(strArrSplit[1]);
            this.f60195c = m53653a(strArrSplit[2]);
            this.f60196d = strArrSplit.length == 4 ? m53653a(strArrSplit[3]) : "";
            return;
        }
        this.f60193a = "";
        this.f60194b = "";
        this.f60195c = "";
        this.f60196d = "";
    }

    /* JADX INFO: renamed from: a */
    private String m53653a(String str) {
        return str.replace((char) 173, ' ').trim();
    }

    /* JADX INFO: renamed from: a */
    public String m53654a() {
        return this.f60196d;
    }

    /* JADX INFO: renamed from: a */
    protected boolean m53655a(Object obj) {
        return obj instanceof C5263x0;
    }

    /* JADX INFO: renamed from: b */
    public String m53656b() {
        return this.f60193a;
    }

    /* JADX INFO: renamed from: c */
    public String m53657c() {
        return this.f60194b;
    }

    /* JADX INFO: renamed from: d */
    public String m53658d() {
        return this.f60197e;
    }

    /* JADX INFO: renamed from: e */
    public String m53659e() {
        return this.f60195c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5263x0)) {
            return false;
        }
        C5263x0 c5263x0 = (C5263x0) obj;
        if (!c5263x0.m53655a(this)) {
            return false;
        }
        String strM53656b = m53656b();
        String strM53656b2 = c5263x0.m53656b();
        if (strM53656b != null ? !strM53656b.equals(strM53656b2) : strM53656b2 != null) {
            return false;
        }
        String strM53657c = m53657c();
        String strM53657c2 = c5263x0.m53657c();
        if (strM53657c != null ? !strM53657c.equals(strM53657c2) : strM53657c2 != null) {
            return false;
        }
        String strM53659e = m53659e();
        String strM53659e2 = c5263x0.m53659e();
        if (strM53659e != null ? !strM53659e.equals(strM53659e2) : strM53659e2 != null) {
            return false;
        }
        String strM53654a = m53654a();
        String strM53654a2 = c5263x0.m53654a();
        return strM53654a != null ? strM53654a.equals(strM53654a2) : strM53654a2 == null;
    }

    /* JADX INFO: renamed from: f */
    public int m53660f() {
        return this.f60198f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m53661g() {
        return this.f60193a.equals("applovin.com");
    }

    /* JADX INFO: renamed from: h */
    public boolean m53662h() {
        return this.f60199g;
    }

    public int hashCode() {
        String strM53656b = m53656b();
        int iHashCode = strM53656b == null ? 43 : strM53656b.hashCode();
        String strM53657c = m53657c();
        int iHashCode2 = ((iHashCode + 59) * 59) + (strM53657c == null ? 43 : strM53657c.hashCode());
        String strM53659e = m53659e();
        int iHashCode3 = (iHashCode2 * 59) + (strM53659e == null ? 43 : strM53659e.hashCode());
        String strM53654a = m53654a();
        return (iHashCode3 * 59) + (strM53654a != null ? strM53654a.hashCode() : 43);
    }

    public String toString() {
        return "AppAdsTxtEntry(domainName=" + m53656b() + ", publisherId=" + m53657c() + ", relationship=" + m53659e() + ", certificateAuthorityId=" + m53654a() + ", rawValue=" + m53658d() + ", rowNumber=" + m53660f() + ", valid=" + m53662h() + ")";
    }
}

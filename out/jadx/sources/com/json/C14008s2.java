package com.json;

/* JADX INFO: renamed from: com.ironsource.s2 */
/* JADX INFO: loaded from: classes10.dex */
public class C14008s2 extends C14224wp {

    /* JADX INFO: renamed from: h */
    private static String f102943h = "type";

    /* JADX INFO: renamed from: i */
    private static String f102944i = "numOfAdUnits";

    /* JADX INFO: renamed from: j */
    private static String f102945j = "firstCampaignCredits";

    /* JADX INFO: renamed from: k */
    private static String f102946k = "totalNumberCredits";

    /* JADX INFO: renamed from: l */
    private static String f102947l = "productType";

    /* JADX INFO: renamed from: b */
    private String f102948b;

    /* JADX INFO: renamed from: c */
    private String f102949c;

    /* JADX INFO: renamed from: d */
    private String f102950d;

    /* JADX INFO: renamed from: e */
    private String f102951e;

    /* JADX INFO: renamed from: f */
    private String f102952f;

    /* JADX INFO: renamed from: g */
    private boolean f102953g;

    public C14008s2(String str) {
        boolean z2;
        super(str);
        if (m98793a(f102943h)) {
            m97825k(m98797d(f102943h));
        }
        if (m98793a(f102944i)) {
            m97822h(m98797d(f102944i));
            z2 = true;
        } else {
            z2 = false;
        }
        m97814a(z2);
        if (m98793a(f102945j)) {
            m97820g(m98797d(f102945j));
        }
        if (m98793a(f102946k)) {
            m97824j(m98797d(f102946k));
        }
        if (m98793a(f102947l)) {
            m97823i(m98797d(f102947l));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m97814a(boolean z2) {
        this.f102953g = z2;
    }

    /* JADX INFO: renamed from: b */
    public String m97815b() {
        return this.f102951e;
    }

    /* JADX INFO: renamed from: c */
    public String m97816c() {
        return this.f102950d;
    }

    /* JADX INFO: renamed from: d */
    public String m97817d() {
        return this.f102949c;
    }

    /* JADX INFO: renamed from: e */
    public String m97818e() {
        return this.f102952f;
    }

    /* JADX INFO: renamed from: f */
    public String m97819f() {
        return this.f102948b;
    }

    /* JADX INFO: renamed from: g */
    public void m97820g(String str) {
        this.f102951e = str;
    }

    /* JADX INFO: renamed from: g */
    public boolean m97821g() {
        return this.f102953g;
    }

    /* JADX INFO: renamed from: h */
    public void m97822h(String str) {
        this.f102950d = str;
    }

    /* JADX INFO: renamed from: i */
    public void m97823i(String str) {
        this.f102949c = str;
    }

    /* JADX INFO: renamed from: j */
    public void m97824j(String str) {
        this.f102952f = str;
    }

    /* JADX INFO: renamed from: k */
    public void m97825k(String str) {
        this.f102948b = str;
    }
}

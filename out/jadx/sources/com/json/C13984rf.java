package com.json;

/* JADX INFO: renamed from: com.ironsource.rf */
/* JADX INFO: loaded from: classes3.dex */
public class C13984rf {

    /* JADX INFO: renamed from: c */
    public static final int f102851c = 1001;

    /* JADX INFO: renamed from: a */
    private String f102852a;

    /* JADX INFO: renamed from: b */
    private int f102853b;

    public C13984rf(int i3, String str) {
        this.f102853b = i3;
        this.f102852a = str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public int m97734a() {
        return this.f102853b;
    }

    /* JADX INFO: renamed from: b */
    public String m97735b() {
        return this.f102852a;
    }

    public String toString() {
        return "error - code:" + this.f102853b + ", message:" + this.f102852a;
    }
}

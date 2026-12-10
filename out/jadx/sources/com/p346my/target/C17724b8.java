package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.b8 */
/* JADX INFO: loaded from: classes14.dex */
public class C17724b8 extends C17743ca {

    /* JADX INFO: renamed from: d */
    public float f127891d;

    /* JADX INFO: renamed from: e */
    public float f127892e;

    public C17724b8(String str) {
        super("playheadReachedValue", str);
        this.f127891d = -1.0f;
        this.f127892e = -1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C17724b8 m116511a(String str) {
        return new C17724b8(str);
    }

    /* JADX INFO: renamed from: a */
    public void m116512a(float f3) {
        this.f127892e = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m116513b(float f3) {
        this.f127891d = f3;
    }

    /* JADX INFO: renamed from: d */
    public float m116514d() {
        return this.f127892e;
    }

    /* JADX INFO: renamed from: e */
    public float m116515e() {
        return this.f127891d;
    }

    public String toString() {
        return "ProgressStat{value=" + this.f127891d + ", pvalue=" + this.f127892e + '}';
    }
}

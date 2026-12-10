package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.u7 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18059u7 extends AbstractC17705ab {

    /* JADX INFO: renamed from: f */
    public boolean f129277f;

    /* JADX INFO: renamed from: g */
    public float f129278g;

    /* JADX INFO: renamed from: h */
    public float f129279h;

    public C18059u7(String str, String str2, int i3, int i4) {
        super(str, str2, i3, i4);
        this.f129278g = -1.0f;
        this.f129279h = -1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C18059u7 m118032a(String str, int i3, int i4) {
        return new C18059u7("ovvStat", str, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public void m118033a(float f3) {
        this.f129279h = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m118034b(float f3) {
        this.f129278g = f3;
    }

    /* JADX INFO: renamed from: b */
    public void m118035b(boolean z2) {
        this.f129277f = z2;
    }

    /* JADX INFO: renamed from: e */
    public float m118036e() {
        return this.f129279h;
    }

    /* JADX INFO: renamed from: f */
    public float m118037f() {
        return this.f129278g;
    }

    /* JADX INFO: renamed from: g */
    public boolean m118038g() {
        return this.f129277f;
    }
}

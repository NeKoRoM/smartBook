package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.a6 */
/* JADX INFO: loaded from: classes6.dex */
public class C17700a6 extends AbstractC17705ab {

    /* JADX INFO: renamed from: f */
    public final float f127850f;

    /* JADX INFO: renamed from: g */
    public final boolean f127851g;

    /* JADX INFO: renamed from: h */
    public float f127852h;

    public C17700a6(String str, String str2, float f3, int i3, boolean z2, int i4) {
        super(str, str2, i3, i4);
        this.f127852h = 0.0f;
        this.f127850f = f3;
        this.f127851g = z2;
    }

    /* JADX INFO: renamed from: a */
    public static C17700a6 m116427a(String str, float f3, int i3, boolean z2, int i4) {
        return new C17700a6("mrcStat", str, f3, i3, z2, i4);
    }

    /* JADX INFO: renamed from: a */
    public void m116428a(float f3) {
        this.f127852h = f3;
    }

    /* JADX INFO: renamed from: e */
    public float m116429e() {
        return this.f127852h;
    }
}

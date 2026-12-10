package com.bytedance.adsdk.p085Sg.DSW;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.DSW.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C5676tN {

    /* JADX INFO: renamed from: Sg */
    private float f62977Sg;
    private float YFl;

    public C5676tN() {
        this(1.0f, 1.0f);
    }

    public C5676tN(float f3, float f4) {
        this.YFl = f3;
        this.f62977Sg = f4;
    }

    /* JADX INFO: renamed from: Sg */
    public float m56157Sg() {
        return this.f62977Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m56158Sg(float f3, float f4) {
        return this.YFl == f3 && this.f62977Sg == f4;
    }

    public float YFl() {
        return this.YFl;
    }

    public void YFl(float f3, float f4) {
        this.YFl = f3;
        this.f62977Sg = f4;
    }

    public String toString() {
        return YFl() + "x" + m56157Sg();
    }
}

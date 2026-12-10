package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes6.dex */
public class CLNumber extends CLElement {

    /* JADX INFO: renamed from: h */
    float f32587h;

    public CLNumber(float f3) {
        super(null);
        this.f32587h = f3;
    }

    public CLNumber(char[] cArr) {
        super(cArr);
        this.f32587h = Float.NaN;
    }

    /* JADX INFO: renamed from: y */
    public static CLElement m24793y(char[] cArr) {
        return new CLNumber(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CLNumber)) {
            return false;
        }
        float fMo24778h = mo24778h();
        float fMo24778h2 = ((CLNumber) obj).mo24778h();
        return (Float.isNaN(fMo24778h) && Float.isNaN(fMo24778h2)) || fMo24778h == fMo24778h2;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: h */
    public float mo24778h() {
        if (Float.isNaN(this.f32587h) && m24782o()) {
            this.f32587h = Float.parseFloat(m24775d());
        }
        return this.f32587h;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f3 = this.f32587h;
        return iHashCode + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: l */
    public int mo24779l() {
        if (Float.isNaN(this.f32587h) && m24782o()) {
            this.f32587h = Integer.parseInt(m24775d());
        }
        return (int) this.f32587h;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    /* JADX INFO: renamed from: x */
    protected String mo24750x() {
        float fMo24778h = mo24778h();
        int i3 = (int) fMo24778h;
        if (i3 == fMo24778h) {
            return "" + i3;
        }
        return "" + fMo24778h;
    }
}

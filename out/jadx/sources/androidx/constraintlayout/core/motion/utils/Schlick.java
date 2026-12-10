package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes13.dex */
public class Schlick extends Easing {

    /* JADX INFO: renamed from: d */
    double f32490d;

    /* JADX INFO: renamed from: e */
    double f32491e;

    Schlick(String str) {
        this.f32422a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f32490d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i3 = iIndexOf2 + 1;
        this.f32491e = Double.parseDouble(str.substring(i3, str.indexOf(44, i3)).trim());
    }

    /* JADX INFO: renamed from: d */
    private double m24693d(double d3) {
        double d4 = this.f32491e;
        if (d3 < d4) {
            double d5 = this.f32490d;
            return ((d5 * d4) * d4) / ((((d4 - d3) * d5) + d3) * ((d5 * (d4 - d3)) + d3));
        }
        double d6 = this.f32490d;
        return (((d4 - 1.0d) * d6) * (d4 - 1.0d)) / (((((-d6) * (d4 - d3)) - d3) + 1.0d) * ((((-d6) * (d4 - d3)) - d3) + 1.0d));
    }

    /* JADX INFO: renamed from: e */
    private double m24694e(double d3) {
        double d4 = this.f32491e;
        return d3 < d4 ? (d4 * d3) / (d3 + (this.f32490d * (d4 - d3))) : ((1.0d - d4) * (d3 - 1.0d)) / ((1.0d - d3) - (this.f32490d * (d4 - d3)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    /* JADX INFO: renamed from: a */
    public double mo24648a(double d3) {
        return m24694e(d3);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    /* JADX INFO: renamed from: b */
    public double mo24649b(double d3) {
        return m24693d(d3);
    }
}

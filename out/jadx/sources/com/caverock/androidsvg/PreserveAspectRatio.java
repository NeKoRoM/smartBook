package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public class PreserveAspectRatio {

    /* JADX INFO: renamed from: c */
    public static final PreserveAspectRatio f67710c = new PreserveAspectRatio(null, null);

    /* JADX INFO: renamed from: d */
    public static final PreserveAspectRatio f67711d = new PreserveAspectRatio(Alignment.none, null);

    /* JADX INFO: renamed from: e */
    public static final PreserveAspectRatio f67712e;

    /* JADX INFO: renamed from: f */
    public static final PreserveAspectRatio f67713f;

    /* JADX INFO: renamed from: g */
    public static final PreserveAspectRatio f67714g;

    /* JADX INFO: renamed from: h */
    public static final PreserveAspectRatio f67715h;

    /* JADX INFO: renamed from: i */
    public static final PreserveAspectRatio f67716i;

    /* JADX INFO: renamed from: j */
    public static final PreserveAspectRatio f67717j;

    /* JADX INFO: renamed from: k */
    public static final PreserveAspectRatio f67718k;

    /* JADX INFO: renamed from: a */
    private Alignment f67719a;

    /* JADX INFO: renamed from: b */
    private Scale f67720b;

    /* JADX INFO: loaded from: classes11.dex */
    public enum Alignment {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum Scale {
        meet,
        slice
    }

    static {
        Alignment alignment = Alignment.xMidYMid;
        Scale scale = Scale.meet;
        f67712e = new PreserveAspectRatio(alignment, scale);
        Alignment alignment2 = Alignment.xMinYMin;
        f67713f = new PreserveAspectRatio(alignment2, scale);
        f67714g = new PreserveAspectRatio(Alignment.xMaxYMax, scale);
        f67715h = new PreserveAspectRatio(Alignment.xMidYMin, scale);
        f67716i = new PreserveAspectRatio(Alignment.xMidYMax, scale);
        Scale scale2 = Scale.slice;
        f67717j = new PreserveAspectRatio(alignment, scale2);
        f67718k = new PreserveAspectRatio(alignment2, scale2);
    }

    PreserveAspectRatio(Alignment alignment, Scale scale) {
        this.f67719a = alignment;
        this.f67720b = scale;
    }

    /* JADX INFO: renamed from: a */
    public Alignment m60287a() {
        return this.f67719a;
    }

    /* JADX INFO: renamed from: b */
    public Scale m60288b() {
        return this.f67720b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreserveAspectRatio preserveAspectRatio = (PreserveAspectRatio) obj;
        return this.f67719a == preserveAspectRatio.f67719a && this.f67720b == preserveAspectRatio.f67720b;
    }

    public String toString() {
        return this.f67719a + " " + this.f67720b;
    }
}

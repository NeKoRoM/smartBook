package androidx.constraintlayout.core.dsl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class KeyAttributes extends Keys {

    /* JADX INFO: renamed from: a */
    protected String f32042a;

    /* JADX INFO: renamed from: b */
    private String[] f32043b;

    /* JADX INFO: renamed from: c */
    private String f32044c;

    /* JADX INFO: renamed from: d */
    private Fit f32045d;

    /* JADX INFO: renamed from: e */
    private int[] f32046e;

    /* JADX INFO: renamed from: f */
    private Visibility[] f32047f;

    /* JADX INFO: renamed from: g */
    private float[] f32048g;

    /* JADX INFO: renamed from: h */
    private float[] f32049h;

    /* JADX INFO: renamed from: i */
    private float[] f32050i;

    /* JADX INFO: renamed from: j */
    private float[] f32051j;

    /* JADX INFO: renamed from: k */
    private float[] f32052k;

    /* JADX INFO: renamed from: l */
    private float[] f32053l;

    /* JADX INFO: renamed from: m */
    private float[] f32054m;

    /* JADX INFO: renamed from: n */
    private float[] f32055n;

    /* JADX INFO: renamed from: o */
    private float[] f32056o;

    /* JADX INFO: renamed from: p */
    private float[] f32057p;

    /* JADX INFO: renamed from: q */
    private float[] f32058q;

    /* JADX INFO: renamed from: r */
    private float[] f32059r;

    /* JADX INFO: loaded from: classes2.dex */
    public enum Fit {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum Visibility {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    /* JADX INFO: renamed from: f */
    protected void mo24482f(StringBuilder sb) {
        m24492d(sb, "target", this.f32043b);
        sb.append("frame:");
        sb.append(Arrays.toString(this.f32046e));
        sb.append(",\n");
        m24490b(sb, "easing", this.f32044c);
        if (this.f32045d != null) {
            sb.append("fit:'");
            sb.append(this.f32045d);
            sb.append("',\n");
        }
        if (this.f32047f != null) {
            sb.append("visibility:'");
            sb.append(Arrays.toString(this.f32047f));
            sb.append("',\n");
        }
        m24491c(sb, "alpha", this.f32048g);
        m24491c(sb, "rotationX", this.f32050i);
        m24491c(sb, "rotationY", this.f32051j);
        m24491c(sb, "rotationZ", this.f32049h);
        m24491c(sb, "pivotX", this.f32052k);
        m24491c(sb, "pivotY", this.f32053l);
        m24491c(sb, "pathRotate", this.f32054m);
        m24491c(sb, "scaleX", this.f32055n);
        m24491c(sb, "scaleY", this.f32056o);
        m24491c(sb, "translationX", this.f32057p);
        m24491c(sb, "translationY", this.f32058q);
        m24491c(sb, "translationZ", this.f32059r);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f32042a);
        sb.append(":{\n");
        mo24482f(sb);
        sb.append("},\n");
        return sb.toString();
    }
}

package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes14.dex */
public class KeyAttribute extends Keys {

    /* JADX INFO: renamed from: a */
    protected String f32017a;

    /* JADX INFO: renamed from: b */
    private String f32018b;

    /* JADX INFO: renamed from: c */
    private int f32019c;

    /* JADX INFO: renamed from: d */
    private String f32020d;

    /* JADX INFO: renamed from: e */
    private Fit f32021e;

    /* JADX INFO: renamed from: f */
    private Visibility f32022f;

    /* JADX INFO: renamed from: g */
    private float f32023g;

    /* JADX INFO: renamed from: h */
    private float f32024h;

    /* JADX INFO: renamed from: i */
    private float f32025i;

    /* JADX INFO: renamed from: j */
    private float f32026j;

    /* JADX INFO: renamed from: k */
    private float f32027k;

    /* JADX INFO: renamed from: l */
    private float f32028l;

    /* JADX INFO: renamed from: m */
    private float f32029m;

    /* JADX INFO: renamed from: n */
    private float f32030n;

    /* JADX INFO: renamed from: o */
    private float f32031o;

    /* JADX INFO: renamed from: p */
    private float f32032p;

    /* JADX INFO: renamed from: q */
    private float f32033q;

    /* JADX INFO: renamed from: r */
    private float f32034r;

    /* JADX INFO: loaded from: classes6.dex */
    public enum Fit {
        SPLINE,
        LINEAR
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Visibility {
        VISIBLE,
        INVISIBLE,
        GONE
    }

    /* JADX INFO: renamed from: f */
    protected void mo24479f(StringBuilder sb) {
        m24490b(sb, "target", this.f32018b);
        sb.append("frame:");
        sb.append(this.f32019c);
        sb.append(",\n");
        m24490b(sb, "easing", this.f32020d);
        if (this.f32021e != null) {
            sb.append("fit:'");
            sb.append(this.f32021e);
            sb.append("',\n");
        }
        if (this.f32022f != null) {
            sb.append("visibility:'");
            sb.append(this.f32022f);
            sb.append("',\n");
        }
        m24489a(sb, "alpha", this.f32023g);
        m24489a(sb, "rotationX", this.f32025i);
        m24489a(sb, "rotationY", this.f32026j);
        m24489a(sb, "rotationZ", this.f32024h);
        m24489a(sb, "pivotX", this.f32027k);
        m24489a(sb, "pivotY", this.f32028l);
        m24489a(sb, "pathRotate", this.f32029m);
        m24489a(sb, "scaleX", this.f32030n);
        m24489a(sb, "scaleY", this.f32031o);
        m24489a(sb, "translationX", this.f32032p);
        m24489a(sb, "translationY", this.f32033q);
        m24489a(sb, "translationZ", this.f32034r);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f32017a);
        sb.append(":{\n");
        mo24479f(sb);
        sb.append("},\n");
        return sb.toString();
    }
}

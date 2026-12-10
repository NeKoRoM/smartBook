package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public class Transition {

    /* JADX INFO: renamed from: a */
    private OnSwipe f32170a;

    /* JADX INFO: renamed from: b */
    private String f32171b;

    /* JADX INFO: renamed from: c */
    private String f32172c;

    /* JADX INFO: renamed from: d */
    private String f32173d;

    /* JADX INFO: renamed from: e */
    private int f32174e;

    /* JADX INFO: renamed from: f */
    private float f32175f;

    /* JADX INFO: renamed from: g */
    private KeyFrames f32176g;

    public String toString() {
        String str = this.f32171b + ":{\nfrom:'" + this.f32173d + "',\nto:'" + this.f32172c + "',\n";
        if (this.f32174e != 400) {
            str = str + "duration:" + this.f32174e + ",\n";
        }
        if (this.f32175f != 0.0f) {
            str = str + "stagger:" + this.f32175f + ",\n";
        }
        if (this.f32170a != null) {
            str = str + this.f32170a.toString();
        }
        return (str + this.f32176g.toString()) + "},\n";
    }
}

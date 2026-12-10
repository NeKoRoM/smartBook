package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public class OnSwipe {

    /* JADX INFO: renamed from: a */
    private Drag f32116a;

    /* JADX INFO: renamed from: b */
    private Side f32117b;

    /* JADX INFO: renamed from: c */
    private String f32118c;

    /* JADX INFO: renamed from: d */
    private String f32119d;

    /* JADX INFO: renamed from: e */
    private TouchUp f32120e;

    /* JADX INFO: renamed from: f */
    private String f32121f;

    /* JADX INFO: renamed from: g */
    private float f32122g;

    /* JADX INFO: renamed from: h */
    private float f32123h;

    /* JADX INFO: renamed from: i */
    private float f32124i;

    /* JADX INFO: renamed from: j */
    private float f32125j;

    /* JADX INFO: renamed from: k */
    private float f32126k;

    /* JADX INFO: renamed from: l */
    private float f32127l;

    /* JADX INFO: renamed from: m */
    private float f32128m;

    /* JADX INFO: renamed from: n */
    private float f32129n;

    /* JADX INFO: renamed from: o */
    private Boundary f32130o;

    /* JADX INFO: renamed from: p */
    private Mode f32131p;

    /* JADX INFO: loaded from: classes8.dex */
    public enum Boundary {
        OVERSHOOT,
        BOUNCE_START,
        BOUNCE_END,
        BOUNCE_BOTH
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum Drag {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        START,
        END,
        CLOCKWISE,
        ANTICLOCKWISE
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum Mode {
        VELOCITY,
        SPRING
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum Side {
        TOP,
        LEFT,
        RIGHT,
        BOTTOM,
        MIDDLE,
        START,
        END
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum TouchUp {
        AUTOCOMPLETE,
        TO_START,
        NEVER_COMPLETE_END,
        TO_END,
        STOP,
        DECELERATE,
        DECELERATE_COMPLETE,
        NEVER_COMPLETE_START
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OnSwipe:{\n");
        if (this.f32118c != null) {
            sb.append("anchor:'");
            sb.append(this.f32118c);
            sb.append("',\n");
        }
        if (this.f32116a != null) {
            sb.append("direction:'");
            sb.append(this.f32116a.toString().toLowerCase());
            sb.append("',\n");
        }
        if (this.f32117b != null) {
            sb.append("side:'");
            sb.append(this.f32117b.toString().toLowerCase());
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32124i)) {
            sb.append("scale:'");
            sb.append(this.f32124i);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32125j)) {
            sb.append("threshold:'");
            sb.append(this.f32125j);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32122g)) {
            sb.append("maxVelocity:'");
            sb.append(this.f32122g);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32123h)) {
            sb.append("maxAccel:'");
            sb.append(this.f32123h);
            sb.append("',\n");
        }
        if (this.f32119d != null) {
            sb.append("limitBounds:'");
            sb.append(this.f32119d);
            sb.append("',\n");
        }
        if (this.f32131p != null) {
            sb.append("mode:'");
            sb.append(this.f32131p.toString().toLowerCase());
            sb.append("',\n");
        }
        if (this.f32120e != null) {
            sb.append("touchUp:'");
            sb.append(this.f32120e.toString().toLowerCase());
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32127l)) {
            sb.append("springMass:'");
            sb.append(this.f32127l);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32128m)) {
            sb.append("springStiffness:'");
            sb.append(this.f32128m);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32126k)) {
            sb.append("springDamping:'");
            sb.append(this.f32126k);
            sb.append("',\n");
        }
        if (!Float.isNaN(this.f32129n)) {
            sb.append("stopThreshold:'");
            sb.append(this.f32129n);
            sb.append("',\n");
        }
        if (this.f32130o != null) {
            sb.append("springBoundary:'");
            sb.append(this.f32130o);
            sb.append("',\n");
        }
        if (this.f32121f != null) {
            sb.append("around:'");
            sb.append(this.f32121f);
            sb.append("',\n");
        }
        sb.append("},\n");
        return sb.toString();
    }
}

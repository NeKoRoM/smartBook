package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes6.dex */
public class KeyPosition extends Keys {

    /* JADX INFO: renamed from: a */
    private String f32090a;

    /* JADX INFO: renamed from: b */
    private String f32091b;

    /* JADX INFO: renamed from: c */
    private int f32092c;

    /* JADX INFO: renamed from: d */
    private float f32093d;

    /* JADX INFO: renamed from: e */
    private float f32094e;

    /* JADX INFO: renamed from: f */
    private float f32095f;

    /* JADX INFO: renamed from: g */
    private float f32096g;

    /* JADX INFO: renamed from: h */
    private Type f32097h;

    /* JADX INFO: loaded from: classes3.dex */
    public enum Type {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPositions:{\n");
        m24490b(sb, "target", this.f32090a);
        sb.append("frame:");
        sb.append(this.f32092c);
        sb.append(",\n");
        if (this.f32097h != null) {
            sb.append("type:'");
            sb.append(this.f32097h);
            sb.append("',\n");
        }
        m24490b(sb, "easing", this.f32091b);
        m24489a(sb, "percentX", this.f32095f);
        m24489a(sb, "percentY", this.f32096g);
        m24489a(sb, "percentWidth", this.f32093d);
        m24489a(sb, "percentHeight", this.f32094e);
        sb.append("},\n");
        return sb.toString();
    }
}

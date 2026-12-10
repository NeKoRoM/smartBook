package androidx.constraintlayout.core.dsl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class KeyPositions extends Keys {

    /* JADX INFO: renamed from: a */
    private String[] f32102a;

    /* JADX INFO: renamed from: b */
    private String f32103b;

    /* JADX INFO: renamed from: c */
    private Type f32104c;

    /* JADX INFO: renamed from: d */
    private int[] f32105d;

    /* JADX INFO: renamed from: e */
    private float[] f32106e;

    /* JADX INFO: renamed from: f */
    private float[] f32107f;

    /* JADX INFO: renamed from: g */
    private float[] f32108g;

    /* JADX INFO: renamed from: h */
    private float[] f32109h;

    /* JADX INFO: loaded from: classes2.dex */
    public enum Type {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPositions:{\n");
        m24492d(sb, "target", this.f32102a);
        sb.append("frame:");
        sb.append(Arrays.toString(this.f32105d));
        sb.append(",\n");
        if (this.f32104c != null) {
            sb.append("type:'");
            sb.append(this.f32104c);
            sb.append("',\n");
        }
        m24490b(sb, "easing", this.f32103b);
        m24491c(sb, "percentX", this.f32108g);
        m24491c(sb, "percentX", this.f32109h);
        m24491c(sb, "percentWidth", this.f32106e);
        m24491c(sb, "percentHeight", this.f32107f);
        sb.append("},\n");
        return sb.toString();
    }
}

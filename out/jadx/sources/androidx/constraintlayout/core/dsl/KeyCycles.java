package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes12.dex */
public class KeyCycles extends KeyAttributes {

    /* JADX INFO: renamed from: s */
    private Wave f32078s;

    /* JADX INFO: renamed from: t */
    private float[] f32079t;

    /* JADX INFO: renamed from: u */
    private float[] f32080u;

    /* JADX INFO: renamed from: v */
    private float[] f32081v;

    /* JADX INFO: loaded from: classes14.dex */
    public enum Wave {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    @Override // androidx.constraintlayout.core.dsl.KeyAttributes
    /* JADX INFO: renamed from: f */
    protected void mo24482f(StringBuilder sb) {
        super.mo24482f(sb);
        if (this.f32078s != null) {
            sb.append("shape:'");
            sb.append(this.f32078s);
            sb.append("',\n");
        }
        m24491c(sb, "period", this.f32079t);
        m24491c(sb, "offset", this.f32080u);
        m24491c(sb, "phase", this.f32081v);
    }
}

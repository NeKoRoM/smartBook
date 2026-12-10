package androidx.constraintlayout.core.dsl;

/* JADX INFO: loaded from: classes14.dex */
public class KeyCycle extends KeyAttribute {

    /* JADX INFO: renamed from: s */
    private Wave f32067s;

    /* JADX INFO: renamed from: t */
    private float f32068t;

    /* JADX INFO: renamed from: u */
    private float f32069u;

    /* JADX INFO: renamed from: v */
    private float f32070v;

    /* JADX INFO: loaded from: classes.dex */
    public enum Wave {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    @Override // androidx.constraintlayout.core.dsl.KeyAttribute
    /* JADX INFO: renamed from: f */
    protected void mo24479f(StringBuilder sb) {
        super.mo24479f(sb);
        if (this.f32067s != null) {
            sb.append("shape:'");
            sb.append(this.f32067s);
            sb.append("',\n");
        }
        m24489a(sb, "period", this.f32068t);
        m24489a(sb, "offset", this.f32069u);
        m24489a(sb, "phase", this.f32070v);
    }
}

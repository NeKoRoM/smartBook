package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.Reference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Guideline;

/* JADX INFO: loaded from: classes13.dex */
public class GuidelineReference implements Facade, Reference {

    /* JADX INFO: renamed from: a */
    final State f32928a;

    /* JADX INFO: renamed from: b */
    private int f32929b;

    /* JADX INFO: renamed from: c */
    private Guideline f32930c;

    /* JADX INFO: renamed from: d */
    private int f32931d = -1;

    /* JADX INFO: renamed from: e */
    private int f32932e = -1;

    /* JADX INFO: renamed from: f */
    private float f32933f = 0.0f;

    /* JADX INFO: renamed from: g */
    private Object f32934g;

    public GuidelineReference(State state) {
        this.f32928a = state;
    }

    @Override // androidx.constraintlayout.core.state.helpers.Facade, androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: a */
    public ConstraintWidget mo24836a() {
        if (this.f32930c == null) {
            this.f32930c = new Guideline();
        }
        return this.f32930c;
    }

    @Override // androidx.constraintlayout.core.state.helpers.Facade, androidx.constraintlayout.core.state.Reference
    public void apply() {
        this.f32930c.m25430H1(this.f32929b);
        int i3 = this.f32931d;
        if (i3 != -1) {
            this.f32930c.m25427E1(i3);
            return;
        }
        int i4 = this.f32932e;
        if (i4 != -1) {
            this.f32930c.m25428F1(i4);
        } else {
            this.f32930c.m25429G1(this.f32933f);
        }
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: b */
    public void mo24838b(ConstraintWidget constraintWidget) {
        if (constraintWidget instanceof Guideline) {
            this.f32930c = (Guideline) constraintWidget;
        } else {
            this.f32930c = null;
        }
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: c */
    public void mo24840c(Object obj) {
        this.f32934g = obj;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    /* JADX INFO: renamed from: d */
    public Facade mo24842d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public GuidelineReference m25130e(Object obj) {
        this.f32931d = -1;
        this.f32932e = this.f32928a.mo24260e(obj);
        this.f32933f = 0.0f;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public GuidelineReference m25131f(float f3) {
        this.f32931d = -1;
        this.f32932e = -1;
        this.f32933f = f3;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m25132g(int i3) {
        this.f32929b = i3;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Object getKey() {
        return this.f32934g;
    }

    /* JADX INFO: renamed from: h */
    public GuidelineReference m25133h(Object obj) {
        this.f32931d = this.f32928a.mo24260e(obj);
        this.f32932e = -1;
        this.f32933f = 0.0f;
        return this;
    }
}

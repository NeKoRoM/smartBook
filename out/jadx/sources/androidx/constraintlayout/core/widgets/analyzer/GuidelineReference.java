package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Guideline;

/* JADX INFO: loaded from: classes7.dex */
class GuidelineReference extends WidgetRun {
    GuidelineReference(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f33058e.mo25477f();
        constraintWidget.f33060f.mo25477f();
        this.f33292f = ((Guideline) constraintWidget).m25432z1();
    }

    /* JADX INFO: renamed from: q */
    private void m25511q(DependencyNode dependencyNode) {
        this.f33294h.f33245k.add(dependencyNode);
        dependencyNode.f33246l.add(this.f33294h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        DependencyNode dependencyNode = this.f33294h;
        if (dependencyNode.f33237c && !dependencyNode.f33244j) {
            this.f33294h.mo25496d((int) ((((DependencyNode) dependencyNode.f33246l.get(0)).f33241g * ((Guideline) this.f33288b).m25425C1()) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: d */
    void mo25475d() {
        Guideline guideline = (Guideline) this.f33288b;
        int iM25423A1 = guideline.m25423A1();
        int iM25424B1 = guideline.m25424B1();
        guideline.m25425C1();
        if (guideline.m25432z1() == 1) {
            if (iM25423A1 != -1) {
                this.f33294h.f33246l.add(this.f33288b.f33055c0.f33058e.f33294h);
                this.f33288b.f33055c0.f33058e.f33294h.f33245k.add(this.f33294h);
                this.f33294h.f33240f = iM25423A1;
            } else if (iM25424B1 != -1) {
                this.f33294h.f33246l.add(this.f33288b.f33055c0.f33058e.f33295i);
                this.f33288b.f33055c0.f33058e.f33295i.f33245k.add(this.f33294h);
                this.f33294h.f33240f = -iM25424B1;
            } else {
                DependencyNode dependencyNode = this.f33294h;
                dependencyNode.f33236b = true;
                dependencyNode.f33246l.add(this.f33288b.f33055c0.f33058e.f33295i);
                this.f33288b.f33055c0.f33058e.f33295i.f33245k.add(this.f33294h);
            }
            m25511q(this.f33288b.f33058e.f33294h);
            m25511q(this.f33288b.f33058e.f33295i);
            return;
        }
        if (iM25423A1 != -1) {
            this.f33294h.f33246l.add(this.f33288b.f33055c0.f33060f.f33294h);
            this.f33288b.f33055c0.f33060f.f33294h.f33245k.add(this.f33294h);
            this.f33294h.f33240f = iM25423A1;
        } else if (iM25424B1 != -1) {
            this.f33294h.f33246l.add(this.f33288b.f33055c0.f33060f.f33295i);
            this.f33288b.f33055c0.f33060f.f33295i.f33245k.add(this.f33294h);
            this.f33294h.f33240f = -iM25424B1;
        } else {
            DependencyNode dependencyNode2 = this.f33294h;
            dependencyNode2.f33236b = true;
            dependencyNode2.f33246l.add(this.f33288b.f33055c0.f33060f.f33295i);
            this.f33288b.f33055c0.f33060f.f33295i.f33245k.add(this.f33294h);
        }
        m25511q(this.f33288b.f33060f.f33294h);
        m25511q(this.f33288b.f33060f.f33295i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: e */
    public void mo25476e() {
        if (((Guideline) this.f33288b).m25432z1() == 1) {
            this.f33288b.m25315t1(this.f33294h.f33241g);
        } else {
            this.f33288b.m25318u1(this.f33294h.f33241g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: f */
    void mo25477f() {
        this.f33294h.m25495c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: m */
    boolean mo25479m() {
        return false;
    }
}

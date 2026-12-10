package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
class HelperReferences extends WidgetRun {
    HelperReferences(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    /* JADX INFO: renamed from: q */
    private void m25512q(DependencyNode dependencyNode) {
        this.f33294h.f33245k.add(dependencyNode);
        dependencyNode.f33246l.add(this.f33294h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        Barrier barrier = (Barrier) this.f33288b;
        int iM25174C1 = barrier.m25174C1();
        Iterator it = this.f33294h.f33246l.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((DependencyNode) it.next()).f33241g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (iM25174C1 == 0 || iM25174C1 == 2) {
            this.f33294h.mo25496d(i4 + barrier.m25175D1());
        } else {
            this.f33294h.mo25496d(i3 + barrier.m25175D1());
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: d */
    void mo25475d() {
        ConstraintWidget constraintWidget = this.f33288b;
        if (constraintWidget instanceof Barrier) {
            this.f33294h.f33236b = true;
            Barrier barrier = (Barrier) constraintWidget;
            int iM25174C1 = barrier.m25174C1();
            boolean zM25173B1 = barrier.m25173B1();
            int i3 = 0;
            if (iM25174C1 == 0) {
                this.f33294h.f33239e = DependencyNode.Type.LEFT;
                while (i3 < barrier.f33192W0) {
                    ConstraintWidget constraintWidget2 = barrier.f33191V0[i3];
                    if (zM25173B1 || constraintWidget2.m25265Z() != 8) {
                        DependencyNode dependencyNode = constraintWidget2.f33058e.f33294h;
                        dependencyNode.f33245k.add(this.f33294h);
                        this.f33294h.f33246l.add(dependencyNode);
                    }
                    i3++;
                }
                m25512q(this.f33288b.f33058e.f33294h);
                m25512q(this.f33288b.f33058e.f33295i);
                return;
            }
            if (iM25174C1 == 1) {
                this.f33294h.f33239e = DependencyNode.Type.RIGHT;
                while (i3 < barrier.f33192W0) {
                    ConstraintWidget constraintWidget3 = barrier.f33191V0[i3];
                    if (zM25173B1 || constraintWidget3.m25265Z() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget3.f33058e.f33295i;
                        dependencyNode2.f33245k.add(this.f33294h);
                        this.f33294h.f33246l.add(dependencyNode2);
                    }
                    i3++;
                }
                m25512q(this.f33288b.f33058e.f33294h);
                m25512q(this.f33288b.f33058e.f33295i);
                return;
            }
            if (iM25174C1 == 2) {
                this.f33294h.f33239e = DependencyNode.Type.TOP;
                while (i3 < barrier.f33192W0) {
                    ConstraintWidget constraintWidget4 = barrier.f33191V0[i3];
                    if (zM25173B1 || constraintWidget4.m25265Z() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget4.f33060f.f33294h;
                        dependencyNode3.f33245k.add(this.f33294h);
                        this.f33294h.f33246l.add(dependencyNode3);
                    }
                    i3++;
                }
                m25512q(this.f33288b.f33060f.f33294h);
                m25512q(this.f33288b.f33060f.f33295i);
                return;
            }
            if (iM25174C1 != 3) {
                return;
            }
            this.f33294h.f33239e = DependencyNode.Type.BOTTOM;
            while (i3 < barrier.f33192W0) {
                ConstraintWidget constraintWidget5 = barrier.f33191V0[i3];
                if (zM25173B1 || constraintWidget5.m25265Z() != 8) {
                    DependencyNode dependencyNode4 = constraintWidget5.f33060f.f33295i;
                    dependencyNode4.f33245k.add(this.f33294h);
                    this.f33294h.f33246l.add(dependencyNode4);
                }
                i3++;
            }
            m25512q(this.f33288b.f33060f.f33294h);
            m25512q(this.f33288b.f33060f.f33295i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: e */
    public void mo25476e() {
        ConstraintWidget constraintWidget = this.f33288b;
        if (constraintWidget instanceof Barrier) {
            int iM25174C1 = ((Barrier) constraintWidget).m25174C1();
            if (iM25174C1 == 0 || iM25174C1 == 1) {
                this.f33288b.m25315t1(this.f33294h.f33241g);
            } else {
                this.f33288b.m25318u1(this.f33294h.f33241g);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: f */
    void mo25477f() {
        this.f33289c = null;
        this.f33294h.m25495c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: m */
    boolean mo25479m() {
        return false;
    }
}

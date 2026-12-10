package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes5.dex */
class DimensionDependency extends DependencyNode {

    /* JADX INFO: renamed from: m */
    public int f33256m;

    DimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof HorizontalWidgetRun) {
            this.f33239e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f33239e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    /* JADX INFO: renamed from: d */
    public void mo25496d(int i3) {
        if (this.f33244j) {
            return;
        }
        this.f33244j = true;
        this.f33241g = i3;
        for (Dependency dependency : this.f33245k) {
            dependency.mo25474a(dependency);
        }
    }
}

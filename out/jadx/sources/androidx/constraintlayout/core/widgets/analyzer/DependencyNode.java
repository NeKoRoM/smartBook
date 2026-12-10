package androidx.constraintlayout.core.widgets.analyzer;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DependencyNode implements Dependency {

    /* JADX INFO: renamed from: d */
    WidgetRun f33238d;

    /* JADX INFO: renamed from: f */
    int f33240f;

    /* JADX INFO: renamed from: g */
    public int f33241g;

    /* JADX INFO: renamed from: a */
    public Dependency f33235a = null;

    /* JADX INFO: renamed from: b */
    public boolean f33236b = false;

    /* JADX INFO: renamed from: c */
    public boolean f33237c = false;

    /* JADX INFO: renamed from: e */
    Type f33239e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h */
    int f33242h = 1;

    /* JADX INFO: renamed from: i */
    DimensionDependency f33243i = null;

    /* JADX INFO: renamed from: j */
    public boolean f33244j = false;

    /* JADX INFO: renamed from: k */
    List f33245k = new ArrayList();

    /* JADX INFO: renamed from: l */
    List f33246l = new ArrayList();

    /* JADX INFO: loaded from: classes7.dex */
    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f33238d = widgetRun;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        Iterator it = this.f33246l.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f33244j) {
                return;
            }
        }
        this.f33237c = true;
        Dependency dependency2 = this.f33235a;
        if (dependency2 != null) {
            dependency2.mo25474a(this);
        }
        if (this.f33236b) {
            this.f33238d.mo25474a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i3 = 0;
        for (DependencyNode dependencyNode2 : this.f33246l) {
            if (!(dependencyNode2 instanceof DimensionDependency)) {
                i3++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i3 == 1 && dependencyNode.f33244j) {
            DimensionDependency dimensionDependency = this.f33243i;
            if (dimensionDependency != null) {
                if (!dimensionDependency.f33244j) {
                    return;
                } else {
                    this.f33240f = this.f33242h * dimensionDependency.f33241g;
                }
            }
            mo25496d(dependencyNode.f33241g + this.f33240f);
        }
        Dependency dependency3 = this.f33235a;
        if (dependency3 != null) {
            dependency3.mo25474a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25494b(Dependency dependency) {
        this.f33245k.add(dependency);
        if (this.f33244j) {
            dependency.mo25474a(dependency);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25495c() {
        this.f33246l.clear();
        this.f33245k.clear();
        this.f33244j = false;
        this.f33241g = 0;
        this.f33237c = false;
        this.f33236b = false;
    }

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

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f33238d.f33288b.m25319v());
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(this.f33239e);
        sb.append("(");
        sb.append(this.f33244j ? Integer.valueOf(this.f33241g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f33246l.size());
        sb.append(":d=");
        sb.append(this.f33245k.size());
        sb.append(">");
        return sb.toString();
    }
}

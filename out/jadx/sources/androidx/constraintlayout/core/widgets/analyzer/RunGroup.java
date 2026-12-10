package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class RunGroup {

    /* JADX INFO: renamed from: h */
    public static int f33262h;

    /* JADX INFO: renamed from: c */
    WidgetRun f33265c;

    /* JADX INFO: renamed from: d */
    WidgetRun f33266d;

    /* JADX INFO: renamed from: f */
    int f33268f;

    /* JADX INFO: renamed from: g */
    int f33269g;

    /* JADX INFO: renamed from: a */
    public int f33263a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f33264b = false;

    /* JADX INFO: renamed from: e */
    ArrayList f33267e = new ArrayList();

    RunGroup(WidgetRun widgetRun, int i3) {
        this.f33265c = null;
        this.f33266d = null;
        int i4 = f33262h;
        this.f33268f = i4;
        f33262h = i4 + 1;
        this.f33265c = widgetRun;
        this.f33266d = widgetRun;
        this.f33269g = i3;
    }

    /* JADX INFO: renamed from: c */
    private long m25515c(DependencyNode dependencyNode, long j3) {
        WidgetRun widgetRun = dependencyNode.f33238d;
        if (widgetRun instanceof HelperReferences) {
            return j3;
        }
        int size = dependencyNode.f33245k.size();
        long jMin = j3;
        for (int i3 = 0; i3 < size; i3++) {
            Dependency dependency = (Dependency) dependencyNode.f33245k.get(i3);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f33238d != widgetRun) {
                    jMin = Math.min(jMin, m25515c(dependencyNode2, ((long) dependencyNode2.f33240f) + j3));
                }
            }
        }
        if (dependencyNode != widgetRun.f33295i) {
            return jMin;
        }
        long jMo25478j = j3 - widgetRun.mo25478j();
        return Math.min(Math.min(jMin, m25515c(widgetRun.f33294h, jMo25478j)), jMo25478j - ((long) widgetRun.f33294h.f33240f));
    }

    /* JADX INFO: renamed from: d */
    private long m25516d(DependencyNode dependencyNode, long j3) {
        WidgetRun widgetRun = dependencyNode.f33238d;
        if (widgetRun instanceof HelperReferences) {
            return j3;
        }
        int size = dependencyNode.f33245k.size();
        long jMax = j3;
        for (int i3 = 0; i3 < size; i3++) {
            Dependency dependency = (Dependency) dependencyNode.f33245k.get(i3);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f33238d != widgetRun) {
                    jMax = Math.max(jMax, m25516d(dependencyNode2, ((long) dependencyNode2.f33240f) + j3));
                }
            }
        }
        if (dependencyNode != widgetRun.f33294h) {
            return jMax;
        }
        long jMo25478j = j3 + widgetRun.mo25478j();
        return Math.max(Math.max(jMax, m25516d(widgetRun.f33295i, jMo25478j)), jMo25478j - ((long) widgetRun.f33295i.f33240f));
    }

    /* JADX INFO: renamed from: a */
    public void m25517a(WidgetRun widgetRun) {
        this.f33267e.add(widgetRun);
        this.f33266d = widgetRun;
    }

    /* JADX INFO: renamed from: b */
    public long m25518b(ConstraintWidgetContainer constraintWidgetContainer, int i3) {
        long jMo25478j;
        int i4;
        WidgetRun widgetRun = this.f33265c;
        if (widgetRun instanceof ChainRun) {
            if (((ChainRun) widgetRun).f33292f != i3) {
                return 0L;
            }
        } else if (i3 == 0) {
            if (!(widgetRun instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i3 == 0 ? constraintWidgetContainer.f33058e : constraintWidgetContainer.f33060f).f33294h;
        DependencyNode dependencyNode2 = (i3 == 0 ? constraintWidgetContainer.f33058e : constraintWidgetContainer.f33060f).f33295i;
        boolean zContains = widgetRun.f33294h.f33246l.contains(dependencyNode);
        boolean zContains2 = this.f33265c.f33295i.f33246l.contains(dependencyNode2);
        long jMo25478j2 = this.f33265c.mo25478j();
        if (zContains && zContains2) {
            long jM25516d = m25516d(this.f33265c.f33294h, 0L);
            long jM25515c = m25515c(this.f33265c.f33295i, 0L);
            long j3 = jM25516d - jMo25478j2;
            WidgetRun widgetRun2 = this.f33265c;
            int i5 = widgetRun2.f33295i.f33240f;
            if (j3 >= (-i5)) {
                j3 += (long) i5;
            }
            int i6 = widgetRun2.f33294h.f33240f;
            long j4 = ((-jM25515c) - jMo25478j2) - ((long) i6);
            if (j4 >= i6) {
                j4 -= (long) i6;
            }
            float fM25311s = widgetRun2.f33288b.m25311s(i3);
            float f3 = fM25311s > 0.0f ? (long) ((j4 / fM25311s) + (j3 / (1.0f - fM25311s))) : 0L;
            long j5 = ((long) ((f3 * fM25311s) + 0.5f)) + jMo25478j2 + ((long) ((f3 * (1.0f - fM25311s)) + 0.5f));
            WidgetRun widgetRun3 = this.f33265c;
            jMo25478j = ((long) widgetRun3.f33294h.f33240f) + j5;
            i4 = widgetRun3.f33295i.f33240f;
        } else {
            if (zContains) {
                DependencyNode dependencyNode3 = this.f33265c.f33294h;
                return Math.max(m25516d(dependencyNode3, dependencyNode3.f33240f), ((long) this.f33265c.f33294h.f33240f) + jMo25478j2);
            }
            if (zContains2) {
                DependencyNode dependencyNode4 = this.f33265c.f33295i;
                return Math.max(-m25515c(dependencyNode4, dependencyNode4.f33240f), ((long) (-this.f33265c.f33295i.f33240f)) + jMo25478j2);
            }
            WidgetRun widgetRun4 = this.f33265c;
            jMo25478j = ((long) widgetRun4.f33294h.f33240f) + widgetRun4.mo25478j();
            i4 = this.f33265c.f33295i.f33240f;
        }
        return jMo25478j - ((long) i4);
    }
}

package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes5.dex */
public abstract class WidgetRun implements Dependency {

    /* JADX INFO: renamed from: a */
    public int f33287a;

    /* JADX INFO: renamed from: b */
    ConstraintWidget f33288b;

    /* JADX INFO: renamed from: c */
    RunGroup f33289c;

    /* JADX INFO: renamed from: d */
    protected ConstraintWidget.DimensionBehaviour f33290d;

    /* JADX INFO: renamed from: e */
    DimensionDependency f33291e = new DimensionDependency(this);

    /* JADX INFO: renamed from: f */
    public int f33292f = 0;

    /* JADX INFO: renamed from: g */
    boolean f33293g = false;

    /* JADX INFO: renamed from: h */
    public DependencyNode f33294h = new DependencyNode(this);

    /* JADX INFO: renamed from: i */
    public DependencyNode f33295i = new DependencyNode(this);

    /* JADX INFO: renamed from: j */
    protected RunType f33296j = RunType.NONE;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C19121 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33297a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f33297a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33297a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33297a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33297a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33297a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f33288b = constraintWidget;
    }

    /* JADX INFO: renamed from: l */
    private void m25530l(int i3, int i4) {
        int i5 = this.f33287a;
        if (i5 == 0) {
            this.f33291e.mo25496d(m25533g(i4, i3));
            return;
        }
        if (i5 == 1) {
            this.f33291e.mo25496d(Math.min(m25533g(this.f33291e.f33256m, i3), i4));
            return;
        }
        if (i5 == 2) {
            ConstraintWidget constraintWidgetM25243N = this.f33288b.m25243N();
            if (constraintWidgetM25243N != null) {
                DimensionDependency dimensionDependency = (i3 == 0 ? constraintWidgetM25243N.f33058e : constraintWidgetM25243N.f33060f).f33291e;
                if (dimensionDependency.f33244j) {
                    this.f33291e.mo25496d(m25533g((int) ((dimensionDependency.f33241g * (i3 == 0 ? this.f33288b.f33006B : this.f33288b.f33012E)) + 0.5f), i3));
                    return;
                }
                return;
            }
            return;
        }
        if (i5 != 3) {
            return;
        }
        ConstraintWidget constraintWidget = this.f33288b;
        WidgetRun widgetRun = constraintWidget.f33058e;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f33290d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f33287a == 3) {
            VerticalWidgetRun verticalWidgetRun = constraintWidget.f33060f;
            if (verticalWidgetRun.f33290d == dimensionBehaviour2 && verticalWidgetRun.f33287a == 3) {
                return;
            }
        }
        if (i3 == 0) {
            widgetRun = constraintWidget.f33060f;
        }
        if (widgetRun.f33291e.f33244j) {
            float fM25325x = constraintWidget.m25325x();
            this.f33291e.mo25496d(i3 == 1 ? (int) ((widgetRun.f33291e.f33241g / fM25325x) + 0.5f) : (int) ((fM25325x * widgetRun.f33291e.f33241g) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
    }

    /* JADX INFO: renamed from: b */
    protected final void m25531b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i3) {
        dependencyNode.f33246l.add(dependencyNode2);
        dependencyNode.f33240f = i3;
        dependencyNode2.f33245k.add(dependencyNode);
    }

    /* JADX INFO: renamed from: c */
    protected final void m25532c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i3, DimensionDependency dimensionDependency) {
        dependencyNode.f33246l.add(dependencyNode2);
        dependencyNode.f33246l.add(this.f33291e);
        dependencyNode.f33242h = i3;
        dependencyNode.f33243i = dimensionDependency;
        dependencyNode2.f33245k.add(dependencyNode);
        dimensionDependency.f33245k.add(dependencyNode);
    }

    /* JADX INFO: renamed from: d */
    abstract void mo25475d();

    /* JADX INFO: renamed from: e */
    abstract void mo25476e();

    /* JADX INFO: renamed from: f */
    abstract void mo25477f();

    /* JADX INFO: renamed from: g */
    protected final int m25533g(int i3, int i4) {
        int iMax;
        if (i4 == 0) {
            ConstraintWidget constraintWidget = this.f33288b;
            int i5 = constraintWidget.f33004A;
            iMax = Math.max(constraintWidget.f33100z, i3);
            if (i5 > 0) {
                iMax = Math.min(i5, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f33288b;
            int i6 = constraintWidget2.f33010D;
            iMax = Math.max(constraintWidget2.f33008C, i3);
            if (i6 > 0) {
                iMax = Math.min(i6, i3);
            }
            if (iMax == i3) {
                return i3;
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: h */
    protected final DependencyNode m25534h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f32987d;
        int i3 = C19121.f33297a[constraintAnchor2.f32988e.ordinal()];
        if (i3 == 1) {
            return constraintWidget.f33058e.f33294h;
        }
        if (i3 == 2) {
            return constraintWidget.f33058e.f33295i;
        }
        if (i3 == 3) {
            return constraintWidget.f33060f.f33294h;
        }
        if (i3 == 4) {
            return constraintWidget.f33060f.f33270k;
        }
        if (i3 != 5) {
            return null;
        }
        return constraintWidget.f33060f.f33295i;
    }

    /* JADX INFO: renamed from: i */
    protected final DependencyNode m25535i(ConstraintAnchor constraintAnchor, int i3) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f32987d;
        WidgetRun widgetRun = i3 == 0 ? constraintWidget.f33058e : constraintWidget.f33060f;
        int i4 = C19121.f33297a[constraintAnchor2.f32988e.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f33295i;
        }
        return widgetRun.f33294h;
    }

    /* JADX INFO: renamed from: j */
    public long mo25478j() {
        DimensionDependency dimensionDependency = this.f33291e;
        if (dimensionDependency.f33244j) {
            return dimensionDependency.f33241g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public boolean m25536k() {
        return this.f33293g;
    }

    /* JADX INFO: renamed from: m */
    abstract boolean mo25479m();

    /* JADX INFO: renamed from: n */
    protected void m25537n(Dependency dependency, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i3) {
        DependencyNode dependencyNodeM25534h = m25534h(constraintAnchor);
        DependencyNode dependencyNodeM25534h2 = m25534h(constraintAnchor2);
        if (dependencyNodeM25534h.f33244j && dependencyNodeM25534h2.f33244j) {
            int iM25195f = dependencyNodeM25534h.f33241g + constraintAnchor.m25195f();
            int iM25195f2 = dependencyNodeM25534h2.f33241g - constraintAnchor2.m25195f();
            int i4 = iM25195f2 - iM25195f;
            if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m25530l(i3, i4);
            }
            DimensionDependency dimensionDependency = this.f33291e;
            if (dimensionDependency.f33244j) {
                if (dimensionDependency.f33241g == i4) {
                    this.f33294h.mo25496d(iM25195f);
                    this.f33295i.mo25496d(iM25195f2);
                    return;
                }
                float fM25221A = i3 == 0 ? this.f33288b.m25221A() : this.f33288b.m25257V();
                if (dependencyNodeM25534h == dependencyNodeM25534h2) {
                    iM25195f = dependencyNodeM25534h.f33241g;
                    iM25195f2 = dependencyNodeM25534h2.f33241g;
                    fM25221A = 0.5f;
                }
                this.f33294h.mo25496d((int) (iM25195f + 0.5f + (((iM25195f2 - iM25195f) - this.f33291e.f33241g) * fM25221A)));
                this.f33295i.mo25496d(this.f33294h.f33241g + this.f33291e.f33241g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    protected void m25538o(Dependency dependency) {
    }

    /* JADX INFO: renamed from: p */
    protected void m25539p(Dependency dependency) {
    }
}

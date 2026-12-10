package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: classes3.dex */
public class VerticalWidgetRun extends WidgetRun {

    /* JADX INFO: renamed from: k */
    public DependencyNode f33270k;

    /* JADX INFO: renamed from: l */
    DimensionDependency f33271l;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun$1 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C19111 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33272a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f33272a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33272a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33272a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f33270k = dependencyNode;
        this.f33271l = null;
        this.f33294h.f33239e = DependencyNode.Type.TOP;
        this.f33295i.f33239e = DependencyNode.Type.BOTTOM;
        dependencyNode.f33239e = DependencyNode.Type.BASELINE;
        this.f33292f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        float f3;
        float fM25325x;
        float fM25325x2;
        int i3;
        int i4 = C19111.f33272a[this.f33296j.ordinal()];
        if (i4 == 1) {
            m25539p(dependency);
        } else if (i4 == 2) {
            m25538o(dependency);
        } else if (i4 == 3) {
            ConstraintWidget constraintWidget = this.f33288b;
            m25537n(dependency, constraintWidget.f33038R, constraintWidget.f33042T, 1);
            return;
        }
        DimensionDependency dimensionDependency = this.f33291e;
        if (dimensionDependency.f33237c && !dimensionDependency.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f33288b;
            int i5 = constraintWidget2.f33096x;
            if (i5 == 2) {
                ConstraintWidget constraintWidgetM25243N = constraintWidget2.m25243N();
                if (constraintWidgetM25243N != null) {
                    DimensionDependency dimensionDependency2 = constraintWidgetM25243N.f33060f.f33291e;
                    if (dimensionDependency2.f33244j) {
                        this.f33291e.mo25496d((int) ((dimensionDependency2.f33241g * this.f33288b.f33012E) + 0.5f));
                    }
                }
            } else if (i5 == 3 && constraintWidget2.f33058e.f33291e.f33244j) {
                int iM25328y = constraintWidget2.m25328y();
                if (iM25328y != -1) {
                    if (iM25328y == 0) {
                        ConstraintWidget constraintWidget3 = this.f33288b;
                        fM25325x2 = constraintWidget3.f33058e.f33291e.f33241g * constraintWidget3.m25325x();
                        i3 = (int) (fM25325x2 + 0.5f);
                    } else if (iM25328y != 1) {
                        i3 = 0;
                    } else {
                        ConstraintWidget constraintWidget4 = this.f33288b;
                        f3 = constraintWidget4.f33058e.f33291e.f33241g;
                        fM25325x = constraintWidget4.m25325x();
                    }
                    this.f33291e.mo25496d(i3);
                } else {
                    ConstraintWidget constraintWidget5 = this.f33288b;
                    f3 = constraintWidget5.f33058e.f33291e.f33241g;
                    fM25325x = constraintWidget5.m25325x();
                }
                fM25325x2 = f3 / fM25325x;
                i3 = (int) (fM25325x2 + 0.5f);
                this.f33291e.mo25496d(i3);
            }
        }
        DependencyNode dependencyNode = this.f33294h;
        if (dependencyNode.f33237c) {
            DependencyNode dependencyNode2 = this.f33295i;
            if (dependencyNode2.f33237c) {
                if (dependencyNode.f33244j && dependencyNode2.f33244j && this.f33291e.f33244j) {
                    return;
                }
                if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f33288b;
                    if (constraintWidget6.f33094w == 0 && !constraintWidget6.m25301o0()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f33294h.f33246l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f33295i.f33246l.get(0);
                        int i6 = dependencyNode3.f33241g;
                        DependencyNode dependencyNode5 = this.f33294h;
                        int i7 = i6 + dependencyNode5.f33240f;
                        int i8 = dependencyNode4.f33241g + this.f33295i.f33240f;
                        dependencyNode5.mo25496d(i7);
                        this.f33295i.mo25496d(i8);
                        this.f33291e.mo25496d(i8 - i7);
                        return;
                    }
                }
                if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f33287a == 1 && this.f33294h.f33246l.size() > 0 && this.f33295i.f33246l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f33294h.f33246l.get(0);
                    int i9 = (((DependencyNode) this.f33295i.f33246l.get(0)).f33241g + this.f33295i.f33240f) - (dependencyNode6.f33241g + this.f33294h.f33240f);
                    DimensionDependency dimensionDependency3 = this.f33291e;
                    int i10 = dimensionDependency3.f33256m;
                    if (i9 < i10) {
                        dimensionDependency3.mo25496d(i9);
                    } else {
                        dimensionDependency3.mo25496d(i10);
                    }
                }
                if (this.f33291e.f33244j && this.f33294h.f33246l.size() > 0 && this.f33295i.f33246l.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f33294h.f33246l.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f33295i.f33246l.get(0);
                    int i11 = dependencyNode7.f33241g + this.f33294h.f33240f;
                    int i12 = dependencyNode8.f33241g + this.f33295i.f33240f;
                    float fM25257V = this.f33288b.m25257V();
                    if (dependencyNode7 == dependencyNode8) {
                        i11 = dependencyNode7.f33241g;
                        i12 = dependencyNode8.f33241g;
                        fM25257V = 0.5f;
                    }
                    this.f33294h.mo25496d((int) (i11 + 0.5f + (((i12 - i11) - this.f33291e.f33241g) * fM25257V)));
                    this.f33295i.mo25496d(this.f33294h.f33241g + this.f33291e.f33241g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: d */
    void mo25475d() {
        ConstraintWidget constraintWidgetM25243N;
        ConstraintWidget constraintWidgetM25243N2;
        ConstraintWidget constraintWidget = this.f33288b;
        if (constraintWidget.f33050a) {
            this.f33291e.mo25496d(constraintWidget.m25330z());
        }
        if (!this.f33291e.f33244j) {
            this.f33290d = this.f33288b.m25261X();
            if (this.f33288b.m25273d0()) {
                this.f33271l = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f33290d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM25243N2 = this.f33288b.m25243N()) != null && constraintWidgetM25243N2.m25261X() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iM25330z = (constraintWidgetM25243N2.m25330z() - this.f33288b.f33038R.m25195f()) - this.f33288b.f33042T.m25195f();
                    m25531b(this.f33294h, constraintWidgetM25243N2.f33060f.f33294h, this.f33288b.f33038R.m25195f());
                    m25531b(this.f33295i, constraintWidgetM25243N2.f33060f.f33295i, -this.f33288b.f33042T.m25195f());
                    this.f33291e.mo25496d(iM25330z);
                    return;
                }
                if (this.f33290d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f33291e.mo25496d(this.f33288b.m25330z());
                }
            }
        } else if (this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM25243N = this.f33288b.m25243N()) != null && constraintWidgetM25243N.m25261X() == ConstraintWidget.DimensionBehaviour.FIXED) {
            m25531b(this.f33294h, constraintWidgetM25243N.f33060f.f33294h, this.f33288b.f33038R.m25195f());
            m25531b(this.f33295i, constraintWidgetM25243N.f33060f.f33295i, -this.f33288b.f33042T.m25195f());
            return;
        }
        DimensionDependency dimensionDependency = this.f33291e;
        boolean z2 = dimensionDependency.f33244j;
        if (z2) {
            ConstraintWidget constraintWidget2 = this.f33288b;
            if (constraintWidget2.f33050a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f33048Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f32989f != null) {
                    if (constraintWidget2.m25301o0()) {
                        this.f33294h.f33240f = this.f33288b.f33048Y[2].m25195f();
                        this.f33295i.f33240f = -this.f33288b.f33048Y[3].m25195f();
                    } else {
                        DependencyNode dependencyNodeM25534h = m25534h(this.f33288b.f33048Y[2]);
                        if (dependencyNodeM25534h != null) {
                            m25531b(this.f33294h, dependencyNodeM25534h, this.f33288b.f33048Y[2].m25195f());
                        }
                        DependencyNode dependencyNodeM25534h2 = m25534h(this.f33288b.f33048Y[3]);
                        if (dependencyNodeM25534h2 != null) {
                            m25531b(this.f33295i, dependencyNodeM25534h2, -this.f33288b.f33048Y[3].m25195f());
                        }
                        this.f33294h.f33236b = true;
                        this.f33295i.f33236b = true;
                    }
                    if (this.f33288b.m25273d0()) {
                        m25531b(this.f33270k, this.f33294h, this.f33288b.m25309r());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM25534h3 = m25534h(constraintAnchor);
                    if (dependencyNodeM25534h3 != null) {
                        m25531b(this.f33294h, dependencyNodeM25534h3, this.f33288b.f33048Y[2].m25195f());
                        m25531b(this.f33295i, this.f33294h, this.f33291e.f33241g);
                        if (this.f33288b.m25273d0()) {
                            m25531b(this.f33270k, this.f33294h, this.f33288b.m25309r());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f32989f != null) {
                    DependencyNode dependencyNodeM25534h4 = m25534h(constraintAnchor3);
                    if (dependencyNodeM25534h4 != null) {
                        m25531b(this.f33295i, dependencyNodeM25534h4, -this.f33288b.f33048Y[3].m25195f());
                        m25531b(this.f33294h, this.f33295i, -this.f33291e.f33241g);
                    }
                    if (this.f33288b.m25273d0()) {
                        m25531b(this.f33270k, this.f33294h, this.f33288b.m25309r());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f32989f != null) {
                    DependencyNode dependencyNodeM25534h5 = m25534h(constraintAnchor4);
                    if (dependencyNodeM25534h5 != null) {
                        m25531b(this.f33270k, dependencyNodeM25534h5, 0);
                        m25531b(this.f33294h, this.f33270k, -this.f33288b.m25309r());
                        m25531b(this.f33295i, this.f33294h, this.f33291e.f33241g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.m25243N() == null || this.f33288b.mo25306q(ConstraintAnchor.Type.CENTER).f32989f != null) {
                    return;
                }
                m25531b(this.f33294h, this.f33288b.m25243N().f33060f.f33294h, this.f33288b.m25271c0());
                m25531b(this.f33295i, this.f33294h, this.f33291e.f33241g);
                if (this.f33288b.m25273d0()) {
                    m25531b(this.f33270k, this.f33294h, this.f33288b.m25309r());
                    return;
                }
                return;
            }
        }
        if (z2 || this.f33290d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            dimensionDependency.m25494b(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f33288b;
            int i3 = constraintWidget3.f33096x;
            if (i3 == 2) {
                ConstraintWidget constraintWidgetM25243N3 = constraintWidget3.m25243N();
                if (constraintWidgetM25243N3 != null) {
                    DimensionDependency dimensionDependency2 = constraintWidgetM25243N3.f33060f.f33291e;
                    this.f33291e.f33246l.add(dimensionDependency2);
                    dimensionDependency2.f33245k.add(this.f33291e);
                    DimensionDependency dimensionDependency3 = this.f33291e;
                    dimensionDependency3.f33236b = true;
                    dimensionDependency3.f33245k.add(this.f33294h);
                    this.f33291e.f33245k.add(this.f33295i);
                }
            } else if (i3 == 3 && !constraintWidget3.m25301o0()) {
                ConstraintWidget constraintWidget4 = this.f33288b;
                if (constraintWidget4.f33094w != 3) {
                    DimensionDependency dimensionDependency4 = constraintWidget4.f33058e.f33291e;
                    this.f33291e.f33246l.add(dimensionDependency4);
                    dimensionDependency4.f33245k.add(this.f33291e);
                    DimensionDependency dimensionDependency5 = this.f33291e;
                    dimensionDependency5.f33236b = true;
                    dimensionDependency5.f33245k.add(this.f33294h);
                    this.f33291e.f33245k.add(this.f33295i);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f33288b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.f33048Y;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f32989f;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f32989f != null) {
            if (constraintWidget5.m25301o0()) {
                this.f33294h.f33240f = this.f33288b.f33048Y[2].m25195f();
                this.f33295i.f33240f = -this.f33288b.f33048Y[3].m25195f();
            } else {
                DependencyNode dependencyNodeM25534h6 = m25534h(this.f33288b.f33048Y[2]);
                DependencyNode dependencyNodeM25534h7 = m25534h(this.f33288b.f33048Y[3]);
                if (dependencyNodeM25534h6 != null) {
                    dependencyNodeM25534h6.m25494b(this);
                }
                if (dependencyNodeM25534h7 != null) {
                    dependencyNodeM25534h7.m25494b(this);
                }
                this.f33296j = WidgetRun.RunType.CENTER;
            }
            if (this.f33288b.m25273d0()) {
                m25532c(this.f33270k, this.f33294h, 1, this.f33271l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeM25534h8 = m25534h(constraintAnchor5);
            if (dependencyNodeM25534h8 != null) {
                m25531b(this.f33294h, dependencyNodeM25534h8, this.f33288b.f33048Y[2].m25195f());
                m25532c(this.f33295i, this.f33294h, 1, this.f33291e);
                if (this.f33288b.m25273d0()) {
                    m25532c(this.f33270k, this.f33294h, 1, this.f33271l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f33290d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f33288b.m25325x() > 0.0f) {
                    HorizontalWidgetRun horizontalWidgetRun = this.f33288b.f33058e;
                    if (horizontalWidgetRun.f33290d == dimensionBehaviour3) {
                        horizontalWidgetRun.f33291e.f33245k.add(this.f33291e);
                        this.f33291e.f33246l.add(this.f33288b.f33058e.f33291e);
                        this.f33291e.f33235a = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f32989f != null) {
                DependencyNode dependencyNodeM25534h9 = m25534h(constraintAnchor7);
                if (dependencyNodeM25534h9 != null) {
                    m25531b(this.f33295i, dependencyNodeM25534h9, -this.f33288b.f33048Y[3].m25195f());
                    m25532c(this.f33294h, this.f33295i, -1, this.f33291e);
                    if (this.f33288b.m25273d0()) {
                        m25532c(this.f33270k, this.f33294h, 1, this.f33271l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f32989f != null) {
                    DependencyNode dependencyNodeM25534h10 = m25534h(constraintAnchor8);
                    if (dependencyNodeM25534h10 != null) {
                        m25531b(this.f33270k, dependencyNodeM25534h10, 0);
                        m25532c(this.f33294h, this.f33270k, -1, this.f33271l);
                        m25532c(this.f33295i, this.f33294h, 1, this.f33291e);
                    }
                } else if (!(constraintWidget5 instanceof Helper) && constraintWidget5.m25243N() != null) {
                    m25531b(this.f33294h, this.f33288b.m25243N().f33060f.f33294h, this.f33288b.m25271c0());
                    m25532c(this.f33295i, this.f33294h, 1, this.f33291e);
                    if (this.f33288b.m25273d0()) {
                        m25532c(this.f33270k, this.f33294h, 1, this.f33271l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f33290d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f33288b.m25325x() > 0.0f) {
                        HorizontalWidgetRun horizontalWidgetRun2 = this.f33288b.f33058e;
                        if (horizontalWidgetRun2.f33290d == dimensionBehaviour5) {
                            horizontalWidgetRun2.f33291e.f33245k.add(this.f33291e);
                            this.f33291e.f33246l.add(this.f33288b.f33058e.f33291e);
                            this.f33291e.f33235a = this;
                        }
                    }
                }
            }
        }
        if (this.f33291e.f33246l.size() == 0) {
            this.f33291e.f33237c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: e */
    public void mo25476e() {
        DependencyNode dependencyNode = this.f33294h;
        if (dependencyNode.f33244j) {
            this.f33288b.m25318u1(dependencyNode.f33241g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: f */
    void mo25477f() {
        this.f33289c = null;
        this.f33294h.m25495c();
        this.f33295i.m25495c();
        this.f33270k.m25495c();
        this.f33291e.m25495c();
        this.f33293g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: m */
    boolean mo25479m() {
        return this.f33290d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f33288b.f33096x == 0;
    }

    /* JADX INFO: renamed from: q */
    void m25519q() {
        this.f33293g = false;
        this.f33294h.m25495c();
        this.f33294h.f33244j = false;
        this.f33295i.m25495c();
        this.f33295i.f33244j = false;
        this.f33270k.m25495c();
        this.f33270k.f33244j = false;
        this.f33291e.f33244j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f33288b.m25319v();
    }
}

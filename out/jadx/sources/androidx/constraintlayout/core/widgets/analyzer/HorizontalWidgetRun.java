package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: classes5.dex */
public class HorizontalWidgetRun extends WidgetRun {

    /* JADX INFO: renamed from: k */
    private static int[] f33260k = new int[2];

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun$1 */
    static /* synthetic */ class C19101 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33261a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f33261a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33261a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33261a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f33294h.f33239e = DependencyNode.Type.LEFT;
        this.f33295i.f33239e = DependencyNode.Type.RIGHT;
        this.f33292f = 0;
    }

    /* JADX INFO: renamed from: q */
    private void m25513q(int[] iArr, int i3, int i4, int i5, int i6, float f3, int i7) {
        int i8 = i4 - i3;
        int i9 = i6 - i5;
        if (i7 != -1) {
            if (i7 == 0) {
                iArr[0] = (int) ((i9 * f3) + 0.5f);
                iArr[1] = i9;
                return;
            } else {
                if (i7 != 1) {
                    return;
                }
                iArr[0] = i8;
                iArr[1] = (int) ((i8 * f3) + 0.5f);
                return;
            }
        }
        int i10 = (int) ((i9 * f3) + 0.5f);
        int i11 = (int) ((i8 / f3) + 0.5f);
        if (i10 <= i8) {
            iArr[0] = i10;
            iArr[1] = i9;
        } else if (i11 <= i9) {
            iArr[0] = i8;
            iArr[1] = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f2  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        int iM25533g;
        int i3;
        int iM25533g2;
        float f3;
        float fM25325x;
        float fM25325x2;
        int i4;
        int i5 = C19101.f33261a[this.f33296j.ordinal()];
        if (i5 == 1) {
            m25539p(dependency);
        } else if (i5 == 2) {
            m25538o(dependency);
        } else if (i5 == 3) {
            ConstraintWidget constraintWidget = this.f33288b;
            m25537n(dependency, constraintWidget.f33036Q, constraintWidget.f33040S, 0);
            return;
        }
        if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f33288b;
            int i6 = constraintWidget2.f33094w;
            if (i6 == 2) {
                ConstraintWidget constraintWidgetM25243N = constraintWidget2.m25243N();
                if (constraintWidgetM25243N != null) {
                    DimensionDependency dimensionDependency = constraintWidgetM25243N.f33058e.f33291e;
                    if (dimensionDependency.f33244j) {
                        this.f33291e.mo25496d((int) ((dimensionDependency.f33241g * this.f33288b.f33006B) + 0.5f));
                    }
                }
            } else if (i6 == 3) {
                int i7 = constraintWidget2.f33096x;
                if (i7 == 0 || i7 == 3) {
                    VerticalWidgetRun verticalWidgetRun = constraintWidget2.f33060f;
                    DependencyNode dependencyNode = verticalWidgetRun.f33294h;
                    DependencyNode dependencyNode2 = verticalWidgetRun.f33295i;
                    boolean z2 = constraintWidget2.f33036Q.f32989f != null;
                    boolean z3 = constraintWidget2.f33038R.f32989f != null;
                    boolean z4 = constraintWidget2.f33040S.f32989f != null;
                    boolean z5 = constraintWidget2.f33042T.f32989f != null;
                    int iM25328y = constraintWidget2.m25328y();
                    if (z2 && z3 && z4 && z5) {
                        float fM25325x3 = this.f33288b.m25325x();
                        if (dependencyNode.f33244j && dependencyNode2.f33244j) {
                            DependencyNode dependencyNode3 = this.f33294h;
                            if (dependencyNode3.f33237c && this.f33295i.f33237c) {
                                m25513q(f33260k, ((DependencyNode) dependencyNode3.f33246l.get(0)).f33241g + this.f33294h.f33240f, ((DependencyNode) this.f33295i.f33246l.get(0)).f33241g - this.f33295i.f33240f, dependencyNode.f33241g + dependencyNode.f33240f, dependencyNode2.f33241g - dependencyNode2.f33240f, fM25325x3, iM25328y);
                                this.f33291e.mo25496d(f33260k[0]);
                                this.f33288b.f33060f.f33291e.mo25496d(f33260k[1]);
                                return;
                            }
                            return;
                        }
                        DependencyNode dependencyNode4 = this.f33294h;
                        if (dependencyNode4.f33244j) {
                            DependencyNode dependencyNode5 = this.f33295i;
                            if (dependencyNode5.f33244j) {
                                if (!dependencyNode.f33237c || !dependencyNode2.f33237c) {
                                    return;
                                }
                                m25513q(f33260k, dependencyNode4.f33241g + dependencyNode4.f33240f, dependencyNode5.f33241g - dependencyNode5.f33240f, ((DependencyNode) dependencyNode.f33246l.get(0)).f33241g + dependencyNode.f33240f, ((DependencyNode) dependencyNode2.f33246l.get(0)).f33241g - dependencyNode2.f33240f, fM25325x3, iM25328y);
                                this.f33291e.mo25496d(f33260k[0]);
                                this.f33288b.f33060f.f33291e.mo25496d(f33260k[1]);
                            }
                        }
                        DependencyNode dependencyNode6 = this.f33294h;
                        if (!dependencyNode6.f33237c || !this.f33295i.f33237c || !dependencyNode.f33237c || !dependencyNode2.f33237c) {
                            return;
                        }
                        m25513q(f33260k, ((DependencyNode) dependencyNode6.f33246l.get(0)).f33241g + this.f33294h.f33240f, ((DependencyNode) this.f33295i.f33246l.get(0)).f33241g - this.f33295i.f33240f, ((DependencyNode) dependencyNode.f33246l.get(0)).f33241g + dependencyNode.f33240f, ((DependencyNode) dependencyNode2.f33246l.get(0)).f33241g - dependencyNode2.f33240f, fM25325x3, iM25328y);
                        this.f33291e.mo25496d(f33260k[0]);
                        this.f33288b.f33060f.f33291e.mo25496d(f33260k[1]);
                    } else if (z2 && z4) {
                        if (!this.f33294h.f33237c || !this.f33295i.f33237c) {
                            return;
                        }
                        float fM25325x4 = this.f33288b.m25325x();
                        int i8 = ((DependencyNode) this.f33294h.f33246l.get(0)).f33241g + this.f33294h.f33240f;
                        int i9 = ((DependencyNode) this.f33295i.f33246l.get(0)).f33241g - this.f33295i.f33240f;
                        if (iM25328y == -1 || iM25328y == 0) {
                            int iM25533g3 = m25533g(i9 - i8, 0);
                            int i10 = (int) ((iM25533g3 * fM25325x4) + 0.5f);
                            int iM25533g4 = m25533g(i10, 1);
                            if (i10 != iM25533g4) {
                                iM25533g3 = (int) ((iM25533g4 / fM25325x4) + 0.5f);
                            }
                            this.f33291e.mo25496d(iM25533g3);
                            this.f33288b.f33060f.f33291e.mo25496d(iM25533g4);
                        } else if (iM25328y == 1) {
                            int iM25533g5 = m25533g(i9 - i8, 0);
                            int i11 = (int) ((iM25533g5 / fM25325x4) + 0.5f);
                            int iM25533g6 = m25533g(i11, 1);
                            if (i11 != iM25533g6) {
                                iM25533g5 = (int) ((iM25533g6 * fM25325x4) + 0.5f);
                            }
                            this.f33291e.mo25496d(iM25533g5);
                            this.f33288b.f33060f.f33291e.mo25496d(iM25533g6);
                        }
                    } else if (z3 && z5) {
                        if (!dependencyNode.f33237c || !dependencyNode2.f33237c) {
                            return;
                        }
                        float fM25325x5 = this.f33288b.m25325x();
                        int i12 = ((DependencyNode) dependencyNode.f33246l.get(0)).f33241g + dependencyNode.f33240f;
                        int i13 = ((DependencyNode) dependencyNode2.f33246l.get(0)).f33241g - dependencyNode2.f33240f;
                        if (iM25328y == -1) {
                            iM25533g = m25533g(i13 - i12, 1);
                            i3 = (int) ((iM25533g / fM25325x5) + 0.5f);
                            iM25533g2 = m25533g(i3, 0);
                            if (i3 != iM25533g2) {
                                iM25533g = (int) ((iM25533g2 * fM25325x5) + 0.5f);
                            }
                            this.f33291e.mo25496d(iM25533g2);
                            this.f33288b.f33060f.f33291e.mo25496d(iM25533g);
                        } else if (iM25328y == 0) {
                            int iM25533g7 = m25533g(i13 - i12, 1);
                            int i14 = (int) ((iM25533g7 * fM25325x5) + 0.5f);
                            int iM25533g8 = m25533g(i14, 0);
                            if (i14 != iM25533g8) {
                                iM25533g7 = (int) ((iM25533g8 / fM25325x5) + 0.5f);
                            }
                            this.f33291e.mo25496d(iM25533g8);
                            this.f33288b.f33060f.f33291e.mo25496d(iM25533g7);
                        } else if (iM25328y == 1) {
                            iM25533g = m25533g(i13 - i12, 1);
                            i3 = (int) ((iM25533g / fM25325x5) + 0.5f);
                            iM25533g2 = m25533g(i3, 0);
                            if (i3 != iM25533g2) {
                                iM25533g = (int) ((iM25533g2 * fM25325x5) + 0.5f);
                            }
                            this.f33291e.mo25496d(iM25533g2);
                            this.f33288b.f33060f.f33291e.mo25496d(iM25533g);
                        }
                    }
                } else {
                    int iM25328y2 = constraintWidget2.m25328y();
                    if (iM25328y2 != -1) {
                        if (iM25328y2 == 0) {
                            ConstraintWidget constraintWidget3 = this.f33288b;
                            fM25325x2 = constraintWidget3.f33060f.f33291e.f33241g / constraintWidget3.m25325x();
                            i4 = (int) (fM25325x2 + 0.5f);
                        } else if (iM25328y2 != 1) {
                            i4 = 0;
                        } else {
                            ConstraintWidget constraintWidget4 = this.f33288b;
                            f3 = constraintWidget4.f33060f.f33291e.f33241g;
                            fM25325x = constraintWidget4.m25325x();
                        }
                        this.f33291e.mo25496d(i4);
                    } else {
                        ConstraintWidget constraintWidget5 = this.f33288b;
                        f3 = constraintWidget5.f33060f.f33291e.f33241g;
                        fM25325x = constraintWidget5.m25325x();
                    }
                    fM25325x2 = f3 * fM25325x;
                    i4 = (int) (fM25325x2 + 0.5f);
                    this.f33291e.mo25496d(i4);
                }
            }
        }
        DependencyNode dependencyNode7 = this.f33294h;
        if (dependencyNode7.f33237c) {
            DependencyNode dependencyNode8 = this.f33295i;
            if (dependencyNode8.f33237c) {
                if (dependencyNode7.f33244j && dependencyNode8.f33244j && this.f33291e.f33244j) {
                    return;
                }
                if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f33288b;
                    if (constraintWidget6.f33094w == 0 && !constraintWidget6.m25296m0()) {
                        DependencyNode dependencyNode9 = (DependencyNode) this.f33294h.f33246l.get(0);
                        DependencyNode dependencyNode10 = (DependencyNode) this.f33295i.f33246l.get(0);
                        int i15 = dependencyNode9.f33241g;
                        DependencyNode dependencyNode11 = this.f33294h;
                        int i16 = i15 + dependencyNode11.f33240f;
                        int i17 = dependencyNode10.f33241g + this.f33295i.f33240f;
                        dependencyNode11.mo25496d(i16);
                        this.f33295i.mo25496d(i17);
                        this.f33291e.mo25496d(i17 - i16);
                        return;
                    }
                }
                if (!this.f33291e.f33244j && this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f33287a == 1 && this.f33294h.f33246l.size() > 0 && this.f33295i.f33246l.size() > 0) {
                    int iMin = Math.min((((DependencyNode) this.f33295i.f33246l.get(0)).f33241g + this.f33295i.f33240f) - (((DependencyNode) this.f33294h.f33246l.get(0)).f33241g + this.f33294h.f33240f), this.f33291e.f33256m);
                    ConstraintWidget constraintWidget7 = this.f33288b;
                    int i18 = constraintWidget7.f33004A;
                    int iMax = Math.max(constraintWidget7.f33100z, iMin);
                    if (i18 > 0) {
                        iMax = Math.min(i18, iMax);
                    }
                    this.f33291e.mo25496d(iMax);
                }
                if (this.f33291e.f33244j) {
                    DependencyNode dependencyNode12 = (DependencyNode) this.f33294h.f33246l.get(0);
                    DependencyNode dependencyNode13 = (DependencyNode) this.f33295i.f33246l.get(0);
                    int i19 = dependencyNode12.f33241g + this.f33294h.f33240f;
                    int i20 = dependencyNode13.f33241g + this.f33295i.f33240f;
                    float fM25221A = this.f33288b.m25221A();
                    if (dependencyNode12 == dependencyNode13) {
                        i19 = dependencyNode12.f33241g;
                        i20 = dependencyNode13.f33241g;
                        fM25221A = 0.5f;
                    }
                    this.f33294h.mo25496d((int) (i19 + 0.5f + (((i20 - i19) - this.f33291e.f33241g) * fM25221A)));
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
            this.f33291e.mo25496d(constraintWidget.m25267a0());
        }
        if (this.f33291e.f33244j) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f33290d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (constraintWidgetM25243N = this.f33288b.m25243N()) != null && (constraintWidgetM25243N.m25225C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM25243N.m25225C() == dimensionBehaviour2)) {
                m25531b(this.f33294h, constraintWidgetM25243N.f33058e.f33294h, this.f33288b.f33036Q.m25195f());
                m25531b(this.f33295i, constraintWidgetM25243N.f33058e.f33295i, -this.f33288b.f33040S.m25195f());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = this.f33288b.m25225C();
            this.f33290d = dimensionBehaviourM25225C;
            if (dimensionBehaviourM25225C != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviourM25225C == dimensionBehaviour3 && (constraintWidgetM25243N2 = this.f33288b.m25243N()) != null && (constraintWidgetM25243N2.m25225C() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM25243N2.m25225C() == dimensionBehaviour3)) {
                    int iM25267a0 = (constraintWidgetM25243N2.m25267a0() - this.f33288b.f33036Q.m25195f()) - this.f33288b.f33040S.m25195f();
                    m25531b(this.f33294h, constraintWidgetM25243N2.f33058e.f33294h, this.f33288b.f33036Q.m25195f());
                    m25531b(this.f33295i, constraintWidgetM25243N2.f33058e.f33295i, -this.f33288b.f33040S.m25195f());
                    this.f33291e.mo25496d(iM25267a0);
                    return;
                }
                if (this.f33290d == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f33291e.mo25496d(this.f33288b.m25267a0());
                }
            }
        }
        DimensionDependency dimensionDependency = this.f33291e;
        if (dimensionDependency.f33244j) {
            ConstraintWidget constraintWidget2 = this.f33288b;
            if (constraintWidget2.f33050a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f33048Y;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f32989f;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f32989f != null) {
                    if (constraintWidget2.m25296m0()) {
                        this.f33294h.f33240f = this.f33288b.f33048Y[0].m25195f();
                        this.f33295i.f33240f = -this.f33288b.f33048Y[1].m25195f();
                        return;
                    }
                    DependencyNode dependencyNodeM25534h = m25534h(this.f33288b.f33048Y[0]);
                    if (dependencyNodeM25534h != null) {
                        m25531b(this.f33294h, dependencyNodeM25534h, this.f33288b.f33048Y[0].m25195f());
                    }
                    DependencyNode dependencyNodeM25534h2 = m25534h(this.f33288b.f33048Y[1]);
                    if (dependencyNodeM25534h2 != null) {
                        m25531b(this.f33295i, dependencyNodeM25534h2, -this.f33288b.f33048Y[1].m25195f());
                    }
                    this.f33294h.f33236b = true;
                    this.f33295i.f33236b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM25534h3 = m25534h(constraintAnchor);
                    if (dependencyNodeM25534h3 != null) {
                        m25531b(this.f33294h, dependencyNodeM25534h3, this.f33288b.f33048Y[0].m25195f());
                        m25531b(this.f33295i, this.f33294h, this.f33291e.f33241g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f32989f != null) {
                    DependencyNode dependencyNodeM25534h4 = m25534h(constraintAnchor3);
                    if (dependencyNodeM25534h4 != null) {
                        m25531b(this.f33295i, dependencyNodeM25534h4, -this.f33288b.f33048Y[1].m25195f());
                        m25531b(this.f33294h, this.f33295i, -this.f33291e.f33241g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.m25243N() == null || this.f33288b.mo25306q(ConstraintAnchor.Type.CENTER).f32989f != null) {
                    return;
                }
                m25531b(this.f33294h, this.f33288b.m25243N().f33058e.f33294h, this.f33288b.m25269b0());
                m25531b(this.f33295i, this.f33294h, this.f33291e.f33241g);
                return;
            }
        }
        if (this.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f33288b;
            int i3 = constraintWidget3.f33094w;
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
            } else if (i3 == 3) {
                if (constraintWidget3.f33096x == 3) {
                    this.f33294h.f33235a = this;
                    this.f33295i.f33235a = this;
                    VerticalWidgetRun verticalWidgetRun = constraintWidget3.f33060f;
                    verticalWidgetRun.f33294h.f33235a = this;
                    verticalWidgetRun.f33295i.f33235a = this;
                    dimensionDependency.f33235a = this;
                    if (constraintWidget3.m25301o0()) {
                        this.f33291e.f33246l.add(this.f33288b.f33060f.f33291e);
                        this.f33288b.f33060f.f33291e.f33245k.add(this.f33291e);
                        VerticalWidgetRun verticalWidgetRun2 = this.f33288b.f33060f;
                        verticalWidgetRun2.f33291e.f33235a = this;
                        this.f33291e.f33246l.add(verticalWidgetRun2.f33294h);
                        this.f33291e.f33246l.add(this.f33288b.f33060f.f33295i);
                        this.f33288b.f33060f.f33294h.f33245k.add(this.f33291e);
                        this.f33288b.f33060f.f33295i.f33245k.add(this.f33291e);
                    } else if (this.f33288b.m25296m0()) {
                        this.f33288b.f33060f.f33291e.f33246l.add(this.f33291e);
                        this.f33291e.f33245k.add(this.f33288b.f33060f.f33291e);
                    } else {
                        this.f33288b.f33060f.f33291e.f33246l.add(this.f33291e);
                    }
                } else {
                    DimensionDependency dimensionDependency4 = constraintWidget3.f33060f.f33291e;
                    dimensionDependency.f33246l.add(dimensionDependency4);
                    dimensionDependency4.f33245k.add(this.f33291e);
                    this.f33288b.f33060f.f33294h.f33245k.add(this.f33291e);
                    this.f33288b.f33060f.f33295i.f33245k.add(this.f33291e);
                    DimensionDependency dimensionDependency5 = this.f33291e;
                    dimensionDependency5.f33236b = true;
                    dimensionDependency5.f33245k.add(this.f33294h);
                    this.f33291e.f33245k.add(this.f33295i);
                    this.f33294h.f33246l.add(this.f33291e);
                    this.f33295i.f33246l.add(this.f33291e);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f33288b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.f33048Y;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f32989f;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f32989f != null) {
            if (constraintWidget4.m25296m0()) {
                this.f33294h.f33240f = this.f33288b.f33048Y[0].m25195f();
                this.f33295i.f33240f = -this.f33288b.f33048Y[1].m25195f();
                return;
            }
            DependencyNode dependencyNodeM25534h5 = m25534h(this.f33288b.f33048Y[0]);
            DependencyNode dependencyNodeM25534h6 = m25534h(this.f33288b.f33048Y[1]);
            if (dependencyNodeM25534h5 != null) {
                dependencyNodeM25534h5.m25494b(this);
            }
            if (dependencyNodeM25534h6 != null) {
                dependencyNodeM25534h6.m25494b(this);
            }
            this.f33296j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeM25534h7 = m25534h(constraintAnchor4);
            if (dependencyNodeM25534h7 != null) {
                m25531b(this.f33294h, dependencyNodeM25534h7, this.f33288b.f33048Y[0].m25195f());
                m25532c(this.f33295i, this.f33294h, 1, this.f33291e);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f32989f != null) {
            DependencyNode dependencyNodeM25534h8 = m25534h(constraintAnchor6);
            if (dependencyNodeM25534h8 != null) {
                m25531b(this.f33295i, dependencyNodeM25534h8, -this.f33288b.f33048Y[1].m25195f());
                m25532c(this.f33294h, this.f33295i, -1, this.f33291e);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof Helper) || constraintWidget4.m25243N() == null) {
            return;
        }
        m25531b(this.f33294h, this.f33288b.m25243N().f33058e.f33294h, this.f33288b.m25269b0());
        m25532c(this.f33295i, this.f33294h, 1, this.f33291e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: e */
    public void mo25476e() {
        DependencyNode dependencyNode = this.f33294h;
        if (dependencyNode.f33244j) {
            this.f33288b.m25315t1(dependencyNode.f33241g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: f */
    void mo25477f() {
        this.f33289c = null;
        this.f33294h.m25495c();
        this.f33295i.m25495c();
        this.f33291e.m25495c();
        this.f33293g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: m */
    boolean mo25479m() {
        return this.f33290d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f33288b.f33094w == 0;
    }

    /* JADX INFO: renamed from: r */
    void m25514r() {
        this.f33293g = false;
        this.f33294h.m25495c();
        this.f33294h.f33244j = false;
        this.f33295i.m25495c();
        this.f33295i.f33244j = false;
        this.f33291e.f33244j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f33288b.m25319v();
    }
}

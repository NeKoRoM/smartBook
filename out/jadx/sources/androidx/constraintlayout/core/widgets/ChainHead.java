package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ChainHead {

    /* JADX INFO: renamed from: a */
    protected ConstraintWidget f32962a;

    /* JADX INFO: renamed from: b */
    protected ConstraintWidget f32963b;

    /* JADX INFO: renamed from: c */
    protected ConstraintWidget f32964c;

    /* JADX INFO: renamed from: d */
    protected ConstraintWidget f32965d;

    /* JADX INFO: renamed from: e */
    protected ConstraintWidget f32966e;

    /* JADX INFO: renamed from: f */
    protected ConstraintWidget f32967f;

    /* JADX INFO: renamed from: g */
    protected ConstraintWidget f32968g;

    /* JADX INFO: renamed from: h */
    protected ArrayList f32969h;

    /* JADX INFO: renamed from: i */
    protected int f32970i;

    /* JADX INFO: renamed from: j */
    protected int f32971j;

    /* JADX INFO: renamed from: k */
    protected float f32972k = 0.0f;

    /* JADX INFO: renamed from: l */
    int f32973l;

    /* JADX INFO: renamed from: m */
    int f32974m;

    /* JADX INFO: renamed from: n */
    int f32975n;

    /* JADX INFO: renamed from: o */
    boolean f32976o;

    /* JADX INFO: renamed from: p */
    private int f32977p;

    /* JADX INFO: renamed from: q */
    private boolean f32978q;

    /* JADX INFO: renamed from: r */
    protected boolean f32979r;

    /* JADX INFO: renamed from: s */
    protected boolean f32980s;

    /* JADX INFO: renamed from: t */
    protected boolean f32981t;

    /* JADX INFO: renamed from: u */
    protected boolean f32982u;

    /* JADX INFO: renamed from: v */
    private boolean f32983v;

    public ChainHead(ConstraintWidget constraintWidget, int i3, boolean z2) {
        this.f32962a = constraintWidget;
        this.f32977p = i3;
        this.f32978q = z2;
    }

    /* JADX INFO: renamed from: b */
    private void m25187b() {
        int i3 = this.f32977p * 2;
        ConstraintWidget constraintWidget = this.f32962a;
        this.f32976o = true;
        ConstraintWidget constraintWidget2 = constraintWidget;
        boolean z2 = false;
        while (!z2) {
            this.f32970i++;
            ConstraintWidget[] constraintWidgetArr = constraintWidget.f33035P0;
            int i4 = this.f32977p;
            ConstraintWidget constraintWidget3 = null;
            constraintWidgetArr[i4] = null;
            constraintWidget.f33033O0[i4] = null;
            if (constraintWidget.m25265Z() != 8) {
                this.f32973l++;
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = constraintWidget.m25322w(this.f32977p);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM25322w != dimensionBehaviour) {
                    this.f32974m += constraintWidget.m25231H(this.f32977p);
                }
                int iM25195f = this.f32974m + constraintWidget.f33048Y[i3].m25195f();
                this.f32974m = iM25195f;
                int i5 = i3 + 1;
                this.f32974m = iM25195f + constraintWidget.f33048Y[i5].m25195f();
                int iM25195f2 = this.f32975n + constraintWidget.f33048Y[i3].m25195f();
                this.f32975n = iM25195f2;
                this.f32975n = iM25195f2 + constraintWidget.f33048Y[i5].m25195f();
                if (this.f32963b == null) {
                    this.f32963b = constraintWidget;
                }
                this.f32965d = constraintWidget;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f33053b0;
                int i6 = this.f32977p;
                if (dimensionBehaviourArr[i6] == dimensionBehaviour) {
                    int i7 = constraintWidget.f33098y[i6];
                    if (i7 == 0 || i7 == 3 || i7 == 2) {
                        this.f32971j++;
                        float f3 = constraintWidget.f33031N0[i6];
                        if (f3 > 0.0f) {
                            this.f32972k += f3;
                        }
                        if (m25188c(constraintWidget, i6)) {
                            if (f3 < 0.0f) {
                                this.f32979r = true;
                            } else {
                                this.f32980s = true;
                            }
                            if (this.f32969h == null) {
                                this.f32969h = new ArrayList();
                            }
                            this.f32969h.add(constraintWidget);
                        }
                        if (this.f32967f == null) {
                            this.f32967f = constraintWidget;
                        }
                        ConstraintWidget constraintWidget4 = this.f32968g;
                        if (constraintWidget4 != null) {
                            constraintWidget4.f33033O0[this.f32977p] = constraintWidget;
                        }
                        this.f32968g = constraintWidget;
                    }
                    if (this.f32977p == 0) {
                        if (constraintWidget.f33094w != 0 || constraintWidget.f33100z != 0 || constraintWidget.f33004A != 0) {
                            this.f32976o = false;
                        }
                    } else if (constraintWidget.f33096x != 0 || constraintWidget.f33008C != 0 || constraintWidget.f33010D != 0) {
                        this.f32976o = false;
                    }
                    if (constraintWidget.f33061f0 != 0.0f) {
                        this.f32976o = false;
                        this.f32982u = true;
                    }
                }
            }
            if (constraintWidget2 != constraintWidget) {
                constraintWidget2.f33035P0[this.f32977p] = constraintWidget;
            }
            ConstraintAnchor constraintAnchor = constraintWidget.f33048Y[i3 + 1].f32989f;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget5 = constraintAnchor.f32987d;
                ConstraintAnchor constraintAnchor2 = constraintWidget5.f33048Y[i3].f32989f;
                if (constraintAnchor2 != null && constraintAnchor2.f32987d == constraintWidget) {
                    constraintWidget3 = constraintWidget5;
                }
            }
            if (constraintWidget3 == null) {
                constraintWidget3 = constraintWidget;
                z2 = true;
            }
            constraintWidget2 = constraintWidget;
            constraintWidget = constraintWidget3;
        }
        ConstraintWidget constraintWidget6 = this.f32963b;
        if (constraintWidget6 != null) {
            this.f32974m -= constraintWidget6.f33048Y[i3].m25195f();
        }
        ConstraintWidget constraintWidget7 = this.f32965d;
        if (constraintWidget7 != null) {
            this.f32974m -= constraintWidget7.f33048Y[i3 + 1].m25195f();
        }
        this.f32964c = constraintWidget;
        if (this.f32977p == 0 && this.f32978q) {
            this.f32966e = constraintWidget;
        } else {
            this.f32966e = this.f32962a;
        }
        this.f32981t = this.f32980s && this.f32979r;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m25188c(ConstraintWidget constraintWidget, int i3) {
        int i4;
        return constraintWidget.m25265Z() != 8 && constraintWidget.f33053b0[i3] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && ((i4 = constraintWidget.f33098y[i3]) == 0 || i4 == 3);
    }

    /* JADX INFO: renamed from: a */
    public void m25189a() {
        if (!this.f32983v) {
            m25187b();
        }
        this.f32983v = true;
    }
}

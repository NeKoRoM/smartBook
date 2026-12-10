package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: H1 */
    private ConstraintWidget[] f33146H1;

    /* JADX INFO: renamed from: k1 */
    private int f33148k1 = -1;

    /* JADX INFO: renamed from: l1 */
    private int f33149l1 = -1;

    /* JADX INFO: renamed from: m1 */
    private int f33150m1 = -1;

    /* JADX INFO: renamed from: n1 */
    private int f33151n1 = -1;

    /* JADX INFO: renamed from: o1 */
    private int f33152o1 = -1;

    /* JADX INFO: renamed from: p1 */
    private int f33153p1 = -1;

    /* JADX INFO: renamed from: q1 */
    private float f33154q1 = 0.5f;

    /* JADX INFO: renamed from: r1 */
    private float f33155r1 = 0.5f;

    /* JADX INFO: renamed from: s1 */
    private float f33156s1 = 0.5f;

    /* JADX INFO: renamed from: t1 */
    private float f33157t1 = 0.5f;

    /* JADX INFO: renamed from: u1 */
    private float f33158u1 = 0.5f;

    /* JADX INFO: renamed from: v1 */
    private float f33159v1 = 0.5f;

    /* JADX INFO: renamed from: w1 */
    private int f33160w1 = 0;

    /* JADX INFO: renamed from: x1 */
    private int f33161x1 = 0;

    /* JADX INFO: renamed from: y1 */
    private int f33162y1 = 2;

    /* JADX INFO: renamed from: z1 */
    private int f33163z1 = 2;

    /* JADX INFO: renamed from: A1 */
    private int f33139A1 = 0;

    /* JADX INFO: renamed from: B1 */
    private int f33140B1 = -1;

    /* JADX INFO: renamed from: C1 */
    private int f33141C1 = 0;

    /* JADX INFO: renamed from: D1 */
    private ArrayList f33142D1 = new ArrayList();

    /* JADX INFO: renamed from: E1 */
    private ConstraintWidget[] f33143E1 = null;

    /* JADX INFO: renamed from: F1 */
    private ConstraintWidget[] f33144F1 = null;

    /* JADX INFO: renamed from: G1 */
    private int[] f33145G1 = null;

    /* JADX INFO: renamed from: I1 */
    private int f33147I1 = 0;

    /* JADX INFO: loaded from: classes14.dex */
    private class WidgetsList {

        /* JADX INFO: renamed from: a */
        private int f33164a;

        /* JADX INFO: renamed from: d */
        private ConstraintAnchor f33167d;

        /* JADX INFO: renamed from: e */
        private ConstraintAnchor f33168e;

        /* JADX INFO: renamed from: f */
        private ConstraintAnchor f33169f;

        /* JADX INFO: renamed from: g */
        private ConstraintAnchor f33170g;

        /* JADX INFO: renamed from: h */
        private int f33171h;

        /* JADX INFO: renamed from: i */
        private int f33172i;

        /* JADX INFO: renamed from: j */
        private int f33173j;

        /* JADX INFO: renamed from: k */
        private int f33174k;

        /* JADX INFO: renamed from: q */
        private int f33180q;

        /* JADX INFO: renamed from: b */
        private ConstraintWidget f33165b = null;

        /* JADX INFO: renamed from: c */
        int f33166c = 0;

        /* JADX INFO: renamed from: l */
        private int f33175l = 0;

        /* JADX INFO: renamed from: m */
        private int f33176m = 0;

        /* JADX INFO: renamed from: n */
        private int f33177n = 0;

        /* JADX INFO: renamed from: o */
        private int f33178o = 0;

        /* JADX INFO: renamed from: p */
        private int f33179p = 0;

        WidgetsList(int i3, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i4) {
            this.f33171h = 0;
            this.f33172i = 0;
            this.f33173j = 0;
            this.f33174k = 0;
            this.f33180q = 0;
            this.f33164a = i3;
            this.f33167d = constraintAnchor;
            this.f33168e = constraintAnchor2;
            this.f33169f = constraintAnchor3;
            this.f33170g = constraintAnchor4;
            this.f33171h = Flow.this.m25446G1();
            this.f33172i = Flow.this.m25448I1();
            this.f33173j = Flow.this.m25447H1();
            this.f33174k = Flow.this.m25445F1();
            this.f33180q = i4;
        }

        /* JADX INFO: renamed from: h */
        private void m25414h() {
            this.f33175l = 0;
            this.f33176m = 0;
            this.f33165b = null;
            this.f33166c = 0;
            int i3 = this.f33178o;
            for (int i4 = 0; i4 < i3 && this.f33177n + i4 < Flow.this.f33147I1; i4++) {
                ConstraintWidget constraintWidget = Flow.this.f33146H1[this.f33177n + i4];
                if (this.f33164a == 0) {
                    int iM25267a0 = constraintWidget.m25267a0();
                    int i5 = Flow.this.f33160w1;
                    if (constraintWidget.m25265Z() == 8) {
                        i5 = 0;
                    }
                    this.f33175l += iM25267a0 + i5;
                    int iM25388r2 = Flow.this.m25388r2(constraintWidget, this.f33180q);
                    if (this.f33165b == null || this.f33166c < iM25388r2) {
                        this.f33165b = constraintWidget;
                        this.f33166c = iM25388r2;
                        this.f33176m = iM25388r2;
                    }
                } else {
                    int iM25389s2 = Flow.this.m25389s2(constraintWidget, this.f33180q);
                    int iM25388r3 = Flow.this.m25388r2(constraintWidget, this.f33180q);
                    int i6 = Flow.this.f33161x1;
                    if (constraintWidget.m25265Z() == 8) {
                        i6 = 0;
                    }
                    this.f33176m += iM25388r3 + i6;
                    if (this.f33165b == null || this.f33166c < iM25389s2) {
                        this.f33165b = constraintWidget;
                        this.f33166c = iM25389s2;
                        this.f33175l = iM25389s2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m25415b(ConstraintWidget constraintWidget) {
            if (this.f33164a == 0) {
                int iM25389s2 = Flow.this.m25389s2(constraintWidget, this.f33180q);
                if (constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f33179p++;
                    iM25389s2 = 0;
                }
                this.f33175l += iM25389s2 + (constraintWidget.m25265Z() != 8 ? Flow.this.f33160w1 : 0);
                int iM25388r2 = Flow.this.m25388r2(constraintWidget, this.f33180q);
                if (this.f33165b == null || this.f33166c < iM25388r2) {
                    this.f33165b = constraintWidget;
                    this.f33166c = iM25388r2;
                    this.f33176m = iM25388r2;
                }
            } else {
                int iM25389s3 = Flow.this.m25389s2(constraintWidget, this.f33180q);
                int iM25388r3 = Flow.this.m25388r2(constraintWidget, this.f33180q);
                if (constraintWidget.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f33179p++;
                    iM25388r3 = 0;
                }
                this.f33176m += iM25388r3 + (constraintWidget.m25265Z() != 8 ? Flow.this.f33161x1 : 0);
                if (this.f33165b == null || this.f33166c < iM25389s3) {
                    this.f33165b = constraintWidget;
                    this.f33166c = iM25389s3;
                    this.f33175l = iM25389s3;
                }
            }
            this.f33178o++;
        }

        /* JADX INFO: renamed from: c */
        public void m25416c() {
            this.f33166c = 0;
            this.f33165b = null;
            this.f33175l = 0;
            this.f33176m = 0;
            this.f33177n = 0;
            this.f33178o = 0;
            this.f33179p = 0;
        }

        /* JADX INFO: renamed from: d */
        public void m25417d(boolean z2, int i3, boolean z3) {
            ConstraintWidget constraintWidget;
            float f3;
            float f4;
            int i4 = this.f33178o;
            for (int i5 = 0; i5 < i4 && this.f33177n + i5 < Flow.this.f33147I1; i5++) {
                ConstraintWidget constraintWidget2 = Flow.this.f33146H1[this.f33177n + i5];
                if (constraintWidget2 != null) {
                    constraintWidget2.m25331z0();
                }
            }
            if (i4 == 0 || this.f33165b == null) {
                return;
            }
            boolean z4 = z3 && i3 == 0;
            int i6 = -1;
            int i7 = -1;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = z2 ? (i4 - 1) - i8 : i8;
                if (this.f33177n + i9 >= Flow.this.f33147I1) {
                    break;
                }
                ConstraintWidget constraintWidget3 = Flow.this.f33146H1[this.f33177n + i9];
                if (constraintWidget3 != null && constraintWidget3.m25265Z() == 0) {
                    if (i6 == -1) {
                        i6 = i8;
                    }
                    i7 = i8;
                }
            }
            ConstraintWidget constraintWidget4 = null;
            if (this.f33164a != 0) {
                ConstraintWidget constraintWidget5 = this.f33165b;
                constraintWidget5.m25256U0(Flow.this.f33148k1);
                int i10 = this.f33171h;
                if (i3 > 0) {
                    i10 += Flow.this.f33160w1;
                }
                if (z2) {
                    constraintWidget5.f33040S.m25190a(this.f33169f, i10);
                    if (z3) {
                        constraintWidget5.f33036Q.m25190a(this.f33167d, this.f33173j);
                    }
                    if (i3 > 0) {
                        this.f33169f.f32987d.f33036Q.m25190a(constraintWidget5.f33040S, 0);
                    }
                } else {
                    constraintWidget5.f33036Q.m25190a(this.f33167d, i10);
                    if (z3) {
                        constraintWidget5.f33040S.m25190a(this.f33169f, this.f33173j);
                    }
                    if (i3 > 0) {
                        this.f33167d.f32987d.f33040S.m25190a(constraintWidget5.f33036Q, 0);
                    }
                }
                for (int i11 = 0; i11 < i4 && this.f33177n + i11 < Flow.this.f33147I1; i11++) {
                    ConstraintWidget constraintWidget6 = Flow.this.f33146H1[this.f33177n + i11];
                    if (constraintWidget6 != null) {
                        if (i11 == 0) {
                            constraintWidget6.m25292l(constraintWidget6.f33038R, this.f33168e, this.f33172i);
                            int i12 = Flow.this.f33149l1;
                            float f5 = Flow.this.f33155r1;
                            if (this.f33177n == 0 && Flow.this.f33151n1 != -1) {
                                i12 = Flow.this.f33151n1;
                                f5 = Flow.this.f33157t1;
                            } else if (z3 && Flow.this.f33153p1 != -1) {
                                i12 = Flow.this.f33153p1;
                                f5 = Flow.this.f33159v1;
                            }
                            constraintWidget6.m25294l1(i12);
                            constraintWidget6.m25291k1(f5);
                        }
                        if (i11 == i4 - 1) {
                            constraintWidget6.m25292l(constraintWidget6.f33042T, this.f33170g, this.f33174k);
                        }
                        if (constraintWidget4 != null) {
                            constraintWidget6.f33038R.m25190a(constraintWidget4.f33042T, Flow.this.f33161x1);
                            if (i11 == i6) {
                                constraintWidget6.f33038R.m25210u(this.f33172i);
                            }
                            constraintWidget4.f33042T.m25190a(constraintWidget6.f33038R, 0);
                            if (i11 == i7 + 1) {
                                constraintWidget4.f33042T.m25210u(this.f33174k);
                            }
                        }
                        if (constraintWidget6 != constraintWidget5) {
                            if (z2) {
                                int i13 = Flow.this.f33162y1;
                                if (i13 == 0) {
                                    constraintWidget6.f33040S.m25190a(constraintWidget5.f33040S, 0);
                                } else if (i13 == 1) {
                                    constraintWidget6.f33036Q.m25190a(constraintWidget5.f33036Q, 0);
                                } else if (i13 == 2) {
                                    constraintWidget6.f33036Q.m25190a(constraintWidget5.f33036Q, 0);
                                    constraintWidget6.f33040S.m25190a(constraintWidget5.f33040S, 0);
                                }
                            } else {
                                int i14 = Flow.this.f33162y1;
                                if (i14 == 0) {
                                    constraintWidget6.f33036Q.m25190a(constraintWidget5.f33036Q, 0);
                                } else if (i14 == 1) {
                                    constraintWidget6.f33040S.m25190a(constraintWidget5.f33040S, 0);
                                } else if (i14 == 2) {
                                    if (z4) {
                                        constraintWidget6.f33036Q.m25190a(this.f33167d, this.f33171h);
                                        constraintWidget6.f33040S.m25190a(this.f33169f, this.f33173j);
                                    } else {
                                        constraintWidget6.f33036Q.m25190a(constraintWidget5.f33036Q, 0);
                                        constraintWidget6.f33040S.m25190a(constraintWidget5.f33040S, 0);
                                    }
                                }
                            }
                        }
                        constraintWidget4 = constraintWidget6;
                    }
                }
                return;
            }
            ConstraintWidget constraintWidget7 = this.f33165b;
            constraintWidget7.m25294l1(Flow.this.f33149l1);
            int i15 = this.f33172i;
            if (i3 > 0) {
                i15 += Flow.this.f33161x1;
            }
            constraintWidget7.f33038R.m25190a(this.f33168e, i15);
            if (z3) {
                constraintWidget7.f33042T.m25190a(this.f33170g, this.f33174k);
            }
            if (i3 > 0) {
                this.f33168e.f32987d.f33042T.m25190a(constraintWidget7.f33038R, 0);
            }
            if (Flow.this.f33163z1 != 3 || constraintWidget7.m25273d0()) {
                constraintWidget = constraintWidget7;
                break;
            }
            int i16 = 0;
            while (true) {
                if (i16 < i4) {
                    int i17 = z2 ? (i4 - 1) - i16 : i16;
                    if (this.f33177n + i17 < Flow.this.f33147I1) {
                        constraintWidget = Flow.this.f33146H1[this.f33177n + i17];
                        if (constraintWidget.m25273d0()) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                constraintWidget = constraintWidget7;
                break;
            }
            int i18 = 0;
            while (i18 < i4) {
                int i19 = z2 ? (i4 - 1) - i18 : i18;
                if (this.f33177n + i19 >= Flow.this.f33147I1) {
                    return;
                }
                ConstraintWidget constraintWidget8 = Flow.this.f33146H1[this.f33177n + i19];
                if (constraintWidget8 == null) {
                    constraintWidget8 = constraintWidget4;
                } else {
                    if (i18 == 0) {
                        constraintWidget8.m25292l(constraintWidget8.f33036Q, this.f33167d, this.f33171h);
                    }
                    if (i19 == 0) {
                        int i20 = Flow.this.f33148k1;
                        float f6 = Flow.this.f33154q1;
                        if (z2) {
                            f6 = 1.0f - f6;
                        }
                        if (this.f33177n == 0 && Flow.this.f33150m1 != -1) {
                            i20 = Flow.this.f33150m1;
                            if (z2) {
                                f4 = Flow.this.f33156s1;
                                f3 = 1.0f - f4;
                            } else {
                                f3 = Flow.this.f33156s1;
                            }
                            f6 = f3;
                        } else if (z3 && Flow.this.f33152o1 != -1) {
                            i20 = Flow.this.f33152o1;
                            if (z2) {
                                f4 = Flow.this.f33158u1;
                                f3 = 1.0f - f4;
                            } else {
                                f3 = Flow.this.f33158u1;
                            }
                            f6 = f3;
                        }
                        constraintWidget8.m25256U0(i20);
                        constraintWidget8.m25254T0(f6);
                    }
                    if (i18 == i4 - 1) {
                        constraintWidget8.m25292l(constraintWidget8.f33040S, this.f33169f, this.f33173j);
                    }
                    if (constraintWidget4 != null) {
                        constraintWidget8.f33036Q.m25190a(constraintWidget4.f33040S, Flow.this.f33160w1);
                        if (i18 == i6) {
                            constraintWidget8.f33036Q.m25210u(this.f33171h);
                        }
                        constraintWidget4.f33040S.m25190a(constraintWidget8.f33036Q, 0);
                        if (i18 == i7 + 1) {
                            constraintWidget4.f33040S.m25210u(this.f33173j);
                        }
                    }
                    if (constraintWidget8 != constraintWidget7) {
                        if (Flow.this.f33163z1 == 3 && constraintWidget.m25273d0() && constraintWidget8 != constraintWidget && constraintWidget8.m25273d0()) {
                            constraintWidget8.f33044U.m25190a(constraintWidget.f33044U, 0);
                        } else {
                            int i21 = Flow.this.f33163z1;
                            if (i21 == 0) {
                                constraintWidget8.f33038R.m25190a(constraintWidget7.f33038R, 0);
                            } else if (i21 == 1) {
                                constraintWidget8.f33042T.m25190a(constraintWidget7.f33042T, 0);
                            } else if (z4) {
                                constraintWidget8.f33038R.m25190a(this.f33168e, this.f33172i);
                                constraintWidget8.f33042T.m25190a(this.f33170g, this.f33174k);
                            } else {
                                constraintWidget8.f33038R.m25190a(constraintWidget7.f33038R, 0);
                                constraintWidget8.f33042T.m25190a(constraintWidget7.f33042T, 0);
                            }
                        }
                    }
                    i18++;
                    constraintWidget4 = constraintWidget8;
                }
                i18++;
                constraintWidget4 = constraintWidget8;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m25418e() {
            return this.f33164a == 1 ? this.f33176m - Flow.this.f33161x1 : this.f33176m;
        }

        /* JADX INFO: renamed from: f */
        public int m25419f() {
            return this.f33164a == 0 ? this.f33175l - Flow.this.f33160w1 : this.f33175l;
        }

        /* JADX INFO: renamed from: g */
        public void m25420g(int i3) {
            int i4 = this.f33179p;
            if (i4 == 0) {
                return;
            }
            int i5 = this.f33178o;
            int i6 = i3 / i4;
            for (int i7 = 0; i7 < i5 && this.f33177n + i7 < Flow.this.f33147I1; i7++) {
                ConstraintWidget constraintWidget = Flow.this.f33146H1[this.f33177n + i7];
                if (this.f33164a == 0) {
                    if (constraintWidget != null && constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f33094w == 0) {
                        Flow.this.m25449K1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i6, constraintWidget.m25261X(), constraintWidget.m25330z());
                    }
                } else if (constraintWidget != null && constraintWidget.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f33096x == 0) {
                    Flow.this.m25449K1(constraintWidget, constraintWidget.m25225C(), constraintWidget.m25267a0(), ConstraintWidget.DimensionBehaviour.FIXED, i6);
                }
            }
            m25414h();
        }

        /* JADX INFO: renamed from: i */
        public void m25421i(int i3) {
            this.f33177n = i3;
        }

        /* JADX INFO: renamed from: j */
        public void m25422j(int i3, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i4, int i5, int i6, int i7, int i8) {
            this.f33164a = i3;
            this.f33167d = constraintAnchor;
            this.f33168e = constraintAnchor2;
            this.f33169f = constraintAnchor3;
            this.f33170g = constraintAnchor4;
            this.f33171h = i4;
            this.f33172i = i5;
            this.f33173j = i6;
            this.f33174k = i7;
            this.f33180q = i8;
        }
    }

    /* JADX INFO: renamed from: q2 */
    private void m25387q2(boolean z2) {
        ConstraintWidget constraintWidget;
        float f3;
        int i3;
        if (this.f33145G1 == null || this.f33144F1 == null || this.f33143E1 == null) {
            return;
        }
        for (int i4 = 0; i4 < this.f33147I1; i4++) {
            this.f33146H1[i4].m25331z0();
        }
        int[] iArr = this.f33145G1;
        int i5 = iArr[0];
        int i6 = iArr[1];
        float f4 = this.f33154q1;
        ConstraintWidget constraintWidget2 = null;
        int i7 = 0;
        while (i7 < i5) {
            if (z2) {
                i3 = (i5 - i7) - 1;
                f3 = 1.0f - this.f33154q1;
            } else {
                f3 = f4;
                i3 = i7;
            }
            ConstraintWidget constraintWidget3 = this.f33144F1[i3];
            if (constraintWidget3 != null && constraintWidget3.m25265Z() != 8) {
                if (i7 == 0) {
                    constraintWidget3.m25292l(constraintWidget3.f33036Q, this.f33036Q, m25446G1());
                    constraintWidget3.m25256U0(this.f33148k1);
                    constraintWidget3.m25254T0(f3);
                }
                if (i7 == i5 - 1) {
                    constraintWidget3.m25292l(constraintWidget3.f33040S, this.f33040S, m25447H1());
                }
                if (i7 > 0 && constraintWidget2 != null) {
                    constraintWidget3.m25292l(constraintWidget3.f33036Q, constraintWidget2.f33040S, this.f33160w1);
                    constraintWidget2.m25292l(constraintWidget2.f33040S, constraintWidget3.f33036Q, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i7++;
            f4 = f3;
        }
        for (int i8 = 0; i8 < i6; i8++) {
            ConstraintWidget constraintWidget4 = this.f33143E1[i8];
            if (constraintWidget4 != null && constraintWidget4.m25265Z() != 8) {
                if (i8 == 0) {
                    constraintWidget4.m25292l(constraintWidget4.f33038R, this.f33038R, m25448I1());
                    constraintWidget4.m25294l1(this.f33149l1);
                    constraintWidget4.m25291k1(this.f33155r1);
                }
                if (i8 == i6 - 1) {
                    constraintWidget4.m25292l(constraintWidget4.f33042T, this.f33042T, m25445F1());
                }
                if (i8 > 0 && constraintWidget2 != null) {
                    constraintWidget4.m25292l(constraintWidget4.f33038R, constraintWidget2.f33042T, this.f33161x1);
                    constraintWidget2.m25292l(constraintWidget2.f33042T, constraintWidget4.f33038R, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i9 = 0; i9 < i5; i9++) {
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = (i10 * i5) + i9;
                if (this.f33141C1 == 1) {
                    i11 = (i9 * i6) + i10;
                }
                ConstraintWidget[] constraintWidgetArr = this.f33146H1;
                if (i11 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i11]) != null && constraintWidget.m25265Z() != 8) {
                    ConstraintWidget constraintWidget5 = this.f33144F1[i9];
                    ConstraintWidget constraintWidget6 = this.f33143E1[i10];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.m25292l(constraintWidget.f33036Q, constraintWidget5.f33036Q, 0);
                        constraintWidget.m25292l(constraintWidget.f33040S, constraintWidget5.f33040S, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.m25292l(constraintWidget.f33038R, constraintWidget6.f33038R, 0);
                        constraintWidget.m25292l(constraintWidget.f33042T, constraintWidget6.f33042T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r2 */
    public int m25388r2(ConstraintWidget constraintWidget, int i3) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i4 = constraintWidget.f33096x;
            if (i4 == 0) {
                return 0;
            }
            if (i4 == 2) {
                int i5 = (int) (constraintWidget.f33012E * i3);
                if (i5 != constraintWidget.m25330z()) {
                    constraintWidget.m25280f1(true);
                    m25449K1(constraintWidget, constraintWidget.m25225C(), constraintWidget.m25267a0(), ConstraintWidget.DimensionBehaviour.FIXED, i5);
                }
                return i5;
            }
            if (i4 == 1) {
                return constraintWidget.m25330z();
            }
            if (i4 == 3) {
                return (int) ((constraintWidget.m25267a0() * constraintWidget.f33061f0) + 0.5f);
            }
        }
        return constraintWidget.m25330z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s2 */
    public int m25389s2(ConstraintWidget constraintWidget, int i3) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i4 = constraintWidget.f33094w;
            if (i4 == 0) {
                return 0;
            }
            if (i4 == 2) {
                int i5 = (int) (constraintWidget.f33006B * i3);
                if (i5 != constraintWidget.m25267a0()) {
                    constraintWidget.m25280f1(true);
                    m25449K1(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i5, constraintWidget.m25261X(), constraintWidget.m25330z());
                }
                return i5;
            }
            if (i4 == 1) {
                return constraintWidget.m25267a0();
            }
            if (i4 == 3) {
                return (int) ((constraintWidget.m25330z() * constraintWidget.f33061f0) + 0.5f);
            }
        }
        return constraintWidget.m25267a0();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: t2 */
    private void m25390t2(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Flow.m25390t2(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: u2 */
    private void m25391u2(ConstraintWidget[] constraintWidgetArr, int i3, int i4, int i5, int[] iArr) {
        int i6;
        int i7;
        int i8;
        ConstraintAnchor constraintAnchor;
        int iM25447H1;
        ConstraintAnchor constraintAnchor2;
        int iM25445F1;
        int i9;
        if (i3 == 0) {
            return;
        }
        this.f33142D1.clear();
        WidgetsList widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
        this.f33142D1.add(widgetsList);
        if (i4 == 0) {
            i6 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < i3) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i11];
                int iM25389s2 = m25389s2(constraintWidget, i5);
                if (constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6++;
                }
                int i12 = i6;
                boolean z2 = (i10 == i5 || (this.f33160w1 + i10) + iM25389s2 > i5) && widgetsList.f33165b != null;
                if (!z2 && i11 > 0 && (i9 = this.f33140B1) > 0 && i11 % i9 == 0) {
                    z2 = true;
                }
                if (z2) {
                    widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
                    widgetsList.m25421i(i11);
                    this.f33142D1.add(widgetsList);
                } else {
                    if (i11 > 0) {
                        i10 += this.f33160w1 + iM25389s2;
                    }
                    widgetsList.m25415b(constraintWidget);
                    i11++;
                    i6 = i12;
                }
                i10 = iM25389s2;
                widgetsList.m25415b(constraintWidget);
                i11++;
                i6 = i12;
            }
        } else {
            i6 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i14 < i3) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i14];
                int iM25388r2 = m25388r2(constraintWidget2, i5);
                if (constraintWidget2.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6++;
                }
                int i15 = i6;
                boolean z3 = (i13 == i5 || (this.f33161x1 + i13) + iM25388r2 > i5) && widgetsList.f33165b != null;
                if (!z3 && i14 > 0 && (i7 = this.f33140B1) > 0 && i14 % i7 == 0) {
                    z3 = true;
                }
                if (z3) {
                    widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
                    widgetsList.m25421i(i14);
                    this.f33142D1.add(widgetsList);
                } else {
                    if (i14 > 0) {
                        i13 += this.f33161x1 + iM25388r2;
                    }
                    widgetsList.m25415b(constraintWidget2);
                    i14++;
                    i6 = i15;
                }
                i13 = iM25388r2;
                widgetsList.m25415b(constraintWidget2);
                i14++;
                i6 = i15;
            }
        }
        int size = this.f33142D1.size();
        ConstraintAnchor constraintAnchor3 = this.f33036Q;
        ConstraintAnchor constraintAnchor4 = this.f33038R;
        ConstraintAnchor constraintAnchor5 = this.f33040S;
        ConstraintAnchor constraintAnchor6 = this.f33042T;
        int iM25446G1 = m25446G1();
        int iM25448I1 = m25448I1();
        int iM25447H2 = m25447H1();
        int iM25445F2 = m25445F1();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z4 = dimensionBehaviourM25225C == dimensionBehaviour || m25261X() == dimensionBehaviour;
        if (i6 > 0 && z4) {
            for (int i16 = 0; i16 < size; i16++) {
                WidgetsList widgetsList2 = (WidgetsList) this.f33142D1.get(i16);
                if (i4 == 0) {
                    widgetsList2.m25420g(i5 - widgetsList2.m25419f());
                } else {
                    widgetsList2.m25420g(i5 - widgetsList2.m25418e());
                }
            }
        }
        int i17 = iM25448I1;
        int i18 = iM25447H2;
        int iM25418e = 0;
        int iM25419f = 0;
        int i19 = 0;
        int i20 = iM25446G1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i21 = iM25445F2;
        while (i19 < size) {
            WidgetsList widgetsList3 = (WidgetsList) this.f33142D1.get(i19);
            if (i4 == 0) {
                if (i19 < size - 1) {
                    constraintAnchor2 = ((WidgetsList) this.f33142D1.get(i19 + 1)).f33165b.f33038R;
                    iM25445F1 = 0;
                } else {
                    constraintAnchor2 = this.f33042T;
                    iM25445F1 = m25445F1();
                }
                ConstraintAnchor constraintAnchor9 = widgetsList3.f33165b.f33042T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i22 = iM25418e;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i23 = iM25419f;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i8 = i19;
                widgetsList3.m25422j(i4, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i20, i17, i18, iM25445F1, i5);
                int iMax = Math.max(i23, widgetsList3.m25419f());
                iM25418e = i22 + widgetsList3.m25418e();
                if (i8 > 0) {
                    iM25418e += this.f33161x1;
                }
                constraintAnchor8 = constraintAnchor11;
                iM25419f = iMax;
                constraintAnchor7 = constraintAnchor9;
                i17 = 0;
                constraintAnchor = constraintAnchor14;
                int i24 = iM25445F1;
                constraintAnchor6 = constraintAnchor2;
                i21 = i24;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i25 = iM25418e;
                int i26 = iM25419f;
                i8 = i19;
                if (i8 < size - 1) {
                    constraintAnchor = ((WidgetsList) this.f33142D1.get(i8 + 1)).f33165b.f33036Q;
                    iM25447H1 = 0;
                } else {
                    constraintAnchor = this.f33040S;
                    iM25447H1 = m25447H1();
                }
                ConstraintAnchor constraintAnchor16 = widgetsList3.f33165b.f33040S;
                widgetsList3.m25422j(i4, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i20, i17, iM25447H1, i21, i5);
                iM25419f = i26 + widgetsList3.m25419f();
                int iMax2 = Math.max(i25, widgetsList3.m25418e());
                if (i8 > 0) {
                    iM25419f += this.f33160w1;
                }
                iM25418e = iMax2;
                i18 = iM25447H1;
                constraintAnchor8 = constraintAnchor16;
                i20 = 0;
            }
            i19 = i8 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = iM25419f;
        iArr[1] = iM25418e;
    }

    /* JADX INFO: renamed from: v2 */
    private void m25392v2(ConstraintWidget[] constraintWidgetArr, int i3, int i4, int i5, int[] iArr) {
        int i6;
        int i7;
        int i8;
        ConstraintAnchor constraintAnchor;
        int iM25447H1;
        ConstraintAnchor constraintAnchor2;
        int iM25445F1;
        int i9;
        if (i3 == 0) {
            return;
        }
        this.f33142D1.clear();
        WidgetsList widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
        this.f33142D1.add(widgetsList);
        if (i4 == 0) {
            int i10 = 0;
            i6 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i3) {
                i10++;
                ConstraintWidget constraintWidget = constraintWidgetArr[i12];
                int iM25389s2 = m25389s2(constraintWidget, i5);
                if (constraintWidget.m25225C() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6++;
                }
                int i13 = i6;
                boolean z2 = (i11 == i5 || (this.f33160w1 + i11) + iM25389s2 > i5) && widgetsList.f33165b != null;
                if (!z2 && i12 > 0 && (i9 = this.f33140B1) > 0 && i10 > i9) {
                    z2 = true;
                }
                if (z2) {
                    widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
                    widgetsList.m25421i(i12);
                    this.f33142D1.add(widgetsList);
                    i11 = iM25389s2;
                    i10 = 1;
                } else {
                    i11 = i12 > 0 ? i11 + this.f33160w1 + iM25389s2 : iM25389s2;
                }
                widgetsList.m25415b(constraintWidget);
                i12++;
                i6 = i13;
            }
        } else {
            int i14 = 0;
            i6 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < i3) {
                i14++;
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i16];
                int iM25388r2 = m25388r2(constraintWidget2, i5);
                if (constraintWidget2.m25261X() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6++;
                }
                int i17 = i6;
                boolean z3 = (i15 == i5 || (this.f33161x1 + i15) + iM25388r2 > i5) && widgetsList.f33165b != null;
                if (!z3 && i16 > 0 && (i7 = this.f33140B1) > 0 && i14 > i7) {
                    z3 = true;
                }
                if (z3) {
                    widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
                    widgetsList.m25421i(i16);
                    this.f33142D1.add(widgetsList);
                    i15 = iM25388r2;
                    i14 = 1;
                } else {
                    i15 = i16 > 0 ? i15 + this.f33161x1 + iM25388r2 : iM25388r2;
                }
                widgetsList.m25415b(constraintWidget2);
                i16++;
                i6 = i17;
            }
        }
        int size = this.f33142D1.size();
        ConstraintAnchor constraintAnchor3 = this.f33036Q;
        ConstraintAnchor constraintAnchor4 = this.f33038R;
        ConstraintAnchor constraintAnchor5 = this.f33040S;
        ConstraintAnchor constraintAnchor6 = this.f33042T;
        int iM25446G1 = m25446G1();
        int iM25448I1 = m25448I1();
        int iM25447H2 = m25447H1();
        int iM25445F2 = m25445F1();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z4 = dimensionBehaviourM25225C == dimensionBehaviour || m25261X() == dimensionBehaviour;
        if (i6 > 0 && z4) {
            for (int i18 = 0; i18 < size; i18++) {
                WidgetsList widgetsList2 = (WidgetsList) this.f33142D1.get(i18);
                if (i4 == 0) {
                    widgetsList2.m25420g(i5 - widgetsList2.m25419f());
                } else {
                    widgetsList2.m25420g(i5 - widgetsList2.m25418e());
                }
            }
        }
        int i19 = iM25448I1;
        int i20 = iM25447H2;
        int iM25418e = 0;
        int iM25419f = 0;
        int i21 = 0;
        int i22 = iM25446G1;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i23 = iM25445F2;
        while (i21 < size) {
            WidgetsList widgetsList3 = (WidgetsList) this.f33142D1.get(i21);
            if (i4 == 0) {
                if (i21 < size - 1) {
                    constraintAnchor2 = ((WidgetsList) this.f33142D1.get(i21 + 1)).f33165b.f33038R;
                    iM25445F1 = 0;
                } else {
                    constraintAnchor2 = this.f33042T;
                    iM25445F1 = m25445F1();
                }
                ConstraintAnchor constraintAnchor9 = widgetsList3.f33165b.f33042T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i24 = iM25418e;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i25 = iM25419f;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i8 = i21;
                widgetsList3.m25422j(i4, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i22, i19, i20, iM25445F1, i5);
                int iMax = Math.max(i25, widgetsList3.m25419f());
                iM25418e = i24 + widgetsList3.m25418e();
                if (i8 > 0) {
                    iM25418e += this.f33161x1;
                }
                constraintAnchor8 = constraintAnchor11;
                iM25419f = iMax;
                constraintAnchor7 = constraintAnchor9;
                i19 = 0;
                constraintAnchor = constraintAnchor14;
                int i26 = iM25445F1;
                constraintAnchor6 = constraintAnchor2;
                i23 = i26;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i27 = iM25418e;
                int i28 = iM25419f;
                i8 = i21;
                if (i8 < size - 1) {
                    constraintAnchor = ((WidgetsList) this.f33142D1.get(i8 + 1)).f33165b.f33036Q;
                    iM25447H1 = 0;
                } else {
                    constraintAnchor = this.f33040S;
                    iM25447H1 = m25447H1();
                }
                ConstraintAnchor constraintAnchor16 = widgetsList3.f33165b.f33040S;
                widgetsList3.m25422j(i4, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i22, i19, iM25447H1, i23, i5);
                iM25419f = i28 + widgetsList3.m25419f();
                int iMax2 = Math.max(i27, widgetsList3.m25418e());
                if (i8 > 0) {
                    iM25419f += this.f33160w1;
                }
                iM25418e = iMax2;
                i20 = iM25447H1;
                constraintAnchor8 = constraintAnchor16;
                i22 = 0;
            }
            i21 = i8 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = iM25419f;
        iArr[1] = iM25418e;
    }

    /* JADX INFO: renamed from: w2 */
    private void m25393w2(ConstraintWidget[] constraintWidgetArr, int i3, int i4, int i5, int[] iArr) {
        WidgetsList widgetsList;
        if (i3 == 0) {
            return;
        }
        if (this.f33142D1.size() == 0) {
            widgetsList = new WidgetsList(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, i5);
            this.f33142D1.add(widgetsList);
        } else {
            WidgetsList widgetsList2 = (WidgetsList) this.f33142D1.get(0);
            widgetsList2.m25416c();
            widgetsList = widgetsList2;
            widgetsList.m25422j(i4, this.f33036Q, this.f33038R, this.f33040S, this.f33042T, m25446G1(), m25448I1(), m25447H1(), m25445F1(), i5);
        }
        for (int i6 = 0; i6 < i3; i6++) {
            widgetsList.m25415b(constraintWidgetArr[i6]);
        }
        iArr[0] = widgetsList.m25419f();
        iArr[1] = widgetsList.m25418e();
    }

    /* JADX INFO: renamed from: A2 */
    public void m25394A2(int i3) {
        this.f33151n1 = i3;
    }

    /* JADX INFO: renamed from: B2 */
    public void m25395B2(int i3) {
        this.f33162y1 = i3;
    }

    /* JADX INFO: renamed from: C2 */
    public void m25396C2(float f3) {
        this.f33154q1 = f3;
    }

    /* JADX INFO: renamed from: D2 */
    public void m25397D2(int i3) {
        this.f33160w1 = i3;
    }

    /* JADX INFO: renamed from: E2 */
    public void m25398E2(int i3) {
        this.f33148k1 = i3;
    }

    /* JADX INFO: renamed from: F2 */
    public void m25399F2(float f3) {
        this.f33158u1 = f3;
    }

    /* JADX INFO: renamed from: G2 */
    public void m25400G2(int i3) {
        this.f33152o1 = i3;
    }

    /* JADX INFO: renamed from: H2 */
    public void m25401H2(float f3) {
        this.f33159v1 = f3;
    }

    /* JADX INFO: renamed from: I2 */
    public void m25402I2(int i3) {
        this.f33153p1 = i3;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    /* JADX INFO: renamed from: J1 */
    public void mo25164J1(int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z2;
        char c3;
        int iMin;
        int iMin2;
        if (this.f33192W0 > 0 && !m25450L1()) {
            m25453O1(0, 0);
            m25452N1(false);
            return;
        }
        int iM25446G1 = m25446G1();
        int iM25447H1 = m25447H1();
        int iM25448I1 = m25448I1();
        int iM25445F1 = m25445F1();
        int[] iArr = new int[2];
        int i9 = (i4 - iM25446G1) - iM25447H1;
        int i10 = this.f33141C1;
        if (i10 == 1) {
            i9 = (i6 - iM25448I1) - iM25445F1;
        }
        int i11 = i9;
        if (i10 == 0) {
            if (this.f33148k1 == -1) {
                this.f33148k1 = 0;
            }
            if (this.f33149l1 == -1) {
                this.f33149l1 = 0;
            }
        } else {
            if (this.f33148k1 == -1) {
                this.f33148k1 = 0;
            }
            if (this.f33149l1 == -1) {
                this.f33149l1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.f33191V0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i7 = this.f33192W0;
            if (i12 >= i7) {
                break;
            }
            if (this.f33191V0[i12].m25265Z() == 8) {
                i13++;
            }
            i12++;
        }
        if (i13 > 0) {
            constraintWidgetArr = new ConstraintWidget[i7 - i13];
            int i14 = 0;
            for (int i15 = 0; i15 < this.f33192W0; i15++) {
                ConstraintWidget constraintWidget = this.f33191V0[i15];
                if (constraintWidget.m25265Z() != 8) {
                    constraintWidgetArr[i14] = constraintWidget;
                    i14++;
                }
            }
            i8 = i14;
        } else {
            i8 = i7;
        }
        this.f33146H1 = constraintWidgetArr;
        this.f33147I1 = i8;
        int i16 = this.f33139A1;
        if (i16 == 0) {
            z2 = true;
            m25393w2(constraintWidgetArr, i8, this.f33141C1, i11, iArr);
        } else if (i16 == 1) {
            z2 = true;
            m25391u2(constraintWidgetArr, i8, this.f33141C1, i11, iArr);
        } else {
            if (i16 != 2) {
                if (i16 != 3) {
                    iArr = iArr;
                    c3 = 0;
                    z2 = true;
                } else {
                    z2 = true;
                    m25392v2(constraintWidgetArr, i8, this.f33141C1, i11, iArr);
                }
                iMin = iArr[c3] + iM25446G1 + iM25447H1;
                iMin2 = iArr[z2 ? 1 : 0] + iM25448I1 + iM25445F1;
                if (i3 == 1073741824) {
                    iMin = i4;
                } else if (i3 == Integer.MIN_VALUE) {
                    iMin = Math.min(iMin, i4);
                } else if (i3 != 0) {
                    iMin = 0;
                }
                if (i5 == 1073741824) {
                    iMin2 = i6;
                } else if (i5 == Integer.MIN_VALUE) {
                    iMin2 = Math.min(iMin2, i6);
                } else if (i5 != 0) {
                    iMin2 = 0;
                }
                m25453O1(iMin, iMin2);
                m25310r1(iMin);
                m25253S0(iMin2);
                if (this.f33192W0 <= 0) {
                    z2 = false;
                }
                m25452N1(z2);
            }
            z2 = true;
            m25390t2(constraintWidgetArr, i8, this.f33141C1, i11, iArr);
        }
        c3 = 0;
        iMin = iArr[c3] + iM25446G1 + iM25447H1;
        iMin2 = iArr[z2 ? 1 : 0] + iM25448I1 + iM25445F1;
        if (i3 == 1073741824) {
            iMin = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i4);
        } else if (i3 != 0) {
            iMin = 0;
        }
        if (i5 == 1073741824) {
            iMin2 = i6;
        } else if (i5 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i6);
        } else if (i5 != 0) {
            iMin2 = 0;
        }
        m25453O1(iMin, iMin2);
        m25310r1(iMin);
        m25253S0(iMin2);
        if (this.f33192W0 <= 0) {
            z2 = false;
        }
        m25452N1(z2);
    }

    /* JADX INFO: renamed from: J2 */
    public void m25403J2(int i3) {
        this.f33140B1 = i3;
    }

    /* JADX INFO: renamed from: K2 */
    public void m25404K2(int i3) {
        this.f33141C1 = i3;
    }

    /* JADX INFO: renamed from: L2 */
    public void m25405L2(int i3) {
        this.f33163z1 = i3;
    }

    /* JADX INFO: renamed from: M2 */
    public void m25406M2(float f3) {
        this.f33155r1 = f3;
    }

    /* JADX INFO: renamed from: N2 */
    public void m25407N2(int i3) {
        this.f33161x1 = i3;
    }

    /* JADX INFO: renamed from: O2 */
    public void m25408O2(int i3) {
        this.f33149l1 = i3;
    }

    /* JADX INFO: renamed from: P2 */
    public void m25409P2(int i3) {
        this.f33139A1 = i3;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: g */
    public void mo25165g(LinearSystem linearSystem, boolean z2) {
        super.mo25165g(linearSystem, z2);
        boolean z3 = m25243N() != null && ((ConstraintWidgetContainer) m25243N()).m25357Y1();
        int i3 = this.f33139A1;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = this.f33142D1.size();
                int i4 = 0;
                while (i4 < size) {
                    ((WidgetsList) this.f33142D1.get(i4)).m25417d(z3, i4, i4 == size + (-1));
                    i4++;
                }
            } else if (i3 == 2) {
                m25387q2(z3);
            } else if (i3 == 3) {
                int size2 = this.f33142D1.size();
                int i5 = 0;
                while (i5 < size2) {
                    ((WidgetsList) this.f33142D1.get(i5)).m25417d(z3, i5, i5 == size2 + (-1));
                    i5++;
                }
            }
        } else if (this.f33142D1.size() > 0) {
            ((WidgetsList) this.f33142D1.get(0)).m25417d(z3, 0, true);
        }
        m25452N1(false);
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: n */
    public void mo25182n(ConstraintWidget constraintWidget, HashMap map) {
        super.mo25182n(constraintWidget, map);
        Flow flow = (Flow) constraintWidget;
        this.f33148k1 = flow.f33148k1;
        this.f33149l1 = flow.f33149l1;
        this.f33150m1 = flow.f33150m1;
        this.f33151n1 = flow.f33151n1;
        this.f33152o1 = flow.f33152o1;
        this.f33153p1 = flow.f33153p1;
        this.f33154q1 = flow.f33154q1;
        this.f33155r1 = flow.f33155r1;
        this.f33156s1 = flow.f33156s1;
        this.f33157t1 = flow.f33157t1;
        this.f33158u1 = flow.f33158u1;
        this.f33159v1 = flow.f33159v1;
        this.f33160w1 = flow.f33160w1;
        this.f33161x1 = flow.f33161x1;
        this.f33162y1 = flow.f33162y1;
        this.f33163z1 = flow.f33163z1;
        this.f33139A1 = flow.f33139A1;
        this.f33140B1 = flow.f33140B1;
        this.f33141C1 = flow.f33141C1;
    }

    /* JADX INFO: renamed from: x2 */
    public void m25410x2(float f3) {
        this.f33156s1 = f3;
    }

    /* JADX INFO: renamed from: y2 */
    public void m25411y2(int i3) {
        this.f33150m1 = i3;
    }

    /* JADX INFO: renamed from: z2 */
    public void m25412z2(float f3) {
        this.f33157t1 = f3;
    }
}

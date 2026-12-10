package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.Direct;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* JADX INFO: renamed from: A1 */
    public BasicMeasure.Measure f33108A1;

    /* JADX INFO: renamed from: W0 */
    BasicMeasure f33109W0;

    /* JADX INFO: renamed from: X0 */
    public DependencyGraph f33110X0;

    /* JADX INFO: renamed from: Y0 */
    private int f33111Y0;

    /* JADX INFO: renamed from: Z0 */
    protected BasicMeasure.Measurer f33112Z0;

    /* JADX INFO: renamed from: a1 */
    private boolean f33113a1;

    /* JADX INFO: renamed from: b1 */
    public Metrics f33114b1;

    /* JADX INFO: renamed from: c1 */
    protected LinearSystem f33115c1;

    /* JADX INFO: renamed from: d1 */
    int f33116d1;

    /* JADX INFO: renamed from: e1 */
    int f33117e1;

    /* JADX INFO: renamed from: f1 */
    int f33118f1;

    /* JADX INFO: renamed from: g1 */
    int f33119g1;

    /* JADX INFO: renamed from: h1 */
    public int f33120h1;

    /* JADX INFO: renamed from: i1 */
    public int f33121i1;

    /* JADX INFO: renamed from: j1 */
    ChainHead[] f33122j1;

    /* JADX INFO: renamed from: k1 */
    ChainHead[] f33123k1;

    /* JADX INFO: renamed from: l1 */
    public boolean f33124l1;

    /* JADX INFO: renamed from: m1 */
    public boolean f33125m1;

    /* JADX INFO: renamed from: n1 */
    public boolean f33126n1;

    /* JADX INFO: renamed from: o1 */
    public int f33127o1;

    /* JADX INFO: renamed from: p1 */
    public int f33128p1;

    /* JADX INFO: renamed from: q1 */
    private int f33129q1;

    /* JADX INFO: renamed from: r1 */
    public boolean f33130r1;

    /* JADX INFO: renamed from: s1 */
    private boolean f33131s1;

    /* JADX INFO: renamed from: t1 */
    private boolean f33132t1;

    /* JADX INFO: renamed from: u1 */
    int f33133u1;

    /* JADX INFO: renamed from: v1 */
    private WeakReference f33134v1;

    /* JADX INFO: renamed from: w1 */
    private WeakReference f33135w1;

    /* JADX INFO: renamed from: x1 */
    private WeakReference f33136x1;

    /* JADX INFO: renamed from: y1 */
    private WeakReference f33137y1;

    /* JADX INFO: renamed from: z1 */
    HashSet f33138z1;

    public ConstraintWidgetContainer() {
        this.f33109W0 = new BasicMeasure(this);
        this.f33110X0 = new DependencyGraph(this);
        this.f33112Z0 = null;
        this.f33113a1 = false;
        this.f33115c1 = new LinearSystem();
        this.f33120h1 = 0;
        this.f33121i1 = 0;
        this.f33122j1 = new ChainHead[4];
        this.f33123k1 = new ChainHead[4];
        this.f33124l1 = false;
        this.f33125m1 = false;
        this.f33126n1 = false;
        this.f33127o1 = 0;
        this.f33128p1 = 0;
        this.f33129q1 = 257;
        this.f33130r1 = false;
        this.f33131s1 = false;
        this.f33132t1 = false;
        this.f33133u1 = 0;
        this.f33134v1 = null;
        this.f33135w1 = null;
        this.f33136x1 = null;
        this.f33137y1 = null;
        this.f33138z1 = new HashSet();
        this.f33108A1 = new BasicMeasure.Measure();
    }

    public ConstraintWidgetContainer(int i3, int i4) {
        super(i3, i4);
        this.f33109W0 = new BasicMeasure(this);
        this.f33110X0 = new DependencyGraph(this);
        this.f33112Z0 = null;
        this.f33113a1 = false;
        this.f33115c1 = new LinearSystem();
        this.f33120h1 = 0;
        this.f33121i1 = 0;
        this.f33122j1 = new ChainHead[4];
        this.f33123k1 = new ChainHead[4];
        this.f33124l1 = false;
        this.f33125m1 = false;
        this.f33126n1 = false;
        this.f33127o1 = 0;
        this.f33128p1 = 0;
        this.f33129q1 = 257;
        this.f33130r1 = false;
        this.f33131s1 = false;
        this.f33132t1 = false;
        this.f33133u1 = 0;
        this.f33134v1 = null;
        this.f33135w1 = null;
        this.f33136x1 = null;
        this.f33137y1 = null;
        this.f33138z1 = new HashSet();
        this.f33108A1 = new BasicMeasure.Measure();
    }

    /* JADX INFO: renamed from: F1 */
    private void m25333F1(ConstraintWidget constraintWidget) {
        int i3 = this.f33120h1 + 1;
        ChainHead[] chainHeadArr = this.f33123k1;
        if (i3 >= chainHeadArr.length) {
            this.f33123k1 = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f33123k1[this.f33120h1] = new ChainHead(constraintWidget, 0, m25357Y1());
        this.f33120h1++;
    }

    /* JADX INFO: renamed from: I1 */
    private void m25334I1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f33115c1.m24424h(solverVariable, this.f33115c1.m24431q(constraintAnchor), 0, 5);
    }

    /* JADX INFO: renamed from: J1 */
    private void m25335J1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f33115c1.m24424h(this.f33115c1.m24431q(constraintAnchor), solverVariable, 0, 5);
    }

    /* JADX INFO: renamed from: K1 */
    private void m25336K1(ConstraintWidget constraintWidget) {
        int i3 = this.f33121i1 + 1;
        ChainHead[] chainHeadArr = this.f33122j1;
        if (i3 >= chainHeadArr.length) {
            this.f33122j1 = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f33122j1[this.f33121i1] = new ChainHead(constraintWidget, 1, m25357Y1());
        this.f33121i1++;
    }

    /* JADX INFO: renamed from: b2 */
    public static boolean m25337b2(int i3, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, BasicMeasure.Measure measure, int i4) {
        int i5;
        int i6;
        if (measurer == null) {
            return false;
        }
        if (constraintWidget.m25265Z() == 8 || (constraintWidget instanceof Guideline) || (constraintWidget instanceof Barrier)) {
            measure.f33218e = 0;
            measure.f33219f = 0;
            return false;
        }
        measure.f33214a = constraintWidget.m25225C();
        measure.f33215b = constraintWidget.m25261X();
        measure.f33216c = constraintWidget.m25267a0();
        measure.f33217d = constraintWidget.m25330z();
        measure.f33222i = false;
        measure.f33223j = i4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f33214a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z2 = dimensionBehaviour == dimensionBehaviour2;
        boolean z3 = measure.f33215b == dimensionBehaviour2;
        boolean z4 = z2 && constraintWidget.f33061f0 > 0.0f;
        boolean z5 = z3 && constraintWidget.f33061f0 > 0.0f;
        if (z2 && constraintWidget.m25276e0(0) && constraintWidget.f33094w == 0 && !z4) {
            measure.f33214a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z3 && constraintWidget.f33096x == 0) {
                measure.f33214a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (z3 && constraintWidget.m25276e0(1) && constraintWidget.f33096x == 0 && !z5) {
            measure.f33215b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z2 && constraintWidget.f33094w == 0) {
                measure.f33215b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z3 = false;
        }
        if (constraintWidget.mo25183r0()) {
            measure.f33214a = ConstraintWidget.DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (constraintWidget.mo25184s0()) {
            measure.f33215b = ConstraintWidget.DimensionBehaviour.FIXED;
            z3 = false;
        }
        if (z4) {
            if (constraintWidget.f33098y[0] == 4) {
                measure.f33214a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z3) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = measure.f33215b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i6 = measure.f33217d;
                } else {
                    measure.f33214a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.mo24115b(constraintWidget, measure);
                    i6 = measure.f33219f;
                }
                measure.f33214a = dimensionBehaviour4;
                measure.f33216c = (int) (constraintWidget.m25325x() * i6);
            }
        }
        if (z5) {
            if (constraintWidget.f33098y[1] == 4) {
                measure.f33215b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z2) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = measure.f33214a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i5 = measure.f33216c;
                } else {
                    measure.f33215b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.mo24115b(constraintWidget, measure);
                    i5 = measure.f33218e;
                }
                measure.f33215b = dimensionBehaviour6;
                if (constraintWidget.m25328y() == -1) {
                    measure.f33217d = (int) (i5 / constraintWidget.m25325x());
                } else {
                    measure.f33217d = (int) (constraintWidget.m25325x() * i5);
                }
            }
        }
        measurer.mo24115b(constraintWidget, measure);
        constraintWidget.m25310r1(measure.f33218e);
        constraintWidget.m25253S0(measure.f33219f);
        constraintWidget.m25252R0(measure.f33221h);
        constraintWidget.m25232H0(measure.f33220g);
        measure.f33223j = BasicMeasure.Measure.f33211k;
        return measure.f33222i;
    }

    /* JADX INFO: renamed from: d2 */
    private void m25338d2() {
        this.f33120h1 = 0;
        this.f33121i1 = 0;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0312 A[PHI: r2 r16
      0x0312: PHI (r2v14 boolean) = (r2v13 boolean), (r2v18 boolean), (r2v18 boolean), (r2v18 boolean) binds: [B:141:0x02d3, B:149:0x02f8, B:150:0x02fa, B:152:0x0300] A[DONT_GENERATE, DONT_INLINE]
      0x0312: PHI (r16v4 boolean) = (r16v3 boolean), (r16v5 boolean), (r16v5 boolean), (r16v5 boolean) binds: [B:141:0x02d3, B:149:0x02f8, B:150:0x02fa, B:152:0x0300] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // androidx.constraintlayout.core.widgets.WidgetContainer
    /* JADX INFO: renamed from: A1 */
    public void mo25339A1() {
        int i3;
        int i4;
        boolean z2;
        boolean zM25365i2;
        boolean z3;
        ?? r6;
        boolean z4;
        boolean z5;
        int i5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        this.f33065h0 = 0;
        this.f33067i0 = 0;
        this.f33131s1 = false;
        this.f33132t1 = false;
        int size = this.f33207V0.size();
        int iMax = Math.max(0, m25267a0());
        int iMax2 = Math.max(0, m25330z());
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f33053b0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
        Metrics metrics = this.f33114b1;
        if (metrics != null) {
            metrics.f31840E++;
        }
        if (this.f33111Y0 == 0 && Optimizer.m25439b(this.f33129q1, 1)) {
            Direct.m25505h(this, m25350R1());
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) this.f33207V0.get(i6);
                if (constraintWidget.m25307q0() && !(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier) && !(constraintWidget instanceof VirtualLayout) && !constraintWidget.m25304p0()) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = constraintWidget.m25322w(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w2 = constraintWidget.m25322w(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourM25322w != dimensionBehaviour4 || constraintWidget.f33094w == 1 || dimensionBehaviourM25322w2 != dimensionBehaviour4 || constraintWidget.f33096x == 1) {
                        m25337b2(0, constraintWidget, this.f33112Z0, new BasicMeasure.Measure(), BasicMeasure.Measure.f33211k);
                    }
                }
            }
        }
        if (size <= 2 || !((dimensionBehaviour3 == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour2 == dimensionBehaviour) && Optimizer.m25439b(this.f33129q1, 1024) && Grouping.m25509c(this, m25350R1()))) {
            i3 = iMax2;
            i4 = iMax;
            z2 = false;
        } else {
            if (dimensionBehaviour3 == dimensionBehaviour) {
                if (iMax >= m25267a0() || iMax <= 0) {
                    iMax = m25267a0();
                } else {
                    m25310r1(iMax);
                    this.f33131s1 = true;
                }
            }
            if (dimensionBehaviour2 == dimensionBehaviour) {
                if (iMax2 >= m25330z() || iMax2 <= 0) {
                    iMax2 = m25330z();
                } else {
                    m25253S0(iMax2);
                    this.f33132t1 = true;
                }
            }
            i3 = iMax2;
            i4 = iMax;
            z2 = true;
        }
        boolean z6 = m25360c2(64) || m25360c2(128);
        LinearSystem linearSystem = this.f33115c1;
        linearSystem.f31826i = false;
        linearSystem.f31827j = false;
        if (this.f33129q1 != 0 && z6) {
            linearSystem.f31827j = true;
        }
        ArrayList arrayList = this.f33207V0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z7 = dimensionBehaviourM25225C == dimensionBehaviour5 || m25261X() == dimensionBehaviour5;
        m25338d2();
        for (int i7 = 0; i7 < size; i7++) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f33207V0.get(i7);
            if (constraintWidget2 instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget2).mo25339A1();
            }
        }
        boolean zM25360c2 = m25360c2(64);
        boolean z8 = z2;
        int i8 = 0;
        boolean zM25341E1 = true;
        while (zM25341E1) {
            int i9 = i8 + 1;
            try {
                this.f33115c1.m24417G();
                m25338d2();
                m25300o(this.f33115c1);
                for (int i10 = 0; i10 < size; i10++) {
                    ((ConstraintWidget) this.f33207V0.get(i10)).m25300o(this.f33115c1);
                }
                zM25341E1 = m25341E1(this.f33115c1);
                WeakReference weakReference = this.f33134v1;
                if (weakReference != null && weakReference.get() != null) {
                    m25335J1((ConstraintAnchor) this.f33134v1.get(), this.f33115c1.m24431q(this.f33038R));
                    this.f33134v1 = null;
                }
                WeakReference weakReference2 = this.f33136x1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m25334I1((ConstraintAnchor) this.f33136x1.get(), this.f33115c1.m24431q(this.f33042T));
                    this.f33136x1 = null;
                }
                WeakReference weakReference3 = this.f33135w1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m25335J1((ConstraintAnchor) this.f33135w1.get(), this.f33115c1.m24431q(this.f33036Q));
                    this.f33135w1 = null;
                }
                WeakReference weakReference4 = this.f33137y1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m25334I1((ConstraintAnchor) this.f33137y1.get(), this.f33115c1.m24431q(this.f33040S));
                    this.f33137y1 = null;
                }
                if (zM25341E1) {
                    this.f33115c1.m24415C();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                System.out.println("EXCEPTION : " + e3);
            }
            if (zM25341E1) {
                zM25365i2 = m25365i2(this.f33115c1, Optimizer.f33193a);
            } else {
                mo25327x1(this.f33115c1, zM25360c2);
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintWidget) this.f33207V0.get(i11)).mo25327x1(this.f33115c1, zM25360c2);
                }
                zM25365i2 = false;
            }
            if (z7 && i9 < 8 && Optimizer.f33193a[2]) {
                int i12 = 0;
                int iMax3 = 0;
                int iMax4 = 0;
                while (i12 < size) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f33207V0.get(i12);
                    iMax4 = Math.max(iMax4, constraintWidget3.f33065h0 + constraintWidget3.m25267a0());
                    iMax3 = Math.max(iMax3, constraintWidget3.f33067i0 + constraintWidget3.m25330z());
                    i12++;
                    zM25365i2 = zM25365i2;
                }
                z3 = zM25365i2;
                int iMax5 = Math.max(this.f33079o0, iMax4);
                int iMax6 = Math.max(this.f33081p0, iMax3);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour3 == dimensionBehaviour6 && m25267a0() < iMax5) {
                    m25310r1(iMax5);
                    this.f33053b0[0] = dimensionBehaviour6;
                    z8 = true;
                    z3 = true;
                }
                if (dimensionBehaviour2 == dimensionBehaviour6 && m25330z() < iMax6) {
                    m25253S0(iMax6);
                    this.f33053b0[1] = dimensionBehaviour6;
                    z8 = true;
                    z3 = true;
                }
            } else {
                z3 = zM25365i2;
            }
            int iMax7 = Math.max(this.f33079o0, m25267a0());
            if (iMax7 > m25267a0()) {
                m25310r1(iMax7);
                this.f33053b0[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z8 = true;
                z3 = true;
            }
            int iMax8 = Math.max(this.f33081p0, m25330z());
            if (iMax8 > m25330z()) {
                m25253S0(iMax8);
                r6 = 1;
                this.f33053b0[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                z4 = true;
                z3 = true;
            } else {
                r6 = 1;
                z4 = z8;
            }
            if (z4) {
                z8 = z4;
                z5 = z3;
                i5 = 8;
            } else {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = this.f33053b0[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour7 == dimensionBehaviour8 && i4 > 0 && m25267a0() > i4) {
                    this.f33131s1 = r6;
                    this.f33053b0[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m25310r1(i4);
                    z4 = true;
                    z3 = true;
                }
                if (this.f33053b0[r6] != dimensionBehaviour8 || i3 <= 0 || m25330z() <= i3) {
                    z8 = z4;
                    z5 = z3;
                    i5 = 8;
                } else {
                    this.f33132t1 = r6;
                    this.f33053b0[r6] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m25253S0(i3);
                    i5 = 8;
                    z5 = true;
                    z8 = true;
                }
            }
            zM25341E1 = i9 > i5 ? false : z5;
            i8 = i9;
        }
        this.f33207V0 = arrayList;
        if (z8) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f33053b0;
            dimensionBehaviourArr2[0] = dimensionBehaviour3;
            dimensionBehaviourArr2[1] = dimensionBehaviour2;
        }
        mo25224B0(this.f33115c1.m24435w());
    }

    /* JADX INFO: renamed from: D1 */
    void m25340D1(ConstraintWidget constraintWidget, int i3) {
        if (i3 == 0) {
            m25333F1(constraintWidget);
        } else if (i3 == 1) {
            m25336K1(constraintWidget);
        }
    }

    /* JADX INFO: renamed from: E1 */
    public boolean m25341E1(LinearSystem linearSystem) {
        boolean zM25360c2 = m25360c2(64);
        mo25165g(linearSystem, zM25360c2);
        int size = this.f33207V0.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f33207V0.get(i3);
            constraintWidget.m25266Z0(0, false);
            constraintWidget.m25266Z0(1, false);
            if (constraintWidget instanceof Barrier) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f33207V0.get(i4);
                if (constraintWidget2 instanceof Barrier) {
                    ((Barrier) constraintWidget2).m25177F1();
                }
            }
        }
        this.f33138z1.clear();
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f33207V0.get(i5);
            if (constraintWidget3.m25278f()) {
                if (constraintWidget3 instanceof VirtualLayout) {
                    this.f33138z1.add(constraintWidget3);
                } else {
                    constraintWidget3.mo25165g(linearSystem, zM25360c2);
                }
            }
        }
        while (this.f33138z1.size() > 0) {
            int size2 = this.f33138z1.size();
            Iterator it = this.f33138z1.iterator();
            while (it.hasNext()) {
                VirtualLayout virtualLayout = (VirtualLayout) ((ConstraintWidget) it.next());
                if (virtualLayout.m25442C1(this.f33138z1)) {
                    virtualLayout.mo25165g(linearSystem, zM25360c2);
                    this.f33138z1.remove(virtualLayout);
                    break;
                }
            }
            if (size2 == this.f33138z1.size()) {
                Iterator it2 = this.f33138z1.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).mo25165g(linearSystem, zM25360c2);
                }
                this.f33138z1.clear();
            }
        }
        if (LinearSystem.f31810s) {
            HashSet<ConstraintWidget> hashSet = new HashSet();
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) this.f33207V0.get(i6);
                if (!constraintWidget4.m25278f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            m25275e(this, linearSystem, hashSet, m25225C() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (ConstraintWidget constraintWidget5 : hashSet) {
                Optimizer.m25438a(this, linearSystem, constraintWidget5);
                constraintWidget5.mo25165g(linearSystem, zM25360c2);
            }
        } else {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) this.f33207V0.get(i7);
                if (constraintWidget6 instanceof ConstraintWidgetContainer) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f33053b0;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.mo25165g(linearSystem, zM25360c2);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m25260W0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m25299n1(dimensionBehaviour2);
                    }
                } else {
                    Optimizer.m25438a(this, linearSystem, constraintWidget6);
                    if (!constraintWidget6.m25278f()) {
                        constraintWidget6.mo25165g(linearSystem, zM25360c2);
                    }
                }
            }
        }
        if (this.f33120h1 > 0) {
            Chain.m25186b(this, linearSystem, null, 0);
        }
        if (this.f33121i1 > 0) {
            Chain.m25186b(this, linearSystem, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: G1 */
    public void m25342G1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f33137y1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m25194e() > ((ConstraintAnchor) this.f33137y1.get()).m25194e()) {
            this.f33137y1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: H1 */
    public void m25343H1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f33135w1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m25194e() > ((ConstraintAnchor) this.f33135w1.get()).m25194e()) {
            this.f33135w1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: L1 */
    void m25344L1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f33136x1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m25194e() > ((ConstraintAnchor) this.f33136x1.get()).m25194e()) {
            this.f33136x1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: M1 */
    void m25345M1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f33134v1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m25194e() > ((ConstraintAnchor) this.f33134v1.get()).m25194e()) {
            this.f33134v1 = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m25346N1(boolean z2) {
        return this.f33110X0.m25487f(z2);
    }

    /* JADX INFO: renamed from: O1 */
    public boolean m25347O1(boolean z2) {
        return this.f33110X0.m25488g(z2);
    }

    /* JADX INFO: renamed from: P1 */
    public boolean m25348P1(boolean z2, int i3) {
        return this.f33110X0.m25489h(z2, i3);
    }

    /* JADX INFO: renamed from: Q1 */
    public void m25349Q1(Metrics metrics) {
        this.f33114b1 = metrics;
        this.f33115c1.m24434v(metrics);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: R */
    public void mo25251R(StringBuilder sb) {
        sb.append(this.f33078o + ":{\n");
        sb.append("  actualWidth:" + this.f33057d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f33059e0);
        sb.append("\n");
        Iterator it = m25465z1().iterator();
        while (it.hasNext()) {
            ((ConstraintWidget) it.next()).mo25251R(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    /* JADX INFO: renamed from: R1 */
    public BasicMeasure.Measurer m25350R1() {
        return this.f33112Z0;
    }

    /* JADX INFO: renamed from: S1 */
    public int m25351S1() {
        return this.f33129q1;
    }

    /* JADX INFO: renamed from: T1 */
    public LinearSystem m25352T1() {
        return this.f33115c1;
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m25353U1() {
        return false;
    }

    /* JADX INFO: renamed from: V1 */
    public void m25354V1() {
        this.f33110X0.m25490j();
    }

    /* JADX INFO: renamed from: W1 */
    public void m25355W1() {
        this.f33110X0.m25491k();
    }

    /* JADX INFO: renamed from: X1 */
    public boolean m25356X1() {
        return this.f33132t1;
    }

    /* JADX INFO: renamed from: Y1 */
    public boolean m25357Y1() {
        return this.f33113a1;
    }

    /* JADX INFO: renamed from: Z1 */
    public boolean m25358Z1() {
        return this.f33131s1;
    }

    /* JADX INFO: renamed from: a2 */
    public long m25359a2(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.f33116d1 = i10;
        this.f33117e1 = i11;
        return this.f33109W0.m25469d(this, i3, i10, i11, i4, i5, i6, i7, i8, i9);
    }

    /* JADX INFO: renamed from: c2 */
    public boolean m25360c2(int i3) {
        return (this.f33129q1 & i3) == i3;
    }

    /* JADX INFO: renamed from: e2 */
    public void m25361e2(BasicMeasure.Measurer measurer) {
        this.f33112Z0 = measurer;
        this.f33110X0.m25493n(measurer);
    }

    /* JADX INFO: renamed from: f2 */
    public void m25362f2(int i3) {
        this.f33129q1 = i3;
        LinearSystem.f31810s = m25360c2(512);
    }

    /* JADX INFO: renamed from: g2 */
    public void m25363g2(int i3) {
        this.f33111Y0 = i3;
    }

    /* JADX INFO: renamed from: h2 */
    public void m25364h2(boolean z2) {
        this.f33113a1 = z2;
    }

    /* JADX INFO: renamed from: i2 */
    public boolean m25365i2(LinearSystem linearSystem, boolean[] zArr) {
        zArr[2] = false;
        boolean zM25360c2 = m25360c2(64);
        mo25327x1(linearSystem, zM25360c2);
        int size = this.f33207V0.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f33207V0.get(i3);
            constraintWidget.mo25327x1(linearSystem, zM25360c2);
            if (constraintWidget.m25281g0()) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: j2 */
    public void m25366j2() {
        this.f33109W0.m25470e(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: w1 */
    public void mo25324w1(boolean z2, boolean z3) {
        super.mo25324w1(z2, z3);
        int size = this.f33207V0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ConstraintWidget) this.f33207V0.get(i3)).mo25324w1(z2, z3);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.WidgetContainer, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: x0 */
    public void mo25326x0() {
        this.f33115c1.m24417G();
        this.f33116d1 = 0;
        this.f33118f1 = 0;
        this.f33117e1 = 0;
        this.f33119g1 = 0;
        this.f33130r1 = false;
        super.mo25326x0();
    }
}

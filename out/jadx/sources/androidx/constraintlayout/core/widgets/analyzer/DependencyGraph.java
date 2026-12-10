package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class DependencyGraph {

    /* JADX INFO: renamed from: a */
    private ConstraintWidgetContainer f33226a;

    /* JADX INFO: renamed from: d */
    private ConstraintWidgetContainer f33229d;

    /* JADX INFO: renamed from: b */
    private boolean f33227b = true;

    /* JADX INFO: renamed from: c */
    private boolean f33228c = true;

    /* JADX INFO: renamed from: e */
    private ArrayList f33230e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private ArrayList f33231f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private BasicMeasure.Measurer f33232g = null;

    /* JADX INFO: renamed from: h */
    private BasicMeasure.Measure f33233h = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: i */
    ArrayList f33234i = new ArrayList();

    public DependencyGraph(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f33226a = constraintWidgetContainer;
        this.f33229d = constraintWidgetContainer;
    }

    /* JADX INFO: renamed from: a */
    private void m25480a(DependencyNode dependencyNode, int i3, int i4, DependencyNode dependencyNode2, ArrayList arrayList, RunGroup runGroup) {
        WidgetRun widgetRun = dependencyNode.f33238d;
        if (widgetRun.f33289c == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.f33226a;
            if (widgetRun == constraintWidgetContainer.f33058e || widgetRun == constraintWidgetContainer.f33060f) {
                return;
            }
            if (runGroup == null) {
                runGroup = new RunGroup(widgetRun, i4);
                arrayList.add(runGroup);
            }
            widgetRun.f33289c = runGroup;
            runGroup.m25517a(widgetRun);
            for (Dependency dependency : widgetRun.f33294h.f33245k) {
                if (dependency instanceof DependencyNode) {
                    m25480a((DependencyNode) dependency, i3, 0, dependencyNode2, arrayList, runGroup);
                }
            }
            for (Dependency dependency2 : widgetRun.f33295i.f33245k) {
                if (dependency2 instanceof DependencyNode) {
                    m25480a((DependencyNode) dependency2, i3, 1, dependencyNode2, arrayList, runGroup);
                }
            }
            if (i3 == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f33270k.f33245k) {
                    if (dependency3 instanceof DependencyNode) {
                        m25480a((DependencyNode) dependency3, i3, 2, dependencyNode2, arrayList, runGroup);
                    }
                }
            }
            for (DependencyNode dependencyNode3 : widgetRun.f33294h.f33246l) {
                if (dependencyNode3 == dependencyNode2) {
                    runGroup.f33264b = true;
                }
                m25480a(dependencyNode3, i3, 0, dependencyNode2, arrayList, runGroup);
            }
            for (DependencyNode dependencyNode4 : widgetRun.f33295i.f33246l) {
                if (dependencyNode4 == dependencyNode2) {
                    runGroup.f33264b = true;
                }
                m25480a(dependencyNode4, i3, 1, dependencyNode2, arrayList, runGroup);
            }
            if (i3 == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                Iterator it = ((VerticalWidgetRun) widgetRun).f33270k.f33246l.iterator();
                while (it.hasNext()) {
                    m25480a((DependencyNode) it.next(), i3, 2, dependencyNode2, arrayList, runGroup);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m25481b(ConstraintWidgetContainer constraintWidgetContainer) {
        int iM25267a0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int iM25330z;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        for (ConstraintWidget constraintWidget : constraintWidgetContainer.f33207V0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f33053b0;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[1];
            if (constraintWidget.m25265Z() == 8) {
                constraintWidget.f33050a = true;
            } else {
                if (constraintWidget.f33006B < 1.0f && dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f33094w = 2;
                }
                if (constraintWidget.f33012E < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f33096x = 2;
                }
                if (constraintWidget.m25325x() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour5 == dimensionBehaviour7 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f33094w = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour7 && (dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour5 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f33096x = 3;
                    } else if (dimensionBehaviour5 == dimensionBehaviour7 && dimensionBehaviour6 == dimensionBehaviour7) {
                        if (constraintWidget.f33094w == 0) {
                            constraintWidget.f33094w = 3;
                        }
                        if (constraintWidget.f33096x == 0) {
                            constraintWidget.f33096x = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour5 == dimensionBehaviour8 && constraintWidget.f33094w == 1 && (constraintWidget.f33036Q.f32989f == null || constraintWidget.f33040S.f32989f == null)) {
                    dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviour5;
                if (dimensionBehaviour6 == dimensionBehaviour8 && constraintWidget.f33096x == 1 && (constraintWidget.f33038R.f32989f == null || constraintWidget.f33042T.f32989f == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = dimensionBehaviour6;
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.f33058e;
                horizontalWidgetRun.f33290d = dimensionBehaviour9;
                int i3 = constraintWidget.f33094w;
                horizontalWidgetRun.f33287a = i3;
                VerticalWidgetRun verticalWidgetRun = constraintWidget.f33060f;
                verticalWidgetRun.f33290d = dimensionBehaviour10;
                int i4 = constraintWidget.f33096x;
                verticalWidgetRun.f33287a = i4;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour9 == dimensionBehaviour11 || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour10 == dimensionBehaviour11 || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int iM25267a1 = constraintWidget.m25267a0();
                    if (dimensionBehaviour9 == dimensionBehaviour11) {
                        iM25267a0 = (constraintWidgetContainer.m25267a0() - constraintWidget.f33036Q.f32990g) - constraintWidget.f33040S.f32990g;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        iM25267a0 = iM25267a1;
                        dimensionBehaviour = dimensionBehaviour9;
                    }
                    int iM25330z2 = constraintWidget.m25330z();
                    if (dimensionBehaviour10 == dimensionBehaviour11) {
                        iM25330z = (constraintWidgetContainer.m25330z() - constraintWidget.f33038R.f32990g) - constraintWidget.f33042T.f32990g;
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        iM25330z = iM25330z2;
                        dimensionBehaviour2 = dimensionBehaviour10;
                    }
                    m25484l(constraintWidget, dimensionBehaviour, iM25267a0, dimensionBehaviour2, iM25330z);
                    constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                    constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                    constraintWidget.f33050a = true;
                } else {
                    if (dimensionBehaviour9 == dimensionBehaviour8 && (dimensionBehaviour10 == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour10 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i3 == 3) {
                            if (dimensionBehaviour10 == dimensionBehaviour4) {
                                m25484l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                            }
                            int iM25330z3 = constraintWidget.m25330z();
                            int i5 = (int) ((iM25330z3 * constraintWidget.f33061f0) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                            m25484l(constraintWidget, dimensionBehaviour12, i5, dimensionBehaviour12, iM25330z3);
                            constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                            constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                            constraintWidget.f33050a = true;
                        } else if (i3 == 1) {
                            m25484l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                            constraintWidget.f33058e.f33291e.f33256m = constraintWidget.m25267a0();
                        } else if (i3 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = constraintWidgetContainer.f33053b0[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour13 == dimensionBehaviour14 || dimensionBehaviour13 == dimensionBehaviour11) {
                                m25484l(constraintWidget, dimensionBehaviour14, (int) ((constraintWidget.f33006B * constraintWidgetContainer.m25267a0()) + 0.5f), dimensionBehaviour10, constraintWidget.m25330z());
                                constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                                constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                                constraintWidget.f33050a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr = constraintWidget.f33048Y;
                            if (constraintAnchorArr[0].f32989f == null || constraintAnchorArr[1].f32989f == null) {
                                m25484l(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour10, 0);
                                constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                                constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                                constraintWidget.f33050a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour10 == dimensionBehaviour8 && (dimensionBehaviour9 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i4 == 3) {
                            if (dimensionBehaviour9 == dimensionBehaviour3) {
                                m25484l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour3, 0);
                            }
                            int iM25267a2 = constraintWidget.m25267a0();
                            float f3 = constraintWidget.f33061f0;
                            if (constraintWidget.m25328y() == -1) {
                                f3 = 1.0f / f3;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = ConstraintWidget.DimensionBehaviour.FIXED;
                            m25484l(constraintWidget, dimensionBehaviour15, iM25267a2, dimensionBehaviour15, (int) ((iM25267a2 * f3) + 0.5f));
                            constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                            constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                            constraintWidget.f33050a = true;
                        } else if (i4 == 1) {
                            m25484l(constraintWidget, dimensionBehaviour9, 0, dimensionBehaviour3, 0);
                            constraintWidget.f33060f.f33291e.f33256m = constraintWidget.m25330z();
                        } else if (i4 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = constraintWidgetContainer.f33053b0[1];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour16 == dimensionBehaviour17 || dimensionBehaviour16 == dimensionBehaviour11) {
                                m25484l(constraintWidget, dimensionBehaviour9, constraintWidget.m25267a0(), dimensionBehaviour17, (int) ((constraintWidget.f33012E * constraintWidgetContainer.m25330z()) + 0.5f));
                                constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                                constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                                constraintWidget.f33050a = true;
                            }
                        } else {
                            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.f33048Y;
                            if (constraintAnchorArr2[2].f32989f == null || constraintAnchorArr2[3].f32989f == null) {
                                m25484l(constraintWidget, dimensionBehaviour3, 0, dimensionBehaviour10, 0);
                                constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                                constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                                constraintWidget.f33050a = true;
                            }
                        }
                    }
                    if (dimensionBehaviour9 == dimensionBehaviour8 && dimensionBehaviour10 == dimensionBehaviour8) {
                        if (i3 == 1 || i4 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            m25484l(constraintWidget, dimensionBehaviour18, 0, dimensionBehaviour18, 0);
                            constraintWidget.f33058e.f33291e.f33256m = constraintWidget.m25267a0();
                            constraintWidget.f33060f.f33291e.f33256m = constraintWidget.m25330z();
                        } else if (i4 == 2 && i3 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidgetContainer.f33053b0;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = dimensionBehaviourArr2[0];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour19 == dimensionBehaviour20 && dimensionBehaviourArr2[1] == dimensionBehaviour20) {
                                m25484l(constraintWidget, dimensionBehaviour20, (int) ((constraintWidget.f33006B * constraintWidgetContainer.m25267a0()) + 0.5f), dimensionBehaviour20, (int) ((constraintWidget.f33012E * constraintWidgetContainer.m25330z()) + 0.5f));
                                constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                                constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                                constraintWidget.f33050a = true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private int m25482e(ConstraintWidgetContainer constraintWidgetContainer, int i3) {
        int size = this.f33234i.size();
        long jMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            jMax = Math.max(jMax, ((RunGroup) this.f33234i.get(i4)).m25518b(constraintWidgetContainer, i3));
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: i */
    private void m25483i(WidgetRun widgetRun, int i3, ArrayList arrayList) {
        for (Dependency dependency : widgetRun.f33294h.f33245k) {
            if (dependency instanceof DependencyNode) {
                m25480a((DependencyNode) dependency, i3, 0, widgetRun.f33295i, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                m25480a(((WidgetRun) dependency).f33294h, i3, 0, widgetRun.f33295i, arrayList, null);
            }
        }
        for (Dependency dependency2 : widgetRun.f33295i.f33245k) {
            if (dependency2 instanceof DependencyNode) {
                m25480a((DependencyNode) dependency2, i3, 1, widgetRun.f33294h, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                m25480a(((WidgetRun) dependency2).f33295i, i3, 1, widgetRun.f33294h, arrayList, null);
            }
        }
        if (i3 == 1) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f33270k.f33245k) {
                if (dependency3 instanceof DependencyNode) {
                    m25480a((DependencyNode) dependency3, i3, 2, null, arrayList, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m25484l(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i3, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i4) {
        BasicMeasure.Measure measure = this.f33233h;
        measure.f33214a = dimensionBehaviour;
        measure.f33215b = dimensionBehaviour2;
        measure.f33216c = i3;
        measure.f33217d = i4;
        this.f33232g.mo24115b(constraintWidget, measure);
        constraintWidget.m25310r1(this.f33233h.f33218e);
        constraintWidget.m25253S0(this.f33233h.f33219f);
        constraintWidget.m25252R0(this.f33233h.f33221h);
        constraintWidget.m25232H0(this.f33233h.f33220g);
    }

    /* JADX INFO: renamed from: c */
    public void m25485c() {
        m25486d(this.f33230e);
        this.f33234i.clear();
        RunGroup.f33262h = 0;
        m25483i(this.f33226a.f33058e, 0, this.f33234i);
        m25483i(this.f33226a.f33060f, 1, this.f33234i);
        this.f33227b = false;
    }

    /* JADX INFO: renamed from: d */
    public void m25486d(ArrayList arrayList) {
        arrayList.clear();
        this.f33229d.f33058e.mo25477f();
        this.f33229d.f33060f.mo25477f();
        arrayList.add(this.f33229d.f33058e);
        arrayList.add(this.f33229d.f33060f);
        HashSet hashSet = null;
        for (ConstraintWidget constraintWidget : this.f33229d.f33207V0) {
            if (constraintWidget instanceof Guideline) {
                arrayList.add(new GuidelineReference(constraintWidget));
            } else {
                if (constraintWidget.m25296m0()) {
                    if (constraintWidget.f33054c == null) {
                        constraintWidget.f33054c = new ChainRun(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f33054c);
                } else {
                    arrayList.add(constraintWidget.f33058e);
                }
                if (constraintWidget.m25301o0()) {
                    if (constraintWidget.f33056d == null) {
                        constraintWidget.f33056d = new ChainRun(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f33056d);
                } else {
                    arrayList.add(constraintWidget.f33060f);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).mo25477f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it2.next();
            if (widgetRun.f33288b != this.f33229d) {
                widgetRun.mo25475d();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m25487f(boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.f33227b || this.f33228c) {
            for (ConstraintWidget constraintWidget : this.f33226a.f33207V0) {
                constraintWidget.m25303p();
                constraintWidget.f33050a = false;
                constraintWidget.f33058e.m25514r();
                constraintWidget.f33060f.m25519q();
            }
            this.f33226a.m25303p();
            ConstraintWidgetContainer constraintWidgetContainer = this.f33226a;
            constraintWidgetContainer.f33050a = false;
            constraintWidgetContainer.f33058e.m25514r();
            this.f33226a.f33060f.m25519q();
            this.f33228c = false;
        }
        if (m25481b(this.f33229d)) {
            return false;
        }
        this.f33226a.m25315t1(0);
        this.f33226a.m25318u1(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = this.f33226a.m25322w(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w2 = this.f33226a.m25322w(1);
        if (this.f33227b) {
            m25485c();
        }
        int iM25269b0 = this.f33226a.m25269b0();
        int iM25271c0 = this.f33226a.m25271c0();
        this.f33226a.f33058e.f33294h.mo25496d(iM25269b0);
        this.f33226a.f33060f.f33294h.mo25496d(iM25271c0);
        m25492m();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviourM25322w == dimensionBehaviour || dimensionBehaviourM25322w2 == dimensionBehaviour) {
            if (z2) {
                Iterator it = this.f33230e.iterator();
                while (it.hasNext()) {
                    if (!((WidgetRun) it.next()).mo25479m()) {
                        z2 = false;
                        break;
                    }
                }
            }
            if (z2 && dimensionBehaviourM25322w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f33226a.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer2 = this.f33226a;
                constraintWidgetContainer2.m25310r1(m25482e(constraintWidgetContainer2, 0));
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f33226a;
                constraintWidgetContainer3.f33058e.f33291e.mo25496d(constraintWidgetContainer3.m25267a0());
            }
            if (z2 && dimensionBehaviourM25322w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f33226a.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f33226a;
                constraintWidgetContainer4.m25253S0(m25482e(constraintWidgetContainer4, 1));
                ConstraintWidgetContainer constraintWidgetContainer5 = this.f33226a;
                constraintWidgetContainer5.f33060f.f33291e.mo25496d(constraintWidgetContainer5.m25330z());
            }
        }
        ConstraintWidgetContainer constraintWidgetContainer6 = this.f33226a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidgetContainer6.f33053b0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int iM25267a0 = constraintWidgetContainer6.m25267a0() + iM25269b0;
            this.f33226a.f33058e.f33295i.mo25496d(iM25267a0);
            this.f33226a.f33058e.f33291e.mo25496d(iM25267a0 - iM25269b0);
            m25492m();
            ConstraintWidgetContainer constraintWidgetContainer7 = this.f33226a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = constraintWidgetContainer7.f33053b0[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM25330z = constraintWidgetContainer7.m25330z() + iM25271c0;
                this.f33226a.f33060f.f33295i.mo25496d(iM25330z);
                this.f33226a.f33060f.f33291e.mo25496d(iM25330z - iM25271c0);
            }
            m25492m();
            z3 = true;
        } else {
            z3 = false;
        }
        for (WidgetRun widgetRun : this.f33230e) {
            if (widgetRun.f33288b != this.f33226a || widgetRun.f33293g) {
                widgetRun.mo25476e();
            }
        }
        for (WidgetRun widgetRun2 : this.f33230e) {
            if (z3 || widgetRun2.f33288b != this.f33226a) {
                if (!widgetRun2.f33294h.f33244j || ((!widgetRun2.f33295i.f33244j && !(widgetRun2 instanceof GuidelineReference)) || (!widgetRun2.f33291e.f33244j && !(widgetRun2 instanceof ChainRun) && !(widgetRun2 instanceof GuidelineReference)))) {
                    this.f33226a.m25260W0(dimensionBehaviourM25322w);
                    this.f33226a.m25299n1(dimensionBehaviourM25322w2);
                    return z4;
                }
            }
        }
        z4 = true;
        this.f33226a.m25260W0(dimensionBehaviourM25322w);
        this.f33226a.m25299n1(dimensionBehaviourM25322w2);
        return z4;
    }

    /* JADX INFO: renamed from: g */
    public boolean m25488g(boolean z2) {
        if (this.f33227b) {
            for (ConstraintWidget constraintWidget : this.f33226a.f33207V0) {
                constraintWidget.m25303p();
                constraintWidget.f33050a = false;
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.f33058e;
                horizontalWidgetRun.f33291e.f33244j = false;
                horizontalWidgetRun.f33293g = false;
                horizontalWidgetRun.m25514r();
                VerticalWidgetRun verticalWidgetRun = constraintWidget.f33060f;
                verticalWidgetRun.f33291e.f33244j = false;
                verticalWidgetRun.f33293g = false;
                verticalWidgetRun.m25519q();
            }
            this.f33226a.m25303p();
            ConstraintWidgetContainer constraintWidgetContainer = this.f33226a;
            constraintWidgetContainer.f33050a = false;
            HorizontalWidgetRun horizontalWidgetRun2 = constraintWidgetContainer.f33058e;
            horizontalWidgetRun2.f33291e.f33244j = false;
            horizontalWidgetRun2.f33293g = false;
            horizontalWidgetRun2.m25514r();
            VerticalWidgetRun verticalWidgetRun2 = this.f33226a.f33060f;
            verticalWidgetRun2.f33291e.f33244j = false;
            verticalWidgetRun2.f33293g = false;
            verticalWidgetRun2.m25519q();
            m25485c();
        }
        if (m25481b(this.f33229d)) {
            return false;
        }
        this.f33226a.m25315t1(0);
        this.f33226a.m25318u1(0);
        this.f33226a.f33058e.f33294h.mo25496d(0);
        this.f33226a.f33060f.f33294h.mo25496d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX INFO: renamed from: h */
    public boolean m25489h(boolean z2, int i3) {
        boolean z3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z4 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w = this.f33226a.m25322w(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25322w2 = this.f33226a.m25322w(1);
        int iM25269b0 = this.f33226a.m25269b0();
        int iM25271c0 = this.f33226a.m25271c0();
        if (z2 && (dimensionBehaviourM25322w == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourM25322w2 == dimensionBehaviour)) {
            for (WidgetRun widgetRun : this.f33230e) {
                if (widgetRun.f33292f == i3 && !widgetRun.mo25479m()) {
                    z2 = false;
                    break;
                }
            }
            if (i3 == 0) {
                if (z2 && dimensionBehaviourM25322w == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f33226a.m25260W0(ConstraintWidget.DimensionBehaviour.FIXED);
                    ConstraintWidgetContainer constraintWidgetContainer = this.f33226a;
                    constraintWidgetContainer.m25310r1(m25482e(constraintWidgetContainer, 0));
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f33226a;
                    constraintWidgetContainer2.f33058e.f33291e.mo25496d(constraintWidgetContainer2.m25267a0());
                }
            } else if (z2 && dimensionBehaviourM25322w2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f33226a.m25299n1(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f33226a;
                constraintWidgetContainer3.m25253S0(m25482e(constraintWidgetContainer3, 1));
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f33226a;
                constraintWidgetContainer4.f33060f.f33291e.mo25496d(constraintWidgetContainer4.m25330z());
            }
        }
        if (i3 == 0) {
            ConstraintWidgetContainer constraintWidgetContainer5 = this.f33226a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidgetContainer5.f33053b0[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM25267a0 = constraintWidgetContainer5.m25267a0() + iM25269b0;
                this.f33226a.f33058e.f33295i.mo25496d(iM25267a0);
                this.f33226a.f33058e.f33291e.mo25496d(iM25267a0 - iM25269b0);
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            ConstraintWidgetContainer constraintWidgetContainer6 = this.f33226a;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidgetContainer6.f33053b0[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM25330z = constraintWidgetContainer6.m25330z() + iM25271c0;
                this.f33226a.f33060f.f33295i.mo25496d(iM25330z);
                this.f33226a.f33060f.f33291e.mo25496d(iM25330z - iM25271c0);
                z3 = true;
            } else {
                z3 = false;
            }
        }
        m25492m();
        for (WidgetRun widgetRun2 : this.f33230e) {
            if (widgetRun2.f33292f == i3 && (widgetRun2.f33288b != this.f33226a || widgetRun2.f33293g)) {
                widgetRun2.mo25476e();
            }
        }
        for (WidgetRun widgetRun3 : this.f33230e) {
            if (widgetRun3.f33292f == i3 && (z3 || widgetRun3.f33288b != this.f33226a)) {
                if (!widgetRun3.f33294h.f33244j || !widgetRun3.f33295i.f33244j || (!(widgetRun3 instanceof ChainRun) && !widgetRun3.f33291e.f33244j)) {
                    this.f33226a.m25260W0(dimensionBehaviourM25322w);
                    this.f33226a.m25299n1(dimensionBehaviourM25322w2);
                    return z4;
                }
            }
        }
        z4 = true;
        this.f33226a.m25260W0(dimensionBehaviourM25322w);
        this.f33226a.m25299n1(dimensionBehaviourM25322w2);
        return z4;
    }

    /* JADX INFO: renamed from: j */
    public void m25490j() {
        this.f33227b = true;
    }

    /* JADX INFO: renamed from: k */
    public void m25491k() {
        this.f33228c = true;
    }

    /* JADX INFO: renamed from: m */
    public void m25492m() {
        DimensionDependency dimensionDependency;
        for (ConstraintWidget constraintWidget : this.f33226a.f33207V0) {
            if (!constraintWidget.f33050a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f33053b0;
                boolean z2 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i3 = constraintWidget.f33094w;
                int i4 = constraintWidget.f33096x;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z3 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i4 == 1)) {
                    z2 = true;
                }
                DimensionDependency dimensionDependency2 = constraintWidget.f33058e.f33291e;
                boolean z4 = dimensionDependency2.f33244j;
                DimensionDependency dimensionDependency3 = constraintWidget.f33060f.f33291e;
                boolean z5 = dimensionDependency3.f33244j;
                if (z4 && z5) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    m25484l(constraintWidget, dimensionBehaviour4, dimensionDependency2.f33241g, dimensionBehaviour4, dimensionDependency3.f33241g);
                    constraintWidget.f33050a = true;
                } else if (z4 && z2) {
                    m25484l(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, dimensionDependency2.f33241g, dimensionBehaviour3, dimensionDependency3.f33241g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f33060f.f33291e.f33256m = constraintWidget.m25330z();
                    } else {
                        constraintWidget.f33060f.f33291e.mo25496d(constraintWidget.m25330z());
                        constraintWidget.f33050a = true;
                    }
                } else if (z5 && z3) {
                    m25484l(constraintWidget, dimensionBehaviour3, dimensionDependency2.f33241g, ConstraintWidget.DimensionBehaviour.FIXED, dimensionDependency3.f33241g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f33058e.f33291e.f33256m = constraintWidget.m25267a0();
                    } else {
                        constraintWidget.f33058e.f33291e.mo25496d(constraintWidget.m25267a0());
                        constraintWidget.f33050a = true;
                    }
                }
                if (constraintWidget.f33050a && (dimensionDependency = constraintWidget.f33060f.f33271l) != null) {
                    dimensionDependency.mo25496d(constraintWidget.m25309r());
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m25493n(BasicMeasure.Measurer measurer) {
        this.f33232g = measurer;
    }
}

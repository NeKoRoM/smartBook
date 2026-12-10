package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class ChainRun extends WidgetRun {

    /* JADX INFO: renamed from: k */
    ArrayList f33224k;

    /* JADX INFO: renamed from: l */
    private int f33225l;

    public ChainRun(ConstraintWidget constraintWidget, int i3) {
        super(constraintWidget);
        this.f33224k = new ArrayList();
        this.f33292f = i3;
        m25471q();
    }

    /* JADX INFO: renamed from: q */
    private void m25471q() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f33288b;
        ConstraintWidget constraintWidgetM25245O = constraintWidget2.m25245O(this.f33292f);
        while (true) {
            ConstraintWidget constraintWidget3 = constraintWidgetM25245O;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                constraintWidgetM25245O = constraintWidget2.m25245O(this.f33292f);
            }
        }
        this.f33288b = constraintWidget;
        this.f33224k.add(constraintWidget.m25249Q(this.f33292f));
        ConstraintWidget constraintWidgetM25241M = constraintWidget.m25241M(this.f33292f);
        while (constraintWidgetM25241M != null) {
            this.f33224k.add(constraintWidgetM25241M.m25249Q(this.f33292f));
            constraintWidgetM25241M = constraintWidgetM25241M.m25241M(this.f33292f);
        }
        for (WidgetRun widgetRun : this.f33224k) {
            int i3 = this.f33292f;
            if (i3 == 0) {
                widgetRun.f33288b.f33054c = this;
            } else if (i3 == 1) {
                widgetRun.f33288b.f33056d = this;
            }
        }
        if (this.f33292f == 0 && ((ConstraintWidgetContainer) this.f33288b.m25243N()).m25357Y1() && this.f33224k.size() > 1) {
            ArrayList arrayList = this.f33224k;
            this.f33288b = ((WidgetRun) arrayList.get(arrayList.size() - 1)).f33288b;
        }
        this.f33225l = this.f33292f == 0 ? this.f33288b.m25223B() : this.f33288b.m25259W();
    }

    /* JADX INFO: renamed from: r */
    private ConstraintWidget m25472r() {
        for (int i3 = 0; i3 < this.f33224k.size(); i3++) {
            WidgetRun widgetRun = (WidgetRun) this.f33224k.get(i3);
            if (widgetRun.f33288b.m25265Z() != 8) {
                return widgetRun.f33288b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private ConstraintWidget m25473s() {
        for (int size = this.f33224k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.f33224k.get(size);
            if (widgetRun.f33288b.m25265Z() != 8) {
                return widgetRun.f33288b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: a */
    public void mo25474a(Dependency dependency) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        boolean z2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f4;
        if (this.f33294h.f33244j && this.f33295i.f33244j) {
            ConstraintWidget constraintWidgetM25243N = this.f33288b.m25243N();
            boolean zM25357Y1 = constraintWidgetM25243N instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) constraintWidgetM25243N).m25357Y1() : false;
            int i15 = this.f33295i.f33241g - this.f33294h.f33241g;
            int size = this.f33224k.size();
            int i16 = 0;
            while (true) {
                i3 = -1;
                i4 = 8;
                if (i16 >= size) {
                    i16 = -1;
                    break;
                } else if (((WidgetRun) this.f33224k.get(i16)).f33288b.m25265Z() != 8) {
                    break;
                } else {
                    i16++;
                }
            }
            int i17 = size - 1;
            for (int i18 = i17; i18 >= 0; i18--) {
                if (((WidgetRun) this.f33224k.get(i18)).f33288b.m25265Z() != 8) {
                    i3 = i18;
                    break;
                }
            }
            int i19 = 0;
            while (true) {
                if (i19 >= 2) {
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    f3 = 0.0f;
                    break;
                }
                int i20 = 0;
                i6 = 0;
                i7 = 0;
                int i21 = 0;
                f3 = 0.0f;
                while (i20 < size) {
                    WidgetRun widgetRun = (WidgetRun) this.f33224k.get(i20);
                    if (widgetRun.f33288b.m25265Z() != i4) {
                        i21++;
                        if (i20 > 0 && i20 >= i16) {
                            i6 += widgetRun.f33294h.f33240f;
                        }
                        DimensionDependency dimensionDependency = widgetRun.f33291e;
                        int i22 = dimensionDependency.f33241g;
                        boolean z3 = widgetRun.f33290d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z3) {
                            int i23 = this.f33292f;
                            if (i23 == 0 && !widgetRun.f33288b.f33058e.f33291e.f33244j) {
                                return;
                            }
                            if (i23 == 1 && !widgetRun.f33288b.f33060f.f33291e.f33244j) {
                                return;
                            } else {
                                i13 = i22;
                            }
                        } else {
                            i13 = i22;
                            if (widgetRun.f33287a == 1 && i19 == 0) {
                                i14 = dimensionDependency.f33256m;
                                i7++;
                            } else {
                                if (dimensionDependency.f33244j) {
                                    i14 = i13;
                                }
                                if (z3) {
                                    i6 += i14;
                                } else {
                                    i7++;
                                    f4 = widgetRun.f33288b.f33031N0[this.f33292f];
                                    if (f4 >= 0.0f) {
                                        f3 += f4;
                                    }
                                }
                                if (i20 >= i17 && i20 < i3) {
                                    i6 += -widgetRun.f33295i.f33240f;
                                }
                            }
                            z3 = true;
                            if (z3) {
                                i7++;
                                f4 = widgetRun.f33288b.f33031N0[this.f33292f];
                                if (f4 >= 0.0f) {
                                    f3 += f4;
                                }
                            } else {
                                i6 += i14;
                            }
                            if (i20 >= i17) {
                            }
                        }
                        i14 = i13;
                        if (z3) {
                            i7++;
                            f4 = widgetRun.f33288b.f33031N0[this.f33292f];
                            if (f4 >= 0.0f) {
                                f3 += f4;
                            }
                        } else {
                            i6 += i14;
                        }
                        if (i20 >= i17) {
                        }
                    }
                    i20++;
                    i4 = 8;
                }
                if (i6 < i15 || i7 == 0) {
                    i5 = i21;
                    break;
                } else {
                    i19++;
                    i4 = 8;
                }
            }
            int i24 = this.f33294h.f33241g;
            if (zM25357Y1) {
                i24 = this.f33295i.f33241g;
            }
            if (i6 > i15) {
                i24 = zM25357Y1 ? i24 + ((int) (((i6 - i15) / 2.0f) + 0.5f)) : i24 - ((int) (((i6 - i15) / 2.0f) + 0.5f));
            }
            if (i7 > 0) {
                float f5 = i15 - i6;
                int i25 = (int) ((f5 / i7) + 0.5f);
                int i26 = 0;
                int i27 = 0;
                while (i26 < size) {
                    WidgetRun widgetRun2 = (WidgetRun) this.f33224k.get(i26);
                    int i28 = i25;
                    int i29 = i6;
                    if (widgetRun2.f33288b.m25265Z() != 8 && widgetRun2.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.f33291e;
                        if (dimensionDependency2.f33244j) {
                            zM25357Y1 = zM25357Y1;
                            i24 = i24;
                            f5 = f5;
                        } else {
                            int i30 = f3 > 0.0f ? (int) (((widgetRun2.f33288b.f33031N0[this.f33292f] * f5) / f3) + 0.5f) : i28;
                            if (this.f33292f == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.f33288b;
                                i12 = constraintWidget.f33004A;
                                i11 = constraintWidget.f33100z;
                            } else {
                                ConstraintWidget constraintWidget2 = widgetRun2.f33288b;
                                int i31 = constraintWidget2.f33010D;
                                i11 = constraintWidget2.f33008C;
                                i12 = i31;
                            }
                            int iMax = Math.max(i11, widgetRun2.f33287a == 1 ? Math.min(i30, dimensionDependency2.f33256m) : i30);
                            if (i12 > 0) {
                                iMax = Math.min(i12, iMax);
                            }
                            if (iMax != i30) {
                                i27++;
                                i30 = iMax;
                            }
                            widgetRun2.f33291e.mo25496d(i30);
                        }
                    } else {
                        zM25357Y1 = zM25357Y1;
                        i24 = i24;
                        f5 = f5;
                    }
                    i26++;
                    i25 = i28;
                    i6 = i29;
                    i24 = i24;
                    f5 = f5;
                    zM25357Y1 = zM25357Y1;
                    i5 = i5;
                }
                z2 = zM25357Y1;
                i8 = i5;
                i9 = i24;
                int i32 = i6;
                if (i27 > 0) {
                    i7 -= i27;
                    i6 = 0;
                    for (int i33 = 0; i33 < size; i33++) {
                        WidgetRun widgetRun3 = (WidgetRun) this.f33224k.get(i33);
                        if (widgetRun3.f33288b.m25265Z() != 8) {
                            if (i33 > 0 && i33 >= i16) {
                                i6 += widgetRun3.f33294h.f33240f;
                            }
                            i6 += widgetRun3.f33291e.f33241g;
                            if (i33 < i17 && i33 < i3) {
                                i6 += -widgetRun3.f33295i.f33240f;
                            }
                        }
                    }
                } else {
                    i6 = i32;
                }
                i10 = 2;
                if (this.f33225l == 2 && i27 == 0) {
                    this.f33225l = 0;
                }
            } else {
                z2 = zM25357Y1;
                i8 = i5;
                i9 = i24;
                i10 = 2;
            }
            if (i6 > i15) {
                this.f33225l = i10;
            }
            if (i8 > 0 && i7 == 0 && i16 == i3) {
                this.f33225l = i10;
            }
            int i34 = this.f33225l;
            if (i34 == 1) {
                int i35 = i8;
                int i36 = i35 > 1 ? (i15 - i6) / (i35 - 1) : i35 == 1 ? (i15 - i6) / 2 : 0;
                if (i7 > 0) {
                    i36 = 0;
                }
                int i37 = i9;
                for (int i38 = 0; i38 < size; i38++) {
                    WidgetRun widgetRun4 = (WidgetRun) this.f33224k.get(z2 ? size - (i38 + 1) : i38);
                    if (widgetRun4.f33288b.m25265Z() == 8) {
                        widgetRun4.f33294h.mo25496d(i37);
                        widgetRun4.f33295i.mo25496d(i37);
                    } else {
                        if (i38 > 0) {
                            i37 = z2 ? i37 - i36 : i37 + i36;
                        }
                        if (i38 > 0 && i38 >= i16) {
                            i37 = z2 ? i37 - widgetRun4.f33294h.f33240f : i37 + widgetRun4.f33294h.f33240f;
                        }
                        if (z2) {
                            widgetRun4.f33295i.mo25496d(i37);
                        } else {
                            widgetRun4.f33294h.mo25496d(i37);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.f33291e;
                        int i39 = dimensionDependency3.f33241g;
                        if (widgetRun4.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f33287a == 1) {
                            i39 = dimensionDependency3.f33256m;
                        }
                        i37 = z2 ? i37 - i39 : i37 + i39;
                        if (z2) {
                            widgetRun4.f33294h.mo25496d(i37);
                        } else {
                            widgetRun4.f33295i.mo25496d(i37);
                        }
                        widgetRun4.f33293g = true;
                        if (i38 < i17 && i38 < i3) {
                            i37 = z2 ? i37 - (-widgetRun4.f33295i.f33240f) : i37 + (-widgetRun4.f33295i.f33240f);
                        }
                    }
                }
                return;
            }
            int i40 = i8;
            if (i34 == 0) {
                int i41 = (i15 - i6) / (i40 + 1);
                if (i7 > 0) {
                    i41 = 0;
                }
                int i42 = i9;
                for (int i43 = 0; i43 < size; i43++) {
                    WidgetRun widgetRun5 = (WidgetRun) this.f33224k.get(z2 ? size - (i43 + 1) : i43);
                    if (widgetRun5.f33288b.m25265Z() == 8) {
                        widgetRun5.f33294h.mo25496d(i42);
                        widgetRun5.f33295i.mo25496d(i42);
                    } else {
                        int i44 = z2 ? i42 - i41 : i42 + i41;
                        if (i43 > 0 && i43 >= i16) {
                            i44 = z2 ? i44 - widgetRun5.f33294h.f33240f : i44 + widgetRun5.f33294h.f33240f;
                        }
                        if (z2) {
                            widgetRun5.f33295i.mo25496d(i44);
                        } else {
                            widgetRun5.f33294h.mo25496d(i44);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.f33291e;
                        int iMin = dimensionDependency4.f33241g;
                        if (widgetRun5.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f33287a == 1) {
                            iMin = Math.min(iMin, dimensionDependency4.f33256m);
                        }
                        i42 = z2 ? i44 - iMin : i44 + iMin;
                        if (z2) {
                            widgetRun5.f33294h.mo25496d(i42);
                        } else {
                            widgetRun5.f33295i.mo25496d(i42);
                        }
                        if (i43 < i17 && i43 < i3) {
                            i42 = z2 ? i42 - (-widgetRun5.f33295i.f33240f) : i42 + (-widgetRun5.f33295i.f33240f);
                        }
                    }
                }
                return;
            }
            if (i34 == 2) {
                float fM25221A = this.f33292f == 0 ? this.f33288b.m25221A() : this.f33288b.m25257V();
                if (z2) {
                    fM25221A = 1.0f - fM25221A;
                }
                int i45 = (int) (((i15 - i6) * fM25221A) + 0.5f);
                if (i45 < 0 || i7 > 0) {
                    i45 = 0;
                }
                int i46 = z2 ? i9 - i45 : i9 + i45;
                for (int i47 = 0; i47 < size; i47++) {
                    WidgetRun widgetRun6 = (WidgetRun) this.f33224k.get(z2 ? size - (i47 + 1) : i47);
                    if (widgetRun6.f33288b.m25265Z() == 8) {
                        widgetRun6.f33294h.mo25496d(i46);
                        widgetRun6.f33295i.mo25496d(i46);
                    } else {
                        if (i47 > 0 && i47 >= i16) {
                            i46 = z2 ? i46 - widgetRun6.f33294h.f33240f : i46 + widgetRun6.f33294h.f33240f;
                        }
                        if (z2) {
                            widgetRun6.f33295i.mo25496d(i46);
                        } else {
                            widgetRun6.f33294h.mo25496d(i46);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.f33291e;
                        int i48 = dimensionDependency5.f33241g;
                        if (widgetRun6.f33290d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f33287a == 1) {
                            i48 = dimensionDependency5.f33256m;
                        }
                        i46 = z2 ? i46 - i48 : i46 + i48;
                        if (z2) {
                            widgetRun6.f33294h.mo25496d(i46);
                        } else {
                            widgetRun6.f33295i.mo25496d(i46);
                        }
                        if (i47 < i17 && i47 < i3) {
                            i46 = z2 ? i46 - (-widgetRun6.f33295i.f33240f) : i46 + (-widgetRun6.f33295i.f33240f);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: d */
    void mo25475d() {
        Iterator it = this.f33224k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).mo25475d();
        }
        int size = this.f33224k.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.f33224k.get(0)).f33288b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.f33224k.get(size - 1)).f33288b;
        if (this.f33292f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.f33036Q;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.f33040S;
            DependencyNode dependencyNodeM25535i = m25535i(constraintAnchor, 0);
            int iM25195f = constraintAnchor.m25195f();
            ConstraintWidget constraintWidgetM25472r = m25472r();
            if (constraintWidgetM25472r != null) {
                iM25195f = constraintWidgetM25472r.f33036Q.m25195f();
            }
            if (dependencyNodeM25535i != null) {
                m25531b(this.f33294h, dependencyNodeM25535i, iM25195f);
            }
            DependencyNode dependencyNodeM25535i2 = m25535i(constraintAnchor2, 0);
            int iM25195f2 = constraintAnchor2.m25195f();
            ConstraintWidget constraintWidgetM25473s = m25473s();
            if (constraintWidgetM25473s != null) {
                iM25195f2 = constraintWidgetM25473s.f33040S.m25195f();
            }
            if (dependencyNodeM25535i2 != null) {
                m25531b(this.f33295i, dependencyNodeM25535i2, -iM25195f2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.f33038R;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.f33042T;
            DependencyNode dependencyNodeM25535i3 = m25535i(constraintAnchor3, 1);
            int iM25195f3 = constraintAnchor3.m25195f();
            ConstraintWidget constraintWidgetM25472r2 = m25472r();
            if (constraintWidgetM25472r2 != null) {
                iM25195f3 = constraintWidgetM25472r2.f33038R.m25195f();
            }
            if (dependencyNodeM25535i3 != null) {
                m25531b(this.f33294h, dependencyNodeM25535i3, iM25195f3);
            }
            DependencyNode dependencyNodeM25535i4 = m25535i(constraintAnchor4, 1);
            int iM25195f4 = constraintAnchor4.m25195f();
            ConstraintWidget constraintWidgetM25473s2 = m25473s();
            if (constraintWidgetM25473s2 != null) {
                iM25195f4 = constraintWidgetM25473s2.f33042T.m25195f();
            }
            if (dependencyNodeM25535i4 != null) {
                m25531b(this.f33295i, dependencyNodeM25535i4, -iM25195f4);
            }
        }
        this.f33294h.f33235a = this;
        this.f33295i.f33235a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: e */
    public void mo25476e() {
        for (int i3 = 0; i3 < this.f33224k.size(); i3++) {
            ((WidgetRun) this.f33224k.get(i3)).mo25476e();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: f */
    void mo25477f() {
        this.f33289c = null;
        Iterator it = this.f33224k.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).mo25477f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: j */
    public long mo25478j() {
        int size = this.f33224k.size();
        long jMo25478j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            WidgetRun widgetRun = (WidgetRun) this.f33224k.get(i3);
            jMo25478j = jMo25478j + ((long) widgetRun.f33294h.f33240f) + widgetRun.mo25478j() + ((long) widgetRun.f33295i.f33240f);
        }
        return jMo25478j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: m */
    boolean mo25479m() {
        int size = this.f33224k.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((WidgetRun) this.f33224k.get(i3)).mo25479m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f33292f == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.f33224k) {
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }
}

package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class Chain {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r8 r16
      0x0033: PHI (r8v39 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v6 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r8 r16
      0x0035: PHI (r8v3 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:323:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [androidx.constraintlayout.core.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX INFO: renamed from: a */
    static void m25185a(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i3, int i4, ChainHead chainHead) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        int size;
        ConstraintAnchor constraintAnchor3;
        int i6;
        int i7 = i3;
        ConstraintWidget constraintWidget = chainHead.f32962a;
        ConstraintWidget constraintWidget2 = chainHead.f32964c;
        ConstraintWidget constraintWidget3 = chainHead.f32963b;
        ConstraintWidget constraintWidget4 = chainHead.f32965d;
        ConstraintWidget constraintWidget5 = chainHead.f32966e;
        float f3 = chainHead.f32972k;
        boolean z5 = constraintWidgetContainer.f33053b0[i7] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i7 == 0) {
            int i8 = constraintWidget5.f33023J0;
            z2 = i8 == 0;
            z3 = i8 == 1;
            if (i8 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            int i9 = constraintWidget5.f33025K0;
            z2 = i9 == 0;
            z3 = i9 == 1;
            if (i9 == 2) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        boolean z6 = z3;
        boolean z7 = false;
        boolean z8 = z2;
        ?? r8 = constraintWidget;
        while (true) {
            Object obj = null;
            if (z7) {
                break;
            }
            ConstraintAnchor constraintAnchor4 = r8.f33048Y[i4];
            int i10 = z4 ? 1 : 4;
            int iM25195f = constraintAnchor4.m25195f();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r8.f33053b0[i7];
            float f4 = f3;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z9 = dimensionBehaviour == dimensionBehaviour2 && r8.f33098y[i7] == 0;
            ConstraintAnchor constraintAnchor5 = constraintAnchor4.f32989f;
            if (constraintAnchor5 != null && r8 != constraintWidget) {
                iM25195f += constraintAnchor5.m25195f();
            }
            int i11 = iM25195f;
            if (z4 && r8 != constraintWidget && r8 != constraintWidget3) {
                i10 = 8;
            }
            ConstraintAnchor constraintAnchor6 = constraintAnchor4.f32989f;
            if (constraintAnchor6 != null) {
                if (r8 == constraintWidget3) {
                    linearSystem.m24424h(constraintAnchor4.f32992i, constraintAnchor6.f32992i, i11, 6);
                } else {
                    linearSystem.m24424h(constraintAnchor4.f32992i, constraintAnchor6.f32992i, i11, 8);
                }
                if (z9 && !z4) {
                    i10 = 5;
                }
                linearSystem.m24421e(constraintAnchor4.f32992i, constraintAnchor4.f32989f.f32992i, i11, (r8 == constraintWidget3 && z4 && r8.m25293l0(i7)) ? 5 : i10);
            } else {
                constraintWidget = constraintWidget;
            }
            if (z5) {
                if (r8.m25265Z() == 8 || r8.f33053b0[i7] != dimensionBehaviour2) {
                    i6 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r8.f33048Y;
                    i6 = 0;
                    linearSystem.m24424h(constraintAnchorArr[i4 + 1].f32992i, constraintAnchorArr[i4].f32992i, 0, 5);
                }
                linearSystem.m24424h(r8.f33048Y[i4].f32992i, constraintWidgetContainer.f33048Y[i4].f32992i, i6, 8);
            }
            ConstraintAnchor constraintAnchor7 = r8.f33048Y[i4 + 1].f32989f;
            if (constraintAnchor7 != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor7.f32987d;
                ConstraintAnchor constraintAnchor8 = constraintWidget6.f33048Y[i4].f32989f;
                if (constraintAnchor8 != null && constraintAnchor8.f32987d == r8) {
                    obj = constraintWidget6;
                }
            }
            if (obj != null) {
                r8 = obj;
                z7 = z7;
            } else {
                z7 = true;
            }
            constraintWidget5 = constraintWidget5;
            f3 = f4;
            constraintWidget = constraintWidget;
            r8 = r8;
        }
        ConstraintWidget constraintWidget7 = constraintWidget5;
        float f5 = f3;
        ConstraintWidget constraintWidget8 = constraintWidget;
        if (constraintWidget4 != null) {
            int i12 = i4 + 1;
            if (constraintWidget2.f33048Y[i12].f32989f != null) {
                ConstraintAnchor constraintAnchor9 = constraintWidget4.f33048Y[i12];
                if (constraintWidget4.f33053b0[i7] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget4.f33098y[i7] == 0 && !z4) {
                    ConstraintAnchor constraintAnchor10 = constraintAnchor9.f32989f;
                    if (constraintAnchor10.f32987d == constraintWidgetContainer) {
                        linearSystem.m24421e(constraintAnchor9.f32992i, constraintAnchor10.f32992i, -constraintAnchor9.m25195f(), 5);
                    } else if (z4) {
                        constraintAnchor3 = constraintAnchor9.f32989f;
                        if (constraintAnchor3.f32987d == constraintWidgetContainer) {
                            linearSystem.m24421e(constraintAnchor9.f32992i, constraintAnchor3.f32992i, -constraintAnchor9.m25195f(), 4);
                        }
                    }
                } else if (z4) {
                    constraintAnchor3 = constraintAnchor9.f32989f;
                    if (constraintAnchor3.f32987d == constraintWidgetContainer) {
                        linearSystem.m24421e(constraintAnchor9.f32992i, constraintAnchor3.f32992i, -constraintAnchor9.m25195f(), 4);
                    }
                }
                linearSystem.m24426j(constraintAnchor9.f32992i, constraintWidget2.f33048Y[i12].f32989f.f32992i, -constraintAnchor9.m25195f(), 6);
            }
        }
        if (z5) {
            int i13 = i4 + 1;
            SolverVariable solverVariable4 = constraintWidgetContainer.f33048Y[i13].f32992i;
            ConstraintAnchor constraintAnchor11 = constraintWidget2.f33048Y[i13];
            linearSystem.m24424h(solverVariable4, constraintAnchor11.f32992i, constraintAnchor11.m25195f(), 8);
        }
        ArrayList arrayList = chainHead.f32969h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f6 = (!chainHead.f32979r || chainHead.f32981t) ? f5 : chainHead.f32971j;
            float f7 = 0.0f;
            ConstraintWidget constraintWidget9 = null;
            int i14 = 0;
            float f8 = 0.0f;
            while (i14 < size) {
                ConstraintWidget constraintWidget10 = (ConstraintWidget) arrayList.get(i14);
                float f9 = constraintWidget10.f33031N0[i7];
                if (f9 < f7) {
                    if (chainHead.f32981t) {
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.f33048Y;
                        linearSystem.m24421e(constraintAnchorArr2[i4 + 1].f32992i, constraintAnchorArr2[i4].f32992i, 0, 4);
                    } else {
                        f9 = 1.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i14++;
                    size = size;
                    arrayList = arrayList;
                    f7 = 0.0f;
                }
                if (f9 == 0.0f) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget10.f33048Y;
                    linearSystem.m24421e(constraintAnchorArr3[i4 + 1].f32992i, constraintAnchorArr3[i4].f32992i, 0, 8);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (constraintWidget9 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget9.f33048Y;
                        SolverVariable solverVariable5 = constraintAnchorArr4[i4].f32992i;
                        int i15 = i4 + 1;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i15].f32992i;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget10.f33048Y;
                        SolverVariable solverVariable7 = constraintAnchorArr5[i4].f32992i;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i15].f32992i;
                        ArrayRow arrayRowM24432r = linearSystem.m24432r();
                        arrayRowM24432r.m24392l(f8, f6, f9, solverVariable5, solverVariable6, solverVariable7, solverVariable8);
                        linearSystem.m24420d(arrayRowM24432r);
                    }
                    constraintWidget9 = constraintWidget10;
                    f8 = f9;
                }
                i14++;
                size = size;
                arrayList = arrayList;
                f7 = 0.0f;
            }
        }
        if (constraintWidget3 != null && (constraintWidget3 == constraintWidget4 || z4)) {
            ConstraintAnchor constraintAnchor12 = constraintWidget8.f33048Y[i4];
            int i16 = i4 + 1;
            ConstraintAnchor constraintAnchor13 = constraintWidget2.f33048Y[i16];
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.f32989f;
            SolverVariable solverVariable9 = constraintAnchor14 != null ? constraintAnchor14.f32992i : null;
            ConstraintAnchor constraintAnchor15 = constraintAnchor13.f32989f;
            SolverVariable solverVariable10 = constraintAnchor15 != null ? constraintAnchor15.f32992i : null;
            ConstraintAnchor constraintAnchor16 = constraintWidget3.f33048Y[i4];
            if (constraintWidget4 != null) {
                constraintAnchor13 = constraintWidget4.f33048Y[i16];
            }
            if (solverVariable9 != null && solverVariable10 != null) {
                linearSystem.m24419c(constraintAnchor16.f32992i, solverVariable9, constraintAnchor16.m25195f(), i7 == 0 ? constraintWidget7.f33083q0 : constraintWidget7.f33085r0, solverVariable10, constraintAnchor13.f32992i, constraintAnchor13.m25195f(), 7);
            }
        } else if (!z8 || constraintWidget3 == null) {
            int i17 = 8;
            if (z6 && constraintWidget3 != null) {
                int i18 = chainHead.f32971j;
                boolean z10 = i18 > 0 && chainHead.f32970i == i18;
                ConstraintWidget constraintWidget11 = constraintWidget3;
                ConstraintWidget constraintWidget12 = constraintWidget11;
                while (constraintWidget12 != null) {
                    ConstraintWidget constraintWidget13 = constraintWidget12.f33035P0[i7];
                    while (constraintWidget13 != null && constraintWidget13.m25265Z() == i17) {
                        constraintWidget13 = constraintWidget13.f33035P0[i7];
                    }
                    if (constraintWidget12 == constraintWidget3 || constraintWidget12 == constraintWidget4 || constraintWidget13 == null) {
                        constraintWidget11 = constraintWidget11;
                        i5 = 8;
                    } else {
                        ConstraintWidget constraintWidget14 = constraintWidget13 == constraintWidget4 ? null : constraintWidget13;
                        ConstraintAnchor constraintAnchor17 = constraintWidget12.f33048Y[i4];
                        SolverVariable solverVariable11 = constraintAnchor17.f32992i;
                        ConstraintAnchor constraintAnchor18 = constraintAnchor17.f32989f;
                        if (constraintAnchor18 != null) {
                            SolverVariable solverVariable12 = constraintAnchor18.f32992i;
                        }
                        int i19 = i4 + 1;
                        SolverVariable solverVariable13 = constraintWidget11.f33048Y[i19].f32992i;
                        int iM25195f2 = constraintAnchor17.m25195f();
                        int iM25195f3 = constraintWidget12.f33048Y[i19].m25195f();
                        if (constraintWidget14 != null) {
                            constraintAnchor = constraintWidget14.f33048Y[i4];
                            SolverVariable solverVariable14 = constraintAnchor.f32992i;
                            ConstraintAnchor constraintAnchor19 = constraintAnchor.f32989f;
                            solverVariable2 = constraintAnchor19 != null ? constraintAnchor19.f32992i : null;
                            solverVariable = solverVariable14;
                        } else {
                            constraintAnchor = constraintWidget4.f33048Y[i4];
                            solverVariable = constraintAnchor != null ? constraintAnchor.f32992i : null;
                            solverVariable2 = constraintWidget12.f33048Y[i19].f32992i;
                        }
                        if (constraintAnchor != null) {
                            iM25195f3 += constraintAnchor.m25195f();
                        }
                        int i20 = iM25195f3;
                        int iM25195f4 = constraintWidget11.f33048Y[i19].m25195f() + iM25195f2;
                        int i21 = z10 ? 8 : 4;
                        if (solverVariable11 == null || solverVariable13 == null || solverVariable == null || solverVariable2 == null) {
                            i5 = 8;
                        } else {
                            i5 = 8;
                            linearSystem.m24419c(solverVariable11, solverVariable13, iM25195f4, 0.5f, solverVariable, solverVariable2, i20, i21);
                        }
                        constraintWidget13 = constraintWidget14;
                    }
                    constraintWidget11 = constraintWidget12.m25265Z() != i5 ? constraintWidget12 : constraintWidget11;
                    i7 = i3;
                    constraintWidget12 = constraintWidget13;
                    i17 = 8;
                }
                ConstraintAnchor constraintAnchor20 = constraintWidget3.f33048Y[i4];
                ConstraintAnchor constraintAnchor21 = constraintWidget8.f33048Y[i4].f32989f;
                int i22 = i4 + 1;
                ConstraintAnchor constraintAnchor22 = constraintWidget4.f33048Y[i22];
                ConstraintAnchor constraintAnchor23 = constraintWidget2.f33048Y[i22].f32989f;
                if (constraintAnchor21 != null) {
                    if (constraintWidget3 != constraintWidget4) {
                        linearSystem.m24421e(constraintAnchor20.f32992i, constraintAnchor21.f32992i, constraintAnchor20.m25195f(), 5);
                    } else if (constraintAnchor23 != null) {
                        linearSystem.m24419c(constraintAnchor20.f32992i, constraintAnchor21.f32992i, constraintAnchor20.m25195f(), 0.5f, constraintAnchor22.f32992i, constraintAnchor23.f32992i, constraintAnchor22.m25195f(), 5);
                    }
                }
                if (constraintAnchor23 != null && constraintWidget3 != constraintWidget4) {
                    linearSystem.m24421e(constraintAnchor22.f32992i, constraintAnchor23.f32992i, -constraintAnchor22.m25195f(), 5);
                }
            }
        } else {
            int i23 = chainHead.f32971j;
            boolean z11 = i23 > 0 && chainHead.f32970i == i23;
            ConstraintWidget constraintWidget15 = constraintWidget3;
            ConstraintWidget constraintWidget16 = constraintWidget15;
            while (constraintWidget16 != null) {
                ConstraintWidget constraintWidget17 = constraintWidget16.f33035P0[i7];
                while (constraintWidget17 != null && constraintWidget17.m25265Z() == 8) {
                    constraintWidget17 = constraintWidget17.f33035P0[i7];
                }
                if (constraintWidget17 != null || constraintWidget16 == constraintWidget4) {
                    ConstraintAnchor constraintAnchor24 = constraintWidget16.f33048Y[i4];
                    SolverVariable solverVariable15 = constraintAnchor24.f32992i;
                    ConstraintAnchor constraintAnchor25 = constraintAnchor24.f32989f;
                    SolverVariable solverVariable16 = constraintAnchor25 != null ? constraintAnchor25.f32992i : null;
                    if (constraintWidget15 != constraintWidget16) {
                        solverVariable16 = constraintWidget15.f33048Y[i4 + 1].f32992i;
                    } else if (constraintWidget16 == constraintWidget3) {
                        ConstraintAnchor constraintAnchor26 = constraintWidget8.f33048Y[i4].f32989f;
                        solverVariable16 = constraintAnchor26 != null ? constraintAnchor26.f32992i : null;
                    }
                    int iM25195f5 = constraintAnchor24.m25195f();
                    int i24 = i4 + 1;
                    int iM25195f6 = constraintWidget16.f33048Y[i24].m25195f();
                    if (constraintWidget17 != null) {
                        constraintAnchor2 = constraintWidget17.f33048Y[i4];
                        solverVariable3 = constraintAnchor2.f32992i;
                    } else {
                        constraintAnchor2 = constraintWidget2.f33048Y[i24].f32989f;
                        if (constraintAnchor2 != null) {
                            solverVariable3 = constraintAnchor2.f32992i;
                        } else {
                            solverVariable3 = null;
                        }
                        SolverVariable solverVariable17 = constraintWidget16.f33048Y[i24].f32992i;
                        if (constraintAnchor2 != null) {
                            iM25195f6 += constraintAnchor2.m25195f();
                        }
                        int iM25195f7 = iM25195f5 + constraintWidget15.f33048Y[i24].m25195f();
                        if (solverVariable15 == null && solverVariable16 != null && solverVariable3 != null && solverVariable17 != null) {
                            if (constraintWidget16 == constraintWidget3) {
                                iM25195f7 = constraintWidget3.f33048Y[i4].m25195f();
                            }
                            constraintWidget17 = constraintWidget17;
                            linearSystem.m24419c(solverVariable15, solverVariable16, iM25195f7, 0.5f, solverVariable3, solverVariable17, constraintWidget16 == constraintWidget4 ? constraintWidget4.f33048Y[i24].m25195f() : iM25195f6, z11 ? 8 : 5);
                        }
                        if (constraintWidget16.m25265Z() != 8) {
                            constraintWidget16 = constraintWidget15;
                        }
                        constraintWidget15 = constraintWidget16;
                        constraintWidget16 = constraintWidget17;
                    }
                    SolverVariable solverVariable18 = constraintWidget16.f33048Y[i24].f32992i;
                    if (constraintAnchor2 != null) {
                        iM25195f6 += constraintAnchor2.m25195f();
                    }
                    int iM25195f8 = iM25195f5 + constraintWidget15.f33048Y[i24].m25195f();
                    if (solverVariable15 == null) {
                    }
                }
                if (constraintWidget16.m25265Z() != 8) {
                    constraintWidget16 = constraintWidget15;
                }
                constraintWidget15 = constraintWidget16;
                constraintWidget16 = constraintWidget17;
            }
        }
        if ((!z8 && !z6) || constraintWidget3 == null || constraintWidget3 == constraintWidget4) {
            return;
        }
        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget3.f33048Y;
        ConstraintAnchor constraintAnchor27 = constraintAnchorArr6[i4];
        if (constraintWidget4 == null) {
            constraintWidget4 = constraintWidget3;
        }
        int i25 = i4 + 1;
        ConstraintAnchor constraintAnchor28 = constraintWidget4.f33048Y[i25];
        ConstraintAnchor constraintAnchor29 = constraintAnchor27.f32989f;
        SolverVariable solverVariable19 = constraintAnchor29 != null ? constraintAnchor29.f32992i : null;
        ConstraintAnchor constraintAnchor30 = constraintAnchor28.f32989f;
        ?? r5 = constraintAnchor30 != null ? constraintAnchor30.f32992i : 0;
        if (constraintWidget2 != constraintWidget4) {
            ConstraintAnchor constraintAnchor31 = constraintWidget2.f33048Y[i25].f32989f;
            r5 = constraintAnchor31 != null ? constraintAnchor31.f32992i : null;
        }
        if (constraintWidget3 == constraintWidget4) {
            constraintAnchor28 = constraintAnchorArr6[i25];
        }
        if (solverVariable19 == null || r5 == 0) {
            return;
        }
        linearSystem.m24419c(constraintAnchor27.f32992i, solverVariable19, constraintAnchor27.m25195f(), 0.5f, r5, constraintAnchor28.f32992i, constraintWidget4.f33048Y[i25].m25195f(), 5);
    }

    /* JADX INFO: renamed from: b */
    public static void m25186b(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList arrayList, int i3) {
        int i4;
        ChainHead[] chainHeadArr;
        int i5;
        if (i3 == 0) {
            i4 = constraintWidgetContainer.f33120h1;
            chainHeadArr = constraintWidgetContainer.f33123k1;
            i5 = 0;
        } else {
            i4 = constraintWidgetContainer.f33121i1;
            chainHeadArr = constraintWidgetContainer.f33122j1;
            i5 = 2;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            ChainHead chainHead = chainHeadArr[i6];
            chainHead.m25189a();
            if (arrayList == null || arrayList.contains(chainHead.f32962a)) {
                m25185a(constraintWidgetContainer, linearSystem, i3, i5, chainHead);
            }
        }
    }
}

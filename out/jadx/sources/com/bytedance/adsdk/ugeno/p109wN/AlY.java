package com.bytedance.adsdk.ugeno.p109wN;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.bytedance.adsdk.ugeno.DSW.C5844vc;
import com.bytedance.adsdk.ugeno.DSW.C5845wN;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class AlY {

    /* JADX INFO: renamed from: tN */
    static final /* synthetic */ boolean f63744tN = true;
    private final com.bytedance.adsdk.ugeno.p109wN.YFl AlY;

    /* JADX INFO: renamed from: Sg */
    long[] f63745Sg;
    int[] YFl;

    /* JADX INFO: renamed from: vc */
    private long[] f63746vc;

    /* JADX INFO: renamed from: wN */
    private boolean[] f63747wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.AlY$Sg */
    /* JADX INFO: loaded from: classes.dex */
    private static class C5895Sg implements Comparable<C5895Sg> {

        /* JADX INFO: renamed from: Sg */
        int f63748Sg;
        int YFl;

        private C5895Sg() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
        public int compareTo(C5895Sg c5895Sg) {
            int i3 = this.f63748Sg;
            int i4 = c5895Sg.f63748Sg;
            return i3 != i4 ? i3 - i4 : this.YFl - c5895Sg.YFl;
        }

        public String toString() {
            return "Order{order=" + this.f63748Sg + ", index=" + this.YFl + '}';
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class YFl {

        /* JADX INFO: renamed from: Sg */
        int f63749Sg;
        List<C5897tN> YFl;

        YFl() {
        }

        void YFl() {
            this.YFl = null;
            this.f63749Sg = 0;
        }
    }

    AlY(com.bytedance.adsdk.ugeno.p109wN.YFl yFl) {
        this.AlY = yFl;
    }

    private int AlY(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.mo56657EH() : interfaceC5896Sg.rkt();
    }

    private int AlY(boolean z2) {
        return z2 ? this.AlY.getPaddingBottom() : this.AlY.getPaddingEnd();
    }

    /* JADX INFO: renamed from: Sg */
    private int m56640Sg(int i3, InterfaceC5896Sg interfaceC5896Sg, int i4) {
        com.bytedance.adsdk.ugeno.p109wN.YFl yFl = this.AlY;
        int iMo56666Sg = yFl.mo56666Sg(i3, yFl.getPaddingTop() + this.AlY.getPaddingBottom() + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt() + i4, interfaceC5896Sg.mo56659Sg());
        int size = View.MeasureSpec.getSize(iMo56666Sg);
        if (size > interfaceC5896Sg.mo56662nc()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC5896Sg.mo56662nc(), View.MeasureSpec.getMode(iMo56666Sg));
        }
        return size < interfaceC5896Sg.qsH() ? View.MeasureSpec.makeMeasureSpec(interfaceC5896Sg.qsH(), View.MeasureSpec.getMode(iMo56666Sg)) : iMo56666Sg;
    }

    /* JADX INFO: renamed from: Sg */
    private int m56641Sg(View view, boolean z2) {
        return z2 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: Sg */
    private int m56642Sg(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.mo56659Sg() : interfaceC5896Sg.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private int m56643Sg(boolean z2) {
        return z2 ? this.AlY.getPaddingEnd() : this.AlY.getPaddingBottom();
    }

    /* JADX INFO: renamed from: Sg */
    private List<C5895Sg> m56644Sg(int i3) {
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) this.AlY.YFl(i4).getLayoutParams();
            C5895Sg c5895Sg = new C5895Sg();
            c5895Sg.f63748Sg = interfaceC5896Sg.mo56663tN();
            c5895Sg.YFl = i4;
            arrayList.add(c5895Sg);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Sg */
    private void m56645Sg(int i3, int i4, C5897tN c5897tN, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int iMax;
        int i9 = c5897tN.f63758wN;
        float f3 = c5897tN.f63753eT;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i5 > i9) {
            return;
        }
        float f5 = (i9 - i5) / f3;
        c5897tN.f63758wN = i6 + c5897tN.f63757vc;
        if (!z2) {
            c5897tN.DSW = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z3 = false;
        int i11 = 0;
        float f6 = 0.0f;
        while (i10 < c5897tN.qsH) {
            int i12 = c5897tN.f63750EH + i10;
            View viewMo56667Sg = this.AlY.mo56667Sg(i12);
            if (viewMo56667Sg == null || viewMo56667Sg.getVisibility() == 8) {
                i7 = i9;
                i8 = i10;
            } else {
                InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) viewMo56667Sg.getLayoutParams();
                int flexDirection = this.AlY.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i7 = i9;
                    int i13 = i10;
                    int measuredWidth = viewMo56667Sg.getMeasuredWidth();
                    long[] jArr = this.f63746vc;
                    if (jArr != null) {
                        measuredWidth = YFl(jArr[i12]);
                    }
                    int measuredHeight = viewMo56667Sg.getMeasuredHeight();
                    long[] jArr2 = this.f63746vc;
                    if (jArr2 != null) {
                        measuredHeight = m56652Sg(jArr2[i12]);
                    }
                    if (this.f63747wN[i12] || interfaceC5896Sg.mo56665wN() <= 0.0f) {
                        i8 = i13;
                    } else {
                        float fMo56665wN = measuredWidth - (interfaceC5896Sg.mo56665wN() * f5);
                        i8 = i13;
                        if (i8 == c5897tN.qsH - 1) {
                            fMo56665wN += f6;
                            f6 = 0.0f;
                        }
                        int iRound = Math.round(fMo56665wN);
                        if (iRound < interfaceC5896Sg.DSW()) {
                            iRound = interfaceC5896Sg.DSW();
                            this.f63747wN[i12] = true;
                            c5897tN.f63753eT -= interfaceC5896Sg.mo56665wN();
                            z3 = true;
                        } else {
                            f6 += fMo56665wN - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                f6 -= 1.0f;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                f6 += 1.0f;
                            }
                        }
                        int iM56640Sg = m56640Sg(i4, interfaceC5896Sg, c5897tN.f63751GA);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo56667Sg.measure(iMakeMeasureSpec, iM56640Sg);
                        int measuredWidth2 = viewMo56667Sg.getMeasuredWidth();
                        int measuredHeight2 = viewMo56667Sg.getMeasuredHeight();
                        YFl(i12, iMakeMeasureSpec, iM56640Sg, viewMo56667Sg);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i11, measuredHeight + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt() + this.AlY.YFl(viewMo56667Sg));
                    c5897tN.f63758wN += measuredWidth + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo56667Sg.getMeasuredHeight();
                    long[] jArr3 = this.f63746vc;
                    if (jArr3 != null) {
                        measuredHeight3 = m56652Sg(jArr3[i12]);
                    }
                    int measuredWidth3 = viewMo56667Sg.getMeasuredWidth();
                    long[] jArr4 = this.f63746vc;
                    if (jArr4 != null) {
                        measuredWidth3 = YFl(jArr4[i12]);
                    }
                    if (this.f63747wN[i12] || interfaceC5896Sg.mo56665wN() <= f4) {
                        i7 = i9;
                        i8 = i10;
                    } else {
                        float fMo56665wN2 = measuredHeight3 - (interfaceC5896Sg.mo56665wN() * f5);
                        if (i10 == c5897tN.qsH - 1) {
                            fMo56665wN2 += f6;
                            f6 = 0.0f;
                        }
                        int iRound2 = Math.round(fMo56665wN2);
                        if (iRound2 < interfaceC5896Sg.qsH()) {
                            iRound2 = interfaceC5896Sg.qsH();
                            this.f63747wN[i12] = true;
                            c5897tN.f63753eT -= interfaceC5896Sg.mo56665wN();
                            i7 = i9;
                            i8 = i10;
                            z3 = true;
                        } else {
                            f6 += fMo56665wN2 - iRound2;
                            i7 = i9;
                            i8 = i10;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                f6 -= 1.0f;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                f6 += 1.0f;
                            }
                        }
                        int iYFl = YFl(i3, interfaceC5896Sg, c5897tN.f63751GA);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo56667Sg.measure(iYFl, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo56667Sg.getMeasuredWidth();
                        int measuredHeight4 = viewMo56667Sg.getMeasuredHeight();
                        YFl(i12, iYFl, iMakeMeasureSpec2, viewMo56667Sg);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i11, measuredWidth3 + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH() + this.AlY.YFl(viewMo56667Sg));
                    c5897tN.f63758wN += measuredHeight3 + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt();
                }
                c5897tN.DSW = Math.max(c5897tN.DSW, iMax);
                i11 = iMax;
            }
            i10 = i8 + 1;
            i9 = i7;
            f4 = 0.0f;
        }
        int i14 = i9;
        if (!z3 || i14 == c5897tN.f63758wN) {
            return;
        }
        m56645Sg(i3, i4, c5897tN, i5, i6, true);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56646Sg(View view, int i3, int i4) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i3 - interfaceC5896Sg.mo56658GA()) - interfaceC5896Sg.mo56657EH()) - this.AlY.YFl(view), interfaceC5896Sg.DSW()), interfaceC5896Sg.NjR());
        long[] jArr = this.f63746vc;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m56652Sg(jArr[i4]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        YFl(i4, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int YFl(int i3, InterfaceC5896Sg interfaceC5896Sg, int i4) {
        com.bytedance.adsdk.ugeno.p109wN.YFl yFl = this.AlY;
        int iYFl = yFl.YFl(i3, yFl.getPaddingLeft() + this.AlY.getPaddingRight() + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH() + i4, interfaceC5896Sg.YFl());
        int size = View.MeasureSpec.getSize(iYFl);
        if (size > interfaceC5896Sg.NjR()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC5896Sg.NjR(), View.MeasureSpec.getMode(iYFl));
        }
        return size < interfaceC5896Sg.DSW() ? View.MeasureSpec.makeMeasureSpec(interfaceC5896Sg.DSW(), View.MeasureSpec.getMode(iYFl)) : iYFl;
    }

    private int YFl(View view, boolean z2) {
        return z2 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private int YFl(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.YFl() : interfaceC5896Sg.mo56659Sg();
    }

    private int YFl(boolean z2) {
        return z2 ? this.AlY.getPaddingStart() : this.AlY.getPaddingTop();
    }

    private List<C5897tN> YFl(List<C5897tN> list, int i3, int i4) {
        int i5 = (i3 - i4) / 2;
        ArrayList arrayList = new ArrayList();
        C5897tN c5897tN = new C5897tN();
        c5897tN.DSW = i5;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 == 0) {
                arrayList.add(c5897tN);
            }
            arrayList.add(list.get(i6));
            if (i6 == list.size() - 1) {
                arrayList.add(c5897tN);
            }
        }
        return arrayList;
    }

    private void YFl(int i3, int i4, int i5, View view) {
        long[] jArr = this.f63745Sg;
        if (jArr != null) {
            jArr[i3] = m56653Sg(i4, i5);
        }
        long[] jArr2 = this.f63746vc;
        if (jArr2 != null) {
            jArr2[i3] = m56653Sg(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    private void YFl(int i3, int i4, C5897tN c5897tN, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int iMax;
        double d3;
        int i9;
        double d4;
        float f3 = c5897tN.f63755nc;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i5 < (i7 = c5897tN.f63758wN)) {
            return;
        }
        float f5 = (i5 - i7) / f3;
        c5897tN.f63758wN = i6 + c5897tN.f63757vc;
        if (!z2) {
            c5897tN.DSW = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z3 = false;
        int i11 = 0;
        float f6 = 0.0f;
        while (i10 < c5897tN.qsH) {
            int i12 = c5897tN.f63750EH + i10;
            View viewMo56667Sg = this.AlY.mo56667Sg(i12);
            if (viewMo56667Sg == null || viewMo56667Sg.getVisibility() == 8) {
                i8 = i7;
            } else {
                InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) viewMo56667Sg.getLayoutParams();
                int flexDirection = this.AlY.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i13 = i7;
                    int measuredWidth = viewMo56667Sg.getMeasuredWidth();
                    long[] jArr = this.f63746vc;
                    if (jArr != null) {
                        measuredWidth = YFl(jArr[i12]);
                    }
                    int measuredHeight = viewMo56667Sg.getMeasuredHeight();
                    long[] jArr2 = this.f63746vc;
                    i8 = i13;
                    if (jArr2 != null) {
                        measuredHeight = m56652Sg(jArr2[i12]);
                    }
                    if (!this.f63747wN[i12] && interfaceC5896Sg.AlY() > 0.0f) {
                        float fAlY = measuredWidth + (interfaceC5896Sg.AlY() * f5);
                        if (i10 == c5897tN.qsH - 1) {
                            fAlY += f6;
                            f6 = 0.0f;
                        }
                        int iRound = Math.round(fAlY);
                        if (iRound > interfaceC5896Sg.NjR()) {
                            iRound = interfaceC5896Sg.NjR();
                            this.f63747wN[i12] = true;
                            c5897tN.f63755nc -= interfaceC5896Sg.AlY();
                            z3 = true;
                        } else {
                            f6 += fAlY - iRound;
                            double d5 = f6;
                            if (d5 > 1.0d) {
                                iRound++;
                                d3 = d5 - 1.0d;
                            } else if (d5 < -1.0d) {
                                iRound--;
                                d3 = d5 + 1.0d;
                            }
                            f6 = (float) d3;
                        }
                        int iM56640Sg = m56640Sg(i4, interfaceC5896Sg, c5897tN.f63751GA);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo56667Sg.measure(iMakeMeasureSpec, iM56640Sg);
                        int measuredWidth2 = viewMo56667Sg.getMeasuredWidth();
                        int measuredHeight2 = viewMo56667Sg.getMeasuredHeight();
                        YFl(i12, iMakeMeasureSpec, iM56640Sg, viewMo56667Sg);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i11, measuredHeight + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt() + this.AlY.YFl(viewMo56667Sg));
                    c5897tN.f63758wN += measuredWidth + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo56667Sg.getMeasuredHeight();
                    long[] jArr3 = this.f63746vc;
                    if (jArr3 != null) {
                        measuredHeight3 = m56652Sg(jArr3[i12]);
                    }
                    int measuredWidth3 = viewMo56667Sg.getMeasuredWidth();
                    long[] jArr4 = this.f63746vc;
                    if (jArr4 != null) {
                        measuredWidth3 = YFl(jArr4[i12]);
                    }
                    if (this.f63747wN[i12] || interfaceC5896Sg.AlY() <= f4) {
                        i9 = i7;
                    } else {
                        float fAlY2 = measuredHeight3 + (interfaceC5896Sg.AlY() * f5);
                        if (i10 == c5897tN.qsH - 1) {
                            fAlY2 += f6;
                            f6 = 0.0f;
                        }
                        int iRound2 = Math.round(fAlY2);
                        if (iRound2 > interfaceC5896Sg.mo56662nc()) {
                            iRound2 = interfaceC5896Sg.mo56662nc();
                            this.f63747wN[i12] = true;
                            c5897tN.f63755nc -= interfaceC5896Sg.AlY();
                            i9 = i7;
                            z3 = true;
                        } else {
                            f6 += fAlY2 - iRound2;
                            i9 = i7;
                            double d6 = f6;
                            if (d6 > 1.0d) {
                                iRound2++;
                                d4 = d6 - 1.0d;
                            } else if (d6 < -1.0d) {
                                iRound2--;
                                d4 = d6 + 1.0d;
                            }
                            f6 = (float) d4;
                        }
                        int iYFl = YFl(i3, interfaceC5896Sg, c5897tN.f63751GA);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo56667Sg.measure(iYFl, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo56667Sg.getMeasuredWidth();
                        int measuredHeight4 = viewMo56667Sg.getMeasuredHeight();
                        YFl(i12, iYFl, iMakeMeasureSpec2, viewMo56667Sg);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i11, measuredWidth3 + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH() + this.AlY.YFl(viewMo56667Sg));
                    c5897tN.f63758wN += measuredHeight3 + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt();
                    i8 = i9;
                }
                c5897tN.DSW = Math.max(c5897tN.DSW, iMax);
                i11 = iMax;
            }
            i10++;
            i7 = i8;
            f4 = 0.0f;
        }
        int i14 = i7;
        if (!z3 || i14 == c5897tN.f63758wN) {
            return;
        }
        YFl(i3, i4, c5897tN, i5, i6, true);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void YFl(View view, int i3) {
        boolean z2;
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z3 = true;
        if (measuredWidth >= interfaceC5896Sg.DSW()) {
            if (measuredWidth > interfaceC5896Sg.NjR()) {
                measuredWidth = interfaceC5896Sg.NjR();
            } else {
                z2 = false;
            }
            if (measuredHeight < interfaceC5896Sg.qsH()) {
                measuredHeight = interfaceC5896Sg.qsH();
            } else if (measuredHeight > interfaceC5896Sg.mo56662nc()) {
                measuredHeight = interfaceC5896Sg.mo56662nc();
            } else {
                z3 = z2;
            }
            if (z3) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                YFl(i3, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            }
        }
        measuredWidth = interfaceC5896Sg.DSW();
        z2 = true;
        if (measuredHeight < interfaceC5896Sg.qsH()) {
            measuredHeight = interfaceC5896Sg.qsH();
        } else if (measuredHeight > interfaceC5896Sg.mo56662nc()) {
            measuredHeight = interfaceC5896Sg.mo56662nc();
        } else {
            z3 = z2;
        }
        if (z3) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            YFl(i3, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
        }
    }

    private void YFl(View view, int i3, int i4) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i3 - interfaceC5896Sg.pDU()) - interfaceC5896Sg.rkt()) - this.AlY.YFl(view), interfaceC5896Sg.qsH()), interfaceC5896Sg.mo56662nc());
        long[] jArr = this.f63746vc;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? YFl(jArr[i4]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        YFl(i4, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    private void YFl(CompoundButton compoundButton) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) compoundButton.getLayoutParams();
        int iDSW = interfaceC5896Sg.DSW();
        int iQsH = interfaceC5896Sg.qsH();
        Drawable drawableYFl = C5845wN.YFl(compoundButton);
        int minimumWidth = drawableYFl == null ? 0 : drawableYFl.getMinimumWidth();
        int minimumHeight = drawableYFl != null ? drawableYFl.getMinimumHeight() : 0;
        if (iDSW == -1) {
            iDSW = minimumWidth;
        }
        interfaceC5896Sg.YFl(iDSW);
        if (iQsH == -1) {
            iQsH = minimumHeight;
        }
        interfaceC5896Sg.mo56660Sg(iQsH);
    }

    private void YFl(List<C5897tN> list, C5897tN c5897tN, int i3, int i4) {
        c5897tN.f63751GA = i4;
        this.AlY.YFl(c5897tN);
        c5897tN.rkt = i3;
        list.add(c5897tN);
    }

    private boolean YFl(int i3, int i4, C5897tN c5897tN) {
        return i3 == i4 - 1 && c5897tN.m56668Sg() != 0;
    }

    private boolean YFl(View view, int i3, int i4, int i5, int i6, InterfaceC5896Sg interfaceC5896Sg, int i7, int i8, int i9) {
        if (this.AlY.getFlexWrap() == 0) {
            return false;
        }
        if (interfaceC5896Sg.mo56661eT()) {
            return true;
        }
        if (i3 == 0) {
            return false;
        }
        int maxLine = this.AlY.getMaxLine();
        if (maxLine != -1 && maxLine <= i9 + 1) {
            return false;
        }
        int iYFl = this.AlY.YFl(view, i7, i8);
        if (iYFl > 0) {
            i6 += iYFl;
        }
        return i4 < i5 + i6;
    }

    private int[] YFl(int i3, List<C5895Sg> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i3];
        int i4 = 0;
        for (C5895Sg c5895Sg : list) {
            int i5 = c5895Sg.YFl;
            iArr[i4] = i5;
            sparseIntArray.append(i5, c5895Sg.f63748Sg);
            i4++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: tN */
    private int m56647tN(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.mo56658GA() : interfaceC5896Sg.pDU();
    }

    /* JADX INFO: renamed from: tN */
    private int m56648tN(boolean z2) {
        return z2 ? this.AlY.getPaddingTop() : this.AlY.getPaddingStart();
    }

    /* JADX INFO: renamed from: tN */
    private void m56649tN(int i3) {
        boolean[] zArr = this.f63747wN;
        if (zArr == null) {
            this.f63747wN = new boolean[Math.max(i3, 10)];
        } else if (zArr.length < i3) {
            this.f63747wN = new boolean[Math.max(zArr.length * 2, i3)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* JADX INFO: renamed from: vc */
    private int m56650vc(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.rkt() : interfaceC5896Sg.mo56657EH();
    }

    /* JADX INFO: renamed from: wN */
    private int m56651wN(InterfaceC5896Sg interfaceC5896Sg, boolean z2) {
        return z2 ? interfaceC5896Sg.pDU() : interfaceC5896Sg.mo56658GA();
    }

    /* JADX INFO: renamed from: Sg */
    int m56652Sg(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: Sg */
    long m56653Sg(int i3, int i4) {
        return (((long) i3) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX INFO: renamed from: Sg */
    void m56654Sg(int i3, int i4, int i5) {
        int mode;
        int size;
        int flexDirection = this.AlY.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i4);
            int size2 = View.MeasureSpec.getSize(i4);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
        }
        List<C5897tN> flexLinesInternal = this.AlY.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.AlY.getSumOfCrossSize() + i5;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).DSW = size - i5;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.AlY.getAlignContent();
                if (alignContent == 1) {
                    int i7 = size - sumOfCrossSize;
                    C5897tN c5897tN = new C5897tN();
                    c5897tN.DSW = i7;
                    flexLinesInternal.add(0, c5897tN);
                    return;
                }
                if (alignContent == 2) {
                    this.AlY.setFlexLines(YFl(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f3 = 0.0f;
                        while (i6 < size4) {
                            arrayList.add(flexLinesInternal.get(i6));
                            if (i6 != flexLinesInternal.size() - 1) {
                                C5897tN c5897tN2 = new C5897tN();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    c5897tN2.DSW = Math.round(f3 + size3);
                                    f3 = 0.0f;
                                } else {
                                    c5897tN2.DSW = Math.round(size3);
                                }
                                int i8 = c5897tN2.DSW;
                                f3 += size3 - i8;
                                if (f3 > 1.0f) {
                                    c5897tN2.DSW = i8 + 1;
                                    f3 -= 1.0f;
                                } else if (f3 < -1.0f) {
                                    c5897tN2.DSW = i8 - 1;
                                    f3 += 1.0f;
                                }
                                arrayList.add(c5897tN2);
                            }
                            i6++;
                        }
                        this.AlY.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.AlY.setFlexLines(YFl(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C5897tN c5897tN3 = new C5897tN();
                    c5897tN3.DSW = size5;
                    for (C5897tN c5897tN4 : flexLinesInternal) {
                        arrayList2.add(c5897tN3);
                        arrayList2.add(c5897tN4);
                        arrayList2.add(c5897tN3);
                    }
                    this.AlY.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i6 < size7) {
                        C5897tN c5897tN5 = flexLinesInternal.get(i6);
                        float f5 = c5897tN5.DSW + size6;
                        if (i6 == flexLinesInternal.size() - 1) {
                            f5 += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(f5);
                        f4 += f5 - iRound;
                        if (f4 > 1.0f) {
                            iRound++;
                            f4 -= 1.0f;
                        } else if (f4 < -1.0f) {
                            iRound--;
                            f4 += 1.0f;
                        }
                        c5897tN5.DSW = iRound;
                        i6++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    void m56655Sg(YFl yFl, int i3, int i4) {
        YFl(yFl, i4, i3, Integer.MAX_VALUE, 0, -1, (List<C5897tN>) null);
    }

    /* JADX INFO: renamed from: Sg */
    boolean m56656Sg(SparseIntArray sparseIntArray) {
        int flexItemCount = this.AlY.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i3 = 0; i3 < flexItemCount; i3++) {
            View viewYFl = this.AlY.YFl(i3);
            if (viewYFl != null && ((InterfaceC5896Sg) viewYFl.getLayoutParams()).mo56663tN() != sparseIntArray.get(i3)) {
                return true;
            }
        }
        return false;
    }

    int YFl(long j3) {
        return (int) j3;
    }

    void YFl() {
        YFl(0);
    }

    void YFl(int i3) {
        View viewMo56667Sg;
        if (i3 >= this.AlY.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.AlY.getFlexDirection();
        if (this.AlY.getAlignItems() != 4) {
            for (C5897tN c5897tN : this.AlY.getFlexLinesInternal()) {
                for (Integer num : c5897tN.pDU) {
                    View viewMo56667Sg2 = this.AlY.mo56667Sg(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        YFl(viewMo56667Sg2, c5897tN.DSW, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                        }
                        m56646Sg(viewMo56667Sg2, c5897tN.DSW, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.YFl;
        List<C5897tN> flexLinesInternal = this.AlY.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i4 = iArr != null ? iArr[i3] : 0; i4 < size; i4++) {
            C5897tN c5897tN2 = flexLinesInternal.get(i4);
            int i5 = c5897tN2.qsH;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = c5897tN2.f63750EH + i6;
                if (i6 < this.AlY.getFlexItemCount() && (viewMo56667Sg = this.AlY.mo56667Sg(i7)) != null && viewMo56667Sg.getVisibility() != 8) {
                    InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) viewMo56667Sg.getLayoutParams();
                    if (interfaceC5896Sg.mo56664vc() == -1 || interfaceC5896Sg.mo56664vc() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            YFl(viewMo56667Sg, c5897tN2.DSW, i7);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                            }
                            m56646Sg(viewMo56667Sg, c5897tN2.DSW, i7);
                        }
                    }
                }
            }
        }
    }

    void YFl(int i3, int i4) {
        YFl(i3, i4, 0);
    }

    void YFl(int i3, int i4, int i5) {
        int size;
        int paddingLeft;
        int paddingRight;
        m56649tN(this.AlY.getFlexItemCount());
        if (i5 >= this.AlY.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.AlY.getFlexDirection();
        int flexDirection2 = this.AlY.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            int largestMainSize = this.AlY.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.AlY.getPaddingLeft();
            paddingRight = this.AlY.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode2 = View.MeasureSpec.getMode(i4);
            size = View.MeasureSpec.getSize(i4);
            if (mode2 != 1073741824) {
                size = this.AlY.getLargestMainSize();
            }
            paddingLeft = this.AlY.getPaddingTop();
            paddingRight = this.AlY.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int[] iArr = this.YFl;
        List<C5897tN> flexLinesInternal = this.AlY.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i7 = iArr != null ? iArr[i5] : 0; i7 < size2; i7++) {
            C5897tN c5897tN = flexLinesInternal.get(i7);
            int i8 = c5897tN.f63758wN;
            if (i8 < size && c5897tN.f63754lG) {
                YFl(i3, i4, c5897tN, size, i6, false);
            } else if (i8 > size && c5897tN.Wwa) {
                m56645Sg(i3, i4, c5897tN, size, i6, false);
            }
        }
    }

    void YFl(View view, C5897tN c5897tN, int i3, int i4, int i5, int i6) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        int alignItems = this.AlY.getAlignItems();
        if (interfaceC5896Sg.mo56664vc() != -1) {
            alignItems = interfaceC5896Sg.mo56664vc();
        }
        int i7 = c5897tN.DSW;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.AlY.getFlexWrap() == 2) {
                    view.layout(i3, (i4 - i7) + view.getMeasuredHeight() + interfaceC5896Sg.pDU(), i5, (i6 - i7) + view.getMeasuredHeight() + interfaceC5896Sg.pDU());
                    return;
                } else {
                    int i8 = i4 + i7;
                    view.layout(i3, (i8 - view.getMeasuredHeight()) - interfaceC5896Sg.rkt(), i5, i8 - interfaceC5896Sg.rkt());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i7 - view.getMeasuredHeight()) + interfaceC5896Sg.pDU()) - interfaceC5896Sg.rkt()) / 2;
                if (this.AlY.getFlexWrap() != 2) {
                    int i9 = i4 + measuredHeight;
                    view.layout(i3, i9, i5, view.getMeasuredHeight() + i9);
                    return;
                } else {
                    int i10 = i4 - measuredHeight;
                    view.layout(i3, i10, i5, view.getMeasuredHeight() + i10);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.AlY.getFlexWrap() != 2) {
                    int iMax = Math.max(c5897tN.YoT - view.getBaseline(), interfaceC5896Sg.pDU());
                    view.layout(i3, i4 + iMax, i5, i6 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((c5897tN.YoT - view.getMeasuredHeight()) + view.getBaseline(), interfaceC5896Sg.rkt());
                    view.layout(i3, i4 - iMax2, i5, i6 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.AlY.getFlexWrap() != 2) {
            view.layout(i3, i4 + interfaceC5896Sg.pDU(), i5, i6 + interfaceC5896Sg.pDU());
        } else {
            view.layout(i3, i4 - interfaceC5896Sg.rkt(), i5, i6 - interfaceC5896Sg.rkt());
        }
    }

    void YFl(View view, C5897tN c5897tN, boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) view.getLayoutParams();
        int alignItems = this.AlY.getAlignItems();
        if (interfaceC5896Sg.mo56664vc() != -1) {
            alignItems = interfaceC5896Sg.mo56664vc();
        }
        int i7 = c5897tN.DSW;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z2) {
                    view.layout((i3 - i7) + view.getMeasuredWidth() + interfaceC5896Sg.mo56658GA(), i4, (i5 - i7) + view.getMeasuredWidth() + interfaceC5896Sg.mo56658GA(), i6);
                    return;
                } else {
                    view.layout(((i3 + i7) - view.getMeasuredWidth()) - interfaceC5896Sg.mo56657EH(), i4, ((i5 + i7) - view.getMeasuredWidth()) - interfaceC5896Sg.mo56657EH(), i6);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i7 - view.getMeasuredWidth()) + C5844vc.YFl(marginLayoutParams)) - C5844vc.m56482Sg(marginLayoutParams)) / 2;
                if (z2) {
                    view.layout(i3 - measuredWidth, i4, i5 - measuredWidth, i6);
                    return;
                } else {
                    view.layout(i3 + measuredWidth, i4, i5 + measuredWidth, i6);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z2) {
            view.layout(i3 - interfaceC5896Sg.mo56657EH(), i4, i5 - interfaceC5896Sg.mo56657EH(), i6);
        } else {
            view.layout(i3 + interfaceC5896Sg.mo56658GA(), i4, i5 + interfaceC5896Sg.mo56658GA(), i6);
        }
    }

    void YFl(YFl yFl, int i3, int i4) {
        YFl(yFl, i3, i4, Integer.MAX_VALUE, 0, -1, (List<C5897tN>) null);
    }

    void YFl(YFl yFl, int i3, int i4, int i5, int i6, int i7, List<C5897tN> list) {
        int i8;
        int i9;
        List<C5897tN> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = i4;
        int i19 = i7;
        boolean zYFl = this.AlY.YFl();
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        List<C5897tN> arrayList = list == null ? new ArrayList() : list;
        yFl.YFl = arrayList;
        boolean z2 = i19 == -1;
        int iYFl = YFl(zYFl);
        int iM56643Sg = m56643Sg(zYFl);
        int iM56648tN = m56648tN(zYFl);
        int iAlY = AlY(zYFl);
        C5897tN c5897tN = new C5897tN();
        int i20 = i6;
        c5897tN.f63750EH = i20;
        int i21 = iM56643Sg + iYFl;
        c5897tN.f63758wN = i21;
        int flexItemCount = this.AlY.getFlexItemCount();
        boolean z3 = z2;
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        int i23 = 0;
        int i24 = Integer.MIN_VALUE;
        while (i20 < flexItemCount) {
            View viewMo56667Sg = this.AlY.mo56667Sg(i20);
            if (viewMo56667Sg != null) {
                if (viewMo56667Sg.getVisibility() == 8) {
                    c5897tN.NjR++;
                    c5897tN.qsH++;
                    if (YFl(i20, flexItemCount, c5897tN)) {
                        YFl(arrayList, c5897tN, i20, i22);
                    }
                } else {
                    if (viewMo56667Sg instanceof CompoundButton) {
                        YFl((CompoundButton) viewMo56667Sg);
                    }
                    InterfaceC5896Sg interfaceC5896Sg = (InterfaceC5896Sg) viewMo56667Sg.getLayoutParams();
                    int i25 = flexItemCount;
                    if (interfaceC5896Sg.mo56664vc() == 4) {
                        c5897tN.pDU.add(Integer.valueOf(i20));
                    }
                    int iYFl2 = YFl(interfaceC5896Sg, zYFl);
                    if (interfaceC5896Sg.YoT() != -1.0f && mode == 1073741824) {
                        iYFl2 = Math.round(size * interfaceC5896Sg.YoT());
                    }
                    if (zYFl) {
                        int iYFl3 = this.AlY.YFl(i3, i21 + m56647tN(interfaceC5896Sg, true) + AlY(interfaceC5896Sg, true), iYFl2);
                        int iMo56666Sg = this.AlY.mo56666Sg(i18, iM56648tN + iAlY + m56651wN(interfaceC5896Sg, true) + m56650vc(interfaceC5896Sg, true) + i22, m56642Sg(interfaceC5896Sg, true));
                        viewMo56667Sg.measure(iYFl3, iMo56666Sg);
                        YFl(i20, iYFl3, iMo56666Sg, viewMo56667Sg);
                        i9 = iYFl3;
                    } else {
                        int iYFl4 = this.AlY.YFl(i18, iM56648tN + iAlY + m56651wN(interfaceC5896Sg, false) + m56650vc(interfaceC5896Sg, false) + i22, m56642Sg(interfaceC5896Sg, false));
                        int iMo56666Sg2 = this.AlY.mo56666Sg(i3, m56647tN(interfaceC5896Sg, false) + i21 + AlY(interfaceC5896Sg, false), iYFl2);
                        viewMo56667Sg.measure(iYFl4, iMo56666Sg2);
                        YFl(i20, iYFl4, iMo56666Sg2, viewMo56667Sg);
                        i9 = iMo56666Sg2;
                    }
                    YFl(viewMo56667Sg, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo56667Sg.getMeasuredState());
                    int i26 = i22;
                    int i27 = i21;
                    C5897tN c5897tN2 = c5897tN;
                    int i28 = i20;
                    list2 = arrayList;
                    int i29 = i9;
                    if (YFl(viewMo56667Sg, mode, size, c5897tN.f63758wN, AlY(interfaceC5896Sg, zYFl) + YFl(viewMo56667Sg, zYFl) + m56647tN(interfaceC5896Sg, zYFl), interfaceC5896Sg, i28, i23, arrayList.size())) {
                        i20 = i28;
                        if (c5897tN2.m56668Sg() > 0) {
                            YFl(list2, c5897tN2, i20 > 0 ? i20 - 1 : 0, i26);
                            i22 = c5897tN2.DSW + i26;
                        } else {
                            i22 = i26;
                        }
                        if (!zYFl) {
                            i10 = i4;
                            view = viewMo56667Sg;
                            i13 = -1;
                            if (interfaceC5896Sg.YFl() == -1) {
                                com.bytedance.adsdk.ugeno.p109wN.YFl yFl2 = this.AlY;
                                view.measure(yFl2.YFl(i10, yFl2.getPaddingLeft() + this.AlY.getPaddingRight() + interfaceC5896Sg.mo56658GA() + interfaceC5896Sg.mo56657EH() + i22, interfaceC5896Sg.YFl()), i29);
                                YFl(view, i20);
                            }
                        } else if (interfaceC5896Sg.mo56659Sg() == -1) {
                            com.bytedance.adsdk.ugeno.p109wN.YFl yFl3 = this.AlY;
                            i10 = i4;
                            i13 = -1;
                            view = viewMo56667Sg;
                            view.measure(i29, yFl3.mo56666Sg(i10, yFl3.getPaddingTop() + this.AlY.getPaddingBottom() + interfaceC5896Sg.pDU() + interfaceC5896Sg.rkt() + i22, interfaceC5896Sg.mo56659Sg()));
                            YFl(view, i20);
                        } else {
                            i10 = i4;
                            view = viewMo56667Sg;
                            i13 = -1;
                        }
                        c5897tN = new C5897tN();
                        i12 = 1;
                        c5897tN.qsH = 1;
                        i11 = i27;
                        c5897tN.f63758wN = i11;
                        c5897tN.f63750EH = i20;
                        i14 = 0;
                        i15 = Integer.MIN_VALUE;
                    } else {
                        i10 = i4;
                        i20 = i28;
                        view = viewMo56667Sg;
                        c5897tN = c5897tN2;
                        i11 = i27;
                        i12 = 1;
                        i13 = -1;
                        c5897tN.qsH++;
                        i14 = i23 + 1;
                        i22 = i26;
                        i15 = i24;
                    }
                    c5897tN.f63754lG |= interfaceC5896Sg.AlY() != 0.0f;
                    c5897tN.Wwa |= interfaceC5896Sg.mo56665wN() != 0.0f;
                    int[] iArr = this.YFl;
                    if (iArr != null) {
                        iArr[i20] = list2.size();
                    }
                    c5897tN.f63758wN += YFl(view, zYFl) + m56647tN(interfaceC5896Sg, zYFl) + AlY(interfaceC5896Sg, zYFl);
                    c5897tN.f63755nc += interfaceC5896Sg.AlY();
                    c5897tN.f63753eT += interfaceC5896Sg.mo56665wN();
                    this.AlY.YFl(view, i20, i14, c5897tN);
                    int iMax = Math.max(i15, m56641Sg(view, zYFl) + m56651wN(interfaceC5896Sg, zYFl) + m56650vc(interfaceC5896Sg, zYFl) + this.AlY.YFl(view));
                    c5897tN.DSW = Math.max(c5897tN.DSW, iMax);
                    if (zYFl) {
                        if (this.AlY.getFlexWrap() != 2) {
                            c5897tN.YoT = Math.max(c5897tN.YoT, view.getBaseline() + interfaceC5896Sg.pDU());
                        } else {
                            c5897tN.YoT = Math.max(c5897tN.YoT, (view.getMeasuredHeight() - view.getBaseline()) + interfaceC5896Sg.rkt());
                        }
                    }
                    i16 = i25;
                    if (YFl(i20, i16, c5897tN)) {
                        YFl(list2, c5897tN, i20, i22);
                        i22 += c5897tN.DSW;
                    }
                    i17 = i7;
                    if (i17 != i13 && list2.size() > 0 && list2.get(list2.size() - i12).rkt >= i17 && i20 >= i17 && !z3) {
                        i22 = -c5897tN.YFl();
                        z3 = true;
                    }
                    if (i22 > i5 && z3) {
                        i8 = iCombineMeasuredStates;
                        yFl.f63749Sg = i8;
                    } else {
                        i23 = i14;
                        i24 = iMax;
                    }
                }
                i20++;
                flexItemCount = i16;
                i18 = i10;
                i21 = i11;
                arrayList = list2;
                size = size;
                mode = mode;
                i19 = i17;
            } else if (YFl(i20, flexItemCount, c5897tN)) {
                YFl(arrayList, c5897tN, i20, i22);
            }
            size = size;
            mode = mode;
            i10 = i18;
            i17 = i19;
            i11 = i21;
            list2 = arrayList;
            i16 = flexItemCount;
            i20++;
            flexItemCount = i16;
            i18 = i10;
            i21 = i11;
            arrayList = list2;
            size = size;
            mode = mode;
            i19 = i17;
        }
        i8 = iCombineMeasuredStates;
        yFl.f63749Sg = i8;
    }

    int[] YFl(SparseIntArray sparseIntArray) {
        int flexItemCount = this.AlY.getFlexItemCount();
        return YFl(flexItemCount, m56644Sg(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    int[] YFl(View view, int i3, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.AlY.getFlexItemCount();
        List<C5895Sg> listM56644Sg = m56644Sg(flexItemCount);
        C5895Sg c5895Sg = new C5895Sg();
        if (view == null || !(layoutParams instanceof InterfaceC5896Sg)) {
            c5895Sg.f63748Sg = 1;
        } else {
            c5895Sg.f63748Sg = ((InterfaceC5896Sg) layoutParams).mo56663tN();
        }
        if (i3 == -1 || i3 == flexItemCount || i3 >= this.AlY.getFlexItemCount()) {
            c5895Sg.YFl = flexItemCount;
        } else {
            c5895Sg.YFl = i3;
            while (i3 < flexItemCount) {
                listM56644Sg.get(i3).YFl++;
                i3++;
            }
        }
        listM56644Sg.add(c5895Sg);
        return YFl(flexItemCount + 1, listM56644Sg, sparseIntArray);
    }
}

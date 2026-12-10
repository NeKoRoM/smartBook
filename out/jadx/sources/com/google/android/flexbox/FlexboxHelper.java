package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class FlexboxHelper {

    /* JADX INFO: renamed from: a */
    private final FlexContainer f81025a;

    /* JADX INFO: renamed from: b */
    private boolean[] f81026b;

    /* JADX INFO: renamed from: c */
    int[] f81027c;

    /* JADX INFO: renamed from: d */
    long[] f81028d;

    /* JADX INFO: renamed from: e */
    private long[] f81029e;

    /* JADX INFO: loaded from: classes3.dex */
    static class FlexLinesResult {

        /* JADX INFO: renamed from: a */
        List f81030a;

        /* JADX INFO: renamed from: b */
        int f81031b;

        FlexLinesResult() {
        }

        /* JADX INFO: renamed from: a */
        void m74452a() {
            this.f81030a = null;
            this.f81031b = 0;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class Order implements Comparable<Order> {

        /* JADX INFO: renamed from: b */
        int f81032b;

        /* JADX INFO: renamed from: c */
        int f81033c;

        private Order() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Order order) {
            int i3 = this.f81033c;
            int i4 = order.f81033c;
            return i3 != i4 ? i3 - i4 : this.f81032b - order.f81032b;
        }

        public String toString() {
            return "Order{order=" + this.f81033c + ", index=" + this.f81032b + '}';
        }
    }

    FlexboxHelper(FlexContainer flexContainer) {
        this.f81025a = flexContainer;
    }

    /* JADX INFO: renamed from: A */
    private int m74400A(int i3, FlexItem flexItem, int i4) {
        FlexContainer flexContainer = this.f81025a;
        int iMo74380r = flexContainer.mo74380r(i3, flexContainer.getPaddingLeft() + this.f81025a.getPaddingRight() + flexItem.mo74382O1() + flexItem.mo74386a2() + i4, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iMo74380r);
        if (size > flexItem.mo74393w()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo74393w(), View.MeasureSpec.getMode(iMo74380r));
        }
        return size < flexItem.mo74395x() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo74395x(), View.MeasureSpec.getMode(iMo74380r)) : iMo74380r;
    }

    /* JADX INFO: renamed from: B */
    private int m74401B(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.mo74394w0() : flexItem.mo74386a2();
    }

    /* JADX INFO: renamed from: C */
    private int m74402C(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.mo74386a2() : flexItem.mo74394w0();
    }

    /* JADX INFO: renamed from: D */
    private int m74403D(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.mo74385Z() : flexItem.mo74382O1();
    }

    /* JADX INFO: renamed from: E */
    private int m74404E(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.mo74382O1() : flexItem.mo74385Z();
    }

    /* JADX INFO: renamed from: F */
    private int m74405F(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.getHeight() : flexItem.getWidth();
    }

    /* JADX INFO: renamed from: G */
    private int m74406G(FlexItem flexItem, boolean z2) {
        return z2 ? flexItem.getWidth() : flexItem.getHeight();
    }

    /* JADX INFO: renamed from: H */
    private int m74407H(boolean z2) {
        return z2 ? this.f81025a.getPaddingBottom() : this.f81025a.getPaddingEnd();
    }

    /* JADX INFO: renamed from: I */
    private int m74408I(boolean z2) {
        return z2 ? this.f81025a.getPaddingEnd() : this.f81025a.getPaddingBottom();
    }

    /* JADX INFO: renamed from: J */
    private int m74409J(boolean z2) {
        return z2 ? this.f81025a.getPaddingTop() : this.f81025a.getPaddingStart();
    }

    /* JADX INFO: renamed from: K */
    private int m74410K(boolean z2) {
        return z2 ? this.f81025a.getPaddingStart() : this.f81025a.getPaddingTop();
    }

    /* JADX INFO: renamed from: L */
    private int m74411L(View view, boolean z2) {
        return z2 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: M */
    private int m74412M(View view, boolean z2) {
        return z2 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: N */
    private boolean m74413N(int i3, int i4, FlexLine flexLine) {
        return i3 == i4 - 1 && flexLine.m74398c() != 0;
    }

    /* JADX INFO: renamed from: P */
    private boolean m74414P(View view, int i3, int i4, int i5, int i6, FlexItem flexItem, int i7, int i8, int i9) {
        if (this.f81025a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo74392o1()) {
            return true;
        }
        if (i3 == 0) {
            return false;
        }
        int maxLine = this.f81025a.getMaxLine();
        if (maxLine != -1 && maxLine <= i9 + 1) {
            return false;
        }
        int iMo74379o = this.f81025a.mo74379o(view, i7, i8);
        if (iMo74379o > 0) {
            i6 += iMo74379o;
        }
        return i4 < i5 + i6;
    }

    /* JADX INFO: renamed from: T */
    private void m74415T(int i3, int i4, FlexLine flexLine, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int iMax;
        int i9 = flexLine.f81011e;
        float f3 = flexLine.f81017k;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i5 > i9) {
            return;
        }
        float f5 = (i9 - i5) / f3;
        flexLine.f81011e = i6 + flexLine.f81012f;
        if (!z2) {
            flexLine.f81013g = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z3 = false;
        int i11 = 0;
        float f6 = 0.0f;
        while (i10 < flexLine.f81014h) {
            int i12 = flexLine.f81021o + i10;
            View viewMo74378m = this.f81025a.mo74378m(i12);
            if (viewMo74378m == null || viewMo74378m.getVisibility() == 8) {
                i7 = i9;
                i8 = i10;
            } else {
                FlexItem flexItem = (FlexItem) viewMo74378m.getLayoutParams();
                int flexDirection = this.f81025a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i7 = i9;
                    int i13 = i10;
                    int measuredWidth = viewMo74378m.getMeasuredWidth();
                    long[] jArr = this.f81029e;
                    if (jArr != null) {
                        measuredWidth = m74451y(jArr[i12]);
                    }
                    int measuredHeight = viewMo74378m.getMeasuredHeight();
                    long[] jArr2 = this.f81029e;
                    if (jArr2 != null) {
                        measuredHeight = m74450x(jArr2[i12]);
                    }
                    if (this.f81026b[i12] || flexItem.mo74384W0() <= 0.0f) {
                        i8 = i13;
                    } else {
                        float fMo74384W0 = measuredWidth - (flexItem.mo74384W0() * f5);
                        i8 = i13;
                        if (i8 == flexLine.f81014h - 1) {
                            fMo74384W0 += f6;
                            f6 = 0.0f;
                        }
                        int iRound = Math.round(fMo74384W0);
                        if (iRound < flexItem.mo74395x()) {
                            iRound = flexItem.mo74395x();
                            this.f81026b[i12] = true;
                            flexLine.f81017k -= flexItem.mo74384W0();
                            z3 = true;
                        } else {
                            f6 += fMo74384W0 - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                f6 -= 1.0f;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                f6 += 1.0f;
                            }
                        }
                        int iM74427z = m74427z(i4, flexItem, flexLine.f81019m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo74378m.measure(iMakeMeasureSpec, iM74427z);
                        int measuredWidth2 = viewMo74378m.getMeasuredWidth();
                        int measuredHeight2 = viewMo74378m.getMeasuredHeight();
                        m74419Z(i12, iMakeMeasureSpec, iM74427z, viewMo74378m);
                        this.f81025a.mo74372A(i12, viewMo74378m);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i11, measuredHeight + flexItem.mo74385Z() + flexItem.mo74394w0() + this.f81025a.mo74377k(viewMo74378m));
                    flexLine.f81011e += measuredWidth + flexItem.mo74382O1() + flexItem.mo74386a2();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo74378m.getMeasuredHeight();
                    long[] jArr3 = this.f81029e;
                    if (jArr3 != null) {
                        measuredHeight3 = m74450x(jArr3[i12]);
                    }
                    int measuredWidth3 = viewMo74378m.getMeasuredWidth();
                    long[] jArr4 = this.f81029e;
                    if (jArr4 != null) {
                        measuredWidth3 = m74451y(jArr4[i12]);
                    }
                    if (this.f81026b[i12] || flexItem.mo74384W0() <= f4) {
                        i7 = i9;
                        i8 = i10;
                    } else {
                        float fMo74384W1 = measuredHeight3 - (flexItem.mo74384W0() * f5);
                        if (i10 == flexLine.f81014h - 1) {
                            fMo74384W1 += f6;
                            f6 = 0.0f;
                        }
                        int iRound2 = Math.round(fMo74384W1);
                        if (iRound2 < flexItem.mo74387b2()) {
                            iRound2 = flexItem.mo74387b2();
                            this.f81026b[i12] = true;
                            flexLine.f81017k -= flexItem.mo74384W0();
                            i7 = i9;
                            i8 = i10;
                            z3 = true;
                        } else {
                            f6 += fMo74384W1 - iRound2;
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
                        int iM74400A = m74400A(i3, flexItem, flexLine.f81019m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo74378m.measure(iM74400A, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo74378m.getMeasuredWidth();
                        int measuredHeight4 = viewMo74378m.getMeasuredHeight();
                        m74419Z(i12, iM74400A, iMakeMeasureSpec2, viewMo74378m);
                        this.f81025a.mo74372A(i12, viewMo74378m);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i11, measuredWidth3 + flexItem.mo74382O1() + flexItem.mo74386a2() + this.f81025a.mo74377k(viewMo74378m));
                    flexLine.f81011e += measuredHeight3 + flexItem.mo74385Z() + flexItem.mo74394w0();
                }
                flexLine.f81013g = Math.max(flexLine.f81013g, iMax);
                i11 = iMax;
            }
            i10 = i8 + 1;
            i9 = i7;
            f4 = 0.0f;
        }
        int i14 = i9;
        if (!z3 || i14 == flexLine.f81011e) {
            return;
        }
        m74415T(i3, i4, flexLine, i5, i6, true);
    }

    /* JADX INFO: renamed from: U */
    private int[] m74416U(int i3, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i3];
        Iterator it = list.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Order order = (Order) it.next();
            int i5 = order.f81032b;
            iArr[i4] = i5;
            sparseIntArray.append(i5, order.f81033c);
            i4++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: V */
    private void m74417V(View view, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i3 - flexItem.mo74382O1()) - flexItem.mo74386a2()) - this.f81025a.mo74377k(view), flexItem.mo74395x()), flexItem.mo74393w());
        long[] jArr = this.f81029e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m74450x(jArr[i4]) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m74419Z(i4, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f81025a.mo74372A(i4, view);
    }

    /* JADX INFO: renamed from: W */
    private void m74418W(View view, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i3 - flexItem.mo74385Z()) - flexItem.mo74394w0()) - this.f81025a.mo74377k(view), flexItem.mo74387b2()), flexItem.mo74388f2());
        long[] jArr = this.f81029e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m74451y(jArr[i4]) : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m74419Z(i4, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f81025a.mo74372A(i4, view);
    }

    /* JADX INFO: renamed from: Z */
    private void m74419Z(int i3, int i4, int i5, View view) {
        long[] jArr = this.f81028d;
        if (jArr != null) {
            jArr[i3] = m74431S(i4, i5);
        }
        long[] jArr2 = this.f81029e;
        if (jArr2 != null) {
            jArr2[i3] = m74431S(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m74420a(List list, FlexLine flexLine, int i3, int i4) {
        flexLine.f81019m = i4;
        this.f81025a.mo74381z(flexLine);
        flexLine.f81022p = i3;
        list.add(flexLine);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    private void m74421i(View view, int i3) {
        boolean z2;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z3 = true;
        if (measuredWidth >= flexItem.mo74395x()) {
            if (measuredWidth > flexItem.mo74393w()) {
                measuredWidth = flexItem.mo74393w();
            } else {
                z2 = false;
            }
            if (measuredHeight < flexItem.mo74387b2()) {
                measuredHeight = flexItem.mo74387b2();
            } else if (measuredHeight > flexItem.mo74388f2()) {
                measuredHeight = flexItem.mo74388f2();
            } else {
                z3 = z2;
            }
            if (z3) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                m74419Z(i3, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.f81025a.mo74372A(i3, view);
            }
        }
        measuredWidth = flexItem.mo74395x();
        z2 = true;
        if (measuredHeight < flexItem.mo74387b2()) {
            measuredHeight = flexItem.mo74387b2();
        } else if (measuredHeight > flexItem.mo74388f2()) {
            measuredHeight = flexItem.mo74388f2();
        } else {
            z3 = z2;
        }
        if (z3) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            m74419Z(i3, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.f81025a.mo74372A(i3, view);
        }
    }

    /* JADX INFO: renamed from: k */
    private List m74422k(List list, int i3, int i4) {
        int i5 = (i3 - i4) / 2;
        ArrayList arrayList = new ArrayList();
        FlexLine flexLine = new FlexLine();
        flexLine.f81013g = i5;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 == 0) {
                arrayList.add(flexLine);
            }
            arrayList.add((FlexLine) list.get(i6));
            if (i6 == list.size() - 1) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    private List m74423l(int i3) {
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            FlexItem flexItem = (FlexItem) this.f81025a.mo74375h(i4).getLayoutParams();
            Order order = new Order();
            order.f81033c = flexItem.getOrder();
            order.f81032b = i4;
            arrayList.add(order);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    private void m74424r(int i3) {
        boolean[] zArr = this.f81026b;
        if (zArr == null) {
            this.f81026b = new boolean[Math.max(i3, 10)];
        } else if (zArr.length < i3) {
            this.f81026b = new boolean[Math.max(zArr.length * 2, i3)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m74425v(CompoundButton compoundButton) {
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iMo74395x = flexItem.mo74395x();
        int iMo74387b2 = flexItem.mo74387b2();
        Drawable drawableM28653a = CompoundButtonCompat.m28653a(compoundButton);
        int minimumWidth = drawableM28653a == null ? 0 : drawableM28653a.getMinimumWidth();
        int minimumHeight = drawableM28653a != null ? drawableM28653a.getMinimumHeight() : 0;
        if (iMo74395x == -1) {
            iMo74395x = minimumWidth;
        }
        flexItem.setMinWidth(iMo74395x);
        if (iMo74387b2 == -1) {
            iMo74387b2 = minimumHeight;
        }
        flexItem.mo74389h1(iMo74387b2);
    }

    /* JADX INFO: renamed from: w */
    private void m74426w(int i3, int i4, FlexLine flexLine, int i5, int i6, boolean z2) {
        int i7;
        int i8;
        int iMax;
        double d3;
        int i9;
        double d4;
        float f3 = flexLine.f81016j;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i5 < (i7 = flexLine.f81011e)) {
            return;
        }
        float f5 = (i5 - i7) / f3;
        flexLine.f81011e = i6 + flexLine.f81012f;
        if (!z2) {
            flexLine.f81013g = Integer.MIN_VALUE;
        }
        int i10 = 0;
        boolean z3 = false;
        int i11 = 0;
        float f6 = 0.0f;
        while (i10 < flexLine.f81014h) {
            int i12 = flexLine.f81021o + i10;
            View viewMo74378m = this.f81025a.mo74378m(i12);
            if (viewMo74378m == null || viewMo74378m.getVisibility() == 8) {
                i8 = i7;
            } else {
                FlexItem flexItem = (FlexItem) viewMo74378m.getLayoutParams();
                int flexDirection = this.f81025a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i13 = i7;
                    int measuredWidth = viewMo74378m.getMeasuredWidth();
                    long[] jArr = this.f81029e;
                    if (jArr != null) {
                        measuredWidth = m74451y(jArr[i12]);
                    }
                    int measuredHeight = viewMo74378m.getMeasuredHeight();
                    long[] jArr2 = this.f81029e;
                    i8 = i13;
                    if (jArr2 != null) {
                        measuredHeight = m74450x(jArr2[i12]);
                    }
                    if (!this.f81026b[i12] && flexItem.mo74390j1() > 0.0f) {
                        float fMo74390j1 = measuredWidth + (flexItem.mo74390j1() * f5);
                        if (i10 == flexLine.f81014h - 1) {
                            fMo74390j1 += f6;
                            f6 = 0.0f;
                        }
                        int iRound = Math.round(fMo74390j1);
                        if (iRound > flexItem.mo74393w()) {
                            iRound = flexItem.mo74393w();
                            this.f81026b[i12] = true;
                            flexLine.f81016j -= flexItem.mo74390j1();
                            z3 = true;
                        } else {
                            f6 += fMo74390j1 - iRound;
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
                        int iM74427z = m74427z(i4, flexItem, flexLine.f81019m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo74378m.measure(iMakeMeasureSpec, iM74427z);
                        int measuredWidth2 = viewMo74378m.getMeasuredWidth();
                        int measuredHeight2 = viewMo74378m.getMeasuredHeight();
                        m74419Z(i12, iMakeMeasureSpec, iM74427z, viewMo74378m);
                        this.f81025a.mo74372A(i12, viewMo74378m);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i11, measuredHeight + flexItem.mo74385Z() + flexItem.mo74394w0() + this.f81025a.mo74377k(viewMo74378m));
                    flexLine.f81011e += measuredWidth + flexItem.mo74382O1() + flexItem.mo74386a2();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo74378m.getMeasuredHeight();
                    long[] jArr3 = this.f81029e;
                    if (jArr3 != null) {
                        measuredHeight3 = m74450x(jArr3[i12]);
                    }
                    int measuredWidth3 = viewMo74378m.getMeasuredWidth();
                    long[] jArr4 = this.f81029e;
                    if (jArr4 != null) {
                        measuredWidth3 = m74451y(jArr4[i12]);
                    }
                    if (this.f81026b[i12] || flexItem.mo74390j1() <= f4) {
                        i9 = i7;
                    } else {
                        float fMo74390j2 = measuredHeight3 + (flexItem.mo74390j1() * f5);
                        if (i10 == flexLine.f81014h - 1) {
                            fMo74390j2 += f6;
                            f6 = 0.0f;
                        }
                        int iRound2 = Math.round(fMo74390j2);
                        if (iRound2 > flexItem.mo74388f2()) {
                            iRound2 = flexItem.mo74388f2();
                            this.f81026b[i12] = true;
                            flexLine.f81016j -= flexItem.mo74390j1();
                            i9 = i7;
                            z3 = true;
                        } else {
                            f6 += fMo74390j2 - iRound2;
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
                        int iM74400A = m74400A(i3, flexItem, flexLine.f81019m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo74378m.measure(iM74400A, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo74378m.getMeasuredWidth();
                        int measuredHeight4 = viewMo74378m.getMeasuredHeight();
                        m74419Z(i12, iM74400A, iMakeMeasureSpec2, viewMo74378m);
                        this.f81025a.mo74372A(i12, viewMo74378m);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i11, measuredWidth3 + flexItem.mo74382O1() + flexItem.mo74386a2() + this.f81025a.mo74377k(viewMo74378m));
                    flexLine.f81011e += measuredHeight3 + flexItem.mo74385Z() + flexItem.mo74394w0();
                    i8 = i9;
                }
                flexLine.f81013g = Math.max(flexLine.f81013g, iMax);
                i11 = iMax;
            }
            i10++;
            i7 = i8;
            f4 = 0.0f;
        }
        int i14 = i7;
        if (!z3 || i14 == flexLine.f81011e) {
            return;
        }
        m74426w(i3, i4, flexLine, i5, i6, true);
    }

    /* JADX INFO: renamed from: z */
    private int m74427z(int i3, FlexItem flexItem, int i4) {
        FlexContainer flexContainer = this.f81025a;
        int iMo74376j = flexContainer.mo74376j(i3, flexContainer.getPaddingTop() + this.f81025a.getPaddingBottom() + flexItem.mo74385Z() + flexItem.mo74394w0() + i4, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iMo74376j);
        if (size > flexItem.mo74388f2()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.mo74388f2(), View.MeasureSpec.getMode(iMo74376j));
        }
        return size < flexItem.mo74387b2() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo74387b2(), View.MeasureSpec.getMode(iMo74376j)) : iMo74376j;
    }

    /* JADX INFO: renamed from: O */
    boolean m74428O(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f81025a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i3 = 0; i3 < flexItemCount; i3++) {
            View viewMo74375h = this.f81025a.mo74375h(i3);
            if (viewMo74375h != null && ((FlexItem) viewMo74375h.getLayoutParams()).getOrder() != sparseIntArray.get(i3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    void m74429Q(View view, FlexLine flexLine, int i3, int i4, int i5, int i6) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f81025a.getAlignItems();
        if (flexItem.mo74383U0() != -1) {
            alignItems = flexItem.mo74383U0();
        }
        int i7 = flexLine.f81013g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f81025a.getFlexWrap() == 2) {
                    view.layout(i3, (i4 - i7) + view.getMeasuredHeight() + flexItem.mo74385Z(), i5, (i6 - i7) + view.getMeasuredHeight() + flexItem.mo74385Z());
                    return;
                } else {
                    int i8 = i4 + i7;
                    view.layout(i3, (i8 - view.getMeasuredHeight()) - flexItem.mo74394w0(), i5, i8 - flexItem.mo74394w0());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i7 - view.getMeasuredHeight()) + flexItem.mo74385Z()) - flexItem.mo74394w0()) / 2;
                if (this.f81025a.getFlexWrap() != 2) {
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
                if (this.f81025a.getFlexWrap() != 2) {
                    int iMax = Math.max(flexLine.f81018l - view.getBaseline(), flexItem.mo74385Z());
                    view.layout(i3, i4 + iMax, i5, i6 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((flexLine.f81018l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo74394w0());
                    view.layout(i3, i4 - iMax2, i5, i6 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f81025a.getFlexWrap() != 2) {
            view.layout(i3, i4 + flexItem.mo74385Z(), i5, i6 + flexItem.mo74385Z());
        } else {
            view.layout(i3, i4 - flexItem.mo74394w0(), i5, i6 - flexItem.mo74394w0());
        }
    }

    /* JADX INFO: renamed from: R */
    void m74430R(View view, FlexLine flexLine, boolean z2, int i3, int i4, int i5, int i6) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f81025a.getAlignItems();
        if (flexItem.mo74383U0() != -1) {
            alignItems = flexItem.mo74383U0();
        }
        int i7 = flexLine.f81013g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z2) {
                    view.layout((i3 - i7) + view.getMeasuredWidth() + flexItem.mo74382O1(), i4, (i5 - i7) + view.getMeasuredWidth() + flexItem.mo74382O1(), i6);
                    return;
                } else {
                    view.layout(((i3 + i7) - view.getMeasuredWidth()) - flexItem.mo74386a2(), i4, ((i5 + i7) - view.getMeasuredWidth()) - flexItem.mo74386a2(), i6);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i7 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.m27761b(marginLayoutParams)) - MarginLayoutParamsCompat.m27760a(marginLayoutParams)) / 2;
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
            view.layout(i3 - flexItem.mo74386a2(), i4, i5 - flexItem.mo74386a2(), i6);
        } else {
            view.layout(i3 + flexItem.mo74382O1(), i4, i5 + flexItem.mo74382O1(), i6);
        }
    }

    /* JADX INFO: renamed from: S */
    long m74431S(int i3, int i4) {
        return (((long) i3) & 4294967295L) | (((long) i4) << 32);
    }

    /* JADX INFO: renamed from: X */
    void m74432X() {
        m74433Y(0);
    }

    /* JADX INFO: renamed from: Y */
    void m74433Y(int i3) {
        View viewMo74378m;
        if (i3 >= this.f81025a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f81025a.getFlexDirection();
        if (this.f81025a.getAlignItems() != 4) {
            for (FlexLine flexLine : this.f81025a.getFlexLinesInternal()) {
                for (Integer num : flexLine.f81020n) {
                    View viewMo74378m2 = this.f81025a.mo74378m(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m74418W(viewMo74378m2, flexLine.f81013g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m74417V(viewMo74378m2, flexLine.f81013g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f81027c;
        List flexLinesInternal = this.f81025a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i4 = iArr != null ? iArr[i3] : 0; i4 < size; i4++) {
            FlexLine flexLine2 = (FlexLine) flexLinesInternal.get(i4);
            int i5 = flexLine2.f81014h;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = flexLine2.f81021o + i6;
                if (i6 < this.f81025a.getFlexItemCount() && (viewMo74378m = this.f81025a.mo74378m(i7)) != null && viewMo74378m.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo74378m.getLayoutParams();
                    if (flexItem.mo74383U0() == -1 || flexItem.mo74383U0() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m74418W(viewMo74378m, flexLine2.f81013g, i7);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m74417V(viewMo74378m, flexLine2.f81013g, i7);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m74434b(FlexLinesResult flexLinesResult, int i3, int i4, int i5, int i6, int i7, List list) {
        int i8;
        int i9;
        List list2;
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
        boolean zMo74373D = this.f81025a.mo74373D();
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        List arrayList = list == null ? new ArrayList() : list;
        flexLinesResult.f81030a = arrayList;
        boolean z2 = i19 == -1;
        int iM74410K = m74410K(zMo74373D);
        int iM74408I = m74408I(zMo74373D);
        int iM74409J = m74409J(zMo74373D);
        int iM74407H = m74407H(zMo74373D);
        FlexLine flexLine = new FlexLine();
        int i20 = i6;
        flexLine.f81021o = i20;
        int i21 = iM74408I + iM74410K;
        flexLine.f81011e = i21;
        int flexItemCount = this.f81025a.getFlexItemCount();
        boolean z3 = z2;
        int i22 = 0;
        int iCombineMeasuredStates = 0;
        int i23 = 0;
        int i24 = Integer.MIN_VALUE;
        while (i20 < flexItemCount) {
            View viewMo74378m = this.f81025a.mo74378m(i20);
            if (viewMo74378m != null) {
                if (viewMo74378m.getVisibility() == 8) {
                    flexLine.f81015i++;
                    flexLine.f81014h++;
                    if (m74413N(i20, flexItemCount, flexLine)) {
                        m74420a(arrayList, flexLine, i20, i22);
                    }
                } else {
                    if (viewMo74378m instanceof CompoundButton) {
                        m74425v((CompoundButton) viewMo74378m);
                    }
                    FlexItem flexItem = (FlexItem) viewMo74378m.getLayoutParams();
                    int i25 = flexItemCount;
                    if (flexItem.mo74383U0() == 4) {
                        flexLine.f81020n.add(Integer.valueOf(i20));
                    }
                    int iM74406G = m74406G(flexItem, zMo74373D);
                    if (flexItem.mo74391k1() != -1.0f && mode == 1073741824) {
                        iM74406G = Math.round(size * flexItem.mo74391k1());
                    }
                    if (zMo74373D) {
                        int iMo74380r = this.f81025a.mo74380r(i3, i21 + m74404E(flexItem, true) + m74402C(flexItem, true), iM74406G);
                        int iMo74376j = this.f81025a.mo74376j(i18, iM74409J + iM74407H + m74403D(flexItem, true) + m74401B(flexItem, true) + i22, m74405F(flexItem, true));
                        viewMo74378m.measure(iMo74380r, iMo74376j);
                        m74419Z(i20, iMo74380r, iMo74376j, viewMo74378m);
                        i9 = iMo74380r;
                    } else {
                        int iMo74380r2 = this.f81025a.mo74380r(i18, iM74409J + iM74407H + m74403D(flexItem, false) + m74401B(flexItem, false) + i22, m74405F(flexItem, false));
                        int iMo74376j2 = this.f81025a.mo74376j(i3, m74404E(flexItem, false) + i21 + m74402C(flexItem, false), iM74406G);
                        viewMo74378m.measure(iMo74380r2, iMo74376j2);
                        m74419Z(i20, iMo74380r2, iMo74376j2, viewMo74378m);
                        i9 = iMo74376j2;
                    }
                    this.f81025a.mo74372A(i20, viewMo74378m);
                    m74421i(viewMo74378m, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo74378m.getMeasuredState());
                    int i26 = i22;
                    int i27 = i21;
                    FlexLine flexLine2 = flexLine;
                    int i28 = i20;
                    list2 = arrayList;
                    int i29 = i9;
                    if (m74414P(viewMo74378m, mode, size, flexLine.f81011e, m74402C(flexItem, zMo74373D) + m74412M(viewMo74378m, zMo74373D) + m74404E(flexItem, zMo74373D), flexItem, i28, i23, arrayList.size())) {
                        i20 = i28;
                        if (flexLine2.m74398c() > 0) {
                            m74420a(list2, flexLine2, i20 > 0 ? i20 - 1 : 0, i26);
                            i22 = flexLine2.f81013g + i26;
                        } else {
                            i22 = i26;
                        }
                        if (!zMo74373D) {
                            i10 = i4;
                            view = viewMo74378m;
                            i13 = -1;
                            if (flexItem.getWidth() == -1) {
                                FlexContainer flexContainer = this.f81025a;
                                view.measure(flexContainer.mo74380r(i10, flexContainer.getPaddingLeft() + this.f81025a.getPaddingRight() + flexItem.mo74382O1() + flexItem.mo74386a2() + i22, flexItem.getWidth()), i29);
                                m74421i(view, i20);
                            }
                        } else if (flexItem.getHeight() == -1) {
                            FlexContainer flexContainer2 = this.f81025a;
                            i10 = i4;
                            i13 = -1;
                            view = viewMo74378m;
                            view.measure(i29, flexContainer2.mo74376j(i10, flexContainer2.getPaddingTop() + this.f81025a.getPaddingBottom() + flexItem.mo74385Z() + flexItem.mo74394w0() + i22, flexItem.getHeight()));
                            m74421i(view, i20);
                        } else {
                            i10 = i4;
                            view = viewMo74378m;
                            i13 = -1;
                        }
                        flexLine = new FlexLine();
                        i12 = 1;
                        flexLine.f81014h = 1;
                        i11 = i27;
                        flexLine.f81011e = i11;
                        flexLine.f81021o = i20;
                        i14 = 0;
                        i15 = Integer.MIN_VALUE;
                    } else {
                        i10 = i4;
                        i20 = i28;
                        view = viewMo74378m;
                        flexLine = flexLine2;
                        i11 = i27;
                        i12 = 1;
                        i13 = -1;
                        flexLine.f81014h++;
                        i14 = i23 + 1;
                        i22 = i26;
                        i15 = i24;
                    }
                    flexLine.f81023q |= flexItem.mo74390j1() != 0.0f;
                    flexLine.f81024r |= flexItem.mo74384W0() != 0.0f;
                    int[] iArr = this.f81027c;
                    if (iArr != null) {
                        iArr[i20] = list2.size();
                    }
                    flexLine.f81011e += m74412M(view, zMo74373D) + m74404E(flexItem, zMo74373D) + m74402C(flexItem, zMo74373D);
                    flexLine.f81016j += flexItem.mo74390j1();
                    flexLine.f81017k += flexItem.mo74384W0();
                    this.f81025a.mo74374c(view, i20, i14, flexLine);
                    int iMax = Math.max(i15, m74411L(view, zMo74373D) + m74403D(flexItem, zMo74373D) + m74401B(flexItem, zMo74373D) + this.f81025a.mo74377k(view));
                    flexLine.f81013g = Math.max(flexLine.f81013g, iMax);
                    if (zMo74373D) {
                        if (this.f81025a.getFlexWrap() != 2) {
                            flexLine.f81018l = Math.max(flexLine.f81018l, view.getBaseline() + flexItem.mo74385Z());
                        } else {
                            flexLine.f81018l = Math.max(flexLine.f81018l, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.mo74394w0());
                        }
                    }
                    i16 = i25;
                    if (m74413N(i20, i16, flexLine)) {
                        m74420a(list2, flexLine, i20, i22);
                        i22 += flexLine.f81013g;
                    }
                    i17 = i7;
                    if (i17 != i13 && list2.size() > 0 && ((FlexLine) list2.get(list2.size() - i12)).f81022p >= i17 && i20 >= i17 && !z3) {
                        i22 = -flexLine.m74396a();
                        z3 = true;
                    }
                    if (i22 > i5 && z3) {
                        i8 = iCombineMeasuredStates;
                        flexLinesResult.f81031b = i8;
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
            } else if (m74413N(i20, flexItemCount, flexLine)) {
                m74420a(arrayList, flexLine, i20, i22);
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
        flexLinesResult.f81031b = i8;
    }

    /* JADX INFO: renamed from: c */
    void m74435c(FlexLinesResult flexLinesResult, int i3, int i4) {
        m74434b(flexLinesResult, i3, i4, Integer.MAX_VALUE, 0, -1, null);
    }

    /* JADX INFO: renamed from: d */
    void m74436d(FlexLinesResult flexLinesResult, int i3, int i4, int i5, int i6, List list) {
        m74434b(flexLinesResult, i3, i4, i5, i6, -1, list);
    }

    /* JADX INFO: renamed from: e */
    void m74437e(FlexLinesResult flexLinesResult, int i3, int i4, int i5, int i6, List list) {
        m74434b(flexLinesResult, i3, i4, i5, 0, i6, list);
    }

    /* JADX INFO: renamed from: f */
    void m74438f(FlexLinesResult flexLinesResult, int i3, int i4) {
        m74434b(flexLinesResult, i4, i3, Integer.MAX_VALUE, 0, -1, null);
    }

    /* JADX INFO: renamed from: g */
    void m74439g(FlexLinesResult flexLinesResult, int i3, int i4, int i5, int i6, List list) {
        m74434b(flexLinesResult, i4, i3, i5, i6, -1, list);
    }

    /* JADX INFO: renamed from: h */
    void m74440h(FlexLinesResult flexLinesResult, int i3, int i4, int i5, int i6, List list) {
        m74434b(flexLinesResult, i4, i3, i5, 0, i6, list);
    }

    /* JADX INFO: renamed from: j */
    void m74441j(List list, int i3) {
        int i4 = this.f81027c[i3];
        if (i4 == -1) {
            i4 = 0;
        }
        if (list.size() > i4) {
            list.subList(i4, list.size()).clear();
        }
        int[] iArr = this.f81027c;
        int length = iArr.length - 1;
        if (i3 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i3, length, -1);
        }
        long[] jArr = this.f81028d;
        int length2 = jArr.length - 1;
        if (i3 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i3, length2, 0L);
        }
    }

    /* JADX INFO: renamed from: m */
    int[] m74442m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f81025a.getFlexItemCount();
        return m74416U(flexItemCount, m74423l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    int[] m74443n(View view, int i3, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f81025a.getFlexItemCount();
        List listM74423l = m74423l(flexItemCount);
        Order order = new Order();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            order.f81033c = 1;
        } else {
            order.f81033c = ((FlexItem) layoutParams).getOrder();
        }
        if (i3 == -1 || i3 == flexItemCount || i3 >= this.f81025a.getFlexItemCount()) {
            order.f81032b = flexItemCount;
        } else {
            order.f81032b = i3;
            while (i3 < flexItemCount) {
                ((Order) listM74423l.get(i3)).f81032b++;
                i3++;
            }
        }
        listM74423l.add(order);
        return m74416U(flexItemCount + 1, listM74423l, sparseIntArray);
    }

    /* JADX INFO: renamed from: o */
    void m74444o(int i3, int i4, int i5) {
        int mode;
        int size;
        int flexDirection = this.f81025a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i4);
            int size2 = View.MeasureSpec.getSize(i4);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
        }
        List<FlexLine> flexLinesInternal = this.f81025a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f81025a.getSumOfCrossSize() + i5;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                ((FlexLine) flexLinesInternal.get(0)).f81013g = size - i5;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f81025a.getAlignContent();
                if (alignContent == 1) {
                    int i7 = size - sumOfCrossSize;
                    FlexLine flexLine = new FlexLine();
                    flexLine.f81013g = i7;
                    flexLinesInternal.add(0, flexLine);
                    return;
                }
                if (alignContent == 2) {
                    this.f81025a.setFlexLines(m74422k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i6 < size4) {
                        arrayList.add((FlexLine) flexLinesInternal.get(i6));
                        if (i6 != flexLinesInternal.size() - 1) {
                            FlexLine flexLine2 = new FlexLine();
                            if (i6 == flexLinesInternal.size() - 2) {
                                flexLine2.f81013g = Math.round(f3 + size3);
                                f3 = 0.0f;
                            } else {
                                flexLine2.f81013g = Math.round(size3);
                            }
                            int i8 = flexLine2.f81013g;
                            f3 += size3 - i8;
                            if (f3 > 1.0f) {
                                flexLine2.f81013g = i8 + 1;
                                f3 -= 1.0f;
                            } else if (f3 < -1.0f) {
                                flexLine2.f81013g = i8 - 1;
                                f3 += 1.0f;
                            }
                            arrayList.add(flexLine2);
                        }
                        i6++;
                    }
                    this.f81025a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f81025a.setFlexLines(m74422k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    FlexLine flexLine3 = new FlexLine();
                    flexLine3.f81013g = size5;
                    for (FlexLine flexLine4 : flexLinesInternal) {
                        arrayList2.add(flexLine3);
                        arrayList2.add(flexLine4);
                        arrayList2.add(flexLine3);
                    }
                    this.f81025a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f4 = 0.0f;
                    while (i6 < size7) {
                        FlexLine flexLine5 = (FlexLine) flexLinesInternal.get(i6);
                        float f5 = flexLine5.f81013g + size6;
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
                        flexLine5.f81013g = iRound;
                        i6++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    void m74445p(int i3, int i4) {
        m74446q(i3, i4, 0);
    }

    /* JADX INFO: renamed from: q */
    void m74446q(int i3, int i4, int i5) {
        int size;
        int paddingLeft;
        int paddingRight;
        m74424r(this.f81025a.getFlexItemCount());
        if (i5 >= this.f81025a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f81025a.getFlexDirection();
        int flexDirection2 = this.f81025a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i3);
            size = View.MeasureSpec.getSize(i3);
            int largestMainSize = this.f81025a.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f81025a.getPaddingLeft();
            paddingRight = this.f81025a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i4);
            size = View.MeasureSpec.getSize(i4);
            if (mode2 != 1073741824) {
                size = this.f81025a.getLargestMainSize();
            }
            paddingLeft = this.f81025a.getPaddingTop();
            paddingRight = this.f81025a.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int[] iArr = this.f81027c;
        List flexLinesInternal = this.f81025a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i7 = iArr != null ? iArr[i5] : 0; i7 < size2; i7++) {
            FlexLine flexLine = (FlexLine) flexLinesInternal.get(i7);
            int i8 = flexLine.f81011e;
            if (i8 < size && flexLine.f81023q) {
                m74426w(i3, i4, flexLine, size, i6, false);
            } else if (i8 > size && flexLine.f81024r) {
                m74415T(i3, i4, flexLine, size, i6, false);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    void m74447s(int i3) {
        int[] iArr = this.f81027c;
        if (iArr == null) {
            this.f81027c = new int[Math.max(i3, 10)];
        } else if (iArr.length < i3) {
            this.f81027c = Arrays.copyOf(this.f81027c, Math.max(iArr.length * 2, i3));
        }
    }

    /* JADX INFO: renamed from: t */
    void m74448t(int i3) {
        long[] jArr = this.f81028d;
        if (jArr == null) {
            this.f81028d = new long[Math.max(i3, 10)];
        } else if (jArr.length < i3) {
            this.f81028d = Arrays.copyOf(this.f81028d, Math.max(jArr.length * 2, i3));
        }
    }

    /* JADX INFO: renamed from: u */
    void m74449u(int i3) {
        long[] jArr = this.f81029e;
        if (jArr == null) {
            this.f81029e = new long[Math.max(i3, 10)];
        } else if (jArr.length < i3) {
            this.f81029e = Arrays.copyOf(this.f81029e, Math.max(jArr.length * 2, i3));
        }
    }

    /* JADX INFO: renamed from: x */
    int m74450x(long j3) {
        return (int) (j3 >> 32);
    }

    /* JADX INFO: renamed from: y */
    int m74451y(long j3) {
        return (int) j3;
    }
}

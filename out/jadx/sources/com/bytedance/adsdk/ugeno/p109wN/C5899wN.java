package com.bytedance.adsdk.ugeno.p109wN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.DSW.DSW;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.p103Sg.AbstractViewOnTouchListenerC5858Sg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C5899wN extends ViewGroup implements com.bytedance.adsdk.ugeno.p109wN.YFl {
    private int AlY;
    private Drawable DSW;

    /* JADX INFO: renamed from: EH */
    private AlY f63766EH;

    /* JADX INFO: renamed from: GA */
    private int[] f63767GA;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private int f63768Sg;
    private AlY.YFl Wwa;
    private int YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private int f63769eT;

    /* JADX INFO: renamed from: lG */
    private InterfaceC5887tN f63770lG;

    /* JADX INFO: renamed from: nc */
    private int f63771nc;
    private SparseIntArray pDU;
    private Drawable qsH;
    private List<C5897tN> rkt;

    /* JADX INFO: renamed from: tN */
    private int f63772tN;

    /* JADX INFO: renamed from: vc */
    private int f63773vc;

    /* JADX INFO: renamed from: wN */
    private int f63774wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.wN.wN$YFl */
    /* JADX INFO: loaded from: classes13.dex */
    public static class YFl extends ViewGroup.MarginLayoutParams implements InterfaceC5896Sg {
        public static final Parcelable.Creator<YFl> CREATOR = new Parcelable.Creator<YFl>() { // from class: com.bytedance.adsdk.ugeno.wN.wN.YFl.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YFl createFromParcel(Parcel parcel) {
                return new YFl(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
            public YFl[] newArray(int i3) {
                return new YFl[i3];
            }
        };
        private int AlY;
        private int DSW;
        private int NjR;

        /* JADX INFO: renamed from: Sg */
        private float f63775Sg;
        private int YFl;

        /* JADX INFO: renamed from: nc */
        private boolean f63776nc;
        private int qsH;

        /* JADX INFO: renamed from: tN */
        private float f63777tN;

        /* JADX INFO: renamed from: vc */
        private int f63778vc;

        /* JADX INFO: renamed from: wN */
        private float f63779wN;

        public YFl(int i3, int i4) {
            super(new ViewGroup.LayoutParams(i3, i4));
            this.YFl = 1;
            this.f63775Sg = 0.0f;
            this.f63777tN = 0.0f;
            this.AlY = -1;
            this.f63779wN = -1.0f;
            this.f63778vc = -1;
            this.DSW = -1;
            this.qsH = 16777215;
            this.NjR = 16777215;
        }

        protected YFl(Parcel parcel) {
            super(0, 0);
            this.YFl = 1;
            this.f63775Sg = 0.0f;
            this.f63777tN = 0.0f;
            this.AlY = -1;
            this.f63779wN = -1.0f;
            this.f63778vc = -1;
            this.DSW = -1;
            this.qsH = 16777215;
            this.NjR = 16777215;
            this.YFl = parcel.readInt();
            this.f63775Sg = parcel.readFloat();
            this.f63777tN = parcel.readFloat();
            this.AlY = parcel.readInt();
            this.f63779wN = parcel.readFloat();
            this.f63778vc = parcel.readInt();
            this.DSW = parcel.readInt();
            this.qsH = parcel.readInt();
            this.NjR = parcel.readInt();
            this.f63776nc = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        public YFl(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.YFl = 1;
            this.f63775Sg = 0.0f;
            this.f63777tN = 0.0f;
            this.AlY = -1;
            this.f63779wN = -1.0f;
            this.f63778vc = -1;
            this.DSW = -1;
            this.qsH = 16777215;
            this.NjR = 16777215;
        }

        public YFl(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.YFl = 1;
            this.f63775Sg = 0.0f;
            this.f63777tN = 0.0f;
            this.AlY = -1;
            this.f63779wN = -1.0f;
            this.f63778vc = -1;
            this.DSW = -1;
            this.qsH = 16777215;
            this.NjR = 16777215;
        }

        public YFl(YFl yFl) {
            super((ViewGroup.MarginLayoutParams) yFl);
            this.YFl = 1;
            this.f63775Sg = 0.0f;
            this.f63777tN = 0.0f;
            this.AlY = -1;
            this.f63779wN = -1.0f;
            this.f63778vc = -1;
            this.DSW = -1;
            this.qsH = 16777215;
            this.NjR = 16777215;
            this.YFl = yFl.YFl;
            this.f63775Sg = yFl.f63775Sg;
            this.f63777tN = yFl.f63777tN;
            this.AlY = yFl.AlY;
            this.f63779wN = yFl.f63779wN;
            this.f63778vc = yFl.f63778vc;
            this.DSW = yFl.DSW;
            this.qsH = yFl.qsH;
            this.NjR = yFl.NjR;
            this.f63776nc = yFl.f63776nc;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public float AlY() {
            return this.f63775Sg;
        }

        public void AlY(int i3) {
            this.AlY = i3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int DSW() {
            return this.f63778vc;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: EH */
        public int mo56657EH() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: GA */
        public int mo56658GA() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int NjR() {
            return this.qsH;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: Sg */
        public int mo56659Sg() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        /* JADX INFO: renamed from: Sg */
        public void m56685Sg(float f3) {
            this.f63777tN = f3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: Sg */
        public void mo56660Sg(int i3) {
            this.DSW = i3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int YFl() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        public void YFl(float f3) {
            this.f63775Sg = f3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public void YFl(int i3) {
            this.f63778vc = i3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public float YoT() {
            return this.f63779wN;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: eT */
        public boolean mo56661eT() {
            return this.f63776nc;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: nc */
        public int mo56662nc() {
            return this.NjR;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int pDU() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int qsH() {
            return this.DSW;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        public int rkt() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: tN */
        public int mo56663tN() {
            return this.YFl;
        }

        /* JADX INFO: renamed from: tN */
        public void m56686tN(float f3) {
            this.f63779wN = f3;
        }

        /* JADX INFO: renamed from: tN */
        public void m56687tN(int i3) {
            this.YFl = i3;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: vc */
        public int mo56664vc() {
            return this.AlY;
        }

        @Override // com.bytedance.adsdk.ugeno.p109wN.InterfaceC5896Sg
        /* JADX INFO: renamed from: wN */
        public float mo56665wN() {
            return this.f63777tN;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.YFl);
            parcel.writeFloat(this.f63775Sg);
            parcel.writeFloat(this.f63777tN);
            parcel.writeInt(this.AlY);
            parcel.writeFloat(this.f63779wN);
            parcel.writeInt(this.f63778vc);
            parcel.writeInt(this.DSW);
            parcel.writeInt(this.qsH);
            parcel.writeInt(this.NjR);
            parcel.writeByte(this.f63776nc ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public C5899wN(Context context) {
        super(context, null);
        this.f63773vc = -1;
        this.f63766EH = new AlY(this);
        this.rkt = new ArrayList();
        this.Wwa = new AlY.YFl();
    }

    private boolean AlY(int i3) {
        if (i3 >= 0 && i3 < this.rkt.size()) {
            if (m56682wN(i3)) {
                if (YFl()) {
                    return (this.NjR & 1) != 0;
                }
                return (this.f63771nc & 1) != 0;
            }
            if (YFl()) {
                return (this.NjR & 2) != 0;
            }
            if ((this.f63771nc & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean AlY(int i3, int i4) {
        if (m56683wN(i3, i4)) {
            if (YFl()) {
                return (this.f63771nc & 1) != 0;
            }
            return (this.NjR & 1) != 0;
        }
        if (YFl()) {
            return (this.f63771nc & 2) != 0;
        }
        return (this.NjR & 2) != 0;
    }

    /* JADX INFO: renamed from: Sg */
    private void m56676Sg() {
        if (this.DSW == null && this.qsH == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56677Sg(int i3, int i4) {
        this.rkt.clear();
        this.Wwa.YFl();
        this.f63766EH.YFl(this.Wwa, i3, i4);
        this.rkt = this.Wwa.YFl;
        this.f63766EH.YFl(i3, i4);
        if (this.AlY == 3) {
            for (C5897tN c5897tN : this.rkt) {
                int iMax = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < c5897tN.qsH; i5++) {
                    View viewM56684tN = m56684tN(c5897tN.f63750EH + i5);
                    if (viewM56684tN != null && viewM56684tN.getVisibility() != 8) {
                        YFl yFl = (YFl) viewM56684tN.getLayoutParams();
                        iMax = this.f63768Sg != 2 ? Math.max(iMax, viewM56684tN.getMeasuredHeight() + Math.max(c5897tN.YoT - viewM56684tN.getBaseline(), ((ViewGroup.MarginLayoutParams) yFl).topMargin) + ((ViewGroup.MarginLayoutParams) yFl).bottomMargin) : Math.max(iMax, viewM56684tN.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) yFl).topMargin + Math.max((c5897tN.YoT - viewM56684tN.getMeasuredHeight()) + viewM56684tN.getBaseline(), ((ViewGroup.MarginLayoutParams) yFl).bottomMargin));
                    }
                }
                c5897tN.DSW = iMax;
            }
        }
        this.f63766EH.m56654Sg(i3, i4, getPaddingTop() + getPaddingBottom());
        this.f63766EH.YFl();
        YFl(this.YFl, i3, i4, this.Wwa.f63749Sg);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56678Sg(Canvas canvas, int i3, int i4, int i5) {
        Drawable drawable = this.DSW;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i3, i4, i5 + i3, this.f63769eT + i4);
        this.DSW.draw(canvas);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56679Sg(Canvas canvas, boolean z2, boolean z3) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.rkt.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5897tN c5897tN = this.rkt.get(i3);
            for (int i4 = 0; i4 < c5897tN.qsH; i4++) {
                int i5 = c5897tN.f63750EH + i4;
                View viewM56684tN = m56684tN(i5);
                if (viewM56684tN != null && viewM56684tN.getVisibility() != 8) {
                    YFl yFl = (YFl) viewM56684tN.getLayoutParams();
                    if (AlY(i5, i4)) {
                        m56678Sg(canvas, c5897tN.YFl, z3 ? viewM56684tN.getBottom() + ((ViewGroup.MarginLayoutParams) yFl).bottomMargin : (viewM56684tN.getTop() - ((ViewGroup.MarginLayoutParams) yFl).topMargin) - this.f63769eT, c5897tN.DSW);
                    }
                    if (i4 == c5897tN.qsH - 1 && (this.NjR & 4) > 0) {
                        m56678Sg(canvas, c5897tN.YFl, z3 ? (viewM56684tN.getTop() - ((ViewGroup.MarginLayoutParams) yFl).topMargin) - this.f63769eT : viewM56684tN.getBottom() + ((ViewGroup.MarginLayoutParams) yFl).bottomMargin, c5897tN.DSW);
                    }
                }
            }
            if (AlY(i3)) {
                YFl(canvas, z2 ? c5897tN.f63756tN : c5897tN.YFl - this.YoT, paddingTop, iMax);
            }
            if (m56681vc(i3) && (this.f63771nc & 4) > 0) {
                YFl(canvas, z2 ? c5897tN.YFl - this.YoT : c5897tN.f63756tN, paddingTop, iMax);
            }
        }
    }

    private void YFl(int i3, int i4) {
        if (this.pDU == null) {
            this.pDU = new SparseIntArray(getChildCount());
        }
        if (this.f63766EH.m56656Sg(this.pDU)) {
            this.f63767GA = this.f63766EH.YFl(this.pDU);
        }
        int i5 = this.YFl;
        if (i5 == 0 || i5 == 1) {
            m56677Sg(i3, i4);
        } else if (i5 == 2 || i5 == 3) {
            m56680tN(i3, i4);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.YFl);
        }
    }

    private void YFl(int i3, int i4, int i5, int i6) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (i3 == 0 || i3 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i3 != 2 && i3 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i3)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i6 = View.combineMeasuredStates(i6, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i4, i6);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i4, i6);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
            }
            if (size < largestMainSize) {
                i6 = View.combineMeasuredStates(i6, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i4, i6);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i6 = View.combineMeasuredStates(i6, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i5, i6);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i5, i6);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
            }
            if (size2 < sumOfCrossSize) {
                i6 = View.combineMeasuredStates(i6, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i5, i6);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void YFl(Canvas canvas, int i3, int i4, int i5) {
        Drawable drawable = this.qsH;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i3, i4, this.YoT + i3, i5 + i4);
        this.qsH.draw(canvas);
    }

    private void YFl(Canvas canvas, boolean z2, boolean z3) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.rkt.size();
        for (int i3 = 0; i3 < size; i3++) {
            C5897tN c5897tN = this.rkt.get(i3);
            for (int i4 = 0; i4 < c5897tN.qsH; i4++) {
                int i5 = c5897tN.f63750EH + i4;
                View viewM56684tN = m56684tN(i5);
                if (viewM56684tN != null && viewM56684tN.getVisibility() != 8) {
                    YFl yFl = (YFl) viewM56684tN.getLayoutParams();
                    if (AlY(i5, i4)) {
                        YFl(canvas, z2 ? viewM56684tN.getRight() + ((ViewGroup.MarginLayoutParams) yFl).rightMargin : (viewM56684tN.getLeft() - ((ViewGroup.MarginLayoutParams) yFl).leftMargin) - this.YoT, c5897tN.f63752Sg, c5897tN.DSW);
                    }
                    if (i4 == c5897tN.qsH - 1 && (this.f63771nc & 4) > 0) {
                        YFl(canvas, z2 ? (viewM56684tN.getLeft() - ((ViewGroup.MarginLayoutParams) yFl).leftMargin) - this.YoT : viewM56684tN.getRight() + ((ViewGroup.MarginLayoutParams) yFl).rightMargin, c5897tN.f63752Sg, c5897tN.DSW);
                    }
                }
            }
            if (AlY(i3)) {
                m56678Sg(canvas, paddingLeft, z3 ? c5897tN.AlY : c5897tN.f63752Sg - this.f63769eT, iMax);
            }
            if (m56681vc(i3) && (this.NjR & 4) > 0) {
                m56678Sg(canvas, paddingLeft, z3 ? c5897tN.f63752Sg - this.f63769eT : c5897tN.AlY, iMax);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ff  */
    private void YFl(boolean z2, int i3, int i4, int i5, int i6) {
        float measuredWidth;
        float f3;
        float f4;
        int i7;
        View viewM56684tN;
        int i8;
        int i9;
        float f5;
        int i10;
        YFl yFl;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i11 = i5 - i3;
        int paddingBottom = (i6 - i4) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.rkt.size();
        int i12 = 0;
        while (i12 < size) {
            C5897tN c5897tN = this.rkt.get(i12);
            if (AlY(i12)) {
                int i13 = this.f63769eT;
                paddingBottom -= i13;
                paddingTop += i13;
            }
            int i14 = this.f63772tN;
            int i15 = 1;
            if (i14 == 0) {
                measuredWidth = paddingLeft;
                f3 = i11 - paddingRight;
            } else if (i14 != 1) {
                if (i14 == 2) {
                    int i16 = c5897tN.f63758wN;
                    measuredWidth = paddingLeft + ((i11 - i16) / 2.0f);
                    f3 = (i11 - paddingRight) - ((i11 - i16) / 2.0f);
                } else if (i14 == 3) {
                    measuredWidth = paddingLeft;
                    int iM56668Sg = c5897tN.m56668Sg();
                    f4 = (i11 - c5897tN.f63758wN) / (iM56668Sg != 1 ? iM56668Sg - 1 : 1.0f);
                    f3 = i11 - paddingRight;
                } else if (i14 == 4) {
                    int iM56668Sg2 = c5897tN.m56668Sg();
                    f4 = iM56668Sg2 != 0 ? (i11 - c5897tN.f63758wN) / iM56668Sg2 : 0.0f;
                    float f6 = f4 / 2.0f;
                    measuredWidth = paddingLeft + f6;
                    f3 = (i11 - paddingRight) - f6;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f63772tN);
                    }
                    int iM56668Sg3 = c5897tN.m56668Sg();
                    f4 = iM56668Sg3 != 0 ? (i11 - c5897tN.f63758wN) / (iM56668Sg3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f4;
                    f3 = (i11 - paddingRight) - f4;
                }
                float fMax = Math.max(f4, 0.0f);
                i7 = 0;
                while (i7 < c5897tN.qsH) {
                    int i17 = c5897tN.f63750EH + i7;
                    viewM56684tN = m56684tN(i17);
                    if (viewM56684tN != null || viewM56684tN.getVisibility() == 8) {
                        i8 = paddingLeft;
                        i9 = i7;
                    } else {
                        YFl yFl2 = (YFl) viewM56684tN.getLayoutParams();
                        float f7 = measuredWidth + ((ViewGroup.MarginLayoutParams) yFl2).leftMargin;
                        float f8 = f3 - ((ViewGroup.MarginLayoutParams) yFl2).rightMargin;
                        if (AlY(i17, i7)) {
                            int i18 = this.YoT;
                            float f9 = i18;
                            f7 += f9;
                            i10 = i18;
                            f5 = f8 - f9;
                        } else {
                            f5 = f8;
                            i10 = 0;
                        }
                        int i19 = (i7 != c5897tN.qsH - i15 || (this.f63771nc & 4) <= 0) ? 0 : this.YoT;
                        if (this.f63768Sg != 2) {
                            i8 = paddingLeft;
                            i9 = i7;
                            yFl = yFl2;
                            if (z2) {
                                this.f63766EH.YFl(viewM56684tN, c5897tN, Math.round(f5) - viewM56684tN.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewM56684tN.getMeasuredHeight());
                            } else {
                                this.f63766EH.YFl(viewM56684tN, c5897tN, Math.round(f7), paddingTop, Math.round(f7) + viewM56684tN.getMeasuredWidth(), paddingTop + viewM56684tN.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i9 = i7;
                            i8 = paddingLeft;
                            yFl = yFl2;
                            this.f63766EH.YFl(viewM56684tN, c5897tN, Math.round(f5) - viewM56684tN.getMeasuredWidth(), paddingBottom - viewM56684tN.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i8 = paddingLeft;
                            i9 = i7;
                            yFl = yFl2;
                            this.f63766EH.YFl(viewM56684tN, c5897tN, Math.round(f7), paddingBottom - viewM56684tN.getMeasuredHeight(), Math.round(f7) + viewM56684tN.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f7 + viewM56684tN.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) yFl).rightMargin;
                        float measuredWidth2 = f5 - ((viewM56684tN.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) yFl).leftMargin);
                        if (z2) {
                            c5897tN.YFl(viewM56684tN, i19, 0, i10, 0);
                        } else {
                            c5897tN.YFl(viewM56684tN, i10, 0, i19, 0);
                        }
                        f3 = measuredWidth2;
                    }
                    i7 = i9 + 1;
                    paddingLeft = i8;
                    i15 = 1;
                }
                int i20 = paddingLeft;
                int i21 = c5897tN.DSW;
                paddingTop += i21;
                paddingBottom -= i21;
                i12++;
                paddingLeft = i20;
            } else {
                int i22 = c5897tN.f63758wN;
                f3 = i22 - paddingLeft;
                measuredWidth = (i11 - i22) + paddingRight;
            }
            f4 = 0.0f;
            float fMax2 = Math.max(f4, 0.0f);
            i7 = 0;
            while (i7 < c5897tN.qsH) {
                int i110 = c5897tN.f63750EH + i7;
                viewM56684tN = m56684tN(i110);
                if (viewM56684tN != null) {
                    i8 = paddingLeft;
                    i9 = i7;
                } else {
                    i8 = paddingLeft;
                    i9 = i7;
                }
                i7 = i9 + 1;
                paddingLeft = i8;
                i15 = 1;
            }
            int i23 = paddingLeft;
            int i24 = c5897tN.DSW;
            paddingTop += i24;
            paddingBottom -= i24;
            i12++;
            paddingLeft = i23;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fb  */
    private void YFl(boolean z2, boolean z3, int i3, int i4, int i5, int i6) {
        float f3;
        int i7;
        float f4;
        float f5;
        int i8;
        View viewM56684tN;
        int i9;
        float f6;
        float f7;
        int i10;
        YFl yFl;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i11 = i6 - i4;
        int i12 = (i5 - i3) - paddingRight;
        int size = this.rkt.size();
        for (int i13 = 0; i13 < size; i13++) {
            C5897tN c5897tN = this.rkt.get(i13);
            if (AlY(i13)) {
                int i14 = this.YoT;
                paddingLeft += i14;
                i12 -= i14;
            }
            int i15 = this.f63772tN;
            if (i15 != 0) {
                if (i15 == 1) {
                    int i16 = c5897tN.f63758wN;
                    f3 = (i11 - i16) + paddingBottom;
                    i7 = i16 - paddingTop;
                } else if (i15 == 2) {
                    int i17 = c5897tN.f63758wN;
                    f4 = (i11 - paddingBottom) - ((i11 - i17) / 2.0f);
                    f3 = paddingTop + ((i11 - i17) / 2.0f);
                    f5 = 0.0f;
                } else if (i15 == 3) {
                    f3 = paddingTop;
                    int iM56668Sg = c5897tN.m56668Sg();
                    f5 = (i11 - c5897tN.f63758wN) / (iM56668Sg != 1 ? iM56668Sg - 1 : 1.0f);
                    f4 = i11 - paddingBottom;
                } else if (i15 == 4) {
                    int iM56668Sg2 = c5897tN.m56668Sg();
                    f5 = iM56668Sg2 != 0 ? (i11 - c5897tN.f63758wN) / iM56668Sg2 : 0.0f;
                    float f8 = f5 / 2.0f;
                    f3 = paddingTop + f8;
                    f4 = (i11 - paddingBottom) - f8;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f63772tN);
                    }
                    int iM56668Sg3 = c5897tN.m56668Sg();
                    f5 = iM56668Sg3 != 0 ? (i11 - c5897tN.f63758wN) / (iM56668Sg3 + 1) : 0.0f;
                    f3 = paddingTop + f5;
                    f4 = (i11 - paddingBottom) - f5;
                }
                float fMax = Math.max(f5, 0.0f);
                i8 = 0;
                while (i8 < c5897tN.qsH) {
                    int i18 = c5897tN.f63750EH + i8;
                    viewM56684tN = m56684tN(i18);
                    if (viewM56684tN != null || viewM56684tN.getVisibility() == 8) {
                        i9 = i8;
                    } else {
                        YFl yFl2 = (YFl) viewM56684tN.getLayoutParams();
                        float f9 = f3 + ((ViewGroup.MarginLayoutParams) yFl2).topMargin;
                        float f10 = f4 - ((ViewGroup.MarginLayoutParams) yFl2).bottomMargin;
                        if (AlY(i18, i8)) {
                            int i19 = this.f63769eT;
                            float f11 = i19;
                            f6 = f9 + f11;
                            i10 = i19;
                            f7 = f10 - f11;
                        } else {
                            f6 = f9;
                            f7 = f10;
                            i10 = 0;
                        }
                        int i20 = (i8 != c5897tN.qsH - 1 || (this.NjR & 4) <= 0) ? 0 : this.f63769eT;
                        if (!z2) {
                            i9 = i8;
                            yFl = yFl2;
                            if (z3) {
                                this.f63766EH.YFl(viewM56684tN, c5897tN, false, paddingLeft, Math.round(f7) - viewM56684tN.getMeasuredHeight(), paddingLeft + viewM56684tN.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.f63766EH.YFl(viewM56684tN, c5897tN, false, paddingLeft, Math.round(f6), paddingLeft + viewM56684tN.getMeasuredWidth(), Math.round(f6) + viewM56684tN.getMeasuredHeight());
                            }
                        } else if (z3) {
                            i9 = i8;
                            yFl = yFl2;
                            this.f63766EH.YFl(viewM56684tN, c5897tN, true, i12 - viewM56684tN.getMeasuredWidth(), Math.round(f7) - viewM56684tN.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i9 = i8;
                            yFl = yFl2;
                            this.f63766EH.YFl(viewM56684tN, c5897tN, true, i12 - viewM56684tN.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewM56684tN.getMeasuredHeight());
                        }
                        YFl yFl3 = yFl;
                        float measuredHeight = f6 + viewM56684tN.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) yFl3).bottomMargin;
                        float measuredHeight2 = f7 - ((viewM56684tN.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) yFl3).topMargin);
                        if (z3) {
                            c5897tN.YFl(viewM56684tN, 0, i20, 0, i10);
                        } else {
                            c5897tN.YFl(viewM56684tN, 0, i10, 0, i20);
                        }
                        f3 = measuredHeight;
                        f4 = measuredHeight2;
                    }
                    i8 = i9 + 1;
                }
                int i21 = c5897tN.DSW;
                paddingLeft += i21;
                i12 -= i21;
            } else {
                f3 = paddingTop;
                i7 = i11 - paddingBottom;
            }
            f4 = i7;
            f5 = 0.0f;
            float fMax2 = Math.max(f5, 0.0f);
            i8 = 0;
            while (i8 < c5897tN.qsH) {
                int i110 = c5897tN.f63750EH + i8;
                viewM56684tN = m56684tN(i110);
                if (viewM56684tN != null) {
                    i9 = i8;
                } else {
                    i9 = i8;
                }
                i8 = i9 + 1;
            }
            int i22 = c5897tN.DSW;
            paddingLeft += i22;
            i12 -= i22;
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m56680tN(int i3, int i4) {
        this.rkt.clear();
        this.Wwa.YFl();
        this.f63766EH.m56655Sg(this.Wwa, i3, i4);
        this.rkt = this.Wwa.YFl;
        this.f63766EH.YFl(i3, i4);
        this.f63766EH.m56654Sg(i3, i4, getPaddingLeft() + getPaddingRight());
        this.f63766EH.YFl();
        YFl(this.YFl, i3, i4, this.Wwa.f63749Sg);
    }

    /* JADX INFO: renamed from: vc */
    private boolean m56681vc(int i3) {
        if (i3 >= 0 && i3 < this.rkt.size()) {
            for (int i4 = i3 + 1; i4 < this.rkt.size(); i4++) {
                if (this.rkt.get(i4).m56668Sg() > 0) {
                    return false;
                }
            }
            if (YFl()) {
                return (this.NjR & 4) != 0;
            }
            if ((this.f63771nc & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: wN */
    private boolean m56682wN(int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.rkt.get(i4).m56668Sg() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: wN */
    private boolean m56683wN(int i3, int i4) {
        for (int i5 = 1; i5 <= i4; i5++) {
            View viewM56684tN = m56684tN(i3 - i5);
            if (viewM56684tN != null && viewM56684tN.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    /* JADX INFO: renamed from: Sg */
    public int mo56666Sg(int i3, int i4, int i5) {
        return ViewGroup.getChildMeasureSpec(i3, i4, i5);
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    /* JADX INFO: renamed from: Sg */
    public View mo56667Sg(int i3) {
        return m56684tN(i3);
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int YFl(int i3, int i4, int i5) {
        return ViewGroup.getChildMeasureSpec(i3, i4, i5);
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int YFl(View view) {
        return 0;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int YFl(View view, int i3, int i4) {
        int i5;
        int i6;
        if (YFl()) {
            i5 = AlY(i3, i4) ? this.YoT : 0;
            if ((this.f63771nc & 4) <= 0) {
                return i5;
            }
            i6 = this.YoT;
        } else {
            i5 = AlY(i3, i4) ? this.f63769eT : 0;
            if ((this.NjR & 4) <= 0) {
                return i5;
            }
            i6 = this.f63769eT;
        }
        return i5 + i6;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public View YFl(int i3) {
        return getChildAt(i3);
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public void YFl(View view, int i3, int i4, C5897tN c5897tN) {
        if (AlY(i3, i4)) {
            if (YFl()) {
                int i5 = c5897tN.f63758wN;
                int i6 = this.YoT;
                c5897tN.f63758wN = i5 + i6;
                c5897tN.f63757vc += i6;
                return;
            }
            int i7 = c5897tN.f63758wN;
            int i8 = this.f63769eT;
            c5897tN.f63758wN = i7 + i8;
            c5897tN.f63757vc += i8;
        }
    }

    public void YFl(AbstractViewOnTouchListenerC5858Sg abstractViewOnTouchListenerC5858Sg) {
        this.f63770lG = abstractViewOnTouchListenerC5858Sg;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public void YFl(C5897tN c5897tN) {
        if (YFl()) {
            if ((this.f63771nc & 4) > 0) {
                int i3 = c5897tN.f63758wN;
                int i4 = this.YoT;
                c5897tN.f63758wN = i3 + i4;
                c5897tN.f63757vc += i4;
                return;
            }
            return;
        }
        if ((this.NjR & 4) > 0) {
            int i5 = c5897tN.f63758wN;
            int i6 = this.f63769eT;
            c5897tN.f63758wN = i5 + i6;
            c5897tN.f63757vc += i6;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public boolean YFl() {
        int i3 = this.YFl;
        return i3 == 0 || i3 == 1;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.pDU == null) {
            this.pDU = new SparseIntArray(getChildCount());
        }
        this.f63767GA = this.f63766EH.YFl(view, i3, layoutParams, this.pDU);
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof YFl;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof YFl) {
            return new YFl((YFl) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new YFl((ViewGroup.MarginLayoutParams) layoutParams) : new YFl(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getAlignContent() {
        return this.f63774wN;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getAlignItems() {
        return this.AlY;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.DSW;
    }

    public Drawable getDividerDrawableVertical() {
        return this.qsH;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getFlexDirection() {
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C5897tN> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.rkt.size());
        for (C5897tN c5897tN : this.rkt) {
            if (c5897tN.m56668Sg() != 0) {
                arrayList.add(c5897tN);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public List<C5897tN> getFlexLinesInternal() {
        return this.rkt;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getFlexWrap() {
        return this.f63768Sg;
    }

    public int getJustifyContent() {
        return this.f63772tN;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getLargestMainSize() {
        Iterator<C5897tN> it = this.rkt.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f63758wN);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getMaxLine() {
        return this.f63773vc;
    }

    public int getShowDividerHorizontal() {
        return this.NjR;
    }

    public int getShowDividerVertical() {
        return this.f63771nc;
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public int getSumOfCrossSize() {
        int size = this.rkt.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C5897tN c5897tN = this.rkt.get(i4);
            if (AlY(i4)) {
                i3 += YFl() ? this.f63769eT : this.YoT;
            }
            if (m56681vc(i4)) {
                i3 += YFl() ? this.f63769eT : this.YoT;
            }
            i3 += c5897tN.DSW;
        }
        return i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63770lG;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.f63770lG;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.qsH == null && this.DSW == null) {
            return;
        }
        if (this.NjR == 0 && this.f63771nc == 0) {
            return;
        }
        int iYFl = DSW.YFl(this);
        int i3 = this.YFl;
        if (i3 == 0) {
            YFl(canvas, iYFl == 1, this.f63768Sg == 2);
            return;
        }
        if (i3 == 1) {
            YFl(canvas, iYFl != 1, this.f63768Sg == 2);
            return;
        }
        if (i3 == 2) {
            boolean z2 = iYFl == 1;
            if (this.f63768Sg == 2) {
                z2 = !z2;
            }
            m56679Sg(canvas, z2, false);
            return;
        }
        if (i3 != 3) {
            return;
        }
        boolean z3 = iYFl == 1;
        if (this.f63768Sg == 2) {
            z3 = !z3;
        }
        m56679Sg(canvas, z3, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        boolean z3;
        InterfaceC5887tN interfaceC5887tN = this.f63770lG;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56544vc();
        }
        int iYFl = DSW.YFl(this);
        int i7 = this.YFl;
        if (i7 == 0) {
            YFl(iYFl == 1, i3, i4, i5, i6);
        } else if (i7 == 1) {
            YFl(iYFl != 1, i3, i4, i5, i6);
        } else if (i7 == 2) {
            z3 = iYFl == 1;
            YFl(this.f63768Sg == 2 ? !z3 : z3, false, i3, i4, i5, i6);
        } else {
            if (i7 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.YFl);
            }
            z3 = iYFl == 1;
            YFl(this.f63768Sg == 2 ? !z3 : z3, true, i3, i4, i5, i6);
        }
        InterfaceC5887tN interfaceC5887tN2 = this.f63770lG;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.YFl(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.f63770lG;
        if (interfaceC5887tN != null) {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            YFl(iArrYFl[0], iArrYFl[1]);
        } else {
            YFl(i3, i4);
        }
        InterfaceC5887tN interfaceC5887tN2 = this.f63770lG;
        if (interfaceC5887tN2 != null) {
            interfaceC5887tN2.mo56545wN();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.f63770lG;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    public void setAlignContent(int i3) {
        if (this.f63774wN != i3) {
            this.f63774wN = i3;
            requestLayout();
        }
    }

    public void setAlignItems(int i3) {
        if (this.AlY != i3) {
            this.AlY = i3;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.DSW) {
            return;
        }
        this.DSW = drawable;
        if (drawable != null) {
            this.f63769eT = drawable.getIntrinsicHeight();
        } else {
            this.f63769eT = 0;
        }
        m56676Sg();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.qsH) {
            return;
        }
        this.qsH = drawable;
        if (drawable != null) {
            this.YoT = drawable.getIntrinsicWidth();
        } else {
            this.YoT = 0;
        }
        m56676Sg();
        requestLayout();
    }

    public void setFlexDirection(int i3) {
        if (this.YFl != i3) {
            this.YFl = i3;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.p109wN.YFl
    public void setFlexLines(List<C5897tN> list) {
        this.rkt = list;
    }

    public void setFlexWrap(int i3) {
        if (this.f63768Sg != i3) {
            this.f63768Sg = i3;
            requestLayout();
        }
    }

    public void setJustifyContent(int i3) {
        if (this.f63772tN != i3) {
            this.f63772tN = i3;
            requestLayout();
        }
    }

    public void setMaxLine(int i3) {
        if (this.f63773vc != i3) {
            this.f63773vc = i3;
            requestLayout();
        }
    }

    public void setShowDivider(int i3) {
        setShowDividerVertical(i3);
        setShowDividerHorizontal(i3);
    }

    public void setShowDividerHorizontal(int i3) {
        if (i3 != this.NjR) {
            this.NjR = i3;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i3) {
        if (i3 != this.f63771nc) {
            this.f63771nc = i3;
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: tN */
    public View m56684tN(int i3) {
        if (i3 < 0) {
            return null;
        }
        int[] iArr = this.f63767GA;
        if (i3 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i3]);
    }
}

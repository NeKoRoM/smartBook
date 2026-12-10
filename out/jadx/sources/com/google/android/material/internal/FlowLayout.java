package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: b */
    private int f83657b;

    /* JADX INFO: renamed from: c */
    private int f83658c;

    /* JADX INFO: renamed from: d */
    private boolean f83659d;

    /* JADX INFO: renamed from: f */
    private int f83660f;

    /* JADX INFO: renamed from: a */
    private static int m76890a(int i3, int i4, int i5) {
        if (i4 != Integer.MIN_VALUE) {
            return i4 != 1073741824 ? i5 : i3;
        }
        return Math.min(i5, i3);
    }

    /* JADX INFO: renamed from: b */
    public int m76891b(View view) {
        Object tag = view.getTag(R.id.f81432f0);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo75803c() {
        return this.f83659d;
    }

    protected int getItemSpacing() {
        return this.f83658c;
    }

    protected int getLineSpacing() {
        return this.f83657b;
    }

    protected int getRowCount() {
        return this.f83660f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int iM27760a;
        int iM27761b;
        if (getChildCount() == 0) {
            this.f83660f = 0;
            return;
        }
        this.f83660f = 1;
        boolean z3 = ViewCompat.m27870F(this) == 1;
        int paddingRight = z3 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z3 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i7 = (i5 - i3) - paddingLeft;
        int measuredWidth = paddingRight;
        int i8 = paddingTop;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.f81432f0, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM27761b = MarginLayoutParamsCompat.m27761b(marginLayoutParams);
                    iM27760a = MarginLayoutParamsCompat.m27760a(marginLayoutParams);
                } else {
                    iM27760a = 0;
                    iM27761b = 0;
                }
                int measuredWidth2 = measuredWidth + iM27761b + childAt.getMeasuredWidth();
                if (!this.f83659d && measuredWidth2 > i7) {
                    i8 = this.f83657b + paddingTop;
                    this.f83660f++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(R.id.f81432f0, Integer.valueOf(this.f83660f - 1));
                int i10 = measuredWidth + iM27761b;
                int measuredWidth3 = childAt.getMeasuredWidth() + i10;
                int measuredHeight = childAt.getMeasuredHeight() + i8;
                if (z3) {
                    childAt.layout(i7 - measuredWidth3, i8, (i7 - measuredWidth) - iM27761b, measuredHeight);
                } else {
                    childAt.layout(i10, i8, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM27761b + iM27760a + childAt.getMeasuredWidth() + this.f83658c;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int i5;
        int i6;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i4);
        int i7 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i7 - getPaddingRight();
        int i8 = paddingTop;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i3, i4);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i5 = marginLayoutParams.leftMargin;
                    i6 = marginLayoutParams.rightMargin;
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                int i11 = paddingLeft2;
                if (paddingLeft2 + i5 + childAt.getMeasuredWidth() <= paddingRight || mo75803c()) {
                    paddingLeft = i11;
                } else {
                    paddingLeft = getPaddingLeft();
                    i8 = this.f83657b + paddingTop;
                }
                int measuredWidth = paddingLeft + i5 + childAt.getMeasuredWidth();
                int measuredHeight = i8 + childAt.getMeasuredHeight();
                if (measuredWidth > i9) {
                    i9 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i5 + i6 + childAt.getMeasuredWidth() + this.f83658c;
                if (i10 == getChildCount() - 1) {
                    i9 += i6;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m76890a(size, mode, i9 + getPaddingRight()), m76890a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i3) {
        this.f83658c = i3;
    }

    protected void setLineSpacing(int i3) {
        this.f83657b = i3;
    }

    public void setSingleLine(boolean z2) {
        this.f83659d = z2;
    }
}

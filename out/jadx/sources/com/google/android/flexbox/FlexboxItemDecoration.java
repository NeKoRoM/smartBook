package com.google.android.flexbox;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: c */
    private static final int[] f81034c = {android.R.attr.listDivider};

    /* JADX INFO: renamed from: a */
    private Drawable f81035a;

    /* JADX INFO: renamed from: b */
    private int f81036b;

    /* JADX INFO: renamed from: a */
    private void m74454a(Canvas canvas, RecyclerView recyclerView) {
        int top;
        int intrinsicHeight;
        int left;
        int right;
        int i3;
        int iMin;
        int left2;
        if (m74457d()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left3 = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right2 = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = recyclerView.getChildAt(i4);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    top = this.f81035a.getIntrinsicHeight() + intrinsicHeight;
                } else {
                    top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    intrinsicHeight = top - this.f81035a.getIntrinsicHeight();
                }
                if (flexboxLayoutManager.mo74373D()) {
                    if (flexboxLayoutManager.m74534q0()) {
                        iMin = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f81035a.getIntrinsicWidth(), right2);
                        left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    } else {
                        left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f81035a.getIntrinsicWidth(), left3);
                        right = childAt.getRight();
                        i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                    this.f81035a.setBounds(left2, intrinsicHeight, iMin, top);
                    this.f81035a.draw(canvas);
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    right = childAt.getRight();
                    i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                int i5 = left;
                iMin = right + i3;
                left2 = i5;
                this.f81035a.setBounds(left2, intrinsicHeight, iMin, top);
                this.f81035a.draw(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74455b(Canvas canvas, RecyclerView recyclerView) {
        int left;
        int intrinsicWidth;
        int iMax;
        int bottom;
        int i3;
        int i4;
        if (m74458e()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = recyclerView.getChildAt(i5);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.m74534q0()) {
                    intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    left = this.f81035a.getIntrinsicWidth() + intrinsicWidth;
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    intrinsicWidth = left - this.f81035a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo74373D()) {
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i3 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else {
                    if (flexDirection == 3) {
                        int iMin = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f81035a.getIntrinsicHeight(), bottom2);
                        iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        i4 = iMin;
                    } else {
                        iMax = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f81035a.getIntrinsicHeight(), top);
                        bottom = childAt.getBottom();
                        i3 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    this.f81035a.setBounds(intrinsicWidth, iMax, left, i4);
                    this.f81035a.draw(canvas);
                }
                i4 = bottom + i3;
                this.f81035a.setBounds(intrinsicWidth, iMax, left, i4);
                this.f81035a.draw(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m74456c(int i3, List list, FlexboxLayoutManager flexboxLayoutManager) {
        int iM74533n0 = flexboxLayoutManager.m74533n0(i3);
        if ((iM74533n0 == -1 || iM74533n0 >= flexboxLayoutManager.getFlexLinesInternal().size() || ((FlexLine) flexboxLayoutManager.getFlexLinesInternal().get(iM74533n0)).f81021o != i3) && i3 != 0) {
            return list.size() != 0 && ((FlexLine) list.get(list.size() - 1)).f81022p == i3 - 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m74457d() {
        return (this.f81036b & 1) > 0;
    }

    /* JADX INFO: renamed from: e */
    private boolean m74458e() {
        return (this.f81036b & 2) > 0;
    }

    /* JADX INFO: renamed from: f */
    private void m74459f(Rect rect, int i3, FlexboxLayoutManager flexboxLayoutManager, List list) {
        if (list.size() == 0 || flexboxLayoutManager.m74533n0(i3) == 0) {
            return;
        }
        if (flexboxLayoutManager.mo74373D()) {
            if (m74457d()) {
                rect.top = this.f81035a.getIntrinsicHeight();
                rect.bottom = 0;
                return;
            } else {
                rect.top = 0;
                rect.bottom = 0;
                return;
            }
        }
        if (m74458e()) {
            if (flexboxLayoutManager.m74534q0()) {
                rect.right = this.f81035a.getIntrinsicWidth();
                rect.left = 0;
            } else {
                rect.left = this.f81035a.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m74460g(Rect rect, int i3, FlexboxLayoutManager flexboxLayoutManager, List list, int i4) {
        if (m74456c(i3, list, flexboxLayoutManager)) {
            return;
        }
        if (flexboxLayoutManager.mo74373D()) {
            if (!m74458e()) {
                rect.left = 0;
                rect.right = 0;
                return;
            } else if (flexboxLayoutManager.m74534q0()) {
                rect.right = this.f81035a.getIntrinsicWidth();
                rect.left = 0;
                return;
            } else {
                rect.left = this.f81035a.getIntrinsicWidth();
                rect.right = 0;
                return;
            }
        }
        if (!m74457d()) {
            rect.top = 0;
            rect.bottom = 0;
        } else if (i4 == 3) {
            rect.bottom = this.f81035a.getIntrinsicHeight();
            rect.top = 0;
        } else {
            rect.top = this.f81035a.getIntrinsicHeight();
            rect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            return;
        }
        if (!m74457d() && !m74458e()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        List listM74532m0 = flexboxLayoutManager.m74532m0();
        m74460g(rect, childAdapterPosition, flexboxLayoutManager, listM74532m0, flexboxLayoutManager.getFlexDirection());
        m74459f(rect, childAdapterPosition, flexboxLayoutManager, listM74532m0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        m74454a(canvas, recyclerView);
        m74455b(canvas, recyclerView);
    }
}

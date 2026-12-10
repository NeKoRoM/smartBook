package com.kursx.smartbook.shared;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SpannedGridLayoutManager extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: h */
    private GridSpanLookup f117965h;

    /* JADX INFO: renamed from: i */
    private int f117966i;

    /* JADX INFO: renamed from: j */
    private float f117967j;

    /* JADX INFO: renamed from: k */
    private int f117968k;

    /* JADX INFO: renamed from: l */
    private int[] f117969l;

    /* JADX INFO: renamed from: m */
    private int f117970m;

    /* JADX INFO: renamed from: n */
    private int f117971n;

    /* JADX INFO: renamed from: o */
    private int f117972o;

    /* JADX INFO: renamed from: p */
    private int f117973p;

    /* JADX INFO: renamed from: q */
    private boolean f117974q;

    /* JADX INFO: renamed from: r */
    private SparseArray f117975r;

    /* JADX INFO: renamed from: s */
    private List f117976s;

    /* JADX INFO: renamed from: t */
    private int f117977t;

    /* JADX INFO: renamed from: u */
    private final Rect f117978u;

    private static class GridCell {

        /* JADX INFO: renamed from: a */
        final int f117980a;

        /* JADX INFO: renamed from: b */
        final int f117981b;

        /* JADX INFO: renamed from: c */
        final int f117982c;

        /* JADX INFO: renamed from: d */
        final int f117983d;

        GridCell(int i3, int i4, int i5, int i6) {
            this.f117980a = i3;
            this.f117981b = i4;
            this.f117982c = i5;
            this.f117983d = i6;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface GridSpanLookup {
        /* JADX INFO: renamed from: a */
        SpanInfo m108500a(int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: g */
        int f117984g;

        /* JADX INFO: renamed from: h */
        int f117985h;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class SpanInfo {

        /* JADX INFO: renamed from: c */
        public static final SpanInfo f117986c = new SpanInfo(1, 1);

        /* JADX INFO: renamed from: a */
        public int f117987a;

        /* JADX INFO: renamed from: b */
        public int f117988b;

        public SpanInfo(int i3, int i4) {
            this.f117987a = i3;
            this.f117988b = i4;
        }
    }

    /* JADX INFO: renamed from: N */
    private void m108482N() {
        int i3;
        int i4 = 1;
        this.f117969l = new int[this.f117966i + 1];
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i5 = 0;
        this.f117969l[0] = paddingLeft;
        int i6 = this.f117966i;
        int i7 = width / i6;
        int i8 = width % i6;
        while (true) {
            int i9 = this.f117966i;
            if (i4 > i9) {
                return;
            }
            i5 += i8;
            if (i5 <= 0 || i9 - i5 >= i8) {
                i3 = i7;
            } else {
                i3 = i7 + 1;
                i5 -= i9;
            }
            paddingLeft += i3;
            this.f117969l[i4] = paddingLeft;
            i4++;
        }
    }

    /* JADX INFO: renamed from: O */
    private void m108483O(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i3;
        int iM40113b = state.m40113b();
        this.f117975r = new SparseArray(iM40113b);
        this.f117976s = new ArrayList();
        m108495a0(0, 0);
        int i4 = this.f117966i;
        int[] iArr = new int[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i3 = 1;
            if (i5 >= iM40113b) {
                break;
            }
            int iM40083f = recycler.m40083f(i5);
            SpanInfo spanInfoM108500a = iM40083f != -1 ? this.f117965h.m108500a(iM40083f) : m108490V(i5);
            int i8 = spanInfoM108500a.f117987a;
            int i9 = this.f117966i;
            if (i8 > i9) {
                spanInfoM108500a.f117987a = i9;
            }
            if (spanInfoM108500a.f117987a + i6 > i9) {
                i7++;
                m108495a0(i7, i5);
                i6 = 0;
            }
            while (iArr[i6] > i7) {
                i6++;
                if (spanInfoM108500a.f117987a + i6 > this.f117966i) {
                    i7++;
                    m108495a0(i7, i5);
                    i6 = 0;
                }
            }
            this.f117975r.put(i5, new GridCell(i7, spanInfoM108500a.f117988b, i6, spanInfoM108500a.f117987a));
            for (int i10 = 0; i10 < spanInfoM108500a.f117987a; i10++) {
                iArr[i6 + i10] = spanInfoM108500a.f117988b + i7;
            }
            if (spanInfoM108500a.f117988b > 1) {
                int iM108485Q = m108485Q(i7);
                while (i3 < spanInfoM108500a.f117988b) {
                    m108495a0(i7 + i3, iM108485Q);
                    i3++;
                }
            }
            i6 += spanInfoM108500a.f117987a;
            i5++;
        }
        this.f117977t = iArr[0];
        while (i3 < i4) {
            int i11 = iArr[i3];
            if (i11 > this.f117977t) {
                this.f117977t = i11;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: P */
    private void m108484P() {
        this.f117968k = (int) Math.floor(((int) Math.floor(((getWidth() - getPaddingLeft()) - getPaddingRight()) / this.f117966i)) * (1.0f / this.f117967j));
        m108482N();
    }

    /* JADX INFO: renamed from: Q */
    private int m108485Q(int i3) {
        return ((Integer) this.f117976s.get(i3)).intValue();
    }

    /* JADX INFO: renamed from: R */
    private int m108486R(int i3, RecyclerView.State state) {
        int iM108488T = m108488T(i3);
        return (iM108488T != m108491W() ? m108485Q(iM108488T) : state.m40113b()) - 1;
    }

    /* JADX INFO: renamed from: S */
    private int m108487S() {
        int iCeil = ((int) Math.ceil(getHeight() / this.f117968k)) + 1;
        int i3 = this.f117977t;
        if (i3 < iCeil) {
            return 0;
        }
        return m108489U(m108485Q(i3 - iCeil));
    }

    /* JADX INFO: renamed from: T */
    private int m108488T(int i3) {
        int iM108485Q = m108485Q(i3);
        do {
            i3++;
            if (i3 >= m108491W()) {
                break;
            }
        } while (m108485Q(i3) == iM108485Q);
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public int m108489U(int i3) {
        if (i3 < this.f117975r.size()) {
            return ((GridCell) this.f117975r.get(i3)).f117980a;
        }
        return -1;
    }

    /* JADX INFO: renamed from: V */
    private SpanInfo m108490V(int i3) {
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (i3 == getPosition(childAt)) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                return new SpanInfo(layoutParams.f117984g, layoutParams.f117985h);
            }
        }
        return SpanInfo.f117986c;
    }

    /* JADX INFO: renamed from: W */
    private int m108491W() {
        return this.f117976s.size();
    }

    /* JADX INFO: renamed from: X */
    private void m108492X(RecyclerView.Recycler recycler, RecyclerView.State state, int i3) {
    }

    /* JADX INFO: renamed from: Y */
    private int m108493Y(int i3, int i4, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM108485Q = m108485Q(i3);
        int iM108486R = m108486R(i3, state);
        int childCount = i3 < this.f117972o ? 0 : getChildCount();
        int i5 = iM108485Q;
        boolean z2 = false;
        while (i5 <= iM108486R) {
            View viewM40092o = recycler.m40092o(i5);
            LayoutParams layoutParams = (LayoutParams) viewM40092o.getLayoutParams();
            boolean zM40040e = z2 | layoutParams.m40040e();
            GridCell gridCell = (GridCell) this.f117975r.get(i5);
            addView(viewM40092o, childCount);
            int[] iArr = this.f117969l;
            int i6 = gridCell.f117982c;
            m108494Z(viewM40092o, RecyclerView.LayoutManager.getChildMeasureSpec(iArr[gridCell.f117983d + i6] - iArr[i6], 1073741824, 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(gridCell.f117981b * this.f117968k, 1073741824, 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + this.f117969l[gridCell.f117982c];
            int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i4 + (gridCell.f117980a * this.f117968k);
            layoutDecorated(viewM40092o, i7, i8, i7 + getDecoratedMeasuredWidth(viewM40092o), i8 + getDecoratedMeasuredHeight(viewM40092o));
            layoutParams.f117984g = gridCell.f117983d;
            layoutParams.f117985h = gridCell.f117981b;
            i5++;
            childCount++;
            z2 = zM40040e;
        }
        if (iM108485Q < this.f117970m) {
            this.f117970m = iM108485Q;
            this.f117972o = m108489U(iM108485Q);
        }
        if (iM108486R > this.f117971n) {
            this.f117971n = iM108486R;
            this.f117973p = m108489U(iM108486R);
        }
        if (z2) {
            return 0;
        }
        GridCell gridCell2 = (GridCell) this.f117975r.get(iM108485Q);
        GridCell gridCell3 = (GridCell) this.f117975r.get(iM108486R);
        return ((gridCell3.f117980a + gridCell3.f117981b) - gridCell2.f117980a) * this.f117968k;
    }

    /* JADX INFO: renamed from: Z */
    private void m108494Z(View view, int i3, int i4) {
        calculateItemDecorationsForChild(view, this.f117978u);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.f117978u;
        int iM108499e0 = m108499e0(i3, i5 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.f117978u;
        view.measure(iM108499e0, m108499e0(i4, i6 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom));
    }

    /* JADX INFO: renamed from: a0 */
    private void m108495a0(int i3, int i4) {
        if (m108491W() < i3 + 1) {
            this.f117976s.add(Integer.valueOf(i4));
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m108496b0(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iM108485Q = m108485Q(i3);
        int iM108486R = m108486R(i3, state);
        for (int i4 = iM108486R; i4 >= iM108485Q; i4--) {
            removeAndRecycleViewAt(i4 - this.f117970m, recycler);
        }
        if (i3 == this.f117972o) {
            int i5 = iM108486R + 1;
            this.f117970m = i5;
            this.f117972o = m108489U(i5);
        }
        if (i3 == this.f117973p) {
            int i6 = iM108485Q - 1;
            this.f117971n = i6;
            this.f117973p = m108489U(i6);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m108497c0() {
        this.f117975r = null;
        this.f117976s = null;
        this.f117970m = 0;
        this.f117972o = 0;
        this.f117971n = 0;
        this.f117973p = 0;
        this.f117968k = 0;
        this.f117974q = false;
    }

    /* JADX INFO: renamed from: d0 */
    private void m108498d0() {
        int iM108487S = m108487S();
        if (this.f117972o > iM108487S) {
            this.f117972o = iM108487S;
        }
        int iM108485Q = m108485Q(this.f117972o);
        this.f117970m = iM108485Q;
        this.f117973p = this.f117972o;
        this.f117971n = iM108485Q;
    }

    /* JADX INFO: renamed from: e0 */
    private int m108499e0(int i3, int i4, int i5) {
        if (i4 == 0 && i5 == 0) {
            return i3;
        }
        int mode = View.MeasureSpec.getMode(i3);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i3) - i4) - i5, mode) : i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return (getPaddingTop() + (this.f117972o * this.f117968k)) - getDecoratedTop(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return (m108491W() * this.f117968k) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i3) {
        int i4 = this.f117970m;
        if (i3 < i4 || i3 > this.f117971n) {
            return null;
        }
        return getChildAt(i3 - i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        m108497c0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m108484P();
        m108483O(recycler, state);
        int decoratedTop = 0;
        if (state.m40113b() == 0) {
            detachAndScrapAttachedViews(recycler);
            this.f117972o = 0;
            m108498d0();
            return;
        }
        int paddingTop = getPaddingTop();
        if (this.f117974q) {
            paddingTop = -(this.f117972o * this.f117968k);
            this.f117974q = false;
        } else if (getChildCount() != 0) {
            decoratedTop = getDecoratedTop(getChildAt(0));
            paddingTop = decoratedTop - (this.f117972o * this.f117968k);
            m108498d0();
        }
        detachAndScrapAttachedViews(recycler);
        int iM108488T = this.f117972o;
        int height = getHeight() - decoratedTop;
        int iM40113b = state.m40113b() - 1;
        while (height > 0 && this.f117971n < iM40113b) {
            height -= m108493Y(iM108488T, paddingTop, recycler, state);
            iM108488T = m108488T(iM108488T);
        }
        m108492X(recycler, state, paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i3) {
        if (i3 >= getItemCount()) {
            i3 = getItemCount() - 1;
        }
        this.f117972o = m108489U(i3);
        m108498d0();
        this.f117974q = true;
        removeAllViews();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i4;
        int i5;
        int i6;
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        int decoratedTop = getDecoratedTop(getChildAt(0));
        if (i3 < 0) {
            if (this.f117972o == 0) {
                i3 = Math.max(i3, -(getPaddingTop() - decoratedTop));
            }
            if (decoratedTop - i3 >= 0 && (i6 = (i5 = this.f117972o) - 1) >= 0) {
                m108493Y(i6, decoratedTop - (i5 * this.f117968k), recycler, state);
            }
            if (getDecoratedTop(getChildAt(m108485Q(this.f117973p) - this.f117970m)) - i3 > getHeight()) {
                m108496b0(this.f117973p, recycler, state);
            }
        } else {
            int decoratedBottom = getDecoratedBottom(getChildAt(getChildCount() - 1));
            if (this.f117971n == getItemCount() - 1) {
                i3 = Math.min(i3, Math.max((decoratedBottom - getHeight()) + getPaddingBottom(), 0));
            }
            if (decoratedBottom - i3 < getHeight() && (i4 = this.f117973p + 1) < m108491W()) {
                m108493Y(i4, decoratedTop - (this.f117972o * this.f117968k), recycler, state);
            }
            if (getDecoratedBottom(getChildAt(m108486R(this.f117972o, state) - this.f117970m)) - i3 < 0) {
                m108496b0(this.f117972o, recycler, state);
            }
        }
        offsetChildrenVertical(-i3);
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i3) {
        if (i3 >= getItemCount()) {
            i3 = getItemCount() - 1;
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.kursx.smartbook.shared.SpannedGridLayoutManager.1
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int i4) {
                return new PointF(0.0f, (SpannedGridLayoutManager.this.m108489U(i4) - SpannedGridLayoutManager.this.f117972o) * SpannedGridLayoutManager.this.f117968k);
            }
        };
        linearSmoothScroller.setTargetPosition(i3);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }
}

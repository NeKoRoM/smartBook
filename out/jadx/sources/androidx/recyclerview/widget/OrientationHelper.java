package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class OrientationHelper {

    /* JADX INFO: renamed from: a */
    protected final RecyclerView.LayoutManager f46772a;

    /* JADX INFO: renamed from: b */
    private int f46773b;

    /* JADX INFO: renamed from: c */
    final Rect f46774c;

    private OrientationHelper(RecyclerView.LayoutManager layoutManager) {
        this.f46773b = Integer.MIN_VALUE;
        this.f46774c = new Rect();
        this.f46772a = layoutManager;
    }

    /* JADX INFO: renamed from: a */
    public static OrientationHelper m39967a(RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: androidx.recyclerview.widget.OrientationHelper.1
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: d */
            public int mo39970d(View view) {
                return this.f46772a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: e */
            public int mo39971e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f46772a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: f */
            public int mo39972f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f46772a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: g */
            public int mo39973g(View view) {
                return this.f46772a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: h */
            public int mo39974h() {
                return this.f46772a.getWidth();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: i */
            public int mo39975i() {
                return this.f46772a.getWidth() - this.f46772a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: j */
            public int mo39976j() {
                return this.f46772a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: l */
            public int mo39978l() {
                return this.f46772a.getWidthMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: m */
            public int mo39979m() {
                return this.f46772a.getHeightMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: n */
            public int mo39980n() {
                return this.f46772a.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: o */
            public int mo39981o() {
                return (this.f46772a.getWidth() - this.f46772a.getPaddingLeft()) - this.f46772a.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: q */
            public int mo39983q(View view) {
                this.f46772a.getTransformedBoundingBox(view, true, this.f46774c);
                return this.f46774c.right;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: r */
            public int mo39984r(View view) {
                this.f46772a.getTransformedBoundingBox(view, true, this.f46774c);
                return this.f46774c.left;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: s */
            public void mo39985s(int i3) {
                this.f46772a.offsetChildrenHorizontal(i3);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static OrientationHelper m39968b(RecyclerView.LayoutManager layoutManager, int i3) {
        if (i3 == 0) {
            return m39967a(layoutManager);
        }
        if (i3 == 1) {
            return m39969c(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    public static OrientationHelper m39969c(RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: androidx.recyclerview.widget.OrientationHelper.2
            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: d */
            public int mo39970d(View view) {
                return this.f46772a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: e */
            public int mo39971e(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f46772a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: f */
            public int mo39972f(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                return this.f46772a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: g */
            public int mo39973g(View view) {
                return this.f46772a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: h */
            public int mo39974h() {
                return this.f46772a.getHeight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: i */
            public int mo39975i() {
                return this.f46772a.getHeight() - this.f46772a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: j */
            public int mo39976j() {
                return this.f46772a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: l */
            public int mo39978l() {
                return this.f46772a.getHeightMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: m */
            public int mo39979m() {
                return this.f46772a.getWidthMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: n */
            public int mo39980n() {
                return this.f46772a.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: o */
            public int mo39981o() {
                return (this.f46772a.getHeight() - this.f46772a.getPaddingTop()) - this.f46772a.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: q */
            public int mo39983q(View view) {
                this.f46772a.getTransformedBoundingBox(view, true, this.f46774c);
                return this.f46774c.bottom;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: r */
            public int mo39984r(View view) {
                this.f46772a.getTransformedBoundingBox(view, true, this.f46774c);
                return this.f46774c.top;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            /* JADX INFO: renamed from: s */
            public void mo39985s(int i3) {
                this.f46772a.offsetChildrenVertical(i3);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo39970d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo39971e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo39972f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo39973g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo39974h();

    /* JADX INFO: renamed from: i */
    public abstract int mo39975i();

    /* JADX INFO: renamed from: j */
    public abstract int mo39976j();

    /* JADX INFO: renamed from: k */
    public RecyclerView.LayoutManager m39977k() {
        return this.f46772a;
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo39978l();

    /* JADX INFO: renamed from: m */
    public abstract int mo39979m();

    /* JADX INFO: renamed from: n */
    public abstract int mo39980n();

    /* JADX INFO: renamed from: o */
    public abstract int mo39981o();

    /* JADX INFO: renamed from: p */
    public int m39982p() {
        if (Integer.MIN_VALUE == this.f46773b) {
            return 0;
        }
        return mo39981o() - this.f46773b;
    }

    /* JADX INFO: renamed from: q */
    public abstract int mo39983q(View view);

    /* JADX INFO: renamed from: r */
    public abstract int mo39984r(View view);

    /* JADX INFO: renamed from: s */
    public abstract void mo39985s(int i3);

    /* JADX INFO: renamed from: t */
    public void m39986t() {
        this.f46773b = mo39981o();
    }
}

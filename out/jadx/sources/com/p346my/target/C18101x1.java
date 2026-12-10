package com.p346my.target;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.my.target.x1 */
/* JADX INFO: loaded from: classes6.dex */
public class C18101x1 extends LinearSnapHelper {

    /* JADX INFO: renamed from: b */
    public int f129447b;

    /* JADX INFO: renamed from: g */
    public OrientationHelper f129452g;

    /* JADX INFO: renamed from: h */
    public OrientationHelper f129453h;

    /* JADX INFO: renamed from: i */
    public RecyclerView f129454i;

    /* JADX INFO: renamed from: c */
    public final boolean f129448c = false;

    /* JADX INFO: renamed from: d */
    public final float f129449d = 60.0f;

    /* JADX INFO: renamed from: e */
    public final int f129450e = -1;

    /* JADX INFO: renamed from: f */
    public final float f129451f = -1.0f;

    /* JADX INFO: renamed from: a */
    public final DecelerateInterpolator f129446a = new DecelerateInterpolator(1.7f);

    /* JADX INFO: renamed from: com.my.target.x1$a */
    /* JADX INFO: loaded from: classes2.dex */
    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 60.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateTimeForDeceleration(int i3) {
            return (int) Math.ceil(((double) calculateTimeForScrolling(i3)) / 0.3d);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            RecyclerView recyclerView = C18101x1.this.f129454i;
            if (recyclerView == null || recyclerView.getLayoutManager() == null) {
                return;
            }
            C18101x1 c18101x1 = C18101x1.this;
            int[] iArrCalculateDistanceToFinalSnap = c18101x1.calculateDistanceToFinalSnap(c18101x1.f129454i.getLayoutManager(), view);
            int i3 = iArrCalculateDistanceToFinalSnap[0];
            int i4 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i3), Math.abs(i4)));
            if (iCalculateTimeForDeceleration > 0) {
                action.m40111d(i3, i4, iCalculateTimeForDeceleration, C18101x1.this.f129446a);
            }
        }
    }

    public C18101x1(int i3) {
        this.f129447b = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m118193a(View view, OrientationHelper orientationHelper) {
        int iMo39970d = orientationHelper.mo39970d(view);
        return iMo39970d >= orientationHelper.mo39974h() - ((orientationHelper.mo39974h() - orientationHelper.mo39975i()) / 2) ? orientationHelper.mo39970d(view) - orientationHelper.mo39974h() : iMo39970d - orientationHelper.mo39975i();
    }

    /* JADX INFO: renamed from: a */
    public final View m118194a(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i3, boolean z2) {
        View view = null;
        if (layoutManager.getChildCount() != 0 && (layoutManager instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (z2 && m118199a(linearLayoutManager)) {
                return null;
            }
            int iMo39980n = layoutManager.getClipToPadding() ? orientationHelper.mo39980n() + (orientationHelper.mo39981o() / 2) : orientationHelper.mo39974h() / 2;
            boolean z3 = i3 == 8388611;
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < linearLayoutManager.getChildCount(); i5++) {
                View childAt = linearLayoutManager.getChildAt(i5);
                int iMo39973g = orientationHelper.mo39973g(childAt);
                if (!z3) {
                    iMo39973g = (iMo39973g + (orientationHelper.mo39971e(childAt) / 2)) - iMo39980n;
                }
                int iAbs = Math.abs(iMo39973g);
                if (iAbs < i4) {
                    view = childAt;
                    i4 = iAbs;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: a */
    public final View m118195a(RecyclerView.LayoutManager layoutManager, boolean z2) {
        OrientationHelper verticalHelper;
        OrientationHelper verticalHelper2;
        int i3 = this.f129447b;
        if (i3 == 17) {
            return m118194a(layoutManager, getHorizontalHelper(layoutManager), 17, z2);
        }
        if (i3 != 48) {
            if (i3 == 80) {
                verticalHelper2 = getVerticalHelper(layoutManager);
            } else if (i3 == 8388611) {
                verticalHelper = getHorizontalHelper(layoutManager);
            } else {
                if (i3 != 8388613) {
                    return null;
                }
                verticalHelper2 = getHorizontalHelper(layoutManager);
            }
            return m118194a(layoutManager, verticalHelper2, 8388613, z2);
        }
        verticalHelper = getVerticalHelper(layoutManager);
        return m118194a(layoutManager, verticalHelper, 8388611, z2);
    }

    /* JADX INFO: renamed from: a */
    public void m118196a(int i3) {
        m118197a(i3, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public void m118197a(int i3, Boolean bool) {
        if (this.f129447b != i3) {
            this.f129447b = i3;
            m118198a(bool);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118198a(Boolean bool) {
        RecyclerView.LayoutManager layoutManager;
        View viewM118195a;
        RecyclerView recyclerView = this.f129454i;
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (viewM118195a = m118195a((layoutManager = this.f129454i.getLayoutManager()), false)) == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(layoutManager, viewM118195a);
        if (bool.booleanValue()) {
            this.f129454i.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        } else {
            this.f129454i.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m118199a(LinearLayoutManager linearLayoutManager) {
        if ((!linearLayoutManager.getReverseLayout() && this.f129447b == 8388611) || ((linearLayoutManager.getReverseLayout() && this.f129447b == 8388613) || ((!linearLayoutManager.getReverseLayout() && this.f129447b == 48) || (linearLayoutManager.getReverseLayout() && this.f129447b == 80)))) {
            return linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        if (this.f129447b == 17) {
            return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1;
        }
        return linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            this.f129454i = recyclerView;
        } else {
            this.f129454i = null;
        }
        try {
            super.attachToRecyclerView(recyclerView);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m118200b(View view, OrientationHelper orientationHelper) {
        int iMo39973g = orientationHelper.mo39973g(view);
        return iMo39973g >= orientationHelper.mo39980n() / 2 ? iMo39973g - orientationHelper.mo39980n() : iMo39973g;
    }

    /* JADX INFO: renamed from: b */
    public void m118201b(int i3) {
        RecyclerView recyclerView;
        RecyclerView.SmoothScroller smoothScrollerCreateScroller;
        if (i3 == -1 || (recyclerView = this.f129454i) == null || recyclerView.getLayoutManager() == null || (smoothScrollerCreateScroller = createScroller(this.f129454i.getLayoutManager())) == null) {
            return;
        }
        smoothScrollerCreateScroller.setTargetPosition(i3);
        this.f129454i.getLayoutManager().startSmoothScroll(smoothScrollerCreateScroller);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int i3 = this.f129447b;
        if (i3 == 17) {
            return super.calculateDistanceToFinalSnap(layoutManager, view);
        }
        int[] iArr = new int[2];
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return iArr;
        }
        OrientationHelper horizontalHelper = getHorizontalHelper((LinearLayoutManager) layoutManager);
        if (i3 == 8388611) {
            iArr[0] = m118200b(view, horizontalHelper);
        } else {
            iArr[0] = m118193a(view, horizontalHelper);
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateScrollDistance(int i3, int i4) {
        return super.calculateScrollDistance(i3, i4);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public RecyclerView.SmoothScroller createScroller(RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.f129454i) == null) {
            return null;
        }
        return new a(recyclerView.getContext());
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        return m118195a(layoutManager, true);
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f129453h;
        if (orientationHelper == null || orientationHelper.m39977k() != layoutManager) {
            this.f129453h = OrientationHelper.m39967a(layoutManager);
        }
        return this.f129453h;
    }

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f129452g;
        if (orientationHelper == null || orientationHelper.m39977k() != layoutManager) {
            this.f129452g = OrientationHelper.m39969c(layoutManager);
        }
        return this.f129452g;
    }
}

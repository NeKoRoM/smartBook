package com.google.android.material.carousel;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

/* JADX INFO: loaded from: classes13.dex */
public class CarouselSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: j */
    private final boolean f82701j;

    /* JADX INFO: renamed from: k */
    private RecyclerView f82702k;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public int[] m75534f(RecyclerView.LayoutManager layoutManager, View view, boolean z2) {
        if (!(layoutManager instanceof CarouselLayoutManager)) {
            return new int[]{0, 0};
        }
        int iM75535g = m75535g(view, (CarouselLayoutManager) layoutManager, z2);
        if (layoutManager.canScrollHorizontally()) {
            return new int[]{iM75535g, 0};
        }
        return layoutManager.canScrollVertically() ? new int[]{0, iM75535g} : new int[]{0, 0};
    }

    /* JADX INFO: renamed from: g */
    private int m75535g(View view, CarouselLayoutManager carouselLayoutManager, boolean z2) {
        return carouselLayoutManager.m75512n0(carouselLayoutManager.getPosition(view), z2);
    }

    /* JADX INFO: renamed from: h */
    private View m75536h(RecyclerView.LayoutManager layoutManager) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount != 0 && (layoutManager instanceof CarouselLayoutManager)) {
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) layoutManager;
            int i3 = Integer.MAX_VALUE;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = layoutManager.getChildAt(i4);
                int iAbs = Math.abs(carouselLayoutManager.m75512n0(layoutManager.getPosition(childAt), false));
                if (iAbs < i3) {
                    view = childAt;
                    i3 = iAbs;
                }
            }
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private boolean m75537i(RecyclerView.LayoutManager layoutManager) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }

    private boolean isForwardFling(RecyclerView.LayoutManager layoutManager, int i3, int i4) {
        if (layoutManager.canScrollHorizontally()) {
            return i3 > 0;
        }
        return i4 > 0;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.f82702k = recyclerView;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        return m75534f(layoutManager, view, false);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    protected RecyclerView.SmoothScroller createScroller(final RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.f82702k.getContext()) { // from class: com.google.android.material.carousel.CarouselSnapHelper.1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    float f3;
                    float f4;
                    if (layoutManager.canScrollVertically()) {
                        f3 = displayMetrics.densityDpi;
                        f4 = 50.0f;
                    } else {
                        f3 = displayMetrics.densityDpi;
                        f4 = 100.0f;
                    }
                    return f4 / f3;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    if (CarouselSnapHelper.this.f82702k != null) {
                        CarouselSnapHelper carouselSnapHelper = CarouselSnapHelper.this;
                        int[] iArrM75534f = carouselSnapHelper.m75534f(carouselSnapHelper.f82702k.getLayoutManager(), view, true);
                        int i3 = iArrM75534f[0];
                        int i4 = iArrM75534f[1];
                        int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i3), Math.abs(i4)));
                        if (iCalculateTimeForDeceleration > 0) {
                            action.m40111d(i3, i4, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                        }
                    }
                }
            };
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        return m75536h(layoutManager);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i3, int i4) {
        int itemCount;
        if (!this.f82701j || (itemCount = layoutManager.getItemCount()) == 0) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        View view2 = null;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = layoutManager.getChildAt(i7);
            if (childAt != null) {
                int iM75535g = m75535g(childAt, (CarouselLayoutManager) layoutManager, false);
                if (iM75535g <= 0 && iM75535g > i5) {
                    view2 = childAt;
                    i5 = iM75535g;
                }
                if (iM75535g >= 0 && iM75535g < i6) {
                    view = childAt;
                    i6 = iM75535g;
                }
            }
        }
        boolean zIsForwardFling = isForwardFling(layoutManager, i3, i4);
        if (zIsForwardFling && view != null) {
            return layoutManager.getPosition(view);
        }
        if (!zIsForwardFling && view2 != null) {
            return layoutManager.getPosition(view2);
        }
        if (zIsForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view) + (m75537i(layoutManager) == zIsForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}

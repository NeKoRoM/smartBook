package com.p346my.target.nativeads.views;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

/* JADX INFO: loaded from: classes13.dex */
public final class PromoCardSnapHelper extends SnapHelper {

    @NonNull
    private final CardRecyclerScrollState cardRecyclerScrollState;
    final int cardSpacing;

    @Nullable
    private OrientationHelper horizontalHelper;

    public interface CardRecyclerScrollState {
        boolean isReachedEnd();

        boolean isReachedStart();
    }

    public PromoCardSnapHelper(int i3, @NonNull CardRecyclerScrollState cardRecyclerScrollState) {
        this.cardSpacing = i3;
        this.cardRecyclerScrollState = cardRecyclerScrollState;
    }

    private int distanceToCenter(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view, @NonNull OrientationHelper orientationHelper) {
        int iMo39973g = (orientationHelper.mo39973g(view) + (orientationHelper.mo39971e(view) / 2)) - (orientationHelper.mo39980n() + (orientationHelper.mo39981o() / 2));
        if (layoutManager.getPosition(view) == 0) {
            return iMo39973g - (this.cardSpacing / 2);
        }
        return layoutManager.getItemCount() + (-1) == layoutManager.getPosition(view) ? iMo39973g + (this.cardSpacing / 2) : iMo39973g;
    }

    @NonNull
    private OrientationHelper getHorizontalHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.horizontalHelper;
        if (orientationHelper == null || orientationHelper.m39977k() != layoutManager) {
            this.horizontalHelper = OrientationHelper.m39967a(layoutManager);
        }
        return this.horizontalHelper;
    }

    private boolean isForwardFling(@NonNull RecyclerView.LayoutManager layoutManager, int i3, int i4) {
        if (layoutManager.canScrollHorizontally()) {
            return i3 > 0;
        }
        return i4 > 0;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @NonNull
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(layoutManager, view, getHorizontalHelper(layoutManager));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    public View findSnapView(@NonNull RecyclerView.LayoutManager layoutManager) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        if (this.cardRecyclerScrollState.isReachedStart()) {
            return layoutManager.getChildAt(0);
        }
        if (this.cardRecyclerScrollState.isReachedEnd()) {
            return layoutManager.getChildAt(childCount - 1);
        }
        OrientationHelper horizontalHelper = getHorizontalHelper(layoutManager);
        int iMo39980n = horizontalHelper.mo39980n() + (horizontalHelper.mo39981o() / 2) + 1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = layoutManager.getChildAt(i4);
            int iAbs = Math.abs((horizontalHelper.mo39973g(childAt) + (horizontalHelper.mo39971e(childAt) / 2)) - iMo39980n);
            if (iAbs < i3) {
                view = childAt;
                i3 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(@NonNull RecyclerView.LayoutManager layoutManager, int i3, int i4) {
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        OrientationHelper horizontalHelper = getHorizontalHelper(layoutManager);
        int childCount = layoutManager.getChildCount();
        View view = null;
        View view2 = null;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = layoutManager.getChildAt(i7);
            if (childAt != null) {
                int iDistanceToCenter = distanceToCenter(layoutManager, childAt, horizontalHelper);
                if (iDistanceToCenter <= 0 && iDistanceToCenter > i5) {
                    view2 = childAt;
                    i5 = iDistanceToCenter;
                }
                if (iDistanceToCenter >= 0 && iDistanceToCenter < i6) {
                    view = childAt;
                    i6 = iDistanceToCenter;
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
        int position = layoutManager.getPosition(view) + (!zIsForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}

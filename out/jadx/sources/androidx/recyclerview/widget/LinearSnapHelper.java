package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {
    private static final float INVALID_DISTANCE = 1.0f;

    @Nullable
    private OrientationHelper mHorizontalHelper;

    @Nullable
    private OrientationHelper mVerticalHelper;

    /* JADX INFO: renamed from: d */
    private float m39940d(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            return INVALID_DISTANCE;
        }
        View view = null;
        View view2 = null;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = layoutManager.getChildAt(i5);
            int position = layoutManager.getPosition(childAt);
            if (position != -1) {
                if (position < i3) {
                    view = childAt;
                    i3 = position;
                }
                if (position > i4) {
                    view2 = childAt;
                    i4 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return INVALID_DISTANCE;
        }
        int iMax = Math.max(orientationHelper.mo39970d(view), orientationHelper.mo39970d(view2)) - Math.min(orientationHelper.mo39973g(view), orientationHelper.mo39973g(view2));
        return iMax == 0 ? INVALID_DISTANCE : (iMax * INVALID_DISTANCE) / ((i4 - i3) + 1);
    }

    /* JADX INFO: renamed from: e */
    private int m39941e(View view, OrientationHelper orientationHelper) {
        return (orientationHelper.mo39973g(view) + (orientationHelper.mo39971e(view) / 2)) - (orientationHelper.mo39980n() + (orientationHelper.mo39981o() / 2));
    }

    /* JADX INFO: renamed from: f */
    private int m39942f(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i3, int i4) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i3, i4);
        float fM39940d = m39940d(layoutManager, orientationHelper);
        if (fM39940d <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / fM39940d);
    }

    /* JADX INFO: renamed from: g */
    private View m39943g(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iMo39980n = orientationHelper.mo39980n() + (orientationHelper.mo39981o() / 2);
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = layoutManager.getChildAt(i4);
            int iAbs = Math.abs((orientationHelper.mo39973g(childAt) + (orientationHelper.mo39971e(childAt) / 2)) - iMo39980n);
            if (iAbs < i3) {
                view = childAt;
                i3 = iAbs;
            }
        }
        return view;
    }

    private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mHorizontalHelper;
        if (orientationHelper == null || orientationHelper.f46772a != layoutManager) {
            this.mHorizontalHelper = OrientationHelper.m39967a(layoutManager);
        }
        return this.mHorizontalHelper;
    }

    private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.mVerticalHelper;
        if (orientationHelper == null || orientationHelper.f46772a != layoutManager) {
            this.mVerticalHelper = OrientationHelper.m39969c(layoutManager);
        }
        return this.mVerticalHelper;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = m39941e(view, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = m39941e(view, getVerticalHelper(layoutManager));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return m39943g(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return m39943g(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i3, int i4) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i5;
        PointF pointFComputeScrollVectorForPosition;
        int iM39942f;
        int iM39942f2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0 || (viewFindSnapView = findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition((i5 = itemCount - 1))) == null) {
            return -1;
        }
        if (layoutManager.canScrollHorizontally()) {
            iM39942f = m39942f(layoutManager, getHorizontalHelper(layoutManager), i3, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iM39942f = -iM39942f;
            }
        } else {
            iM39942f = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iM39942f2 = m39942f(layoutManager, getVerticalHelper(layoutManager), 0, i4);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iM39942f2 = -iM39942f2;
            }
        } else {
            iM39942f2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iM39942f = iM39942f2;
        }
        if (iM39942f == 0) {
            return -1;
        }
        int i6 = position + iM39942f;
        int i7 = i6 >= 0 ? i6 : 0;
        return i7 >= itemCount ? i5 : i7;
    }
}

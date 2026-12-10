package com.yandex.div.core.view2.divs.gallery;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0005R\u0018\u0010 \u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/PagerSnapStartHelper;", "Landroidx/recyclerview/widget/PagerSnapHelper;", "", "itemSpacing", "<init>", "(I)V", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/OrientationHelper;", "getVerticalHelper", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/OrientationHelper;", "getHorizontalHelper", "Landroid/view/View;", "targetView", "helper", "distanceToCenter", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Landroidx/recyclerview/widget/OrientationHelper;)I", "manager", "velocityX", "velocityY", "findTargetSnapPosition", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)I", "", "calculateDistanceToFinalSnap", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;)[I", "l", "I", "getItemSpacing", "()I", "h", "m", "Landroidx/recyclerview/widget/OrientationHelper;", "_verticalHelper", C13832nb.f102296q, "_horizontalHelper", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PagerSnapStartHelper extends PagerSnapHelper {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int itemSpacing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private OrientationHelper _verticalHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private OrientationHelper _horizontalHelper;

    public PagerSnapStartHelper(int i3) {
        this.itemSpacing = i3;
    }

    private final int distanceToCenter(RecyclerView.LayoutManager layoutManager, View targetView, OrientationHelper helper) {
        float y2;
        int height;
        if (layoutManager.canScrollHorizontally()) {
            y2 = targetView.getX();
            height = targetView.getWidth() / 2;
        } else {
            y2 = targetView.getY();
            height = targetView.getHeight() / 2;
        }
        return ((int) (y2 + height)) - (layoutManager.getClipToPadding() ? helper.mo39980n() + (helper.mo39981o() / 2) : helper.mo39974h() / 2);
    }

    private final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this._horizontalHelper;
        if (orientationHelper != null) {
            if (!Intrinsics.m151739e(orientationHelper.m39977k(), layoutManager)) {
                orientationHelper = null;
            }
            if (orientationHelper != null) {
                return orientationHelper;
            }
        }
        OrientationHelper orientationHelperM39967a = OrientationHelper.m39967a(layoutManager);
        this._horizontalHelper = orientationHelperM39967a;
        Intrinsics.m151743i(orientationHelperM39967a, "createHorizontalHelper(l… _horizontalHelper = it }");
        return orientationHelperM39967a;
    }

    private final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this._verticalHelper;
        if (orientationHelper != null) {
            if (!Intrinsics.m151739e(orientationHelper.m39977k(), layoutManager)) {
                orientationHelper = null;
            }
            if (orientationHelper != null) {
                return orientationHelper;
            }
        }
        OrientationHelper orientationHelperM39969c = OrientationHelper.m39969c(layoutManager);
        this._verticalHelper = orientationHelperM39969c;
        Intrinsics.m151743i(orientationHelperM39969c, "createVerticalHelper(lay… { _verticalHelper = it }");
        return orientationHelperM39969c;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.m151744j(layoutManager, "layoutManager");
        Intrinsics.m151744j(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(layoutManager, targetView, getHorizontalHelper(layoutManager));
        } else if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToCenter(layoutManager, targetView, getVerticalHelper(layoutManager));
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager manager, int velocityX, int velocityY) {
        Intrinsics.m151744j(manager, "manager");
        DivGalleryItemHelper divGalleryItemHelper = (DivGalleryItemHelper) manager;
        int iMo39736d = divGalleryItemHelper.mo39736d();
        if (iMo39736d != -1) {
            return iMo39736d;
        }
        int iMo39758w = divGalleryItemHelper.mo39758w();
        if (iMo39758w == divGalleryItemHelper.mo39741l()) {
            if (iMo39758w != -1) {
                return iMo39758w;
            }
            return 0;
        }
        if (divGalleryItemHelper.mo39734C() != 0) {
            velocityX = velocityY;
        }
        boolean z2 = manager.getLayoutDirection() == 1;
        if (velocityX < 0 || z2) {
            return (!z2 || velocityX >= 0) ? iMo39758w - 1 : iMo39758w;
        }
        return iMo39758w;
    }

    /* JADX INFO: renamed from: h */
    public final void m122094h(int i3) {
        this.itemSpacing = i3;
    }
}

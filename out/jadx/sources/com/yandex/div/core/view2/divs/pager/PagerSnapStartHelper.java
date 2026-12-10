package com.yandex.div.core.view2.divs.pager;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/PagerSnapStartHelper;", "Landroidx/recyclerview/widget/PagerSnapHelper;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/OrientationHelper;", "getVerticalHelper", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/OrientationHelper;", "getHorizontalHelper", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "helper", "", "h", "(Landroid/view/View;Landroidx/recyclerview/widget/OrientationHelper;)I", "manager", "velocityX", "velocityY", "findTargetSnapPosition", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)I", "targetView", "", "calculateDistanceToFinalSnap", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;)[I", "l", "I", "getItemSpacing", "()I", "setItemSpacing", "(I)V", "itemSpacing", "m", "Landroidx/recyclerview/widget/OrientationHelper;", "_verticalHelper", C13832nb.f102296q, "_horizontalHelper", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PagerSnapStartHelper extends PagerSnapHelper {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int itemSpacing;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private OrientationHelper _verticalHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private OrientationHelper _horizontalHelper;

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

    /* JADX INFO: renamed from: h */
    private final int m122166h(View view, OrientationHelper helper) {
        int iMo39973g;
        int iMo39980n;
        if (ViewsKt.m120822f(view)) {
            iMo39973g = helper.mo39970d(view);
            iMo39980n = helper.m39977k().getPosition(view) == 0 ? helper.mo39975i() : helper.m39977k().getWidth() + (this.itemSpacing / 2);
        } else {
            iMo39973g = helper.mo39973g(view);
            iMo39980n = helper.m39977k().getPosition(view) == 0 ? helper.mo39980n() : this.itemSpacing / 2;
        }
        return iMo39973g - iMo39980n;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.m151744j(layoutManager, "layoutManager");
        Intrinsics.m151744j(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = m122166h(targetView, getHorizontalHelper(layoutManager));
        } else if (layoutManager.canScrollVertically()) {
            iArr[1] = m122166h(targetView, getVerticalHelper(layoutManager));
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
}

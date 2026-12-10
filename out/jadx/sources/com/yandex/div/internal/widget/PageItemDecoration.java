package com.yandex.div.internal.widget;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivPagerLayoutMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\b\u0012\b\b\u0003\u0010\f\u001a\u00020\b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\b\b\u0003\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010,\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R\u0014\u0010.\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010(R\u0014\u00100\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R\u0014\u00102\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010(R\u0014\u00104\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010#R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010(R\u0018\u00108\u001a\u00020\b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u00107R\u0018\u0010;\u001a\u00020\b*\u0002098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010:R\u0018\u0010>\u001a\u00020\r*\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010=¨\u0006?"}, m150671d2 = {"Lcom/yandex/div/internal/widget/PageItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Lcom/yandex/div2/DivPagerLayoutMode;", "layoutMode", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", "", "parentSize", "itemSpacing", "orientation", "<init>", "(Lcom/yandex/div2/DivPagerLayoutMode;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;FFFFIFI)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "a", "Landroid/util/DisplayMetrics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "c", "F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "I", "h", "i", "j", "paddingLeftInt", CampaignEx.JSON_KEY_AD_K, "paddingRightInt", "l", "paddingTopInt", "m", "paddingBottomInt", C13832nb.f102296q, "maxPadding", "o", "offset", "(Lcom/yandex/div2/DivPagerLayoutMode;)F", "pageOffset", "Lcom/yandex/div2/DivPagerLayoutMode$NeighbourPageSize;", "(Lcom/yandex/div2/DivPagerLayoutMode$NeighbourPageSize;)F", "fixedWidth", "Lcom/yandex/div2/DivPagerLayoutMode$PageSize;", "(Lcom/yandex/div2/DivPagerLayoutMode$PageSize;)I", "percentageWidth", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class PageItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DisplayMetrics metrics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float paddingLeft;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float paddingRight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float paddingTop;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float paddingBottom;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int parentSize;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float itemSpacing;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int orientation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int paddingLeftInt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final int paddingRightInt;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int paddingTopInt;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int paddingBottomInt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final float maxPadding;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int offset;

    public PageItemDecoration(DivPagerLayoutMode layoutMode, DisplayMetrics metrics, ExpressionResolver resolver, float f3, float f4, float f5, float f6, int i3, float f7, int i4) {
        Intrinsics.m151744j(layoutMode, "layoutMode");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        this.metrics = metrics;
        this.resolver = resolver;
        this.paddingLeft = f3;
        this.paddingRight = f4;
        this.paddingTop = f5;
        this.paddingBottom = f6;
        this.parentSize = i3;
        this.itemSpacing = f7;
        this.orientation = i4;
        this.paddingLeftInt = MathKt.m151831d(f3);
        this.paddingRightInt = MathKt.m151831d(f4);
        this.paddingTopInt = MathKt.m151831d(f5);
        this.paddingBottomInt = MathKt.m151831d(f6);
        this.maxPadding = i4 == 1 ? Math.max(f6, f5) : Math.max(f3, f4);
        this.offset = MathKt.m151831d(m123748b(layoutMode));
    }

    /* JADX INFO: renamed from: a */
    private final float m123747a(DivPagerLayoutMode.NeighbourPageSize neighbourPageSize) {
        return BaseDivViewExtensionsKt.m121324G0(neighbourPageSize.getValue().neighbourPageWidth, this.metrics, this.resolver);
    }

    /* JADX INFO: renamed from: b */
    private final float m123748b(DivPagerLayoutMode divPagerLayoutMode) {
        if (divPagerLayoutMode instanceof DivPagerLayoutMode.NeighbourPageSize) {
            return Math.max(m123747a((DivPagerLayoutMode.NeighbourPageSize) divPagerLayoutMode) + this.itemSpacing, this.maxPadding / 2);
        }
        if (divPagerLayoutMode instanceof DivPagerLayoutMode.PageSize) {
            return (this.parentSize * (1 - (m123749c((DivPagerLayoutMode.PageSize) divPagerLayoutMode) / 100.0f))) / 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    private final int m123749c(DivPagerLayoutMode.PageSize pageSize) {
        return (int) ((Number) pageSize.getValue().pageWidth.value.mo124184c(this.resolver)).doubleValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.m151744j(outRect, "outRect");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(state, "state");
        int i3 = this.orientation;
        if (i3 == 0) {
            int i4 = this.offset;
            outRect.set(i4, this.paddingTopInt, i4, this.paddingBottomInt);
            return;
        }
        if (i3 == 1) {
            int i5 = this.paddingLeftInt;
            int i6 = this.offset;
            outRect.set(i5, i6, this.paddingRightInt, i6);
            return;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Unsupported orientation: " + this.orientation);
        }
    }
}

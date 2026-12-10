package com.yandex.div.core.view2.divs.gallery;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivGallery;
import com.yandex.div2.DivSize;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0017J7\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J7\u0010.\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010%J\u001b\u00101\u001a\u00020#2\n\u00100\u001a\u00060/R\u00020\u0005H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u00104J#\u00105\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00052\n\u00100\u001a\u00060/R\u00020\u0005H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020#2\u0006\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b<\u00108J\u0017\u0010=\u001a\u00020#2\u0006\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010;J7\u0010>\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010%J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\u0017J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0017J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0017J\u0019\u0010B\u001a\u0004\u0018\u00010\u001d2\u0006\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\tH\u0016¢\u0006\u0004\bF\u0010\u0017J\u000f\u0010G\u001a\u00020\tH\u0016¢\u0006\u0004\bG\u0010\u0017J\u001f\u0010J\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ'\u0010M\u001a\u00020#2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010L\u001a\u00020\t2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR*\u0010a\u001a\u0012\u0012\u0004\u0012\u00020\u001d0[j\b\u0012\u0004\u0012\u00020\u001d`\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0017R\u0014\u0010e\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0017¨\u0006f"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGridLayoutManager;", "Landroidx/recyclerview/widget/StaggeredGridLayoutManager;", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper;", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Landroidx/recyclerview/widget/RecyclerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivGallery;", TtmlNode.TAG_DIV, "", "orientation", "<init>", "(Lcom/yandex/div/core/view2/BindingContext;Landroidx/recyclerview/widget/RecyclerView;Lcom/yandex/div2/DivGallery;I)V", "alongOrientation", "b1", "(I)I", C14170v8.h.f104147L, "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "u", "(I)Lcom/yandex/div/internal/core/DivItemBuilderResult;", "c1", "()Lcom/yandex/div/core/view2/divs/gallery/DivGridLayoutManager;", "getPaddingStart", "()I", "getPaddingEnd", "getPaddingLeft", "getPaddingTop", "getPaddingRight", "getPaddingBottom", "Landroid/view/View;", "child", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "layoutDecorated", "(Landroid/view/View;IIII)V", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onLayoutCompleted", "(Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/graphics/Rect;", "outRect", "calculateItemDecorationsForChild", "(Landroid/view/View;Landroid/graphics/Rect;)V", "layoutDecoratedWithMargins", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "recycler", "removeAndRecycleAllViews", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromWindow", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "detachView", "(Landroid/view/View;)V", "index", "detachViewAt", "(I)V", "removeView", "removeViewAt", CampaignEx.JSON_KEY_AD_Q, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "l", "w", "v", "(I)Landroid/view/View;", "x", "(Landroid/view/View;)I", C13832nb.f102296q, "C", "Lcom/yandex/div/core/view2/divs/gallery/ScrollPosition;", "scrollPosition", "e", "(ILcom/yandex/div/core/view2/divs/gallery/ScrollPosition;)V", "offset", "g", "(IILcom/yandex/div/core/view2/divs/gallery/ScrollPosition;)V", "F", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext", "()Lcom/yandex/div/core/view2/BindingContext;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/recyclerview/widget/RecyclerView;", "getView", "()Landroidx/recyclerview/widget/RecyclerView;", "H", "Lcom/yandex/div2/DivGallery;", "getDiv", "()Lcom/yandex/div2/DivGallery;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "I", "Ljava/util/HashSet;", "Y0", "()Ljava/util/HashSet;", "childrenToRelayout", "a1", "itemSpacing", "Z0", "crossSpacing", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivGridLayoutManager extends StaggeredGridLayoutManager implements DivGalleryItemHelper {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final BindingContext bindingContext;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final RecyclerView view;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DivGallery div;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final HashSet childrenToRelayout;

    /* JADX WARN: Illegal instructions before constructor call */
    public DivGridLayoutManager(BindingContext bindingContext, RecyclerView view, DivGallery div, int i3) {
        int i4;
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Expression expression = div.columnCount;
        if (expression != null) {
            long jLongValue = ((Number) expression.mo124184c(bindingContext.getExpressionResolver())).longValue();
            long j3 = jLongValue >> 31;
            if (j3 == 0 || j3 == -1) {
                i4 = (int) jLongValue;
            } else {
                KAssert kAssert = KAssert.f135472a;
                if (Assert.m123228q()) {
                    Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                }
                i4 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
        } else {
            i4 = 1;
        }
        super(i4, i3);
        this.bindingContext = bindingContext;
        this.view = view;
        this.div = div;
        this.childrenToRelayout = new HashSet();
    }

    /* JADX INFO: renamed from: Z0 */
    private final int m122080Z0() {
        Expression expression = getDiv().crossSpacing;
        if (expression == null) {
            return m122081a1();
        }
        Long lValueOf = Long.valueOf(((Number) expression.mo124184c(getBindingContext().getExpressionResolver())).longValue());
        DisplayMetrics displayMetrics = getView().getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "view.resources.displayMetrics");
        return BaseDivViewExtensionsKt.m121325H(lValueOf, displayMetrics);
    }

    /* JADX INFO: renamed from: a1 */
    private final int m122081a1() {
        Long l2 = (Long) getDiv().itemSpacing.mo124184c(getBindingContext().getExpressionResolver());
        DisplayMetrics displayMetrics = getView().getResources().getDisplayMetrics();
        Intrinsics.m151743i(displayMetrics, "view.resources.displayMetrics");
        return BaseDivViewExtensionsKt.m121325H(l2, displayMetrics);
    }

    /* JADX INFO: renamed from: b1 */
    private final int m122082b1(int alongOrientation) {
        return alongOrientation == getOrientation() ? m122081a1() : m122080Z0();
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: B */
    public /* synthetic */ void mo39733B(int i3, ScrollPosition scrollPosition, int i4) {
        DivGalleryItemHelper.CC.m122065l(this, i3, scrollPosition, i4);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: C */
    public int mo39734C() {
        return getOrientation();
    }

    /* JADX INFO: renamed from: P0 */
    public /* synthetic */ void m122083P0(View view) {
        DivGalleryItemHelper.CC.m122054a(this, view);
    }

    /* JADX INFO: renamed from: Q0 */
    public /* synthetic */ void m122084Q0(int i3) {
        DivGalleryItemHelper.CC.m122055b(this, i3);
    }

    /* JADX INFO: renamed from: R0 */
    public /* synthetic */ void m122085R0(View view, int i3, int i4, int i5, int i6) {
        DivGalleryItemHelper.CC.m122056c(this, view, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: S0 */
    public /* synthetic */ void m122086S0(RecyclerView recyclerView) {
        DivGalleryItemHelper.CC.m122058e(this, recyclerView);
    }

    /* JADX INFO: renamed from: T0 */
    public /* synthetic */ void m122087T0(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        DivGalleryItemHelper.CC.m122059f(this, recyclerView, recycler);
    }

    /* JADX INFO: renamed from: U0 */
    public /* synthetic */ void m122088U0(RecyclerView.State state) {
        DivGalleryItemHelper.CC.m122060g(this, state);
    }

    /* JADX INFO: renamed from: V0 */
    public /* synthetic */ void m122089V0(RecyclerView.Recycler recycler) {
        DivGalleryItemHelper.CC.m122061h(this, recycler);
    }

    /* JADX INFO: renamed from: W0 */
    public /* synthetic */ void m122090W0(View view) {
        DivGalleryItemHelper.CC.m122062i(this, view);
    }

    /* JADX INFO: renamed from: X0 */
    public /* synthetic */ void m122091X0(int i3) {
        DivGalleryItemHelper.CC.m122063j(this, i3);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: Y0, reason: from getter and merged with bridge method [inline-methods] */
    public HashSet mo39760y() {
        return this.childrenToRelayout;
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo39735a(View view, int i3, int i4, int i5, int i6, boolean z2) {
        DivGalleryItemHelper.CC.m122057d(this, view, i3, i4, i5, i6, z2);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public DivGridLayoutManager mo39752t() {
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void calculateItemDecorationsForChild(View child, Rect outRect) {
        DivItemBuilderResult divItemBuilderResultMo39754u;
        Intrinsics.m151744j(child, "child");
        Intrinsics.m151744j(outRect, "outRect");
        super.calculateItemDecorationsForChild(child, outRect);
        int iMo39759x = mo39759x(child);
        if (iMo39759x == -1 || (divItemBuilderResultMo39754u = mo39754u(iMo39759x)) == null) {
            return;
        }
        DivBase divBaseM124531d = divItemBuilderResultMo39754u.m123281c().m124531d();
        boolean z2 = divBaseM124531d.getHeight() instanceof DivSize.Fixed;
        boolean z3 = divBaseM124531d.getWidth() instanceof DivSize.Fixed;
        int iM122082b1 = 0;
        boolean z4 = m40209q0() > 1;
        int iM122082b2 = (z2 && z4) ? m122082b1(1) / 2 : 0;
        if (z3 && z4) {
            iM122082b1 = m122082b1(0) / 2;
        }
        outRect.set(outRect.left - iM122082b1, outRect.top - iM122082b2, outRect.right - iM122082b1, outRect.bottom - iM122082b2);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: d */
    public int mo39736d() {
        int[] iArr = new int[RangesKt.m151903d(getItemCount(), m40209q0())];
        m40201Z(iArr);
        return ArraysKt.m150992o0(iArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachView(View child) {
        Intrinsics.m151744j(child, "child");
        super.detachView(child);
        m122083P0(child);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void detachViewAt(int index) {
        super.detachViewAt(index);
        m122084Q0(index);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: e */
    public void mo39737e(int position, ScrollPosition scrollPosition) {
        Intrinsics.m151744j(scrollPosition, "scrollPosition");
        DivGalleryItemHelper.CC.m122068o(this, position, scrollPosition, 0, 4, null);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: g */
    public void mo39738g(int position, int offset, ScrollPosition scrollPosition) {
        Intrinsics.m151744j(scrollPosition, "scrollPosition");
        mo39733B(position, scrollPosition, offset);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    public BindingContext getBindingContext() {
        return this.bindingContext;
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    public DivGallery getDiv() {
        return this.div;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingBottom() {
        return super.getPaddingBottom() - (m122082b1(1) / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingEnd() {
        return super.getPaddingEnd() - (m122081a1() / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingLeft() {
        return super.getPaddingLeft() - (m122082b1(0) / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingRight() {
        return super.getPaddingRight() - (m122082b1(0) / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingStart() {
        return super.getPaddingStart() - (m122081a1() / 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getPaddingTop() {
        return super.getPaddingTop() - (m122082b1(1) / 2);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    public RecyclerView getView() {
        return this.view;
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void mo39739i(View view, boolean z2) {
        DivGalleryItemHelper.CC.m122066m(this, view, z2);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: l */
    public int mo39741l() {
        int[] iArr = new int[RangesKt.m151903d(getItemCount(), m40209q0())];
        m40205e0(iArr);
        return ArraysKt.m150992o0(iArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void layoutDecorated(View child, int left, int top, int right, int bottom) {
        Intrinsics.m151744j(child, "child");
        super.layoutDecorated(child, left, top, right, bottom);
        m122085R0(child, left, top, right, bottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void layoutDecoratedWithMargins(View child, int left, int top, int right, int bottom) {
        Intrinsics.m151744j(child, "child");
        DivGalleryItemHelper.CC.m122067n(this, child, left, top, right, bottom, false, 32, null);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: n */
    public int mo39744n() {
        return getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) {
        Intrinsics.m151744j(view, "view");
        super.onAttachedToWindow(view);
        m122086S0(view);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(recycler, "recycler");
        super.onDetachedFromWindow(view, recycler);
        m122087T0(view, recycler);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        m122088U0(state);
        super.onLayoutCompleted(state);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: q */
    public void mo39748q(View child, int left, int top, int right, int bottom) {
        Intrinsics.m151744j(child, "child");
        super.layoutDecoratedWithMargins(child, left, top, right, bottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void removeAndRecycleAllViews(RecyclerView.Recycler recycler) {
        Intrinsics.m151744j(recycler, "recycler");
        m122089V0(recycler);
        super.removeAndRecycleAllViews(recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void removeView(View child) {
        Intrinsics.m151744j(child, "child");
        super.removeView(child);
        m122090W0(child);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void removeViewAt(int index) {
        super.removeViewAt(index);
        m122091X0(index);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: u */
    public DivItemBuilderResult mo39754u(int position) {
        RecyclerView.Adapter adapter = getView().getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter");
        return (DivItemBuilderResult) CollectionsKt.m151154x0(((DivGalleryAdapter) adapter).getVisibleItems(), position);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: v */
    public View mo39756v(int index) {
        return getChildAt(index);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: w */
    public int mo39758w() {
        int[] iArr = new int[RangesKt.m151903d(getItemCount(), m40209q0())];
        m40206g0(iArr);
        return ArraysKt.m150948N0(iArr);
    }

    @Override // com.yandex.div.core.view2.divs.gallery.DivGalleryItemHelper
    /* JADX INFO: renamed from: x */
    public int mo39759x(View child) {
        Intrinsics.m151744j(child, "child");
        return getPosition(child);
    }
}

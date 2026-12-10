package com.yandex.div.core.view2.divs.pager;

import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivPageTransformation;
import com.yandex.div2.DivPageTransformationOverlap;
import com.yandex.div2.DivPageTransformationSlide;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivPagerLayoutMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u0011*\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016Ja\u0010\u001f\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010#\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\"J#\u0010'\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010)\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010,J'\u00101\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u00112\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b:\u00108J\u000f\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u00108J\u001f\u0010<\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\"J\u000f\u0010=\u001a\u00020\u0011H\u0000¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010AR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u001c\u0010F\u001a\n D*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010HR\u0014\u0010K\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010JR\u0016\u0010L\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010JR\u0016\u0010M\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010JR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010OR\u0016\u0010T\u001a\u0004\u0018\u00010Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010UR\u0016\u0010W\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010UR\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010JR\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010JR\u0016\u0010Z\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010UR\u0016\u0010[\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010JR\u0016\u0010]\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010JR\u0016\u0010_\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010J¨\u0006`"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/DivPagerPageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivPager;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Landroid/util/SparseArray;", "", "pageTranslations", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/util/SparseArray;)V", "Lcom/yandex/div2/DivPageTransformationSlide;", "Landroid/view/View;", "page", C14170v8.h.f104147L, "", "c", "(Lcom/yandex/div2/DivPageTransformationSlide;Landroid/view/View;F)V", "Lcom/yandex/div2/DivPageTransformationOverlap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivPageTransformationOverlap;Landroid/view/View;F)V", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAnimationInterpolator;", "interpolator", "", "nextPageAlpha", "nextPageScale", "previousPageAlpha", "previousPageScale", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;FLcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "f", "(Landroid/view/View;F)V", "g", "", "pagePosition", "offset", "e", "(Landroid/view/View;IF)V", "interpolatedValue", "cornerAlpha", "h", "(Landroid/view/View;FD)V", "cornerScale", "i", "value1", "value2", TtmlNode.TAG_P, "(DDF)D", "", "forced", "j", "(Z)V", "m", "()F", "o", "l", C13832nb.f102296q, "a", CampaignEx.JSON_KEY_AD_Q, "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "Lcom/yandex/div2/DivPager;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Landroid/util/SparseArray;", "Landroid/util/DisplayMetrics;", "kotlin.jvm.PlatformType", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div2/DivPager$Orientation;", "Lcom/yandex/div2/DivPager$Orientation;", "orientation", "F", "itemSpacing", "startPadding", "endPadding", "Landroidx/viewpager2/widget/ViewPager2;", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Landroidx/recyclerview/widget/RecyclerView;", CampaignEx.JSON_KEY_AD_K, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "I", "parentSize", "itemsCount", "neighbourItemSize", "onScreenPages", "scrollRange", "scrollPositionOnLastScreen", "r", "scrollPositionOnFirstScreen", "s", "scrollPositionForLastItemDiff", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivPagerPageTransformer implements ViewPager2.PageTransformer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivPagerView view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivPager div;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ExpressionResolver resolver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SparseArray pageTranslations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DisplayMetrics metrics;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DivPager.Orientation orientation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final float itemSpacing;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float startPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float endPadding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ViewPager2 viewPager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int parentSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int itemsCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float neighbourItemSize;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float onScreenPages;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int scrollRange;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float scrollPositionOnLastScreen;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private float scrollPositionOnFirstScreen;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float scrollPositionForLastItemDiff;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133776a;

        static {
            int[] iArr = new int[DivPager.Orientation.values().length];
            try {
                iArr[DivPager.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivPager.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f133776a = iArr;
        }
    }

    public DivPagerPageTransformer(DivPagerView view, DivPager div, ExpressionResolver resolver, SparseArray pageTranslations) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(pageTranslations, "pageTranslations");
        this.view = view;
        this.div = div;
        this.resolver = resolver;
        this.pageTranslations = pageTranslations;
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        this.metrics = metrics;
        this.orientation = (DivPager.Orientation) div.orientation.mo124184c(resolver);
        DivFixedSize divFixedSize = div.itemSpacing;
        Intrinsics.m151743i(metrics, "metrics");
        this.itemSpacing = BaseDivViewExtensionsKt.m121324G0(divFixedSize, metrics, resolver);
        this.viewPager = view.getViewPager();
        RecyclerView recyclerView = view.getRecyclerView();
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(((int) Math.ceil(this.onScreenPages)) + 2);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m122133b(DivPageTransformationOverlap divPageTransformationOverlap, View view, float f3) {
        m122135d(view, f3, divPageTransformationOverlap.interpolator, divPageTransformationOverlap.nextPageAlpha, divPageTransformationOverlap.nextPageScale, divPageTransformationOverlap.previousPageAlpha, divPageTransformationOverlap.previousPageScale);
        if (f3 > 0.0f || (f3 < 0.0f && ((Boolean) divPageTransformationOverlap.reversedStackingOrder.mo124184c(this.resolver)).booleanValue())) {
            m122137f(view, f3);
            view.setTranslationZ(0.0f);
        } else {
            m122138g(view, f3);
            view.setTranslationZ(-Math.abs(f3));
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m122134c(DivPageTransformationSlide divPageTransformationSlide, View view, float f3) {
        m122135d(view, f3, divPageTransformationSlide.interpolator, divPageTransformationSlide.nextPageAlpha, divPageTransformationSlide.nextPageScale, divPageTransformationSlide.previousPageAlpha, divPageTransformationSlide.previousPageScale);
        m122137f(view, f3);
    }

    /* JADX INFO: renamed from: d */
    private final void m122135d(View view, float f3, Expression expression, Expression expression2, Expression expression3, Expression expression4, Expression expression5) {
        float interpolation = 1 - DivUtilKt.m120769c((DivAnimationInterpolator) expression.mo124184c(this.resolver)).getInterpolation(Math.abs(RangesKt.m151906g(RangesKt.m151902c(f3, -1.0f), 1.0f)));
        if (f3 > 0.0f) {
            m122139h(view, interpolation, ((Number) expression2.mo124184c(this.resolver)).doubleValue());
            m122140i(view, interpolation, ((Number) expression3.mo124184c(this.resolver)).doubleValue());
        } else {
            m122139h(view, interpolation, ((Number) expression4.mo124184c(this.resolver)).doubleValue());
            m122140i(view, interpolation, ((Number) expression5.mo124184c(this.resolver)).doubleValue());
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m122136e(View view, int i3, float f3) {
        this.pageTranslations.put(i3, Float.valueOf(f3));
        if (this.orientation == DivPager.Orientation.HORIZONTAL) {
            view.setTranslationX(f3);
        } else {
            view.setTranslationY(f3);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m122137f(View view, float f3) {
        RecyclerView.LayoutManager layoutManager;
        float f4;
        float f5;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        int position = layoutManager.getPosition(view);
        float fM122145n = m122145n();
        DivPageTransformation divPageTransformation = this.div.pageTransformation;
        float f6 = 0.0f;
        if (!((divPageTransformation != null ? divPageTransformation.m127141b() : null) instanceof DivPageTransformationOverlap) && !((Boolean) this.div.infiniteScroll.mo124184c(this.resolver)).booleanValue()) {
            if (fM122145n < Math.abs(this.scrollPositionOnFirstScreen)) {
                f4 = fM122145n + this.scrollPositionOnFirstScreen;
                f5 = this.onScreenPages;
            } else if (fM122145n > Math.abs(this.scrollPositionOnLastScreen + this.scrollPositionForLastItemDiff)) {
                f4 = fM122145n - this.scrollPositionOnLastScreen;
                f5 = this.onScreenPages;
            }
            f6 = f4 / f5;
        }
        float f7 = f6 - (f3 * ((this.neighbourItemSize * 2) - this.itemSpacing));
        if (ViewsKt.m120822f(this.view) && this.orientation == DivPager.Orientation.HORIZONTAL) {
            f7 = -f7;
        }
        m122136e(view, position, f7);
    }

    /* JADX INFO: renamed from: g */
    private final void m122138g(View view, float f3) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        int position = layoutManager.getPosition(view);
        float fM122145n = m122145n() / this.onScreenPages;
        float f4 = this.neighbourItemSize;
        float f5 = 2;
        float f6 = (fM122145n - (f3 * (f4 * f5))) - (position * (this.parentSize - (f4 * f5)));
        if (ViewsKt.m120822f(this.view) && this.orientation == DivPager.Orientation.HORIZONTAL) {
            f6 = -f6;
        }
        m122136e(view, position, f6);
    }

    /* JADX INFO: renamed from: h */
    private final void m122139h(View view, float f3, double d3) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = this.recyclerView.getAdapter();
        DivPagerAdapter divPagerAdapter = adapter instanceof DivPagerAdapter ? (DivPagerAdapter) adapter : null;
        if (divPagerAdapter == null) {
            return;
        }
        view.setAlpha((float) m122147p(((Number) ((DivItemBuilderResult) divPagerAdapter.getItemsToShow().get(childAdapterPosition)).m123281c().m124531d().getAlpha().mo124184c(this.resolver)).doubleValue(), d3, f3));
    }

    /* JADX INFO: renamed from: i */
    private final void m122140i(View view, float f3, double d3) {
        if (d3 == 1.0d) {
            return;
        }
        float fM122147p = (float) m122147p(1.0d, d3, f3);
        view.setScaleX(fM122147p);
        view.setScaleY(fM122147p);
    }

    /* JADX INFO: renamed from: j */
    private final void m122141j(boolean forced) {
        RecyclerView.Adapter adapter;
        DivPager.Orientation orientation = this.orientation;
        int[] iArr = WhenMappings.f133776a;
        Integer numValueOf = null;
        if (iArr[orientation.ordinal()] == 1) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                numValueOf = Integer.valueOf(recyclerView.computeHorizontalScrollRange());
            }
        } else {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 != null) {
                numValueOf = Integer.valueOf(recyclerView2.computeVerticalScrollRange());
            }
        }
        int itemCount = 0;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        int width = iArr[this.orientation.ordinal()] == 1 ? this.viewPager.getWidth() : this.viewPager.getHeight();
        if (iIntValue == this.scrollRange && width == this.parentSize && !forced) {
            return;
        }
        this.scrollRange = iIntValue;
        this.parentSize = width;
        this.startPadding = m122146o();
        this.endPadding = m122143l();
        this.neighbourItemSize = m122144m();
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null && (adapter = recyclerView3.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        }
        this.itemsCount = itemCount;
        int i3 = this.parentSize;
        float f3 = this.neighbourItemSize;
        float f4 = i3 - (2 * f3);
        float f5 = i3 / f4;
        this.onScreenPages = f5;
        float f6 = itemCount > 0 ? this.scrollRange / itemCount : 0.0f;
        float f7 = this.endPadding;
        float f8 = (this.startPadding / f4) * f6;
        float f9 = (f3 / f4) * f6;
        this.scrollPositionOnLastScreen = (this.scrollRange - (f6 * f5)) + f9 + ((f7 / f4) * f6);
        this.scrollPositionForLastItemDiff = f3 > f7 ? ((f7 - f3) * 0.0f) / f4 : 0.0f;
        this.scrollPositionOnFirstScreen = ViewsKt.m120822f(this.view) ? f8 - f9 : (this.parentSize * (this.startPadding - this.neighbourItemSize)) / f4;
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ void m122142k(DivPagerPageTransformer divPagerPageTransformer, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        divPagerPageTransformer.m122141j(z2);
    }

    /* JADX INFO: renamed from: l */
    private final float m122143l() {
        DivEdgeInsets paddings = this.div.getPaddings();
        if (paddings == null) {
            return 0.0f;
        }
        if (this.orientation == DivPager.Orientation.VERTICAL) {
            Number number = (Number) paddings.bottom.mo124184c(this.resolver);
            DisplayMetrics metrics = this.metrics;
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number, metrics);
        }
        Expression expression = paddings.end;
        if (expression != null) {
            Long l2 = expression != null ? (Long) expression.mo124184c(this.resolver) : null;
            DisplayMetrics metrics2 = this.metrics;
            Intrinsics.m151743i(metrics2, "metrics");
            return BaseDivViewExtensionsKt.m121329J(l2, metrics2);
        }
        if (ViewsKt.m120822f(this.view)) {
            Number number2 = (Number) paddings.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(this.resolver);
            DisplayMetrics metrics3 = this.metrics;
            Intrinsics.m151743i(metrics3, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number2, metrics3);
        }
        Number number3 = (Number) paddings.right.mo124184c(this.resolver);
        DisplayMetrics metrics4 = this.metrics;
        Intrinsics.m151743i(metrics4, "metrics");
        return BaseDivViewExtensionsKt.m121329J(number3, metrics4);
    }

    /* JADX INFO: renamed from: m */
    private final float m122144m() {
        DivPagerLayoutMode divPagerLayoutMode = this.div.layoutMode;
        if (!(divPagerLayoutMode instanceof DivPagerLayoutMode.NeighbourPageSize)) {
            if (divPagerLayoutMode instanceof DivPagerLayoutMode.PageSize) {
                return (this.parentSize * (1 - (((int) ((Number) ((DivPagerLayoutMode.PageSize) divPagerLayoutMode).getValue().pageWidth.value.mo124184c(this.resolver)).doubleValue()) / 100.0f))) / 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        float fMax = Math.max(this.startPadding, this.endPadding);
        DivFixedSize divFixedSize = ((DivPagerLayoutMode.NeighbourPageSize) divPagerLayoutMode).getValue().neighbourPageWidth;
        DisplayMetrics metrics = this.metrics;
        Intrinsics.m151743i(metrics, "metrics");
        return Math.max(BaseDivViewExtensionsKt.m121324G0(divFixedSize, metrics, this.resolver) + this.itemSpacing, fMax / 2);
    }

    /* JADX INFO: renamed from: n */
    private final float m122145n() {
        int iComputeHorizontalScrollOffset;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            return 0.0f;
        }
        int i3 = WhenMappings.f133776a[this.orientation.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iComputeHorizontalScrollOffset = recyclerView.computeVerticalScrollOffset();
        } else {
            if (ViewsKt.m120822f(this.view)) {
                return (this.parentSize * (this.itemsCount - 1)) - recyclerView.computeHorizontalScrollOffset();
            }
            iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        }
        return iComputeHorizontalScrollOffset;
    }

    /* JADX INFO: renamed from: o */
    private final float m122146o() {
        DivEdgeInsets paddings = this.div.getPaddings();
        if (paddings == null) {
            return 0.0f;
        }
        if (this.orientation == DivPager.Orientation.VERTICAL) {
            Number number = (Number) paddings.top.mo124184c(this.resolver);
            DisplayMetrics metrics = this.metrics;
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number, metrics);
        }
        Expression expression = paddings.start;
        if (expression != null) {
            Long l2 = expression != null ? (Long) expression.mo124184c(this.resolver) : null;
            DisplayMetrics metrics2 = this.metrics;
            Intrinsics.m151743i(metrics2, "metrics");
            return BaseDivViewExtensionsKt.m121329J(l2, metrics2);
        }
        if (ViewsKt.m120822f(this.view)) {
            Number number2 = (Number) paddings.right.mo124184c(this.resolver);
            DisplayMetrics metrics3 = this.metrics;
            Intrinsics.m151743i(metrics3, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number2, metrics3);
        }
        Number number3 = (Number) paddings.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(this.resolver);
        DisplayMetrics metrics4 = this.metrics;
        Intrinsics.m151743i(metrics4, "metrics");
        return BaseDivViewExtensionsKt.m121329J(number3, metrics4);
    }

    /* JADX INFO: renamed from: p */
    private final double m122147p(double value1, double value2, float interpolatedValue) {
        return Math.min(value1, value2) + (Math.abs(value2 - value1) * ((double) interpolatedValue));
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    /* JADX INFO: renamed from: a */
    public void mo41367a(View page, float position) {
        Intrinsics.m151744j(page, "page");
        m122142k(this, false, 1, null);
        DivPageTransformation divPageTransformation = this.div.pageTransformation;
        Object objM127141b = divPageTransformation != null ? divPageTransformation.m127141b() : null;
        if (objM127141b instanceof DivPageTransformationSlide) {
            m122134c((DivPageTransformationSlide) objM127141b, page, position);
        } else if (objM127141b instanceof DivPageTransformationOverlap) {
            m122133b((DivPageTransformationOverlap) objM127141b, page, position);
        } else {
            m122137f(page, position);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m122148q() {
        m122141j(true);
    }
}

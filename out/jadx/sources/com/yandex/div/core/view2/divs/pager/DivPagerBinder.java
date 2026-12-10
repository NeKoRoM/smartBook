package com.yandex.div.core.view2.divs.pager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.state.DivViewState;
import com.yandex.div.core.state.PagerState;
import com.yandex.div.core.state.UpdateStateChangePageCallback;
import com.yandex.div.core.util.AccessibilityStateProvider;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.divs.DivBaseBinder;
import com.yandex.div.core.view2.divs.ReleasingViewPool;
import com.yandex.div.core.view2.divs.widgets.DivPagerView;
import com.yandex.div.core.view2.divs.widgets.ParentScrollRestrictor;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.widget.PageItemDecoration;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivCollectionItemBuilder;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivPager;
import com.yandex.div2.DivPagerLayoutMode;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0002\u001b2\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\u0018*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ1\u0010!\u001a\u00020\u0018*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020\u0018*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J+\u0010'\u001a\u00020\u001f*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J+\u0010)\u001a\u00020\u001f*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010(J:\u00103\u001a\u0002022\u0006\u0010+\u001a\u00020*2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110-¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u00180,H\u0002¢\u0006\u0004\b3\u00104J\u001b\u00108\u001a\u00020\u0018*\u0002052\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J#\u0010<\u001a\u00020\u0018*\u00020\u00032\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b<\u0010=J/\u0010@\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010HR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010IR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010JR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010K¨\u0006L"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivPager;", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "pagerIndicatorConnector", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "accessibilityStateProvider", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivViewCreator;Ljavax/inject/Provider;Lcom/yandex/div/core/downloader/DivPatchCache;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;Lcom/yandex/div/core/util/AccessibilityStateProvider;)V", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "e", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "com/yandex/div/core/view2/divs/pager/DivPagerBinder$createInfiniteScrollListener$1", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;)Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder$createInfiniteScrollListener$1;", "Landroid/util/SparseArray;", "", "pageTranslations", "m", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/util/SparseArray;)V", "", "isHorizontal", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;Z)V", "j", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/json/expressions/ExpressionResolver;Z)F", "i", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "_", "observer", "com/yandex/div/core/view2/divs/pager/DivPagerBinder$observeWidthChange$1", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/view2/divs/pager/DivPagerBinder$observeWidthChange$1;", "Landroidx/viewpager2/widget/ViewPager2;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "decoration", "l", "(Landroidx/viewpager2/widget/ViewPager2;Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", "f", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivPager;)V", "Lcom/yandex/div/core/state/DivStatePath;", "path", "g", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivPagerView;Lcom/yandex/div2/DivPager;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivViewCreator;", "c", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/downloader/DivPatchCache;", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivPagerBinder implements DivViewBinder<DivPager, DivPagerView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider divBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final PagerIndicatorConnector pagerIndicatorConnector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AccessibilityStateProvider accessibilityStateProvider;

    public DivPagerBinder(DivBaseBinder baseBinder, DivViewCreator viewCreator, Provider divBinder, DivPatchCache divPatchCache, DivActionBinder divActionBinder, PagerIndicatorConnector pagerIndicatorConnector, AccessibilityStateProvider accessibilityStateProvider) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(pagerIndicatorConnector, "pagerIndicatorConnector");
        Intrinsics.m151744j(accessibilityStateProvider, "accessibilityStateProvider");
        this.baseBinder = baseBinder;
        this.viewCreator = viewCreator;
        this.divBinder = divBinder;
        this.divPatchCache = divPatchCache;
        this.divActionBinder = divActionBinder;
        this.pagerIndicatorConnector = pagerIndicatorConnector;
        this.accessibilityStateProvider = accessibilityStateProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m122118d(DivPagerView divPagerView, DivPager divPager, ExpressionResolver expressionResolver, boolean z2) {
        Expression expression;
        Expression expression2;
        DisplayMetrics metrics = divPagerView.getResources().getDisplayMetrics();
        ViewPager2 viewPager = divPagerView.getViewPager();
        DivPagerLayoutMode divPagerLayoutMode = divPager.layoutMode;
        Intrinsics.m151743i(metrics, "metrics");
        float fM122122i = m122122i(divPagerView, divPager, expressionResolver, z2);
        float fM122123j = m122123j(divPagerView, divPager, expressionResolver, z2);
        DivEdgeInsets paddings = divPager.getPaddings();
        Long l2 = null;
        float fM121329J = BaseDivViewExtensionsKt.m121329J((paddings == null || (expression2 = paddings.top) == null) ? null : (Long) expression2.mo124184c(expressionResolver), metrics);
        DivEdgeInsets paddings2 = divPager.getPaddings();
        if (paddings2 != null && (expression = paddings2.bottom) != null) {
            l2 = (Long) expression.mo124184c(expressionResolver);
        }
        float fM121329J2 = BaseDivViewExtensionsKt.m121329J(l2, metrics);
        ViewPager2 viewPager2 = divPagerView.getViewPager();
        m122125l(viewPager, new PageItemDecoration(divPagerLayoutMode, metrics, expressionResolver, fM122122i, fM122123j, fM121329J, fM121329J2, z2 ? viewPager2.getWidth() : viewPager2.getHeight(), BaseDivViewExtensionsKt.m121324G0(divPager.itemSpacing, metrics, expressionResolver), !z2 ? 1 : 0));
        DivPagerLayoutMode divPagerLayoutMode2 = divPager.layoutMode;
        if (divPagerLayoutMode2 instanceof DivPagerLayoutMode.PageSize) {
            if (((Number) ((DivPagerLayoutMode.PageSize) divPagerLayoutMode2).getValue().pageWidth.value.mo124184c(expressionResolver)).doubleValue() >= 100.0d) {
                return;
            }
        } else {
            if (!(divPagerLayoutMode2 instanceof DivPagerLayoutMode.NeighbourPageSize)) {
                throw new NoWhenBranchMatchedException();
            }
            if (((Number) ((DivPagerLayoutMode.NeighbourPageSize) divPagerLayoutMode2).getValue().neighbourPageWidth.value.mo124184c(expressionResolver)).longValue() <= 0) {
                return;
            }
        }
        if (divPagerView.getViewPager().getOffscreenPageLimit() != 1) {
            divPagerView.getViewPager().setOffscreenPageLimit(1);
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m122119e(final DivPagerView divPagerView, DivPager divPager, ExpressionResolver expressionResolver) {
        View childAt = divPagerView.getViewPager().getChildAt(0);
        Intrinsics.m151742h(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        final RecyclerView recyclerView = (RecyclerView) childAt;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        divPager.infiniteScroll.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerBinder$bindInfiniteScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122128b(boolean z2) {
                RecyclerView.Adapter adapter = divPagerView.getViewPager().getAdapter();
                DivPagerAdapter divPagerAdapter = adapter instanceof DivPagerAdapter ? (DivPagerAdapter) adapter : null;
                if (divPagerAdapter != null) {
                    divPagerAdapter.m122103B(z2);
                }
                if (!z2) {
                    RecyclerView.OnScrollListener onScrollListener = (RecyclerView.OnScrollListener) objectRef.f175969b;
                    if (onScrollListener != null) {
                        recyclerView.removeOnScrollListener(onScrollListener);
                        return;
                    }
                    return;
                }
                RecyclerView.OnScrollListener onScrollListenerM122121h = (RecyclerView.OnScrollListener) objectRef.f175969b;
                if (onScrollListenerM122121h == null) {
                    onScrollListenerM122121h = this.m122121h(divPagerView);
                    objectRef.f175969b = onScrollListenerM122121h;
                }
                recyclerView.addOnScrollListener(onScrollListenerM122121h);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122128b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private final void m122120f(final DivPagerView divPagerView, final BindingContext bindingContext, DivPager divPager) {
        final DivCollectionItemBuilder divCollectionItemBuilder = divPager.itemBuilder;
        if (divCollectionItemBuilder == null) {
            return;
        }
        BaseDivViewExtensionsKt.m121311A(divCollectionItemBuilder, bindingContext.getExpressionResolver(), new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerBinder$bindItemBuilder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122129b(Object it) {
                Intrinsics.m151744j(it, "it");
                DivPagerAdapter divPagerAdapter = (DivPagerAdapter) divPagerView.getViewPager().getAdapter();
                if (divPagerAdapter != null) {
                    divPagerAdapter.m121566t(DivCollectionExtensionsKt.m123259a(divCollectionItemBuilder, bindingContext.getExpressionResolver()));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122129b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.yandex.div.core.view2.divs.pager.DivPagerBinder$createInfiniteScrollListener$1] */
    /* JADX INFO: renamed from: h */
    public final DivPagerBinder$createInfiniteScrollListener$1 m122121h(final DivPagerView divPagerView) {
        return new RecyclerView.OnScrollListener() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerBinder$createInfiniteScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.m151744j(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                RecyclerView.Adapter adapter = divPagerView.getViewPager().getAdapter();
                int itemCount = adapter != null ? adapter.getItemCount() : 0;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition == itemCount - 2 && dx > 0) {
                    recyclerView.scrollToPosition(2);
                } else {
                    if (iFindLastVisibleItemPosition != 1 || dx >= 0) {
                        return;
                    }
                    recyclerView.scrollToPosition(itemCount - 3);
                }
            }
        };
    }

    /* JADX INFO: renamed from: i */
    private final float m122122i(DivPagerView divPagerView, DivPager divPager, ExpressionResolver expressionResolver, boolean z2) {
        Expression expression;
        Long l2;
        Expression expression2;
        DisplayMetrics metrics = divPagerView.getResources().getDisplayMetrics();
        boolean zM120822f = ViewsKt.m120822f(divPagerView);
        DivEdgeInsets paddings = divPager.getPaddings();
        if (paddings == null) {
            return 0.0f;
        }
        if (z2 && zM120822f && (expression2 = paddings.end) != null) {
            l2 = expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null;
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(l2, metrics);
        }
        if (!z2 || zM120822f || (expression = paddings.start) == null) {
            Number number = (Number) paddings.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(expressionResolver);
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number, metrics);
        }
        l2 = expression != null ? (Long) expression.mo124184c(expressionResolver) : null;
        Intrinsics.m151743i(metrics, "metrics");
        return BaseDivViewExtensionsKt.m121329J(l2, metrics);
    }

    /* JADX INFO: renamed from: j */
    private final float m122123j(DivPagerView divPagerView, DivPager divPager, ExpressionResolver expressionResolver, boolean z2) {
        Expression expression;
        Long l2;
        Expression expression2;
        DisplayMetrics metrics = divPagerView.getResources().getDisplayMetrics();
        boolean zM120822f = ViewsKt.m120822f(divPagerView);
        DivEdgeInsets paddings = divPager.getPaddings();
        if (paddings == null) {
            return 0.0f;
        }
        if (z2 && zM120822f && (expression2 = paddings.start) != null) {
            l2 = expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null;
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(l2, metrics);
        }
        if (!z2 || zM120822f || (expression = paddings.end) == null) {
            Number number = (Number) paddings.right.mo124184c(expressionResolver);
            Intrinsics.m151743i(metrics, "metrics");
            return BaseDivViewExtensionsKt.m121329J(number, metrics);
        }
        l2 = expression != null ? (Long) expression.mo124184c(expressionResolver) : null;
        Intrinsics.m151743i(metrics, "metrics");
        return BaseDivViewExtensionsKt.m121329J(l2, metrics);
    }

    /* JADX INFO: renamed from: k */
    private final DivPagerBinder$observeWidthChange$1 m122124k(View view, Function1 observer) {
        return new DivPagerBinder$observeWidthChange$1(view, observer);
    }

    /* JADX INFO: renamed from: l */
    private final void m122125l(ViewPager2 viewPager2, RecyclerView.ItemDecoration itemDecoration) {
        int itemDecorationCount = viewPager2.getItemDecorationCount();
        for (int i3 = 0; i3 < itemDecorationCount; i3++) {
            viewPager2.m41399i(i3);
        }
        viewPager2.m41394a(itemDecoration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m122126m(DivPagerView divPagerView, DivPager divPager, ExpressionResolver expressionResolver, SparseArray sparseArray) {
        divPagerView.setPageTransformer$div_release(new DivPagerPageTransformer(divPagerView, divPager, expressionResolver, sparseArray));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.yandex.div.core.Disposable] */
    /* JADX WARN: Type inference failed for: r0v69, types: [com.yandex.div.core.view2.divs.DivCollectionAdapter] */
    /* JADX WARN: Type inference failed for: r21v0, types: [android.view.View, com.yandex.div.core.view2.divs.widgets.DivPagerView, com.yandex.div.core.widget.ViewPager2Wrapper, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public void m122127g(BindingContext context, final DivPagerView view, final DivPager div, DivStatePath path) {
        int i3;
        int iM122108x;
        Expression expression;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        String id = div.getId();
        if (id != null) {
            this.pagerIndicatorConnector.m122157c(id, view);
        }
        Div2View divView = context.getDivView();
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        DivPager div2 = view.getDiv();
        Object objMo124186f = null;
        if (div == div2) {
            Object adapter = view.getViewPager().getAdapter();
            ?? r2 = adapter instanceof DivPagerAdapter ? (DivPagerAdapter) adapter : null;
            if (r2 == 0) {
                return;
            }
            if (!r2.m121565s(view.getRecyclerView(), this.divPatchCache, context)) {
                DivPagerPageTransformer pageTransformer = view.getPageTransformer();
                if (pageTransformer != null) {
                    pageTransformer.m122148q();
                }
                DivPagerView.OnItemsUpdatedCallback pagerOnItemsCountChange = view.getPagerOnItemsCountChange();
                if (pagerOnItemsCountChange != null) {
                    pagerOnItemsCountChange.mo122320a();
                }
            }
            Div divM120999h0 = divView.m120999h0();
            Object obj = this.divBinder.get();
            Intrinsics.m151743i(obj, "divBinder.get()");
            BaseDivViewExtensionsKt.m121315C(view, divM120999h0, context, expressionResolver, (DivBinder) obj);
            return;
        }
        this.baseBinder.m121553M(context, view, div, div2);
        final SparseArray sparseArray = new SparseArray();
        AccessibilityStateProvider accessibilityStateProvider = this.accessibilityStateProvider;
        Context context2 = view.getContext();
        Intrinsics.m151743i(context2, "view.context");
        boolean zM120716a = accessibilityStateProvider.m120716a(context2);
        view.setRecycledViewPool(new ReleasingViewPool(divView.getReleaseViewVisitor$div_release()));
        List listM123263e = DivCollectionExtensionsKt.m123263e(div, expressionResolver);
        Object obj2 = this.divBinder.get();
        Intrinsics.m151743i(obj2, "divBinder.get()");
        DivPagerAdapter divPagerAdapter = new DivPagerAdapter(listM123263e, context, (DivBinder) obj2, sparseArray, this.viewCreator, path, zM120716a);
        view.getViewPager().setAdapter(divPagerAdapter);
        m122119e(view, div, expressionResolver);
        DivPagerView.OnItemsUpdatedCallback pagerOnItemsCountChange2 = view.getPagerOnItemsCountChange();
        if (pagerOnItemsCountChange2 != null) {
            pagerOnItemsCountChange2.mo122320a();
        }
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerBinder$bindView$reusableObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b */
            public final void m122131b(Object obj3) {
                Intrinsics.m151744j(obj3, "<anonymous parameter 0>");
                boolean z2 = div.orientation.mo124184c(expressionResolver) == DivPager.Orientation.HORIZONTAL ? 1 : 0;
                view.setOrientation(!z2);
                this.m122118d(view, div, expressionResolver, z2);
                this.m122126m(view, div, expressionResolver, sparseArray);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                m122131b(obj3);
                return Unit.f175455a;
            }
        };
        DivEdgeInsets paddings = div.getPaddings();
        view.mo120776c((paddings == null || (expression4 = paddings.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String) == null) ? null : expression4.mo124186f(expressionResolver, function1));
        DivEdgeInsets paddings2 = div.getPaddings();
        view.mo120776c((paddings2 == null || (expression3 = paddings2.right) == null) ? null : expression3.mo124186f(expressionResolver, function1));
        DivEdgeInsets paddings3 = div.getPaddings();
        view.mo120776c((paddings3 == null || (expression2 = paddings3.top) == null) ? null : expression2.mo124186f(expressionResolver, function1));
        DivEdgeInsets paddings4 = div.getPaddings();
        if (paddings4 != null && (expression = paddings4.bottom) != null) {
            objMo124186f = expression.mo124186f(expressionResolver, function1);
        }
        view.mo120776c(objMo124186f);
        view.mo120776c(div.itemSpacing.value.mo124186f(expressionResolver, function1));
        view.mo120776c(div.itemSpacing.unit.mo124186f(expressionResolver, function1));
        view.mo120776c(div.orientation.mo124187g(expressionResolver, function1));
        DivPagerLayoutMode divPagerLayoutMode = div.layoutMode;
        if (divPagerLayoutMode instanceof DivPagerLayoutMode.NeighbourPageSize) {
            DivPagerLayoutMode.NeighbourPageSize neighbourPageSize = (DivPagerLayoutMode.NeighbourPageSize) divPagerLayoutMode;
            view.mo120776c(neighbourPageSize.getValue().neighbourPageWidth.value.mo124186f(expressionResolver, function1));
            view.mo120776c(neighbourPageSize.getValue().neighbourPageWidth.unit.mo124186f(expressionResolver, function1));
        } else if (divPagerLayoutMode instanceof DivPagerLayoutMode.PageSize) {
            view.mo120776c(((DivPagerLayoutMode.PageSize) divPagerLayoutMode).getValue().pageWidth.value.mo124186f(expressionResolver, function1));
            view.mo120776c(m122124k(view.getViewPager(), function1));
        }
        view.setPagerSelectedActionsDispatcher$div_release(new PagerSelectedActionsDispatcher(divView, divPagerAdapter.getItemsToShow(), this.divActionBinder));
        View childAt = view.getViewPager().getChildAt(0);
        Intrinsics.m151742h(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        view.setChangePageCallbackForLogger$div_release(new PageChangeCallback(div, divPagerAdapter.getItemsToShow(), context, (RecyclerView) childAt, view));
        DivViewState currentState = divView.getCurrentState();
        if (currentState != null) {
            String id2 = div.getId();
            if (id2 == null) {
                id2 = String.valueOf(div.hashCode());
            }
            PagerState pagerState = (PagerState) currentState.m120594a(id2);
            view.setChangePageCallbackForState$div_release(new UpdateStateChangePageCallback(id2, currentState));
            if (pagerState != null) {
                iM122108x = pagerState.getCurrentPageIndex();
            } else {
                long jLongValue = ((Number) div.defaultItem.mo124184c(expressionResolver)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i3 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                iM122108x = divPagerAdapter.m122108x(i3);
            }
            view.setCurrentItem$div_release(iM122108x);
        }
        view.mo120776c(div.restrictParentScroll.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerBinder$bindView$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122130b(boolean z2) {
                view.setOnInterceptTouchEventListener(z2 ? ParentScrollRestrictor.f134023a : null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                m122130b(((Boolean) obj3).booleanValue());
                return Unit.f175455a;
            }
        }));
        m122120f(view, context, div);
        if (zM120716a) {
            view.m122316k();
        }
    }
}

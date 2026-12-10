package com.yandex.div.core.view2.divs.gallery;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.DivLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.state.DivViewState;
import com.yandex.div.core.state.GalleryState;
import com.yandex.div.core.state.UpdateStateScrollListener;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.DivBaseBinder;
import com.yandex.div.core.view2.divs.ReleasingViewPool;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.core.view2.divs.widgets.ParentScrollRestrictor;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.widget.PaddingItemDecoration;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivCollectionItemBuilder;
import com.yandex.div2.DivGallery;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B7\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0015*\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001f\u001a\u00020\u0015*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010#\u001a\u00020\u0015*\u00020\u00032\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0015*\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010\u0019J#\u0010&\u001a\u00020\u0015*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J/\u0010*\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0017¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00102¨\u00063"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivGallery;", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "", "scrollInterceptionAngle", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivViewCreator;Ljavax/inject/Provider;Lcom/yandex/div/core/downloader/DivPatchCache;F)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/BindingContext;", "context", "", "i", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div2/DivGallery;Lcom/yandex/div/core/view2/BindingContext;)V", "f", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;)V", "", C14170v8.h.f104147L, "offset", "Lcom/yandex/div/core/view2/divs/gallery/ScrollPosition;", "scrollPosition", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;ILjava/lang/Integer;Lcom/yandex/div/core/view2/divs/gallery/ScrollPosition;)V", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "decoration", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V", "e", "c", "(Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivGallery;)V", "Lcom/yandex/div/core/state/DivStatePath;", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div2/DivGallery;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivViewCreator;", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/downloader/DivPatchCache;", "F", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivGalleryBinder implements DivViewBinder<DivGallery, DivRecyclerView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider divBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float scrollInterceptionAngle;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133645a;

        static {
            int[] iArr = new int[DivGallery.ScrollMode.values().length];
            try {
                iArr[DivGallery.ScrollMode.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivGallery.ScrollMode.PAGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f133645a = iArr;
        }
    }

    public DivGalleryBinder(DivBaseBinder baseBinder, DivViewCreator viewCreator, Provider divBinder, DivPatchCache divPatchCache, float f3) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        this.baseBinder = baseBinder;
        this.viewCreator = viewCreator;
        this.divBinder = divBinder;
        this.divPatchCache = divPatchCache;
        this.scrollInterceptionAngle = f3;
    }

    /* JADX INFO: renamed from: c */
    private final void m122044c(final DivRecyclerView divRecyclerView, final BindingContext bindingContext, DivGallery divGallery) {
        final DivCollectionItemBuilder divCollectionItemBuilder = divGallery.itemBuilder;
        if (divCollectionItemBuilder == null) {
            return;
        }
        BaseDivViewExtensionsKt.m121311A(divCollectionItemBuilder, bindingContext.getExpressionResolver(), new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.gallery.DivGalleryBinder$bindItemBuilder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122051b(Object it) {
                Intrinsics.m151744j(it, "it");
                DivGalleryAdapter divGalleryAdapter = (DivGalleryAdapter) divRecyclerView.getAdapter();
                if (divGalleryAdapter != null) {
                    divGalleryAdapter.m121566t(DivCollectionExtensionsKt.m123259a(divCollectionItemBuilder, bindingContext.getExpressionResolver()));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122051b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private final void m122045e(DivRecyclerView divRecyclerView) {
        int itemDecorationCount = divRecyclerView.getItemDecorationCount();
        while (true) {
            itemDecorationCount--;
            if (-1 >= itemDecorationCount) {
                return;
            } else {
                divRecyclerView.removeItemDecorationAt(itemDecorationCount);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m122046f(final DivRecyclerView divRecyclerView) {
        final RecyclerView.ItemAnimator itemAnimator = divRecyclerView.getItemAnimator();
        divRecyclerView.setItemAnimator(null);
        if (!ViewsKt.m120820d(divRecyclerView) || divRecyclerView.isLayoutRequested()) {
            divRecyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.gallery.DivGalleryBinder$resetAnimatorAndRestoreOnLayout$$inlined$doOnActualLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    if (divRecyclerView.getItemAnimator() == null) {
                        divRecyclerView.setItemAnimator(itemAnimator);
                    }
                }
            });
        } else if (divRecyclerView.getItemAnimator() == null) {
            divRecyclerView.setItemAnimator(itemAnimator);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m122047g(DivRecyclerView divRecyclerView, int i3, Integer num, ScrollPosition scrollPosition) {
        Object layoutManager = divRecyclerView.getLayoutManager();
        DivGalleryItemHelper divGalleryItemHelper = layoutManager instanceof DivGalleryItemHelper ? (DivGalleryItemHelper) layoutManager : null;
        if (num == null && i3 == 0) {
            if (divGalleryItemHelper != null) {
                divGalleryItemHelper.mo39737e(i3, scrollPosition);
            }
        } else if (num != null) {
            if (divGalleryItemHelper != null) {
                divGalleryItemHelper.mo39738g(i3, num.intValue(), scrollPosition);
            }
        } else if (divGalleryItemHelper != null) {
            divGalleryItemHelper.mo39737e(i3, scrollPosition);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m122048h(DivRecyclerView divRecyclerView, RecyclerView.ItemDecoration itemDecoration) {
        m122045e(divRecyclerView);
        divRecyclerView.addItemDecoration(itemDecoration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m122049i(DivRecyclerView view, DivGallery div, BindingContext context) {
        PaddingItemDecoration paddingItemDecoration;
        int visibleItemIndex;
        int paddingRight;
        DisplayMetrics metrics = view.getResources().getDisplayMetrics();
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        int i3 = ((DivGallery.Orientation) div.orientation.mo124184c(expressionResolver)) == DivGallery.Orientation.HORIZONTAL ? 0 : 1;
        boolean z2 = div.scrollbar.mo124184c(expressionResolver) == DivGallery.Scrollbar.AUTO;
        view.setVerticalScrollBarEnabled(z2 && i3 == 1);
        view.setHorizontalScrollBarEnabled(z2 && i3 == 0);
        view.setScrollbarFadingEnabled(false);
        Expression expression = div.columnCount;
        long jLongValue = expression != null ? ((Number) expression.mo124184c(expressionResolver)).longValue() : 1L;
        view.setClipChildren(false);
        if (jLongValue == 1) {
            Long l2 = (Long) div.itemSpacing.mo124184c(expressionResolver);
            Intrinsics.m151743i(metrics, "metrics");
            paddingItemDecoration = new PaddingItemDecoration(0, BaseDivViewExtensionsKt.m121325H(l2, metrics), 0, 0, 0, 0, i3, 61, null);
        } else {
            Long l3 = (Long) div.itemSpacing.mo124184c(expressionResolver);
            Intrinsics.m151743i(metrics, "metrics");
            int iM121325H = BaseDivViewExtensionsKt.m121325H(l3, metrics);
            Expression expression2 = div.crossSpacing;
            if (expression2 == null) {
                expression2 = div.itemSpacing;
            }
            paddingItemDecoration = new PaddingItemDecoration(0, iM121325H, BaseDivViewExtensionsKt.m121325H((Long) expression2.mo124184c(expressionResolver), metrics), 0, 0, 0, i3, 57, null);
        }
        m122048h(view, paddingItemDecoration);
        DivGallery.ScrollMode scrollMode = (DivGallery.ScrollMode) div.scrollMode.mo124184c(expressionResolver);
        view.setScrollMode(scrollMode);
        int i4 = WhenMappings.f133645a[scrollMode.ordinal()];
        if (i4 == 1) {
            PagerSnapStartHelper pagerSnapStartHelper = view.getPagerSnapStartHelper();
            if (pagerSnapStartHelper != null) {
                pagerSnapStartHelper.attachToRecyclerView(null);
            }
        } else if (i4 == 2) {
            Long l4 = (Long) div.itemSpacing.mo124184c(expressionResolver);
            DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
            Intrinsics.m151743i(displayMetrics, "view.resources.displayMetrics");
            int iM121325H2 = BaseDivViewExtensionsKt.m121325H(l4, displayMetrics);
            PagerSnapStartHelper pagerSnapStartHelper2 = view.getPagerSnapStartHelper();
            if (pagerSnapStartHelper2 != null) {
                pagerSnapStartHelper2.m122094h(iM121325H2);
            } else {
                pagerSnapStartHelper2 = new PagerSnapStartHelper(iM121325H2);
                view.setPagerSnapStartHelper(pagerSnapStartHelper2);
            }
            pagerSnapStartHelper2.attachToRecyclerView(view);
        }
        DivGalleryItemHelper divLinearLayoutManager = jLongValue == 1 ? new DivLinearLayoutManager(context, view, div, i3) : new DivGridLayoutManager(context, view, div, i3);
        view.setLayoutManager(divLinearLayoutManager.mo39752t());
        view.setScrollInterceptionAngle(this.scrollInterceptionAngle);
        view.clearOnScrollListeners();
        DivViewState currentState = context.getDivView().getCurrentState();
        if (currentState != null) {
            String id = div.getId();
            if (id == null) {
                id = String.valueOf(div.hashCode());
            }
            GalleryState galleryState = (GalleryState) currentState.m120594a(id);
            if (galleryState != null) {
                visibleItemIndex = galleryState.getVisibleItemIndex();
            } else {
                long jLongValue2 = ((Number) div.defaultItem.mo124184c(expressionResolver)).longValue();
                long j3 = jLongValue2 >> 31;
                if (j3 == 0 || j3 == -1) {
                    visibleItemIndex = (int) jLongValue2;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue2 + "' to Int");
                    }
                    visibleItemIndex = jLongValue2 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
            }
            if (galleryState != null) {
                paddingRight = galleryState.getScrollOffset();
            } else {
                paddingRight = ViewsKt.m120822f(view) ? view.getPaddingRight() : view.getPaddingLeft();
            }
            m122047g(view, visibleItemIndex, Integer.valueOf(paddingRight), ScrollPositionKt.m122096a(scrollMode));
            view.addOnScrollListener(new UpdateStateScrollListener(id, currentState, divLinearLayoutManager));
        }
        view.addOnScrollListener(new DivGalleryScrollListener(context, view, divLinearLayoutManager, div));
        view.setOnInterceptTouchEventListener(((Boolean) div.restrictParentScroll.mo124184c(expressionResolver)).booleanValue() ? ParentScrollRestrictor.f134023a : null);
    }

    /* JADX INFO: renamed from: d */
    public void m122050d(final BindingContext context, final DivRecyclerView view, final DivGallery div, DivStatePath path) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        final Div2View divView = context.getDivView();
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        DivGallery div2 = view != null ? view.getDiv() : null;
        if (div == div2) {
            RecyclerView.Adapter adapter = view.getAdapter();
            DivGalleryAdapter divGalleryAdapter = adapter instanceof DivGalleryAdapter ? (DivGalleryAdapter) adapter : null;
            if (divGalleryAdapter == null) {
                return;
            }
            divGalleryAdapter.m121565s(view, this.divPatchCache, context);
            Div divM120999h0 = divView.m120999h0();
            Object obj = this.divBinder.get();
            Intrinsics.m151743i(obj, "divBinder.get()");
            BaseDivViewExtensionsKt.m121315C(view, divM120999h0, context, expressionResolver, (DivBinder) obj);
            return;
        }
        this.baseBinder.m121553M(context, view, div, div2);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.gallery.DivGalleryBinder$bindView$reusableObserver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122053b(Object obj2) {
                Intrinsics.m151744j(obj2, "<anonymous parameter 0>");
                this.f133653g.m122049i(view, div, context);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                m122053b(obj2);
                return Unit.f175455a;
            }
        };
        view.mo120776c(div.orientation.mo124186f(expressionResolver, function1));
        view.mo120776c(div.scrollbar.mo124186f(expressionResolver, function1));
        view.mo120776c(div.scrollMode.mo124186f(expressionResolver, function1));
        view.mo120776c(div.itemSpacing.mo124186f(expressionResolver, function1));
        view.mo120776c(div.restrictParentScroll.mo124186f(expressionResolver, function1));
        Expression expression = div.columnCount;
        if (expression != null) {
            view.mo120776c(expression.mo124186f(expressionResolver, function1));
        }
        view.setRecycledViewPool(new ReleasingViewPool(divView.getReleaseViewVisitor$div_release()));
        view.setScrollingTouchSlop(1);
        view.setClipToPadding(false);
        view.setOverScrollMode(2);
        Function2<View, Div, Unit> function2 = new Function2<View, Div, Unit>() { // from class: com.yandex.div.core.view2.divs.gallery.DivGalleryBinder$bindView$itemStateBinder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m122052b(View itemView, Div div3) {
                Intrinsics.m151744j(itemView, "itemView");
                Intrinsics.m151744j(div3, "<anonymous parameter 1>");
                Div divM120999h1 = divView.m120999h0();
                BindingContext bindingContext = context;
                ExpressionResolver expressionResolver2 = expressionResolver;
                Object obj2 = this.divBinder.get();
                Intrinsics.m151743i(obj2, "divBinder.get()");
                BaseDivViewExtensionsKt.m121315C(itemView, divM120999h1, bindingContext, expressionResolver2, (DivBinder) obj2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                m122052b((View) obj2, (Div) obj3);
                return Unit.f175455a;
            }
        };
        List listM123262d = DivCollectionExtensionsKt.m123262d(div, expressionResolver);
        Object obj2 = this.divBinder.get();
        Intrinsics.m151743i(obj2, "divBinder.get()");
        view.setAdapter(new DivGalleryAdapter(listM123262d, context, (DivBinder) obj2, this.viewCreator, function2, path));
        m122044c(view, context, div);
        m122046f(view);
        m122049i(view, div, context);
    }
}

package com.yandex.div.core.view2.divs;

import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.downloader.DivPatchCache;
import com.yandex.div.core.downloader.DivPatchManager;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivGridLayout;
import com.yandex.div.core.view2.reuse.util.RebindUtilsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivGrid;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B=\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0019\u001a\u00020\u0018*\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0011H\u0002¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010'J/\u0010.\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00104R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00104¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivGridBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivGrid;", "Lcom/yandex/div/core/view2/divs/widgets/DivGridLayout;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/downloader/DivPatchManager;", "divPatchManager", "Lcom/yandex/div/core/downloader/DivPatchCache;", "divPatchCache", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "divViewCreator", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/downloader/DivPatchManager;Lcom/yandex/div/core/downloader/DivPatchCache;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontalAlignment", "Lcom/yandex/div2/DivAlignmentVertical;", "verticalAlignment", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivGridLayout;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Landroid/view/View;", "childView", "Lcom/yandex/div2/DivBase;", "childDiv", "e", "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", TtmlNode.TAG_DIV, "c", "(Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivBase;)V", "", "spanExpr", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/Expression;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/BindingContext;", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/state/DivStatePath;", "path", "f", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivGridLayout;Lcom/yandex/div2/DivGrid;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "Lcom/yandex/div/core/downloader/DivPatchManager;", "Lcom/yandex/div/core/downloader/DivPatchCache;", "Ljavax/inject/Provider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivGridBinder implements DivViewBinder<DivGrid, DivGridLayout> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivPatchManager divPatchManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivPatchCache divPatchCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider divBinder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Provider divViewCreator;

    public DivGridBinder(DivBaseBinder baseBinder, DivPatchManager divPatchManager, DivPatchCache divPatchCache, Provider divBinder, Provider divViewCreator) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(divPatchManager, "divPatchManager");
        Intrinsics.m151744j(divPatchCache, "divPatchCache");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        this.baseBinder = baseBinder;
        this.divPatchManager = divPatchManager;
        this.divPatchCache = divPatchCache;
        this.divBinder = divBinder;
        this.divViewCreator = divViewCreator;
    }

    /* JADX INFO: renamed from: b */
    private final void m121664b(View view, ExpressionResolver expressionResolver, Expression expression) {
        int i3;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null) {
            return;
        }
        if (expression != null) {
            long jLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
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
        } else {
            i3 = 1;
        }
        if (divLayoutParams.m123692a() != i3) {
            divLayoutParams.m123703l(i3);
            view.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m121665c(View view, ExpressionResolver expressionResolver, DivBase divBase) {
        m121664b(view, expressionResolver, divBase.getColumnSpan());
        m121666d(view, expressionResolver, divBase.getRowSpan());
    }

    /* JADX INFO: renamed from: d */
    private final void m121666d(View view, ExpressionResolver expressionResolver, Expression expression) {
        int i3;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        DivLayoutParams divLayoutParams = layoutParams instanceof DivLayoutParams ? (DivLayoutParams) layoutParams : null;
        if (divLayoutParams == null) {
            return;
        }
        if (expression != null) {
            long jLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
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
        } else {
            i3 = 1;
        }
        if (divLayoutParams.m123698g() != i3) {
            divLayoutParams.m123708q(i3);
            view.requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final void m121667e(final View childView, final DivBase childDiv, final ExpressionResolver resolver) {
        this.baseBinder.m121552E(childView, childDiv, null, resolver, ReleasablesKt.m120807a(childView));
        m121665c(childView, resolver, childDiv);
        if (childView instanceof ExpressionSubscriber) {
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGridBinder$bindLayoutParams$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121670b(Object obj) {
                    Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                    this.f133133g.m121665c(childView, resolver, childDiv);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121670b(obj);
                    return Unit.f175455a;
                }
            };
            ExpressionSubscriber expressionSubscriber = (ExpressionSubscriber) childView;
            Expression columnSpan = childDiv.getColumnSpan();
            expressionSubscriber.mo120776c(columnSpan != null ? columnSpan.mo124186f(resolver, function1) : null);
            Expression rowSpan = childDiv.getRowSpan();
            expressionSubscriber.mo120776c(rowSpan != null ? rowSpan.mo124186f(resolver, function1) : null);
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m121668g(final DivGridLayout divGridLayout, final Expression expression, final Expression expression2, final ExpressionResolver expressionResolver) {
        divGridLayout.setGravity(BaseDivViewExtensionsKt.m121333L((DivAlignmentHorizontal) expression.mo124184c(expressionResolver), (DivAlignmentVertical) expression2.mo124184c(expressionResolver)));
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGridBinder$observeContentAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121672b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divGridLayout.setGravity(BaseDivViewExtensionsKt.m121333L((DivAlignmentHorizontal) expression.mo124184c(expressionResolver), (DivAlignmentVertical) expression2.mo124184c(expressionResolver)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121672b(obj);
                return Unit.f175455a;
            }
        };
        divGridLayout.mo120776c(expression.mo124186f(expressionResolver, function1));
        divGridLayout.mo120776c(expression2.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: f */
    public void m121669f(BindingContext context, final DivGridLayout view, DivGrid div, DivStatePath path) {
        List list;
        int i3;
        DivGrid divGrid;
        DivStatePath divStatePath;
        BindingContext bindingContext;
        BindingContext context2 = context;
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivGrid div2 = view.getDiv();
        Div2View divView = context.getDivView();
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        view.setReleaseViewVisitor$div_release(divView.getReleaseViewVisitor$div_release());
        this.baseBinder.m121553M(context2, view, div, div2);
        BaseDivViewExtensionsKt.m121368i(view, context, div.action, div.actions, div.longtapActions, div.doubletapActions, div.actionAnimation, div.getAccessibility());
        view.mo120776c(div.columnCount.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGridBinder$bindView$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121671b(long j3) {
                int i4;
                DivGridLayout divGridLayout = view;
                long j4 = j3 >> 31;
                if (j4 == 0 || j4 == -1) {
                    i4 = (int) j3;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + j3 + "' to Int");
                    }
                    i4 = j3 > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                divGridLayout.setColumnCount(i4);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121671b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        }));
        m121668g(view, div.contentAlignmentHorizontal, div.contentAlignmentVertical, expressionResolver);
        List listM123272n = DivCollectionExtensionsKt.m123272n(div);
        RebindUtilsKt.m122545a(view, divView, DivCollectionExtensionsKt.m123277s(listM123272n, expressionResolver), this.divViewCreator);
        int size = listM123272n.size();
        int i4 = 0;
        int size2 = 0;
        while (i4 < size) {
            DivBase divBaseM124531d = ((Div) listM123272n.get(i4)).m124531d();
            int i5 = i4 + size2;
            View childView = view.getChildAt(i5);
            String id = divBaseM124531d.getId();
            if (id == null || divView.getComplexRebindInProgress$div_release()) {
                i3 = size;
                divGrid = div2;
            } else {
                List listM120346a = this.divPatchManager.m120346a(context2, id);
                i3 = size;
                divGrid = div2;
                List listM120345b = this.divPatchCache.m120345b(divView.getDataTag(), id);
                if (listM120346a != null && listM120345b != null) {
                    view.removeViewAt(i5);
                    int size3 = listM120346a.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        DivBase divBaseM124531d2 = ((Div) listM120345b.get(i6)).m124531d();
                        int i7 = size3;
                        View view2 = (View) listM120346a.get(i6);
                        view.addView(view2, i5 + i6, new DivLayoutParams(-2, -2));
                        if (BaseDivViewExtensionsKt.m121348W(divBaseM124531d2)) {
                            divView.m120990J(view2, (Div) listM120345b.get(i6));
                        }
                        m121667e(view2, divBaseM124531d, expressionResolver);
                        i6++;
                        size3 = i7;
                    }
                    size2 += listM120346a.size() - 1;
                    bindingContext = context;
                    divStatePath = path;
                }
                i4++;
                context2 = bindingContext;
                size = i3;
                div2 = divGrid;
            }
            childView.setLayoutParams(new DivLayoutParams(-2, -2));
            String strM121347V = BaseDivViewExtensionsKt.m121347V(divBaseM124531d, i4);
            DivBinder divBinder = (DivBinder) this.divBinder.get();
            Intrinsics.m151743i(childView, "childView");
            divStatePath = path;
            bindingContext = context;
            divBinder.m121056b(bindingContext, childView, (Div) listM123272n.get(i4), divStatePath.m120571c(strM121347V));
            m121667e(childView, divBaseM124531d, expressionResolver);
            if (BaseDivViewExtensionsKt.m121348W(divBaseM124531d)) {
                divView.m120990J(childView, (Div) listM123272n.get(i4));
            } else {
                divView.m121010y0(childView);
            }
            i4++;
            context2 = bindingContext;
            size = i3;
            div2 = divGrid;
        }
        DivGrid divGrid2 = div2;
        BaseDivViewExtensionsKt.m121332K0(view, divView, DivCollectionExtensionsKt.m123277s(listM123272n, expressionResolver), (divGrid2 == null || (list = divGrid2.items) == null) ? null : DivCollectionExtensionsKt.m123277s(list, expressionResolver));
    }
}

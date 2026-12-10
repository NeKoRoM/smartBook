package com.yandex.div.core.view2.divs.pager;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.expression.ExpressionsRuntime;
import com.yandex.div.core.expression.local.RuntimeStore;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewCreator;
import com.yandex.div.core.view2.animations.DivComparator;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.divs.widgets.DivHolderView;
import com.yandex.div.core.view2.divs.widgets.ReleaseUtils;
import com.yandex.div.core.view2.reuse.util.RebindUtilsKt;
import com.yandex.div.internal.KLog;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001(B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/pager/DivPagerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Landroid/view/ViewGroup;", "frameLayout", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lcom/yandex/div/core/state/DivStatePath;", "path", "", "accessibilityEnabled", "<init>", "(Lcom/yandex/div/core/view2/BindingContext;Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/core/view2/DivViewCreator;Lcom/yandex/div/core/state/DivStatePath;Z)V", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "Landroid/view/View;", "h", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;)Landroid/view/View;", "", C14170v8.h.f104147L, "", "g", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;I)V", "l", "Landroid/view/ViewGroup;", "m", "Lcom/yandex/div/core/view2/DivBinder;", C13832nb.f102296q, "Lcom/yandex/div/core/view2/DivViewCreator;", "o", "Lcom/yandex/div/core/state/DivStatePath;", TtmlNode.TAG_P, "Z", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/Div;", "oldDiv", "r", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivPagerViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ViewGroup frameLayout;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DivBinder divBinder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final DivStatePath path;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final boolean accessibilityEnabled;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Div oldDiv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View$OnAttachStateChangeListener, com.yandex.div.core.view2.divs.pager.DivPagerViewHolder$special$$inlined$doOnEveryDetach$1] */
    public DivPagerViewHolder(final BindingContext bindingContext, ViewGroup frameLayout, DivBinder divBinder, DivViewCreator viewCreator, DivStatePath path, boolean z2) {
        super(frameLayout);
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(frameLayout, "frameLayout");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(path, "path");
        this.frameLayout = frameLayout;
        this.divBinder = divBinder;
        this.viewCreator = viewCreator;
        this.path = path;
        this.accessibilityEnabled = z2;
        final View itemView = this.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        final ?? r4 = new View.OnAttachStateChangeListener() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerViewHolder$special$$inlined$doOnEveryDetach$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                Intrinsics.m151744j(view, "view");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                Intrinsics.m151744j(view, "view");
                Div div = this.f133784b.oldDiv;
                if (div == null) {
                    return;
                }
                bindingContext.getDivView().getDiv2Component().mo120167F().m121172q(bindingContext, view, div);
            }
        };
        itemView.addOnAttachStateChangeListener(r4);
        new Disposable() { // from class: com.yandex.div.core.view2.divs.pager.DivPagerViewHolder$special$$inlined$doOnEveryDetach$2
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                itemView.removeOnAttachStateChangeListener(r4);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    private final View m122150h(BindingContext bindingContext, Div div) {
        if (this.oldDiv != null) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.DEBUG)) {
                kLog.m123250b(3, "DivPagerViewHolder", "Pager holder reuse failed");
            }
        }
        ReleaseUtils.f134024a.m122362a(this.frameLayout, bindingContext.getDivView());
        View viewM121133L = this.viewCreator.m121133L(div, bindingContext.getExpressionResolver());
        this.frameLayout.addView(viewM121133L);
        return viewM121133L;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX INFO: renamed from: g */
    public final void m122151g(BindingContext bindingContext, Div div, int position) {
        View viewM122150h;
        RuntimeStore runtimeStore;
        BindingContext bindingContext2;
        ExpressionResolver expressionResolver;
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(div, "div");
        ExpressionResolver expressionResolver2 = bindingContext.getExpressionResolver();
        if (RebindUtilsKt.m122546b(this.frameLayout, bindingContext.getDivView(), div)) {
            this.oldDiv = div;
            return;
        }
        View childAt = this.frameLayout.getChildAt(0);
        if (childAt != null) {
            viewM122150h = null;
            View view = this.oldDiv != null ? childAt : null;
            if (view == null) {
                viewM122150h = m122150h(bindingContext, div);
            } else {
                DivHolderView divHolderView = view instanceof DivHolderView ? (DivHolderView) view : null;
                if (divHolderView != null && (bindingContext2 = divHolderView.getBindingContext()) != null && (expressionResolver = bindingContext2.getExpressionResolver()) != null && DivComparator.m121212d(DivComparator.f132722a, this.oldDiv, div, expressionResolver, expressionResolver2, null, 16, null)) {
                    viewM122150h = view;
                }
                if (viewM122150h == null) {
                    viewM122150h = m122150h(bindingContext, div);
                }
            }
        } else {
            viewM122150h = m122150h(bindingContext, div);
        }
        if (this.accessibilityEnabled) {
            this.frameLayout.setTag(R.id.f131623j, Integer.valueOf(position));
        }
        this.oldDiv = div;
        String strM121347V = BaseDivViewExtensionsKt.m121347V(div.m124531d(), position);
        BaseDivViewExtensionsKt.m121381o0(bindingContext.getDivView(), strM121347V, this.path.getFullPath(), div.m124531d().getVariables(), expressionResolver2);
        ExpressionsRuntime expressionsRuntime = bindingContext.getDivView().getExpressionsRuntime();
        if (expressionsRuntime != null && (runtimeStore = expressionsRuntime.getRuntimeStore()) != null) {
            runtimeStore.m120408m(div.m124531d());
        }
        this.divBinder.m121056b(bindingContext, viewM122150h, div, this.path.m120571c(strM121347V));
    }
}

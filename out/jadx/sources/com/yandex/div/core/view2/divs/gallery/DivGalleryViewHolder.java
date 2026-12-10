package com.yandex.div.core.view2.divs.gallery;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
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
import com.yandex.div.core.widget.DivViewWrapper;
import com.yandex.div.internal.KLog;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.Div;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001.B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00126\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%RD\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/yandex/div/core/widget/DivViewWrapper;", "rootView", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "Lcom/yandex/div/core/view2/DivViewCreator;", "viewCreator", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "itemView", "Lcom/yandex/div2/Div;", TtmlNode.TAG_DIV, "", "itemStateBinder", "Lcom/yandex/div/core/state/DivStatePath;", "path", "<init>", "(Lcom/yandex/div/core/widget/DivViewWrapper;Lcom/yandex/div/core/view2/DivBinder;Lcom/yandex/div/core/view2/DivViewCreator;Lkotlin/jvm/functions/Function2;Lcom/yandex/div/core/state/DivStatePath;)V", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "g", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;)Landroid/view/View;", "context", "", C14170v8.h.f104147L, "f", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/Div;I)V", "h", "()Lkotlin/Unit;", "l", "Lcom/yandex/div/core/widget/DivViewWrapper;", "m", "Lcom/yandex/div/core/view2/DivBinder;", C13832nb.f102296q, "Lcom/yandex/div/core/view2/DivViewCreator;", "o", "Lkotlin/jvm/functions/Function2;", TtmlNode.TAG_P, "Lcom/yandex/div/core/state/DivStatePath;", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div2/Div;", "oldDiv", "r", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivGalleryViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DivViewWrapper rootView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final DivBinder divBinder;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final DivViewCreator viewCreator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Function2 itemStateBinder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DivStatePath path;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Div oldDiv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivGalleryViewHolder(DivViewWrapper rootView, DivBinder divBinder, DivViewCreator viewCreator, Function2 itemStateBinder, DivStatePath path) {
        super(rootView);
        Intrinsics.m151744j(rootView, "rootView");
        Intrinsics.m151744j(divBinder, "divBinder");
        Intrinsics.m151744j(viewCreator, "viewCreator");
        Intrinsics.m151744j(itemStateBinder, "itemStateBinder");
        Intrinsics.m151744j(path, "path");
        this.rootView = rootView;
        this.divBinder = divBinder;
        this.viewCreator = viewCreator;
        this.itemStateBinder = itemStateBinder;
        this.path = path;
    }

    /* JADX INFO: renamed from: g */
    private final View m122077g(BindingContext bindingContext, Div div) {
        if (this.oldDiv != null) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.DEBUG)) {
                kLog.m123250b(3, "DivGalleryViewHolder", "Gallery holder reuse failed");
            }
        }
        ReleaseUtils.f134024a.m122362a(this.rootView, bindingContext.getDivView());
        View viewM121133L = this.viewCreator.m121133L(div, bindingContext.getExpressionResolver());
        this.rootView.addView(viewM121133L);
        return viewM121133L;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX INFO: renamed from: f */
    public final void m122078f(BindingContext context, Div div, int position) {
        View viewM122077g;
        RuntimeStore runtimeStore;
        BindingContext bindingContext;
        ExpressionResolver expressionResolver;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(div, "div");
        if (RebindUtilsKt.m122546b(this.rootView, context.getDivView(), div)) {
            this.oldDiv = div;
            return;
        }
        ExpressionResolver expressionResolver2 = context.getExpressionResolver();
        View child = this.rootView.getChild();
        if (child != null) {
            viewM122077g = null;
            View view = this.oldDiv != null ? child : null;
            if (view == null) {
                viewM122077g = m122077g(context, div);
            } else {
                DivHolderView divHolderView = view instanceof DivHolderView ? (DivHolderView) view : null;
                if (divHolderView != null && (bindingContext = divHolderView.getBindingContext()) != null && (expressionResolver = bindingContext.getExpressionResolver()) != null && DivComparator.m121212d(DivComparator.f132722a, this.oldDiv, div, expressionResolver, expressionResolver2, null, 16, null)) {
                    viewM122077g = view;
                }
                if (viewM122077g == null) {
                    viewM122077g = m122077g(context, div);
                }
            }
        } else {
            viewM122077g = m122077g(context, div);
        }
        this.oldDiv = div;
        this.rootView.setTag(R.id.f131621h, Integer.valueOf(position));
        String strM121347V = BaseDivViewExtensionsKt.m121347V(div.m124531d(), position);
        BaseDivViewExtensionsKt.m121381o0(context.getDivView(), strM121347V, this.path.getFullPath(), div.m124531d().getVariables(), expressionResolver2);
        ExpressionsRuntime expressionsRuntime = context.getDivView().getExpressionsRuntime();
        if (expressionsRuntime != null && (runtimeStore = expressionsRuntime.getRuntimeStore()) != null) {
            runtimeStore.m120408m(div.m124531d());
        }
        this.divBinder.m121056b(context, viewM122077g, div, this.path.m120571c(strM121347V));
        this.divBinder.m121055a();
    }

    /* JADX INFO: renamed from: h */
    public final Unit m122079h() {
        Div div = this.oldDiv;
        if (div == null) {
            return null;
        }
        this.itemStateBinder.invoke(this.rootView, div);
        return Unit.f175455a;
    }
}

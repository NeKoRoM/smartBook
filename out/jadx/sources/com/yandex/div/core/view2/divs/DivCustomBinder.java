package com.yandex.div.core.view2.divs;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import com.yandex.div.core.DivCustomContainerViewAdapter;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.DivCustomViewFactory;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivBinder;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivCustomWrapper;
import com.yandex.div.core.view2.divs.widgets.DivViewVisitorKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivCustom;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B?\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J]\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001a2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J9\u0010&\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010+J/\u0010/\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00107R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00108¨\u00069"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivCustomBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivCustom;", "Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/DivCustomViewFactory;", "divCustomViewFactory", "Lcom/yandex/div/core/DivCustomViewAdapter;", "divCustomViewAdapter", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "divCustomContainerViewAdapter", "Lcom/yandex/div/core/extension/DivExtensionController;", "extensionController", "Ljavax/inject/Provider;", "Lcom/yandex/div/core/view2/DivBinder;", "divBinder", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/DivCustomViewFactory;Lcom/yandex/div/core/DivCustomViewAdapter;Lcom/yandex/div/core/DivCustomContainerViewAdapter;Lcom/yandex/div/core/extension/DivExtensionController;Ljavax/inject/Provider;)V", "previousWrapper", "Landroid/view/View;", "oldCustomView", "oldDiv", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/BindingContext;", "context", "Lkotlin/Function0;", "createView", "Lkotlin/Function1;", "", "bindView", "c", "(Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;Landroid/view/View;Lcom/yandex/div2/DivCustom;Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/BindingContext;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Landroid/view/ViewGroup;", "previousViewGroup", "previousCustomView", "e", "(Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/view2/BindingContext;Landroid/view/ViewGroup;Landroid/view/View;)V", "parent", "newCustomView", "f", "(Landroid/view/ViewGroup;Landroid/view/View;Lcom/yandex/div/core/view2/Div2View;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/state/DivStatePath;", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;Lcom/yandex/div2/DivCustom;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/DivCustomViewFactory;", "Lcom/yandex/div/core/DivCustomViewAdapter;", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "Lcom/yandex/div/core/extension/DivExtensionController;", "Ljavax/inject/Provider;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivCustomBinder implements DivViewBinder<DivCustom, DivCustomWrapper> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivCustomViewFactory divCustomViewFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivCustomViewAdapter divCustomViewAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivCustomContainerViewAdapter divCustomContainerViewAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DivExtensionController extensionController;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Provider divBinder;

    public DivCustomBinder(DivBaseBinder baseBinder, DivCustomViewFactory divCustomViewFactory, DivCustomViewAdapter divCustomViewAdapter, DivCustomContainerViewAdapter divCustomContainerViewAdapter, DivExtensionController extensionController, Provider divBinder) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(divCustomViewFactory, "divCustomViewFactory");
        Intrinsics.m151744j(divCustomViewAdapter, "divCustomViewAdapter");
        Intrinsics.m151744j(divCustomContainerViewAdapter, "divCustomContainerViewAdapter");
        Intrinsics.m151744j(extensionController, "extensionController");
        Intrinsics.m151744j(divBinder, "divBinder");
        this.baseBinder = baseBinder;
        this.divCustomViewFactory = divCustomViewFactory;
        this.divCustomViewAdapter = divCustomViewAdapter;
        this.divCustomContainerViewAdapter = divCustomContainerViewAdapter;
        this.extensionController = extensionController;
        this.divBinder = divBinder;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX INFO: renamed from: c */
    private final void m121625c(DivCustomWrapper previousWrapper, View oldCustomView, DivCustom oldDiv, DivCustom div, BindingContext context, Function0 createView, Function1 bindView) {
        View view;
        List listM123270l;
        if (oldCustomView == null) {
            view = (View) createView.invoke();
            view.setTag(R.id.f131617d, div);
        } else {
            DivCustom div2 = previousWrapper.getDiv();
            if (!Intrinsics.m151739e(div2 != null ? div2.customType : null, div.customType) || oldDiv == null || (listM123270l = DivCollectionExtensionsKt.m123270l(oldDiv)) == null || listM123270l.size() != DivCollectionExtensionsKt.m123270l(div).size()) {
                view = (View) createView.invoke();
                view.setTag(R.id.f131617d, div);
            } else {
                view = oldCustomView;
            }
        }
        Div2View divView = context.getDivView();
        if (!Intrinsics.m151739e(oldCustomView, view)) {
            m121627f(previousWrapper, view, divView);
        }
        bindView.invoke(view);
        this.baseBinder.m121551C(divView, view, div.getId());
        this.extensionController.m120507b(divView, context.getExpressionResolver(), view, div);
    }

    /* JADX INFO: renamed from: e */
    private final void m121626e(final DivCustom div, final Div2View divView, final BindingContext context, final ViewGroup previousViewGroup, final View previousCustomView) {
        this.divCustomViewFactory.mo120017a(div, divView, new DivCustomViewFactory.OnViewCreatedListener() { // from class: com.yandex.div.core.view2.divs.l
        });
    }

    /* JADX INFO: renamed from: f */
    private final void m121627f(ViewGroup parent, View newCustomView, Div2View divView) {
        if (parent.getChildCount() != 0) {
            DivViewVisitorKt.m122357a(divView.getReleaseViewVisitor$div_release(), ViewGroupKt.m28098a(parent, 0));
            parent.removeViewAt(0);
        }
        parent.addView(newCustomView);
    }

    /* JADX INFO: renamed from: d */
    public void m121628d(BindingContext context, DivCustomWrapper view, final DivCustom div, final DivStatePath path) {
        BindingContext bindingContext;
        ExpressionResolver expressionResolver;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        View customView = view.getCustomView();
        DivCustom div2 = view.getDiv();
        final Div2View divView = context.getDivView();
        final ExpressionResolver expressionResolver2 = context.getExpressionResolver();
        if (div2 == div) {
            Div divM120999h0 = divView.m120999h0();
            Object obj = this.divBinder.get();
            Intrinsics.m151743i(obj, "divBinder.get()");
            BaseDivViewExtensionsKt.m121315C(view, divM120999h0, context, expressionResolver2, (DivBinder) obj);
            return;
        }
        if (customView != null && div2 != null && (bindingContext = view.getBindingContext()) != null && (expressionResolver = bindingContext.getExpressionResolver()) != null) {
            this.extensionController.m120509e(divView, expressionResolver, customView, div2);
        }
        this.baseBinder.m121553M(context, view, div, null);
        this.baseBinder.m121551C(divView, view, null);
        if (this.divCustomContainerViewAdapter.isCustomTypeSupported(div.customType)) {
            m121625c(view, customView, div2, div, context, new Function0<View>() { // from class: com.yandex.div.core.view2.divs.DivCustomBinder$bindView$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final View invoke() {
                    return this.f133082g.divCustomContainerViewAdapter.mo120015a(div, divView, expressionResolver2, path);
                }
            }, new Function1<View, Unit>() { // from class: com.yandex.div.core.view2.divs.DivCustomBinder$bindView$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121630b(View it) {
                    Intrinsics.m151744j(it, "it");
                    this.f133087g.divCustomContainerViewAdapter.mo120016b(it, div, divView, expressionResolver2, path);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m121630b((View) obj2);
                    return Unit.f175455a;
                }
            });
        } else if (this.divCustomViewAdapter.isCustomTypeSupported(div.customType)) {
            m121625c(view, customView, div2, div, context, new Function0<View>() { // from class: com.yandex.div.core.view2.divs.DivCustomBinder$bindView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final View invoke() {
                    return this.f133092g.divCustomViewAdapter.createView(div, divView);
                }
            }, new Function1<View, Unit>() { // from class: com.yandex.div.core.view2.divs.DivCustomBinder$bindView$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121632b(View it) {
                    Intrinsics.m151744j(it, "it");
                    this.f133095g.divCustomViewAdapter.bindView(it, div, divView);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m121632b((View) obj2);
                    return Unit.f175455a;
                }
            });
        } else {
            m121626e(div, divView, context, view, customView);
        }
    }
}

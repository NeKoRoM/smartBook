package com.yandex.div.core.view2.divs.widgets;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DivCustomContainerViewAdapter;
import com.yandex.div.core.DivCustomViewAdapter;
import com.yandex.div.core.dagger.DivViewScope;
import com.yandex.div.core.extension.DivExtensionController;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.Releasable;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivCustom;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@DivViewScope
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0011\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00122\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0011¢\u0006\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "Lcom/yandex/div/core/view2/divs/widgets/DivViewVisitor;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/DivCustomViewAdapter;", "divCustomViewAdapter", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", "divCustomContainerViewAdapter", "Lcom/yandex/div/core/extension/DivExtensionController;", "divExtensionController", "<init>", "(Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/DivCustomViewAdapter;Lcom/yandex/div/core/DivCustomContainerViewAdapter;Lcom/yandex/div/core/extension/DivExtensionController;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "u", "(Landroid/view/View;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "a", "(Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;)V", "Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;", "c", "(Lcom/yandex/div/core/view2/divs/widgets/DivCustomWrapper;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)V", "t", "Lcom/yandex/div/core/view2/Div2View;", "Lcom/yandex/div/core/DivCustomViewAdapter;", "Lcom/yandex/div/core/DivCustomContainerViewAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/extension/DivExtensionController;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class ReleaseViewVisitor extends DivViewVisitor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivCustomViewAdapter divCustomViewAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivCustomContainerViewAdapter divCustomContainerViewAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivExtensionController divExtensionController;

    public ReleaseViewVisitor(Div2View divView, DivCustomViewAdapter divCustomViewAdapter, DivCustomContainerViewAdapter divCustomContainerViewAdapter, DivExtensionController divExtensionController) {
        Intrinsics.m151744j(divView, "divView");
        Intrinsics.m151744j(divCustomViewAdapter, "divCustomViewAdapter");
        Intrinsics.m151744j(divCustomContainerViewAdapter, "divCustomContainerViewAdapter");
        Intrinsics.m151744j(divExtensionController, "divExtensionController");
        this.divView = divView;
        this.divCustomViewAdapter = divCustomViewAdapter;
        this.divCustomContainerViewAdapter = divCustomContainerViewAdapter;
        this.divExtensionController = divExtensionController;
    }

    /* JADX INFO: renamed from: u */
    private void m122364u(View view, DivBase div, ExpressionResolver resolver) {
        if (div != null && resolver != null) {
            this.divExtensionController.m120509e(this.divView, resolver, view, div);
        }
        m122365t(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.div.core.view2.divs.widgets.DivViewVisitor
    /* JADX INFO: renamed from: a */
    public void mo122338a(DivHolderView view) {
        Intrinsics.m151744j(view, "view");
        View view2 = (View) view;
        DivBase div = view.getDiv();
        BindingContext bindingContext = view.getBindingContext();
        m122364u(view2, div, bindingContext != null ? bindingContext.getExpressionResolver() : null);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivViewVisitor
    /* JADX INFO: renamed from: b */
    public void mo122339b(View view) {
        Intrinsics.m151744j(view, "view");
        m122365t(view);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivViewVisitor
    /* JADX INFO: renamed from: c */
    public void mo122340c(DivCustomWrapper view) {
        BindingContext bindingContext;
        ExpressionResolver expressionResolver;
        Intrinsics.m151744j(view, "view");
        DivCustom div = view.getDiv();
        if (div == null || (bindingContext = view.getBindingContext()) == null || (expressionResolver = bindingContext.getExpressionResolver()) == null) {
            return;
        }
        m122365t(view);
        View customView = view.getCustomView();
        if (customView != null) {
            this.divExtensionController.m120509e(this.divView, expressionResolver, customView, div);
            this.divCustomViewAdapter.release(customView, div);
            DivCustomContainerViewAdapter divCustomContainerViewAdapter = this.divCustomContainerViewAdapter;
            if (divCustomContainerViewAdapter != null) {
                divCustomContainerViewAdapter.release(customView, div);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public void m122365t(View view) {
        Intrinsics.m151744j(view, "view");
        if (view instanceof Releasable) {
            ((Releasable) view).release();
        }
        Iterable iterableM120808b = ReleasablesKt.m120808b(view);
        if (iterableM120808b != null) {
            Iterator it = iterableM120808b.iterator();
            while (it.hasNext()) {
                ((Releasable) it.next()).release();
            }
        }
    }
}

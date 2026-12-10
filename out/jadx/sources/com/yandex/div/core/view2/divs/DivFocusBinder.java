package com.yandex.div.core.view2.divs;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.R;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.divs.widgets.DivBorderSupports;
import com.yandex.div.internal.util.CollectionsKt;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBorder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0012¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivFocusBinder;", "", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "actionBinder", "<init>", "(Lcom/yandex/div/core/view2/divs/DivActionBinder;)V", "Landroid/view/View;", "Lcom/yandex/div2/DivBorder;", "border", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "c", "(Landroid/view/View;Lcom/yandex/div2/DivBorder;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/view2/BindingContext;", "context", "focusedBorder", "defaultBorder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivBorder;Lcom/yandex/div2/DivBorder;)V", "target", "", "Lcom/yandex/div2/DivAction;", "onFocusActions", "onBlurActions", "e", "(Landroid/view/View;Lcom/yandex/div/core/view2/BindingContext;Ljava/util/List;Ljava/util/List;)V", "a", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "FocusChangeListener", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class DivFocusBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivActionBinder actionBinder;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0019\u001a\u00020\t2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR(\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010$R4\u0010+\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R4\u0010,\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b!\u0010*¨\u0006-"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivFocusBinder$FocusChangeListener;", "Landroid/view/View$OnFocusChangeListener;", "Lcom/yandex/div/core/view2/BindingContext;", "context", "<init>", "(Lcom/yandex/div/core/view2/divs/DivFocusBinder;Lcom/yandex/div/core/view2/BindingContext;)V", "Lcom/yandex/div2/DivBorder;", "Landroid/view/View;", "v", "", "a", "(Lcom/yandex/div2/DivBorder;Landroid/view/View;)V", "", "Lcom/yandex/div2/DivAction;", "target", "", "actionLogType", "f", "(Ljava/util/List;Landroid/view/View;Ljava/lang/String;)V", "focused", "blurred", "h", "(Lcom/yandex/div2/DivBorder;Lcom/yandex/div2/DivBorder;)V", "onFocus", "onBlur", "g", "(Ljava/util/List;Ljava/util/List;)V", "", "hasFocus", "onFocusChange", "(Landroid/view/View;Z)V", "Lcom/yandex/div/core/view2/BindingContext;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivBorder;", "e", "()Lcom/yandex/div2/DivBorder;", "focusedBorder", "c", "blurredBorder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "()Ljava/util/List;", "focusActions", "blurActions", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class FocusChangeListener implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BindingContext context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private DivBorder focusedBorder;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private DivBorder blurredBorder;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private List focusActions;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private List blurActions;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ DivFocusBinder f133104f;

        public FocusChangeListener(DivFocusBinder divFocusBinder, BindingContext context) {
            Intrinsics.m151744j(context, "context");
            this.f133104f = divFocusBinder;
            this.context = context;
        }

        /* JADX INFO: renamed from: a */
        private final void m121638a(DivBorder divBorder, View view) {
            this.f133104f.m121635c(view, divBorder, this.context.getExpressionResolver());
        }

        /* JADX INFO: renamed from: f */
        private final void m121639f(List list, View view, String str) {
            this.f133104f.actionBinder.m121440C(this.context, view, list, str);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getBlurActions() {
            return this.blurActions;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final DivBorder getBlurredBorder() {
            return this.blurredBorder;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final List getFocusActions() {
            return this.focusActions;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final DivBorder getFocusedBorder() {
            return this.focusedBorder;
        }

        /* JADX INFO: renamed from: g */
        public final void m121644g(List onFocus, List onBlur) {
            this.focusActions = onFocus;
            this.blurActions = onBlur;
        }

        /* JADX INFO: renamed from: h */
        public final void m121645h(DivBorder focused, DivBorder blurred) {
            this.focusedBorder = focused;
            this.blurredBorder = blurred;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v2, boolean hasFocus) {
            DivBorder divBorder;
            Intrinsics.m151744j(v2, "v");
            if (hasFocus) {
                DivBorder divBorder2 = this.focusedBorder;
                if (divBorder2 != null) {
                    m121638a(divBorder2, v2);
                }
                List list = this.focusActions;
                if (list != null) {
                    m121639f(list, v2, "focus");
                    return;
                }
                return;
            }
            if (this.focusedBorder != null && (divBorder = this.blurredBorder) != null) {
                m121638a(divBorder, v2);
            }
            List list2 = this.blurActions;
            if (list2 != null) {
                m121639f(list2, v2, "blur");
            }
        }
    }

    public DivFocusBinder(DivActionBinder actionBinder) {
        Intrinsics.m151744j(actionBinder, "actionBinder");
        this.actionBinder = actionBinder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public void m121635c(View view, DivBorder divBorder, ExpressionResolver expressionResolver) {
        if (view instanceof DivBorderSupports) {
            ((DivBorderSupports) view).mo122291e(divBorder, view, expressionResolver);
            return;
        }
        float dimension = 0.0f;
        if (divBorder != null && !BaseDivViewExtensionsKt.m121365g0(divBorder) && ((Boolean) divBorder.hasShadow.mo124184c(expressionResolver)).booleanValue() && divBorder.shadow == null) {
            dimension = view.getResources().getDimension(R.dimen.f131601c);
        }
        view.setElevation(dimension);
    }

    /* JADX INFO: renamed from: d */
    public void m121636d(View view, BindingContext context, DivBorder focusedBorder, DivBorder defaultBorder) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(context, "context");
        m121635c(view, (focusedBorder == null || BaseDivViewExtensionsKt.m121365g0(focusedBorder) || !view.isFocused()) ? defaultBorder : focusedBorder, context.getExpressionResolver());
        View.OnFocusChangeListener onFocusChangeListener = view.getOnFocusChangeListener();
        FocusChangeListener focusChangeListener = onFocusChangeListener instanceof FocusChangeListener ? (FocusChangeListener) onFocusChangeListener : null;
        if (focusChangeListener == null && BaseDivViewExtensionsKt.m121365g0(focusedBorder)) {
            return;
        }
        if (focusChangeListener != null && focusChangeListener.getFocusActions() == null && focusChangeListener.getBlurActions() == null && BaseDivViewExtensionsKt.m121365g0(focusedBorder)) {
            view.setOnFocusChangeListener(null);
            return;
        }
        FocusChangeListener focusChangeListener2 = new FocusChangeListener(this, context);
        focusChangeListener2.m121645h(focusedBorder, defaultBorder);
        if (focusChangeListener != null) {
            focusChangeListener2.m121644g(focusChangeListener.getFocusActions(), focusChangeListener.getBlurActions());
        }
        view.setOnFocusChangeListener(focusChangeListener2);
    }

    /* JADX INFO: renamed from: e */
    public void m121637e(View target, BindingContext context, List onFocusActions, List onBlurActions) {
        Intrinsics.m151744j(target, "target");
        Intrinsics.m151744j(context, "context");
        View.OnFocusChangeListener onFocusChangeListener = target.getOnFocusChangeListener();
        FocusChangeListener focusChangeListener = onFocusChangeListener instanceof FocusChangeListener ? (FocusChangeListener) onFocusChangeListener : null;
        if (focusChangeListener == null && CollectionsKt.m123526a(onFocusActions, onBlurActions)) {
            return;
        }
        if (focusChangeListener != null && focusChangeListener.getFocusedBorder() == null && CollectionsKt.m123526a(onFocusActions, onBlurActions)) {
            target.setOnFocusChangeListener(null);
            return;
        }
        FocusChangeListener focusChangeListener2 = new FocusChangeListener(this, context);
        if (focusChangeListener != null) {
            focusChangeListener2.m121645h(focusChangeListener.getFocusedBorder(), focusChangeListener.getBlurredBorder());
        }
        focusChangeListener2.m121644g(onFocusActions, onBlurActions);
        target.setOnFocusChangeListener(focusChangeListener2);
    }
}

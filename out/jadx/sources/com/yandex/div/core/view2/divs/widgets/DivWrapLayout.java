package com.yandex.div.core.view2.divs.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.android.billingclient.api.BillingClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.widget.wraplayout.WrapContainerLayout;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0010J*\u0010 \u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b$\u0010#J/\u0010)\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u0014H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b/\u0010.R\u001e\u00105\u001a\u0004\u0018\u0001008\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u0010:\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010?\u001a\u00020;8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b&\u0010<\"\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020;8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010<R\u001c\u0010D\u001a\u00020;8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bB\u0010<\"\u0004\bC\u0010>R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0E8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010GR$\u0010N\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010I8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bK\u0010G\"\u0004\bL\u0010M¨\u0006O"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivWrapLayout;", "Lcom/yandex/div/core/widget/wraplayout/WrapContainerLayout;", "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/core/view2/divs/widgets/DivCollectionHolder;", "Lcom/yandex/div/core/view2/divs/widgets/DivAnimator;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/yandex/div/core/Disposable;", "subscription", "", "c", "(Lcom/yandex/div/core/Disposable;)V", "f", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "getDivBorderDrawer", "()Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "", "width", "height", "Q", "(II)V", "release", "Lcom/yandex/div2/DivBorder;", "border", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "e", "(Lcom/yandex/div2/DivBorder;Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "j", "(Landroid/view/View;)V", "i", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "dispatchDraw", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext", "()Lcom/yandex/div/core/view2/BindingContext;", "setBindingContext", "(Lcom/yandex/div/core/view2/BindingContext;)V", "bindingContext", "getDiv", "()Lcom/yandex/div2/DivContainer;", "setDiv", "(Lcom/yandex/div2/DivContainer;)V", TtmlNode.TAG_DIV, "", "()Z", "setDrawing", "(Z)V", "isDrawing", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isTransient", "getNeedClipping", "setNeedClipping", "needClipping", "", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "", "Lcom/yandex/div/internal/core/DivItemBuilderResult;", "getItems", "setItems", "(Ljava/util/List;)V", "items", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivWrapLayout extends WrapContainerLayout implements DivHolderView<DivContainer>, DivCollectionHolder, DivAnimator {

    /* JADX INFO: renamed from: A */
    private final /* synthetic */ DivHolderViewMixin f134021A;

    /* JADX INFO: renamed from: B */
    private final /* synthetic */ DivCollectionHolderMixin f134022B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DivWrapLayout(Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.f134021A = new DivHolderViewMixin();
        this.f134022B = new DivCollectionHolderMixin();
    }

    /* JADX INFO: renamed from: Q */
    public void m122358Q(int width, int height) {
        this.f134021A.m122303a(width, height);
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: b */
    public boolean mo122295b() {
        return this.f134021A.mo122295b();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public void mo120776c(Disposable subscription) {
        this.f134021A.mo120776c(subscription);
    }

    @Override // com.yandex.div.core.widget.wraplayout.WrapContainerLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Unit unit;
        Intrinsics.m151744j(canvas, "canvas");
        BaseDivViewExtensionsKt.m121331K(this, canvas);
        if (!getIsDrawing()) {
            DivBorderDrawer divBorderDrawer = getBorderDrawer();
            if (divBorderDrawer != null) {
                int iSave = canvas.save();
                try {
                    divBorderDrawer.m122267k(canvas);
                    super.dispatchDraw(canvas);
                    divBorderDrawer.m122268l(canvas);
                    canvas.restoreToCount(iSave);
                    unit = Unit.f175455a;
                } catch (Throwable th) {
                    canvas.restoreToCount(iSave);
                    throw th;
                }
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Unit unit;
        Intrinsics.m151744j(canvas, "canvas");
        setDrawing(true);
        DivBorderDrawer divBorderDrawer = getBorderDrawer();
        if (divBorderDrawer != null) {
            int iSave = canvas.save();
            try {
                divBorderDrawer.m122267k(canvas);
                super.draw(canvas);
                divBorderDrawer.m122268l(canvas);
                canvas.restoreToCount(iSave);
                unit = Unit.f175455a;
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            super.draw(canvas);
        }
        setDrawing(false);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: e */
    public void mo122291e(DivBorder border, View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        this.f134021A.mo122291e(border, view, resolver);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public void mo120777f() {
        this.f134021A.mo120777f();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    @Nullable
    public BindingContext getBindingContext() {
        return this.f134021A.getBindingContext();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    @Nullable
    public DivContainer getDiv() {
        return (DivContainer) this.f134021A.getDiv();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    @Nullable
    /* JADX INFO: renamed from: getDivBorderDrawer */
    public DivBorderDrawer getBorderDrawer() {
        return this.f134021A.getBorderDrawer();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivCollectionHolder
    @Nullable
    public List<DivItemBuilderResult> getItems() {
        return this.f134022B.getItems();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public boolean getNeedClipping() {
        return this.f134021A.getNeedClipping();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    @NotNull
    public List<Disposable> getSubscriptions() {
        return this.f134021A.getSubscriptions();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: h */
    public boolean getIsDrawing() {
        return this.f134021A.getIsDrawing();
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: i */
    public void mo122296i(View view) {
        Intrinsics.m151744j(view, "view");
        this.f134021A.mo122296i(view);
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: j */
    public void mo122297j(View view) {
        Intrinsics.m151744j(view, "view");
        this.f134021A.mo122297j(view);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w2, int h3, int oldw, int oldh) {
        super.onSizeChanged(w2, h3, oldw, oldh);
        m122358Q(w2, h3);
    }

    @Override // com.yandex.div.core.view2.Releasable
    public void release() {
        this.f134021A.release();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setBindingContext(@Nullable BindingContext bindingContext) {
        this.f134021A.setBindingContext(bindingContext);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setDiv(@Nullable DivContainer divContainer) {
        this.f134021A.setDiv(divContainer);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setDrawing(boolean z2) {
        this.f134021A.setDrawing(z2);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivCollectionHolder
    public void setItems(@Nullable List<DivItemBuilderResult> list) {
        this.f134022B.setItems(list);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setNeedClipping(boolean z2) {
        this.f134021A.setNeedClipping(z2);
    }
}

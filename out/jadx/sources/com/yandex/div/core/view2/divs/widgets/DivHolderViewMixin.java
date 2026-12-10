package com.yandex.div.core.view2.divs.widgets;

import android.view.View;
import com.android.billingclient.api.BillingClient;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.internal.core.AbstractC19027a;
import com.yandex.div.internal.widget.TransientView;
import com.yandex.div.internal.widget.TransientViewMixin;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivBorder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0007J*\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0007R$\u0010#\u001a\u0004\u0018\u00018\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R \u00102\u001a\b\u0012\u0004\u0012\u00020-0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u00108\u001a\u0002038\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010;\u001a\u0002038\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b9\u00105\"\u0004\b:\u00107R\u0014\u0010=\u001a\u0002038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u00105¨\u0006>"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/DivHolderViewMixin;", "Lcom/yandex/div2/DivBase;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/core/view2/divs/widgets/DivHolderView;", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderSupports;", "Lcom/yandex/div/internal/widget/TransientView;", "<init>", "()V", "Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "getDivBorderDrawer", "()Lcom/yandex/div/core/view2/divs/widgets/DivBorderDrawer;", "", "width", "height", "", "a", "(II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivBorder;", "border", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "e", "(Lcom/yandex/div2/DivBorder;Landroid/view/View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "j", "(Landroid/view/View;)V", "i", "release", "Lcom/yandex/div2/DivBase;", "getDiv", "()Lcom/yandex/div2/DivBase;", "setDiv", "(Lcom/yandex/div2/DivBase;)V", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/BindingContext;", "f", "Lcom/yandex/div/core/view2/BindingContext;", "getBindingContext", "()Lcom/yandex/div/core/view2/BindingContext;", "setBindingContext", "(Lcom/yandex/div/core/view2/BindingContext;)V", "bindingContext", "", "Lcom/yandex/div/core/Disposable;", "g", "Ljava/util/List;", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "", "h", "()Z", "setDrawing", "(Z)V", "isDrawing", "getNeedClipping", "setNeedClipping", "needClipping", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isTransient", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivHolderViewMixin<T extends DivBase> implements DivHolderView<T>, DivBorderSupports, TransientView {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private DivBase div;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private BindingContext bindingContext;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ DivBorderSupportsMixin f133960b = new DivBorderSupportsMixin();

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ TransientViewMixin f133961c = new TransientViewMixin();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List subscriptions = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m122303a(int width, int height) {
        this.f133960b.m122293a(width, height);
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: b */
    public boolean mo122295b() {
        return this.f133961c.mo122295b();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo120776c(Disposable disposable) {
        AbstractC19027a.m123293a(this, disposable);
    }

    /* JADX INFO: renamed from: d */
    public void m122304d() {
        this.f133960b.m122294b();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: e */
    public void mo122291e(DivBorder border, View view, ExpressionResolver resolver) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(resolver, "resolver");
        this.f133960b.mo122291e(border, view, resolver);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo120777f() {
        AbstractC19027a.m123294b(this);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public BindingContext getBindingContext() {
        return this.bindingContext;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public DivBase getDiv() {
        return this.div;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: getDivBorderDrawer */
    public DivBorderDrawer getBorderDrawer() {
        return this.f133960b.getBorderDrawer();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public boolean getNeedClipping() {
        return this.f133960b.getNeedClipping();
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    public List getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    /* JADX INFO: renamed from: h */
    public boolean getIsDrawing() {
        return this.f133960b.getIsDrawing();
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: i */
    public void mo122296i(View view) {
        Intrinsics.m151744j(view, "view");
        this.f133961c.mo122296i(view);
    }

    @Override // com.yandex.div.internal.widget.TransientView
    /* JADX INFO: renamed from: j */
    public void mo122297j(View view) {
        Intrinsics.m151744j(view, "view");
        this.f133961c.mo122297j(view);
    }

    @Override // com.yandex.div.core.view2.Releasable
    public void release() {
        AbstractC19027a.m123295c(this);
        setDiv(null);
        setBindingContext(null);
        m122304d();
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setBindingContext(BindingContext bindingContext) {
        this.bindingContext = bindingContext;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivHolderView
    public void setDiv(DivBase divBase) {
        this.div = divBase;
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setDrawing(boolean z2) {
        this.f133960b.setDrawing(z2);
    }

    @Override // com.yandex.div.core.view2.divs.widgets.DivBorderSupports
    public void setNeedClipping(boolean z2) {
        this.f133960b.setNeedClipping(z2);
    }
}

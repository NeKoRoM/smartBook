package com.yandex.div.core.view2.divs;

import com.android.billingclient.api.BillingClient;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.core.AbstractC19027a;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.internal.core.DivVisitor;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivData;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivState;
import com.yandex.div2.DivTabs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\nJ\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020(2\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u00103\u001a\b\u0012\u0004\u0012\u00020/0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u00102¨\u00064"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivLayoutProviderVariablesHolder;", "Lcom/yandex/div/internal/core/DivVisitor;", "", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "<init>", "()V", "Lcom/yandex/div2/Div;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "A", "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/DivSize;", "y", "(Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "variable", "", "w", "(Ljava/lang/String;)Z", "v", "Lcom/yandex/div2/DivData;", "data", "z", "(Lcom/yandex/div2/DivData;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "x", "Lcom/yandex/div2/Div$Container;", "B", "(Lcom/yandex/div2/Div$Container;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Grid;", "D", "(Lcom/yandex/div2/Div$Grid;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Gallery;", "C", "(Lcom/yandex/div2/Div$Gallery;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Pager;", "E", "(Lcom/yandex/div2/Div$Pager;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$Tabs;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/yandex/div2/Div$Tabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "Lcom/yandex/div2/Div$State;", "F", "(Lcom/yandex/div2/Div$State;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "changedVariables", "Lcom/yandex/div/core/Disposable;", "c", "getSubscriptions", "()Ljava/util/List;", BillingClient.FeatureType.SUBSCRIPTIONS, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivLayoutProviderVariablesHolder extends DivVisitor<Unit> implements ExpressionSubscriber {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List changedVariables = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List subscriptions = new ArrayList();

    /* JADX INFO: renamed from: A */
    private final void m121778A(Div div, ExpressionResolver expressionResolver) {
        DivBase divBaseM124531d = div.m124531d();
        m121780y(divBaseM124531d.getWidth(), expressionResolver);
        m121780y(divBaseM124531d.getHeight(), expressionResolver);
    }

    /* JADX INFO: renamed from: y */
    private final void m121780y(DivSize divSize, ExpressionResolver expressionResolver) {
        Object objM128098b = divSize.m128098b();
        DivFixedSize divFixedSize = objM128098b instanceof DivFixedSize ? (DivFixedSize) objM128098b : null;
        if (divFixedSize == null) {
            return;
        }
        Expression expression = divFixedSize.value;
        final Expression.MutableExpression mutableExpression = expression instanceof Expression.MutableExpression ? (Expression.MutableExpression) expression : null;
        if (mutableExpression == null) {
            return;
        }
        mo120776c(mutableExpression.mo124186f(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.view2.divs.DivLayoutProviderVariablesHolder$observe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121791b(long j3) {
                this.f133297g.changedVariables.addAll(mutableExpression.m124195j());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121791b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: B */
    protected void m121781B(Div.Container data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123261c(data.getValue(), resolver)) {
            m123287t(divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d());
        }
    }

    /* JADX INFO: renamed from: C */
    protected void m121782C(Div.Gallery data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123262d(data.getValue(), resolver)) {
            m123287t(divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d());
        }
    }

    /* JADX INFO: renamed from: D */
    protected void m121783D(Div.Grid data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        Iterator it = DivCollectionExtensionsKt.m123272n(data.getValue()).iterator();
        while (it.hasNext()) {
            m123287t((Div) it.next(), resolver);
        }
    }

    /* JADX INFO: renamed from: E */
    protected void m121784E(Div.Pager data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        for (DivItemBuilderResult divItemBuilderResult : DivCollectionExtensionsKt.m123263e(data.getValue(), resolver)) {
            m123287t(divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d());
        }
    }

    /* JADX INFO: renamed from: F */
    protected void m121785F(Div.State data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        Iterator it = data.getValue().states.iterator();
        while (it.hasNext()) {
            Div div = ((DivState.State) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String;
            if (div != null) {
                m123287t(div, resolver);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    protected void m121786G(Div.Tabs data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121789x(data, resolver);
        Iterator it = data.getValue().items.iterator();
        while (it.hasNext()) {
            m123287t(((DivTabs.Item) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, resolver);
        }
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo120060a(Div div, ExpressionResolver expressionResolver) {
        m121789x(div, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ Object mo120061b(Div.Container container, ExpressionResolver expressionResolver) {
        m121781B(container, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo120776c(Disposable disposable) {
        AbstractC19027a.m123293a(this, disposable);
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Object mo120063e(Div.Gallery gallery, ExpressionResolver expressionResolver) {
        m121782C(gallery, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void mo120777f() {
        AbstractC19027a.m123294b(this);
    }

    @Override // com.yandex.div.internal.core.ExpressionSubscriber
    public List getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ Object mo120064h(Div.Grid grid, ExpressionResolver expressionResolver) {
        m121783D(grid, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Object mo120065l(Div.Pager pager, ExpressionResolver expressionResolver) {
        m121784E(pager, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ Object mo120066p(Div.State state, ExpressionResolver expressionResolver) {
        m121785F(state, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.internal.core.DivVisitor
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ Object mo120067q(Div.Tabs tabs, ExpressionResolver expressionResolver) {
        m121786G(tabs, expressionResolver);
        return Unit.f175455a;
    }

    @Override // com.yandex.div.core.view2.Releasable
    public /* synthetic */ void release() {
        AbstractC19027a.m123295c(this);
    }

    /* JADX INFO: renamed from: v */
    public final void m121787v() {
        this.changedVariables.clear();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m121788w(String variable) {
        Intrinsics.m151744j(variable, "variable");
        return this.changedVariables.contains(variable);
    }

    /* JADX INFO: renamed from: x */
    protected void m121789x(Div data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        m121778A(data, resolver);
    }

    /* JADX INFO: renamed from: z */
    public final void m121790z(DivData data, ExpressionResolver resolver) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(resolver, "resolver");
        Iterator it = data.states.iterator();
        while (it.hasNext()) {
            m123287t(((DivData.State) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String, resolver);
        }
    }
}

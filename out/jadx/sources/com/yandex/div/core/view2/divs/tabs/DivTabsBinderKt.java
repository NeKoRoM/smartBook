package com.yandex.div.core.view2.divs.tabs;

import android.util.DisplayMetrics;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.font.DivTypefaceType;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.internal.widget.tabs.TabView;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivTabs;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001aN\u0010\u0012\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0015\u001a\u00020\u0010*\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00100\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u001a\u001a\u00020\u0010*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/tabs/DivTabsAdapter;", "Lcom/yandex/div2/DivTabs;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "j", "(Lcom/yandex/div/core/view2/divs/tabs/DivTabsAdapter;Lcom/yandex/div2/DivTabs;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div/core/view2/divs/tabs/DivTabsAdapter;", "", "Lcom/yandex/div2/DivTabs$Item;", "Lcom/yandex/div/internal/core/ExpressionSubscriber;", "subscriber", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "_", "", "observer", "f", "(Ljava/util/List;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivEdgeInsets;", "e", "(Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/internal/widget/tabs/TabView;", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", TtmlNode.TAG_STYLE, "g", "(Lcom/yandex/div/internal/widget/tabs/TabView;Lcom/yandex/div2/DivTabs$TabTitleStyle;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/internal/core/ExpressionSubscriber;)V", "Lcom/yandex/div2/DivFontWeight;", "Lcom/yandex/div/core/font/DivTypefaceType;", "i", "(Lcom/yandex/div2/DivFontWeight;)Lcom/yandex/div/core/font/DivTypefaceType;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTabsBinderKt {

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133880a;

        static {
            int[] iArr = new int[DivFontWeight.values().length];
            try {
                iArr[DivFontWeight.MEDIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivFontWeight.REGULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivFontWeight.LIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivFontWeight.BOLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f133880a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m122229e(DivEdgeInsets divEdgeInsets, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber, Function1 function1) {
        expressionSubscriber.mo120776c(divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(expressionResolver, function1));
        expressionSubscriber.mo120776c(divEdgeInsets.right.mo124186f(expressionResolver, function1));
        expressionSubscriber.mo120776c(divEdgeInsets.top.mo124186f(expressionResolver, function1));
        expressionSubscriber.mo120776c(divEdgeInsets.bottom.mo124186f(expressionResolver, function1));
        function1.invoke(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m122230f(List list, ExpressionResolver expressionResolver, ExpressionSubscriber expressionSubscriber, Function1 function1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DivSize height = ((DivTabs.Item) it.next()).com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_DIV java.lang.String.m124531d().getHeight();
            if (height instanceof DivSize.Fixed) {
                DivSize.Fixed fixed = (DivSize.Fixed) height;
                expressionSubscriber.mo120776c(fixed.getValue().unit.mo124186f(expressionResolver, function1));
                expressionSubscriber.mo120776c(fixed.getValue().value.mo124186f(expressionResolver, function1));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m122231g(final TabView tabView, final DivTabs.TabTitleStyle style, final ExpressionResolver resolver, ExpressionSubscriber subscriber) {
        Disposable disposableMo124186f;
        Intrinsics.m151744j(tabView, "<this>");
        Intrinsics.m151744j(style, "style");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(subscriber, "subscriber");
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinderKt$observeStyle$applyStyle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122237b(Object obj) {
                int i3;
                long jLongValue = ((Number) style.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(resolver)).longValue();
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
                BaseDivViewExtensionsKt.m121370j(tabView, i3, (DivSizeUnit) style.fontSizeUnit.mo124184c(resolver));
                BaseDivViewExtensionsKt.m121380o(tabView, ((Number) style.letterSpacing.mo124184c(resolver)).doubleValue(), i3);
                TabView tabView2 = tabView;
                Expression expression = style.lineHeight;
                BaseDivViewExtensionsKt.m121382p(tabView2, expression != null ? (Long) expression.mo124184c(resolver) : null, (DivSizeUnit) style.fontSizeUnit.mo124184c(resolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122237b(obj);
                return Unit.f175455a;
            }
        };
        subscriber.mo120776c(style.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124186f(resolver, function1));
        subscriber.mo120776c(style.fontSizeUnit.mo124186f(resolver, function1));
        Expression expression = style.lineHeight;
        if (expression != null && (disposableMo124186f = expression.mo124186f(resolver, function1)) != null) {
            subscriber.mo120776c(disposableMo124186f);
        }
        function1.invoke(null);
        final DivEdgeInsets divEdgeInsets = style.paddings;
        final DisplayMetrics displayMetrics = tabView.getResources().getDisplayMetrics();
        Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinderKt$observeStyle$applyTabPaddings$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122238b(Object obj) {
                DivEdgeInsets divEdgeInsets2 = divEdgeInsets;
                Expression expression2 = divEdgeInsets2.start;
                if (expression2 == null && divEdgeInsets2.end == null) {
                    TabView tabView2 = tabView;
                    Long l2 = (Long) divEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124184c(resolver);
                    DisplayMetrics metrics = displayMetrics;
                    Intrinsics.m151743i(metrics, "metrics");
                    int iM121325H = BaseDivViewExtensionsKt.m121325H(l2, metrics);
                    Long l3 = (Long) divEdgeInsets.top.mo124184c(resolver);
                    DisplayMetrics metrics2 = displayMetrics;
                    Intrinsics.m151743i(metrics2, "metrics");
                    int iM121325H2 = BaseDivViewExtensionsKt.m121325H(l3, metrics2);
                    Long l4 = (Long) divEdgeInsets.right.mo124184c(resolver);
                    DisplayMetrics metrics3 = displayMetrics;
                    Intrinsics.m151743i(metrics3, "metrics");
                    int iM121325H3 = BaseDivViewExtensionsKt.m121325H(l4, metrics3);
                    Long l5 = (Long) divEdgeInsets.bottom.mo124184c(resolver);
                    DisplayMetrics metrics4 = displayMetrics;
                    Intrinsics.m151743i(metrics4, "metrics");
                    tabView2.m124131E(iM121325H, iM121325H2, iM121325H3, BaseDivViewExtensionsKt.m121325H(l5, metrics4));
                    return;
                }
                TabView tabView3 = tabView;
                Long l6 = expression2 != null ? (Long) expression2.mo124184c(resolver) : null;
                DisplayMetrics metrics5 = displayMetrics;
                Intrinsics.m151743i(metrics5, "metrics");
                int iM121325H4 = BaseDivViewExtensionsKt.m121325H(l6, metrics5);
                Long l7 = (Long) divEdgeInsets.top.mo124184c(resolver);
                DisplayMetrics metrics6 = displayMetrics;
                Intrinsics.m151743i(metrics6, "metrics");
                int iM121325H5 = BaseDivViewExtensionsKt.m121325H(l7, metrics6);
                Expression expression3 = divEdgeInsets.end;
                Long l8 = expression3 != null ? (Long) expression3.mo124184c(resolver) : null;
                DisplayMetrics metrics7 = displayMetrics;
                Intrinsics.m151743i(metrics7, "metrics");
                int iM121325H6 = BaseDivViewExtensionsKt.m121325H(l8, metrics7);
                Long l9 = (Long) divEdgeInsets.bottom.mo124184c(resolver);
                DisplayMetrics metrics8 = displayMetrics;
                Intrinsics.m151743i(metrics8, "metrics");
                tabView3.m124131E(iM121325H4, iM121325H5, iM121325H6, BaseDivViewExtensionsKt.m121325H(l9, metrics8));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122238b(obj);
                return Unit.f175455a;
            }
        };
        subscriber.mo120776c(divEdgeInsets.top.mo124186f(resolver, function2));
        subscriber.mo120776c(divEdgeInsets.bottom.mo124186f(resolver, function2));
        Expression expression2 = divEdgeInsets.start;
        if (expression2 == null && divEdgeInsets.end == null) {
            subscriber.mo120776c(divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(resolver, function2));
            subscriber.mo120776c(divEdgeInsets.right.mo124186f(resolver, function2));
        } else {
            subscriber.mo120776c(expression2 != null ? expression2.mo124186f(resolver, function2) : null);
            Expression expression3 = divEdgeInsets.end;
            subscriber.mo120776c(expression3 != null ? expression3.mo124186f(resolver, function2) : null);
        }
        function2.invoke(null);
        Expression expression4 = style.inactiveFontWeight;
        if (expression4 == null) {
            expression4 = style.fontWeight;
        }
        m122232h(expression4, subscriber, resolver, new Function1<DivFontWeight, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinderKt$observeStyle$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122235b(DivFontWeight divFontWeight) {
                Intrinsics.m151744j(divFontWeight, "divFontWeight");
                tabView.setInactiveTypefaceType(DivTabsBinderKt.m122233i(divFontWeight));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122235b((DivFontWeight) obj);
                return Unit.f175455a;
            }
        });
        Expression expression5 = style.activeFontWeight;
        if (expression5 == null) {
            expression5 = style.fontWeight;
        }
        m122232h(expression5, subscriber, resolver, new Function1<DivFontWeight, Unit>() { // from class: com.yandex.div.core.view2.divs.tabs.DivTabsBinderKt$observeStyle$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m122236b(DivFontWeight divFontWeight) {
                Intrinsics.m151744j(divFontWeight, "divFontWeight");
                tabView.setActiveTypefaceType(DivTabsBinderKt.m122233i(divFontWeight));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m122236b((DivFontWeight) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private static final void m122232h(Expression expression, ExpressionSubscriber expressionSubscriber, ExpressionResolver expressionResolver, Function1 function1) {
        expressionSubscriber.mo120776c(expression.mo124187g(expressionResolver, function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final DivTypefaceType m122233i(DivFontWeight divFontWeight) {
        int i3 = WhenMappings.f133880a[divFontWeight.ordinal()];
        if (i3 == 1) {
            return DivTypefaceType.MEDIUM;
        }
        if (i3 == 2) {
            return DivTypefaceType.REGULAR;
        }
        if (i3 == 3) {
            return DivTypefaceType.LIGHT;
        }
        if (i3 == 4) {
            return DivTypefaceType.BOLD;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final DivTabsAdapter m122234j(DivTabsAdapter divTabsAdapter, DivTabs divTabs, ExpressionResolver expressionResolver) {
        if (divTabsAdapter != null && divTabsAdapter.getIsDynamicHeight() == ((Boolean) divTabs.dynamicHeight.mo124184c(expressionResolver)).booleanValue()) {
            return divTabsAdapter;
        }
        return null;
    }
}

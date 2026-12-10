package com.yandex.div.core.view2.divs;

import android.util.DisplayMetrics;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.util.ExpressionSubscribersKt;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.pager.PagerIndicatorConnector;
import com.yandex.div.core.view2.divs.widgets.DivPagerIndicatorView;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivIndicator;
import com.yandex.div2.DivIndicatorItemPlacement;
import com.yandex.div2.DivRoundedRectangleShape;
import com.yandex.div2.DivShape;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivStroke;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\r*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0015\u001a\u00020\r*\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\r*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ;\u0010!\u001a\u00020 *\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J;\u0010%\u001a\u00020 *\u00020#2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020 *\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u00100\u001a\u00020/*\u00020.¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00104¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivIndicatorBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivIndicator;", "Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "pagerIndicatorConnector", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "indicator", "", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivIndicator;)V", "Lcom/yandex/div2/DivBase;", TtmlNode.TAG_DIV, "Lkotlin/Function1;", "", "callback", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;Lcom/yandex/div2/DivBase;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivRoundedRectangleShape;", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div/json/expressions/Expression;", "", "deprecatedColor", "", "multiplier", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "i", "(Lcom/yandex/div2/DivRoundedRectangleShape;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/Expression;F)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "Lcom/yandex/div2/DivShape;", "color", "j", "(Lcom/yandex/div2/DivShape;Landroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/Expression;F)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "e", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;FLjava/lang/Integer;)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Shape;", "Lcom/yandex/div/core/view2/BindingContext;", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "c", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivPagerIndicatorView;Lcom/yandex/div2/DivIndicator;)V", "Lcom/yandex/div2/DivIndicator$Animation;", "Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivIndicator$Animation;)Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Animation;", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "Lcom/yandex/div/core/view2/divs/pager/PagerIndicatorConnector;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivIndicatorBinder implements DivViewBinder<DivIndicator, DivPagerIndicatorView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PagerIndicatorConnector pagerIndicatorConnector;

    public DivIndicatorBinder(DivBaseBinder baseBinder, PagerIndicatorConnector pagerIndicatorConnector) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(pagerIndicatorConnector, "pagerIndicatorConnector");
        this.baseBinder = baseBinder;
        this.pagerIndicatorConnector = pagerIndicatorConnector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    /* JADX WARN: Code duplicated, block: B:34:0x0119  */
    /* JADX WARN: Code duplicated, block: B:36:0x011d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x017c  */
    /* JADX WARN: Code duplicated, block: B:52:0x018d  */
    /* JADX INFO: renamed from: b */
    public final void m121708b(DivPagerIndicatorView divPagerIndicatorView, ExpressionResolver expressionResolver, DivIndicator divIndicator) {
        String str;
        IndicatorParams.Shape shapeM121716l;
        IndicatorParams.Shape shape;
        IndicatorParams.Shape shape2;
        DivIndicatorBinder divIndicatorBinder;
        IndicatorParams.Shape shapeM121709e;
        String str2;
        IndicatorParams.Shape shapeM121710f;
        DivIndicatorItemPlacement divIndicatorItemPlacementM121349X;
        IndicatorParams.ItemPlacement stretch;
        long jLongValue;
        long j3;
        int i3;
        IndicatorParams.Shape shapeM121715k;
        DisplayMetrics metrics = divPagerIndicatorView.getResources().getDisplayMetrics();
        DivRoundedRectangleShape divRoundedRectangleShape = divIndicator.activeShape;
        DivRoundedRectangleShape divRoundedRectangleShape2 = divIndicator.inactiveShape;
        DivRoundedRectangleShape divRoundedRectangleShape3 = divIndicator.inactiveMinimumShape;
        float fDoubleValue = (float) ((Number) divIndicator.activeItemSize.mo124184c(expressionResolver)).doubleValue();
        float fDoubleValue2 = (float) ((Number) divIndicator.minimumItemSize.mo124184c(expressionResolver)).doubleValue();
        if (divRoundedRectangleShape2 != null) {
            Intrinsics.m151743i(metrics, "metrics");
            str = "metrics";
            shapeM121716l = m121715k(this, divRoundedRectangleShape2, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
            if (shapeM121716l == null) {
            }
            shape = shapeM121716l;
            if (divRoundedRectangleShape != null) {
                Intrinsics.m151743i(metrics, str);
                shape2 = shape;
                shapeM121715k = m121715k(this, divRoundedRectangleShape, metrics, expressionResolver, divIndicator.activeItemColor, 0.0f, 8, null);
                if (shapeM121715k == null) {
                    shapeM121709e = shapeM121715k;
                    divIndicatorBinder = this;
                }
                if (divRoundedRectangleShape3 != null) {
                    Intrinsics.m151743i(metrics, str);
                    str2 = str;
                    shapeM121710f = m121715k(this, divRoundedRectangleShape3, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
                    if (shapeM121710f == null) {
                    }
                    IndicatorParams.Shape shape3 = shapeM121710f;
                    IndicatorParams.Animation animationM121718d = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
                    divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
                    if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                        DivFixedSize divFixedSize = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                        Intrinsics.m151743i(metrics, str2);
                        stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize, metrics, expressionResolver));
                    } else {
                        if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                            throw new NoWhenBranchMatchedException();
                        }
                        DivIndicatorItemPlacement.Stretch stretch2 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                        DivFixedSize divFixedSize2 = stretch2.getValue().itemSpacing;
                        Intrinsics.m151743i(metrics, str2);
                        float fM121320E0 = BaseDivViewExtensionsKt.m121320E0(divFixedSize2, metrics, expressionResolver);
                        jLongValue = ((Number) stretch2.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                        j3 = jLongValue >> 31;
                        if (j3 != 0 || j3 == -1) {
                            i3 = (int) jLongValue;
                        } else {
                            KAssert kAssert = KAssert.f135472a;
                            if (Assert.m123228q()) {
                                Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                            }
                            i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                        }
                        stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E0, i3);
                    }
                    divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d, shapeM121709e, shape2, shape3, stretch));
                }
                str2 = str;
                shapeM121710f = m121710f(this, shape2, fDoubleValue2, null, 2, null);
                IndicatorParams.Shape shape4 = shapeM121710f;
                IndicatorParams.Animation animationM121718d2 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
                divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                    DivFixedSize divFixedSize3 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                    Intrinsics.m151743i(metrics, str2);
                    stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize3, metrics, expressionResolver));
                } else {
                    if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DivIndicatorItemPlacement.Stretch stretch3 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                    DivFixedSize divFixedSize4 = stretch3.getValue().itemSpacing;
                    Intrinsics.m151743i(metrics, str2);
                    float fM121320E1 = BaseDivViewExtensionsKt.m121320E0(divFixedSize4, metrics, expressionResolver);
                    jLongValue = ((Number) stretch3.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                    j3 = jLongValue >> 31;
                    if (j3 != 0) {
                        i3 = (int) jLongValue;
                    } else {
                        i3 = (int) jLongValue;
                    }
                    stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E1, i3);
                }
                divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d2, shapeM121709e, shape2, shape4, stretch));
            }
            shape2 = shape;
            divIndicatorBinder = this;
            shapeM121709e = divIndicatorBinder.m121709e(shape2, fDoubleValue, (Integer) divIndicator.activeItemColor.mo124184c(expressionResolver));
            if (divRoundedRectangleShape3 != null) {
                Intrinsics.m151743i(metrics, str);
                str2 = str;
                shapeM121710f = m121715k(this, divRoundedRectangleShape3, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
                if (shapeM121710f == null) {
                }
                IndicatorParams.Shape shape5 = shapeM121710f;
                IndicatorParams.Animation animationM121718d3 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
                divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                    DivFixedSize divFixedSize5 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                    Intrinsics.m151743i(metrics, str2);
                    stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize5, metrics, expressionResolver));
                } else {
                    if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DivIndicatorItemPlacement.Stretch stretch4 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                    DivFixedSize divFixedSize6 = stretch4.getValue().itemSpacing;
                    Intrinsics.m151743i(metrics, str2);
                    float fM121320E2 = BaseDivViewExtensionsKt.m121320E0(divFixedSize6, metrics, expressionResolver);
                    jLongValue = ((Number) stretch4.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                    j3 = jLongValue >> 31;
                    if (j3 != 0) {
                        i3 = (int) jLongValue;
                    } else {
                        i3 = (int) jLongValue;
                    }
                    stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E2, i3);
                }
                divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d3, shapeM121709e, shape2, shape5, stretch));
            }
            str2 = str;
            shapeM121710f = m121710f(this, shape2, fDoubleValue2, null, 2, null);
            IndicatorParams.Shape shape6 = shapeM121710f;
            IndicatorParams.Animation animationM121718d4 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
            divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
            if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                DivFixedSize divFixedSize7 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                Intrinsics.m151743i(metrics, str2);
                stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize7, metrics, expressionResolver));
            } else {
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                    throw new NoWhenBranchMatchedException();
                }
                DivIndicatorItemPlacement.Stretch stretch5 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                DivFixedSize divFixedSize8 = stretch5.getValue().itemSpacing;
                Intrinsics.m151743i(metrics, str2);
                float fM121320E3 = BaseDivViewExtensionsKt.m121320E0(divFixedSize8, metrics, expressionResolver);
                jLongValue = ((Number) stretch5.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                j3 = jLongValue >> 31;
                if (j3 != 0) {
                    i3 = (int) jLongValue;
                } else {
                    i3 = (int) jLongValue;
                }
                stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E3, i3);
            }
            divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d4, shapeM121709e, shape2, shape6, stretch));
        }
        str = "metrics";
        if (divRoundedRectangleShape != null) {
            Intrinsics.m151743i(metrics, str);
            shapeM121716l = m121713i(divRoundedRectangleShape, metrics, expressionResolver, divIndicator.inactiveItemColor, 1 / fDoubleValue);
        } else {
            if (divRoundedRectangleShape3 != null) {
                Intrinsics.m151743i(metrics, str);
                shapeM121716l = m121713i(divRoundedRectangleShape3, metrics, expressionResolver, divIndicator.inactiveItemColor, fDoubleValue2);
            } else {
                shapeM121716l = null;
            }
            if (shapeM121716l == null) {
                DivShape divShape = divIndicator.shape;
                Intrinsics.m151743i(metrics, str);
                shapeM121716l = m121716l(this, divShape, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
            }
        }
        shape = shapeM121716l;
        if (divRoundedRectangleShape != null) {
            Intrinsics.m151743i(metrics, str);
            shape2 = shape;
            shapeM121715k = m121715k(this, divRoundedRectangleShape, metrics, expressionResolver, divIndicator.activeItemColor, 0.0f, 8, null);
            if (shapeM121715k == null) {
                shapeM121709e = shapeM121715k;
                divIndicatorBinder = this;
            }
            if (divRoundedRectangleShape3 != null) {
                Intrinsics.m151743i(metrics, str);
                str2 = str;
                shapeM121710f = m121715k(this, divRoundedRectangleShape3, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
                if (shapeM121710f == null) {
                }
                IndicatorParams.Shape shape7 = shapeM121710f;
                IndicatorParams.Animation animationM121718d5 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
                divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                    DivFixedSize divFixedSize9 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                    Intrinsics.m151743i(metrics, str2);
                    stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize9, metrics, expressionResolver));
                } else {
                    if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DivIndicatorItemPlacement.Stretch stretch6 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                    DivFixedSize divFixedSize10 = stretch6.getValue().itemSpacing;
                    Intrinsics.m151743i(metrics, str2);
                    float fM121320E4 = BaseDivViewExtensionsKt.m121320E0(divFixedSize10, metrics, expressionResolver);
                    jLongValue = ((Number) stretch6.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                    j3 = jLongValue >> 31;
                    if (j3 != 0) {
                        i3 = (int) jLongValue;
                    } else {
                        i3 = (int) jLongValue;
                    }
                    stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E4, i3);
                }
                divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d5, shapeM121709e, shape2, shape7, stretch));
            }
            str2 = str;
            shapeM121710f = m121710f(this, shape2, fDoubleValue2, null, 2, null);
            IndicatorParams.Shape shape8 = shapeM121710f;
            IndicatorParams.Animation animationM121718d6 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
            divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
            if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                DivFixedSize divFixedSize11 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                Intrinsics.m151743i(metrics, str2);
                stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize11, metrics, expressionResolver));
            } else {
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                    throw new NoWhenBranchMatchedException();
                }
                DivIndicatorItemPlacement.Stretch stretch7 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                DivFixedSize divFixedSize12 = stretch7.getValue().itemSpacing;
                Intrinsics.m151743i(metrics, str2);
                float fM121320E5 = BaseDivViewExtensionsKt.m121320E0(divFixedSize12, metrics, expressionResolver);
                jLongValue = ((Number) stretch7.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                j3 = jLongValue >> 31;
                if (j3 != 0) {
                    i3 = (int) jLongValue;
                } else {
                    i3 = (int) jLongValue;
                }
                stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E5, i3);
            }
            divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d6, shapeM121709e, shape2, shape8, stretch));
        }
        shape2 = shape;
        divIndicatorBinder = this;
        shapeM121709e = divIndicatorBinder.m121709e(shape2, fDoubleValue, (Integer) divIndicator.activeItemColor.mo124184c(expressionResolver));
        if (divRoundedRectangleShape3 != null) {
            Intrinsics.m151743i(metrics, str);
            str2 = str;
            shapeM121710f = m121715k(this, divRoundedRectangleShape3, metrics, expressionResolver, divIndicator.inactiveItemColor, 0.0f, 8, null);
            if (shapeM121710f == null) {
            }
            IndicatorParams.Shape shape9 = shapeM121710f;
            IndicatorParams.Animation animationM121718d7 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
            divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
            if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
                DivFixedSize divFixedSize13 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
                Intrinsics.m151743i(metrics, str2);
                stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize13, metrics, expressionResolver));
            } else {
                if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                    throw new NoWhenBranchMatchedException();
                }
                DivIndicatorItemPlacement.Stretch stretch8 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
                DivFixedSize divFixedSize14 = stretch8.getValue().itemSpacing;
                Intrinsics.m151743i(metrics, str2);
                float fM121320E6 = BaseDivViewExtensionsKt.m121320E0(divFixedSize14, metrics, expressionResolver);
                jLongValue = ((Number) stretch8.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
                j3 = jLongValue >> 31;
                if (j3 != 0) {
                    i3 = (int) jLongValue;
                } else {
                    i3 = (int) jLongValue;
                }
                stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E6, i3);
            }
            divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d7, shapeM121709e, shape2, shape9, stretch));
        }
        str2 = str;
        shapeM121710f = m121710f(this, shape2, fDoubleValue2, null, 2, null);
        IndicatorParams.Shape shape10 = shapeM121710f;
        IndicatorParams.Animation animationM121718d8 = divIndicatorBinder.m121718d((DivIndicator.Animation) divIndicator.animation.mo124184c(expressionResolver));
        divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
        if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
            DivFixedSize divFixedSize15 = ((DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X).getValue().spaceBetweenCenters;
            Intrinsics.m151743i(metrics, str2);
            stretch = new IndicatorParams.ItemPlacement.Default(BaseDivViewExtensionsKt.m121320E0(divFixedSize15, metrics, expressionResolver));
        } else {
            if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
                throw new NoWhenBranchMatchedException();
            }
            DivIndicatorItemPlacement.Stretch stretch9 = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
            DivFixedSize divFixedSize16 = stretch9.getValue().itemSpacing;
            Intrinsics.m151743i(metrics, str2);
            float fM121320E7 = BaseDivViewExtensionsKt.m121320E0(divFixedSize16, metrics, expressionResolver);
            jLongValue = ((Number) stretch9.getValue().maxVisibleItems.mo124184c(expressionResolver)).longValue();
            j3 = jLongValue >> 31;
            if (j3 != 0) {
                i3 = (int) jLongValue;
            } else {
                i3 = (int) jLongValue;
            }
            stretch = new IndicatorParams.ItemPlacement.Stretch(fM121320E7, i3);
        }
        divPagerIndicatorView.setStyle(new IndicatorParams.Style(animationM121718d8, shapeM121709e, shape2, shape10, stretch));
    }

    /* JADX INFO: renamed from: e */
    private final IndicatorParams.Shape m121709e(IndicatorParams.Shape shape, float f3, Integer num) {
        if (shape instanceof IndicatorParams.Shape.RoundedRect) {
            int iIntValue = num != null ? num.intValue() : shape.getColor();
            IndicatorParams.Shape.RoundedRect roundedRect = (IndicatorParams.Shape.RoundedRect) shape;
            return BaseDivViewExtensionsKt.m121323G(iIntValue, roundedRect.mo123798d().getItemWidth(), roundedRect.mo123798d().getItemHeight(), roundedRect.mo123798d().getCornerRadius(), f3, Float.valueOf(roundedRect.getStrokeWidth()), Integer.valueOf(roundedRect.getStrokeColor()));
        }
        if (shape instanceof IndicatorParams.Shape.Circle) {
            return BaseDivViewExtensionsKt.m121321F(num != null ? num.intValue() : shape.getColor(), ((IndicatorParams.Shape.Circle) shape).mo123798d().getRadius(), f3);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ IndicatorParams.Shape m121710f(DivIndicatorBinder divIndicatorBinder, IndicatorParams.Shape shape, float f3, Integer num, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            num = null;
        }
        return divIndicatorBinder.m121709e(shape, f3, num);
    }

    /* JADX INFO: renamed from: g */
    private final void m121711g(final DivPagerIndicatorView divPagerIndicatorView, final ExpressionResolver expressionResolver, final DivIndicator divIndicator) {
        m121708b(divPagerIndicatorView, expressionResolver, divIndicator);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivIndicatorBinder$observeStyle$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121719b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133185g.m121708b(divPagerIndicatorView, expressionResolver, divIndicator);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121719b(obj);
                return Unit.f175455a;
            }
        };
        divPagerIndicatorView.mo120776c(divIndicator.animation.mo124186f(expressionResolver, function1));
        divPagerIndicatorView.mo120776c(divIndicator.activeItemColor.mo124186f(expressionResolver, function1));
        divPagerIndicatorView.mo120776c(divIndicator.activeItemSize.mo124186f(expressionResolver, function1));
        divPagerIndicatorView.mo120776c(divIndicator.inactiveItemColor.mo124186f(expressionResolver, function1));
        divPagerIndicatorView.mo120776c(divIndicator.minimumItemSize.mo124186f(expressionResolver, function1));
        ExpressionSubscribersKt.m120789l(divPagerIndicatorView, divIndicator.shape, expressionResolver, function1);
        ExpressionSubscribersKt.m120788k(divPagerIndicatorView, divIndicator.activeShape, expressionResolver, function1);
        ExpressionSubscribersKt.m120788k(divPagerIndicatorView, divIndicator.inactiveShape, expressionResolver, function1);
        ExpressionSubscribersKt.m120788k(divPagerIndicatorView, divIndicator.inactiveMinimumShape, expressionResolver, function1);
        DivIndicatorItemPlacement divIndicatorItemPlacementM121349X = BaseDivViewExtensionsKt.m121349X(divIndicator);
        if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Default) {
            DivIndicatorItemPlacement.Default r2 = (DivIndicatorItemPlacement.Default) divIndicatorItemPlacementM121349X;
            divPagerIndicatorView.mo120776c(r2.getValue().spaceBetweenCenters.value.mo124186f(expressionResolver, function1));
            divPagerIndicatorView.mo120776c(r2.getValue().spaceBetweenCenters.unit.mo124186f(expressionResolver, function1));
        } else if (divIndicatorItemPlacementM121349X instanceof DivIndicatorItemPlacement.Stretch) {
            DivIndicatorItemPlacement.Stretch stretch = (DivIndicatorItemPlacement.Stretch) divIndicatorItemPlacementM121349X;
            divPagerIndicatorView.mo120776c(stretch.getValue().itemSpacing.value.mo124186f(expressionResolver, function1));
            divPagerIndicatorView.mo120776c(stretch.getValue().itemSpacing.unit.mo124186f(expressionResolver, function1));
            divPagerIndicatorView.mo120776c(stretch.getValue().maxVisibleItems.mo124186f(expressionResolver, function1));
        }
        m121712h(divPagerIndicatorView, divIndicator, expressionResolver, function1);
    }

    /* JADX INFO: renamed from: h */
    private final void m121712h(DivPagerIndicatorView divPagerIndicatorView, DivBase divBase, ExpressionResolver expressionResolver, Function1 function1) {
        Object objM128098b = divBase.getWidth().m128098b();
        if (objM128098b instanceof DivFixedSize) {
            ExpressionSubscribersKt.m120784g(divPagerIndicatorView, (DivFixedSize) objM128098b, expressionResolver, function1);
        }
        Object objM128098b2 = divBase.getHeight().m128098b();
        if (objM128098b2 instanceof DivFixedSize) {
            ExpressionSubscribersKt.m120784g(divPagerIndicatorView, (DivFixedSize) objM128098b2, expressionResolver, function1);
        }
    }

    /* JADX INFO: renamed from: i */
    private final IndicatorParams.Shape m121713i(DivRoundedRectangleShape divRoundedRectangleShape, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver, Expression expression, float f3) {
        DivSizeUnit divSizeUnit;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        DivStroke divStroke = divRoundedRectangleShape.stroke;
        if (divStroke == null || (expression4 = divStroke.unit) == null || (divSizeUnit = (DivSizeUnit) expression4.mo124184c(expressionResolver)) == null) {
            divSizeUnit = DivSizeUnit.DP;
        }
        DivStroke divStroke2 = divRoundedRectangleShape.stroke;
        Integer num = null;
        Integer numValueOf = (divStroke2 == null || (expression3 = divStroke2.width) == null) ? null : Integer.valueOf(BaseDivViewExtensionsKt.m121338N0(Double.valueOf(((Number) expression3.mo124184c(expressionResolver)).doubleValue()), displayMetrics, divSizeUnit));
        Expression expression5 = divRoundedRectangleShape.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String;
        if (expression5 != null) {
            expression = expression5;
        }
        int iIntValue = ((Number) expression.mo124184c(expressionResolver)).intValue();
        float fM121324G0 = BaseDivViewExtensionsKt.m121324G0(divRoundedRectangleShape.itemWidth, displayMetrics, expressionResolver);
        float fM121324G1 = BaseDivViewExtensionsKt.m121324G0(divRoundedRectangleShape.itemHeight, displayMetrics, expressionResolver);
        float fM121324G2 = BaseDivViewExtensionsKt.m121324G0(divRoundedRectangleShape.cornerRadius, displayMetrics, expressionResolver);
        Float fValueOf = numValueOf != null ? Float.valueOf(numValueOf.intValue()) : null;
        DivStroke divStroke3 = divRoundedRectangleShape.stroke;
        if (divStroke3 != null && (expression2 = divStroke3.color) != null) {
            num = (Integer) expression2.mo124184c(expressionResolver);
        }
        return BaseDivViewExtensionsKt.m121323G(iIntValue, fM121324G0, fM121324G1, fM121324G2, f3, fValueOf, num);
    }

    /* JADX INFO: renamed from: j */
    private final IndicatorParams.Shape m121714j(DivShape divShape, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver, Expression expression, float f3) {
        if (divShape instanceof DivShape.RoundedRectangle) {
            return m121713i(((DivShape.RoundedRectangle) divShape).getValue(), displayMetrics, expressionResolver, expression, f3);
        }
        if (!(divShape instanceof DivShape.Circle)) {
            throw new NoWhenBranchMatchedException();
        }
        return BaseDivViewExtensionsKt.m121321F(((Number) expression.mo124184c(expressionResolver)).intValue(), BaseDivViewExtensionsKt.m121324G0(((DivShape.Circle) divShape).getValue().radius, displayMetrics, expressionResolver), f3);
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ IndicatorParams.Shape m121715k(DivIndicatorBinder divIndicatorBinder, DivRoundedRectangleShape divRoundedRectangleShape, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver, Expression expression, float f3, int i3, Object obj) {
        return divIndicatorBinder.m121713i(divRoundedRectangleShape, displayMetrics, expressionResolver, expression, (i3 & 8) != 0 ? 1.0f : f3);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ IndicatorParams.Shape m121716l(DivIndicatorBinder divIndicatorBinder, DivShape divShape, DisplayMetrics displayMetrics, ExpressionResolver expressionResolver, Expression expression, float f3, int i3, Object obj) {
        return divIndicatorBinder.m121714j(divShape, displayMetrics, expressionResolver, expression, (i3 & 8) != 0 ? 1.0f : f3);
    }

    /* JADX INFO: renamed from: c */
    public void m121717c(BindingContext context, DivPagerIndicatorView view, DivIndicator div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        String str = div.pagerId;
        if (str != null) {
            this.pagerIndicatorConnector.m122156b(str, view);
        }
        DivIndicator div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        this.baseBinder.m121553M(context, view, div, div2);
        m121711g(view, expressionResolver, div);
    }

    /* JADX INFO: renamed from: d */
    public final IndicatorParams.Animation m121718d(DivIndicator.Animation animation) {
        Intrinsics.m151744j(animation, "<this>");
        if (animation == DivIndicator.Animation.WORM) {
            return IndicatorParams.Animation.WORM;
        }
        return animation == DivIndicator.Animation.SLIDER ? IndicatorParams.Animation.SLIDER : IndicatorParams.Animation.SCALE;
    }
}

package com.yandex.div.core.util;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.internal.core.ExpressionSubscriber;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAbsoluteEdgeInsets;
import com.yandex.div2.DivBackground;
import com.yandex.div2.DivCircleShape;
import com.yandex.div2.DivDrawable;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFilter;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivImageBackground;
import com.yandex.div2.DivLinearGradient;
import com.yandex.div2.DivNinePatchBackground;
import com.yandex.div2.DivPivot;
import com.yandex.div2.DivPivotFixed;
import com.yandex.div2.DivRadialGradient;
import com.yandex.div2.DivRadialGradientCenter;
import com.yandex.div2.DivRadialGradientRadius;
import com.yandex.div2.DivRoundedRectangleShape;
import com.yandex.div2.DivShape;
import com.yandex.div2.DivShapeDrawable;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivStroke;
import com.yandex.div2.DivTransform;
import com.yandex.div2.DivWrapContentSize;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\r\u001a\u00020\u0007*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0011\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0014\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0018\u001a\u00020\u0007*\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\u00020\u0007*\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010 \u001a\u00020\u0007*\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b \u0010!\u001a9\u0010$\u001a\u00020\u0007*\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a9\u0010(\u001a\u00020\u0007*\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b(\u0010)\u001a9\u0010,\u001a\u00020\u0007*\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b,\u0010-\u001a9\u00100\u001a\u00020\u0007*\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b0\u00101\u001a9\u00104\u001a\u00020\u0007*\u00020\u00002\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b4\u00105\u001a9\u00108\u001a\u00020\u0007*\u00020\u00002\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b8\u00109\u001a9\u0010<\u001a\u00020\u0007*\u00020\u00002\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b<\u0010=\u001a9\u0010@\u001a\u00020\u0007*\u00020\u00002\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b@\u0010A¨\u0006B"}, m150671d2 = {"Lcom/yandex/div/internal/core/ExpressionSubscriber;", "Lcom/yandex/div2/DivSize;", "size", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lkotlin/Function1;", "", "", "callback", "m", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivSize;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivFixedSize;", "fixedSize", "g", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivEdgeInsets;", "insets", "e", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivAbsoluteEdgeInsets;", "a", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivAbsoluteEdgeInsets;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivTransform;", "transform", "o", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivTransform;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivPivot;", "pivot", "h", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivPivot;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivFilter;", "filter", "f", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivFilter;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivDrawable;", "drawable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivDrawable;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivShape;", "shape", "l", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivShape;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivRoundedRectangleShape;", "roundedRectangle", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivRoundedRectangleShape;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivCircleShape;", "circle", "c", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivCircleShape;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivStroke;", "stroke", C13832nb.f102296q, "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivStroke;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivBackground;", C23480G2.f163257g, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivBackground;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivRadialGradientCenter;", TtmlNode.CENTER, "i", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivRadialGradientCenter;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div2/DivRadialGradientRadius;", "radius", "j", "(Lcom/yandex/div/internal/core/ExpressionSubscriber;Lcom/yandex/div2/DivRadialGradientRadius;Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)V", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ExpressionSubscribersKt {
    /* JADX INFO: renamed from: a */
    public static final void m120778a(ExpressionSubscriber expressionSubscriber, DivAbsoluteEdgeInsets divAbsoluteEdgeInsets, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divAbsoluteEdgeInsets == null) {
            return;
        }
        expressionSubscriber.mo120776c(divAbsoluteEdgeInsets.left.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divAbsoluteEdgeInsets.top.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divAbsoluteEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divAbsoluteEdgeInsets.bottom.mo124186f(resolver, callback));
    }

    /* JADX INFO: renamed from: b */
    public static final void m120779b(ExpressionSubscriber expressionSubscriber, DivBackground divBackground, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divBackground != null) {
            if (divBackground instanceof DivBackground.Solid) {
                expressionSubscriber.mo120776c(((DivBackground.Solid) divBackground).getValue().color.mo124186f(resolver, callback));
                return;
            }
            if (divBackground instanceof DivBackground.Image) {
                DivImageBackground value = ((DivBackground.Image) divBackground).getValue();
                expressionSubscriber.mo120776c(value.alpha.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.imageUrl.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.contentAlignmentHorizontal.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.contentAlignmentVertical.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.preloadRequired.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.scale.mo124186f(resolver, callback));
                List list = value.filters;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        m120783f(expressionSubscriber, (DivFilter) it.next(), resolver, callback);
                    }
                    return;
                }
                return;
            }
            if (divBackground instanceof DivBackground.LinearGradient) {
                DivLinearGradient value2 = ((DivBackground.LinearGradient) divBackground).getValue();
                expressionSubscriber.mo120776c(value2.angle.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value2.colors.mo124179b(resolver, callback));
            } else {
                if (divBackground instanceof DivBackground.RadialGradient) {
                    DivRadialGradient value3 = ((DivBackground.RadialGradient) divBackground).getValue();
                    expressionSubscriber.mo120776c(value3.colors.mo124179b(resolver, callback));
                    m120786i(expressionSubscriber, value3.centerX, resolver, callback);
                    m120786i(expressionSubscriber, value3.centerY, resolver, callback);
                    m120787j(expressionSubscriber, value3.radius, resolver, callback);
                    return;
                }
                if (divBackground instanceof DivBackground.NinePatch) {
                    DivNinePatchBackground value4 = ((DivBackground.NinePatch) divBackground).getValue();
                    expressionSubscriber.mo120776c(value4.imageUrl.mo124186f(resolver, callback));
                    m120778a(expressionSubscriber, value4.insets, resolver, callback);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m120780c(ExpressionSubscriber expressionSubscriber, DivCircleShape divCircleShape, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divCircleShape == null) {
            return;
        }
        Expression expression = divCircleShape.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String;
        expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(resolver, callback) : null);
        m120784g(expressionSubscriber, divCircleShape.radius, resolver, callback);
        m120791n(expressionSubscriber, divCircleShape.stroke, resolver, callback);
    }

    /* JADX INFO: renamed from: d */
    public static final void m120781d(ExpressionSubscriber expressionSubscriber, DivDrawable divDrawable, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divDrawable == null || !(divDrawable instanceof DivDrawable.Shape)) {
            return;
        }
        DivShapeDrawable value = ((DivDrawable.Shape) divDrawable).getValue();
        expressionSubscriber.mo120776c(value.color.mo124186f(resolver, callback));
        m120789l(expressionSubscriber, value.shape, resolver, callback);
        m120791n(expressionSubscriber, value.stroke, resolver, callback);
    }

    /* JADX INFO: renamed from: e */
    public static final void m120782e(ExpressionSubscriber expressionSubscriber, DivEdgeInsets divEdgeInsets, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divEdgeInsets == null) {
            return;
        }
        expressionSubscriber.mo120776c(divEdgeInsets.top.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divEdgeInsets.bottom.mo124186f(resolver, callback));
        Expression expression = divEdgeInsets.start;
        if (expression == null && divEdgeInsets.end == null) {
            expressionSubscriber.mo120776c(divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String.mo124186f(resolver, callback));
            expressionSubscriber.mo120776c(divEdgeInsets.right.mo124186f(resolver, callback));
        } else {
            expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(resolver, callback) : null);
            Expression expression2 = divEdgeInsets.end;
            expressionSubscriber.mo120776c(expression2 != null ? expression2.mo124186f(resolver, callback) : null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m120783f(ExpressionSubscriber expressionSubscriber, DivFilter divFilter, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divFilter == null || (divFilter instanceof DivFilter.RtlMirror) || !(divFilter instanceof DivFilter.Blur)) {
            return;
        }
        expressionSubscriber.mo120776c(((DivFilter.Blur) divFilter).getValue().radius.mo124186f(resolver, callback));
    }

    /* JADX INFO: renamed from: g */
    public static final void m120784g(ExpressionSubscriber expressionSubscriber, DivFixedSize divFixedSize, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divFixedSize == null) {
            return;
        }
        expressionSubscriber.mo120776c(divFixedSize.value.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divFixedSize.unit.mo124186f(resolver, callback));
    }

    /* JADX INFO: renamed from: h */
    public static final void m120785h(ExpressionSubscriber expressionSubscriber, DivPivot divPivot, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divPivot != null) {
            if (!(divPivot instanceof DivPivot.Fixed)) {
                if (divPivot instanceof DivPivot.Percentage) {
                    expressionSubscriber.mo120776c(((DivPivot.Percentage) divPivot).getValue().value.mo124186f(resolver, callback));
                }
            } else {
                DivPivotFixed value = ((DivPivot.Fixed) divPivot).getValue();
                Expression expression = value.value;
                expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(resolver, callback) : null);
                expressionSubscriber.mo120776c(value.unit.mo124186f(resolver, callback));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m120786i(ExpressionSubscriber expressionSubscriber, DivRadialGradientCenter divRadialGradientCenter, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divRadialGradientCenter != null) {
            if (divRadialGradientCenter instanceof DivRadialGradientCenter.Fixed) {
                DivRadialGradientCenter.Fixed fixed = (DivRadialGradientCenter.Fixed) divRadialGradientCenter;
                expressionSubscriber.mo120776c(fixed.getValue().unit.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(fixed.getValue().value.mo124186f(resolver, callback));
            } else if (divRadialGradientCenter instanceof DivRadialGradientCenter.Relative) {
                expressionSubscriber.mo120776c(((DivRadialGradientCenter.Relative) divRadialGradientCenter).getValue().value.mo124186f(resolver, callback));
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m120787j(ExpressionSubscriber expressionSubscriber, DivRadialGradientRadius divRadialGradientRadius, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divRadialGradientRadius != null) {
            if (divRadialGradientRadius instanceof DivRadialGradientRadius.FixedSize) {
                DivRadialGradientRadius.FixedSize fixedSize = (DivRadialGradientRadius.FixedSize) divRadialGradientRadius;
                expressionSubscriber.mo120776c(fixedSize.getValue().unit.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(fixedSize.getValue().value.mo124186f(resolver, callback));
            } else if (divRadialGradientRadius instanceof DivRadialGradientRadius.Relative) {
                expressionSubscriber.mo120776c(((DivRadialGradientRadius.Relative) divRadialGradientRadius).getValue().value.mo124186f(resolver, callback));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m120788k(ExpressionSubscriber expressionSubscriber, DivRoundedRectangleShape divRoundedRectangleShape, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divRoundedRectangleShape == null) {
            return;
        }
        Expression expression = divRoundedRectangleShape.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String;
        expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(resolver, callback) : null);
        m120784g(expressionSubscriber, divRoundedRectangleShape.cornerRadius, resolver, callback);
        m120784g(expressionSubscriber, divRoundedRectangleShape.itemWidth, resolver, callback);
        m120784g(expressionSubscriber, divRoundedRectangleShape.itemHeight, resolver, callback);
        m120791n(expressionSubscriber, divRoundedRectangleShape.stroke, resolver, callback);
    }

    /* JADX INFO: renamed from: l */
    public static final void m120789l(ExpressionSubscriber expressionSubscriber, DivShape divShape, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divShape != null) {
            if (divShape instanceof DivShape.RoundedRectangle) {
                m120788k(expressionSubscriber, ((DivShape.RoundedRectangle) divShape).getValue(), resolver, callback);
            } else if (divShape instanceof DivShape.Circle) {
                m120780c(expressionSubscriber, ((DivShape.Circle) divShape).getValue(), resolver, callback);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m120790m(ExpressionSubscriber expressionSubscriber, DivSize divSize, ExpressionResolver resolver, Function1 callback) {
        Expression expression;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divSize != null) {
            if (divSize instanceof DivSize.Fixed) {
                DivFixedSize value = ((DivSize.Fixed) divSize).getValue();
                expressionSubscriber.mo120776c(value.value.mo124186f(resolver, callback));
                expressionSubscriber.mo120776c(value.unit.mo124186f(resolver, callback));
                return;
            }
            Disposable disposableMo124186f = null;
            if (divSize instanceof DivSize.MatchParent) {
                Expression expression5 = ((DivSize.MatchParent) divSize).getValue().weight;
                expressionSubscriber.mo120776c(expression5 != null ? expression5.mo124186f(resolver, callback) : null);
                return;
            }
            if (divSize instanceof DivSize.WrapContent) {
                DivWrapContentSize value2 = ((DivSize.WrapContent) divSize).getValue();
                Expression expression6 = value2.constrained;
                expressionSubscriber.mo120776c(expression6 != null ? expression6.mo124186f(resolver, callback) : null);
                DivWrapContentSize.ConstraintSize constraintSize = value2.minSize;
                expressionSubscriber.mo120776c((constraintSize == null || (expression4 = constraintSize.value) == null) ? null : expression4.mo124186f(resolver, callback));
                DivWrapContentSize.ConstraintSize constraintSize2 = value2.minSize;
                expressionSubscriber.mo120776c((constraintSize2 == null || (expression3 = constraintSize2.unit) == null) ? null : expression3.mo124186f(resolver, callback));
                DivWrapContentSize.ConstraintSize constraintSize3 = value2.maxSize;
                expressionSubscriber.mo120776c((constraintSize3 == null || (expression2 = constraintSize3.value) == null) ? null : expression2.mo124186f(resolver, callback));
                DivWrapContentSize.ConstraintSize constraintSize4 = value2.maxSize;
                if (constraintSize4 != null && (expression = constraintSize4.unit) != null) {
                    disposableMo124186f = expression.mo124186f(resolver, callback);
                }
                expressionSubscriber.mo120776c(disposableMo124186f);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m120791n(ExpressionSubscriber expressionSubscriber, DivStroke divStroke, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divStroke == null) {
            return;
        }
        expressionSubscriber.mo120776c(divStroke.color.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divStroke.width.mo124186f(resolver, callback));
        expressionSubscriber.mo120776c(divStroke.unit.mo124186f(resolver, callback));
    }

    /* JADX INFO: renamed from: o */
    public static final void m120792o(ExpressionSubscriber expressionSubscriber, DivTransform divTransform, ExpressionResolver resolver, Function1 callback) {
        Intrinsics.m151744j(expressionSubscriber, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        if (divTransform == null) {
            return;
        }
        Expression expression = divTransform.rotation;
        expressionSubscriber.mo120776c(expression != null ? expression.mo124186f(resolver, callback) : null);
        m120785h(expressionSubscriber, divTransform.pivotX, resolver, callback);
        m120785h(expressionSubscriber, divTransform.pivotY, resolver, callback);
    }
}

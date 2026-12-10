package com.yandex.div.core.util;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionsKt;
import com.yandex.div2.DivAbsoluteEdgeInsets;
import com.yandex.div2.DivBackground;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivCornersRadius;
import com.yandex.div2.DivDimension;
import com.yandex.div2.DivDrawable;
import com.yandex.div2.DivEdgeInsets;
import com.yandex.div2.DivFilter;
import com.yandex.div2.DivFixedSize;
import com.yandex.div2.DivInput;
import com.yandex.div2.DivPivot;
import com.yandex.div2.DivPoint;
import com.yandex.div2.DivRadialGradientCenter;
import com.yandex.div2.DivRadialGradientRadius;
import com.yandex.div2.DivShadow;
import com.yandex.div2.DivShape;
import com.yandex.div2.DivSize;
import com.yandex.div2.DivStroke;
import com.yandex.div2.DivTransform;
import com.yandex.div2.DivWrapContentSize;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u0002*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u0002*\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u0002*\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\u0002*\u0004\u0018\u00010\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u00020\u0002*\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0012\u001a\u00020\u0002*\u0004\u0018\u00010\u00112\b\u0010\u0001\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u00020\u0002*\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0017\u001a\u00020\u0002*\u0004\u0018\u00010\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u0002*\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u0002*\u0004\u0018\u00010\u001b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u0002*\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010!\u001a\u00020\u0002*\u0004\u0018\u00010 2\b\u0010\u0001\u001a\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010#\u001a\u00020\u0002*\u0004\u0018\u00010 H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010&\u001a\u00020\u0002*\u0004\u0018\u00010%2\b\u0010\u0001\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010(\u001a\u00020\u0002*\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010+\u001a\u00020\u0002*\u0004\u0018\u00010*2\b\u0010\u0001\u001a\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0015\u0010-\u001a\u00020\u0002*\u0004\u0018\u00010*H\u0000¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u00020\u0002*\u0004\u0018\u00010/2\b\u0010\u0001\u001a\u0004\u0018\u00010/H\u0000¢\u0006\u0004\b0\u00101\u001a\u0015\u00102\u001a\u00020\u0002*\u0004\u0018\u00010/H\u0000¢\u0006\u0004\b2\u00103\u001a\u001f\u00105\u001a\u00020\u0002*\u0004\u0018\u0001042\b\u0010\u0001\u001a\u0004\u0018\u000104H\u0000¢\u0006\u0004\b5\u00106\u001a\u0015\u00107\u001a\u00020\u0002*\u0004\u0018\u000104H\u0000¢\u0006\u0004\b7\u00108\u001a\u001f\u0010:\u001a\u00020\u0002*\u0004\u0018\u0001092\b\u0010\u0001\u001a\u0004\u0018\u000109H\u0000¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010<\u001a\u00020\u0002*\u0004\u0018\u000109H\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010?\u001a\u00020\u0002*\u0004\u0018\u00010>2\b\u0010\u0001\u001a\u0004\u0018\u00010>H\u0000¢\u0006\u0004\b?\u0010@\u001a\u0015\u0010A\u001a\u00020\u0002*\u0004\u0018\u00010>H\u0000¢\u0006\u0004\bA\u0010B\u001a\u001f\u0010D\u001a\u00020\u0002*\u0004\u0018\u00010C2\b\u0010\u0001\u001a\u0004\u0018\u00010CH\u0000¢\u0006\u0004\bD\u0010E\u001a\u0015\u0010F\u001a\u00020\u0002*\u0004\u0018\u00010CH\u0000¢\u0006\u0004\bF\u0010G\u001a\u001f\u0010I\u001a\u00020\u0002*\u0004\u0018\u00010H2\b\u0010\u0001\u001a\u0004\u0018\u00010HH\u0000¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010K\u001a\u00020\u0002*\u0004\u0018\u00010HH\u0000¢\u0006\u0004\bK\u0010L\u001a\u001f\u0010N\u001a\u00020\u0002*\u0004\u0018\u00010M2\b\u0010\u0001\u001a\u0004\u0018\u00010MH\u0000¢\u0006\u0004\bN\u0010O\u001a\u0015\u0010P\u001a\u00020\u0002*\u0004\u0018\u00010MH\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001f\u0010S\u001a\u00020\u0002*\u0004\u0018\u00010R2\b\u0010\u0001\u001a\u0004\u0018\u00010RH\u0000¢\u0006\u0004\bS\u0010T\u001a\u0015\u0010U\u001a\u00020\u0002*\u0004\u0018\u00010RH\u0000¢\u0006\u0004\bU\u0010V\u001a\u001f\u0010X\u001a\u00020\u0002*\u0004\u0018\u00010W2\b\u0010\u0001\u001a\u0004\u0018\u00010WH\u0000¢\u0006\u0004\bX\u0010Y\u001a\u0015\u0010Z\u001a\u00020\u0002*\u0004\u0018\u00010WH\u0000¢\u0006\u0004\bZ\u0010[\u001a\u001f\u0010]\u001a\u00020\u0002*\u0004\u0018\u00010\\2\b\u0010\u0001\u001a\u0004\u0018\u00010\\H\u0000¢\u0006\u0004\b]\u0010^\u001a\u0015\u0010_\u001a\u00020\u0002*\u0004\u0018\u00010\\H\u0000¢\u0006\u0004\b_\u0010`¨\u0006a"}, m150671d2 = {"Lcom/yandex/div2/DivSize;", "other", "", CampaignEx.JSON_KEY_AD_Q, "(Lcom/yandex/div2/DivSize;Lcom/yandex/div2/DivSize;)Z", "J", "(Lcom/yandex/div2/DivSize;)Z", "Lcom/yandex/div2/DivFixedSize;", "i", "(Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div2/DivFixedSize;)Z", "B", "(Lcom/yandex/div2/DivFixedSize;)Z", "Lcom/yandex/div2/DivEdgeInsets;", "g", "(Lcom/yandex/div2/DivEdgeInsets;Lcom/yandex/div2/DivEdgeInsets;)Z", "z", "(Lcom/yandex/div2/DivEdgeInsets;)Z", "Lcom/yandex/div2/DivAbsoluteEdgeInsets;", "a", "(Lcom/yandex/div2/DivAbsoluteEdgeInsets;Lcom/yandex/div2/DivAbsoluteEdgeInsets;)Z", "t", "(Lcom/yandex/div2/DivAbsoluteEdgeInsets;)Z", "Lcom/yandex/div2/DivTransform;", "s", "(Lcom/yandex/div2/DivTransform;Lcom/yandex/div2/DivTransform;)Z", "L", "(Lcom/yandex/div2/DivTransform;)Z", "Lcom/yandex/div2/DivPivot;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div2/DivPivot;Lcom/yandex/div2/DivPivot;)Z", "D", "(Lcom/yandex/div2/DivPivot;)Z", "Lcom/yandex/div2/DivFilter;", "h", "(Lcom/yandex/div2/DivFilter;Lcom/yandex/div2/DivFilter;)Z", "A", "(Lcom/yandex/div2/DivFilter;)Z", "Lcom/yandex/div2/DivDrawable;", "f", "(Lcom/yandex/div2/DivDrawable;Lcom/yandex/div2/DivDrawable;)Z", "y", "(Lcom/yandex/div2/DivDrawable;)Z", "Lcom/yandex/div2/DivShape;", TtmlNode.TAG_P, "(Lcom/yandex/div2/DivShape;Lcom/yandex/div2/DivShape;)Z", "I", "(Lcom/yandex/div2/DivShape;)Z", "Lcom/yandex/div2/DivStroke;", "r", "(Lcom/yandex/div2/DivStroke;Lcom/yandex/div2/DivStroke;)Z", "K", "(Lcom/yandex/div2/DivStroke;)Z", "Lcom/yandex/div2/DivBorder;", "c", "(Lcom/yandex/div2/DivBorder;Lcom/yandex/div2/DivBorder;)Z", "v", "(Lcom/yandex/div2/DivBorder;)Z", "Lcom/yandex/div2/DivCornersRadius;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivCornersRadius;Lcom/yandex/div2/DivCornersRadius;)Z", "w", "(Lcom/yandex/div2/DivCornersRadius;)Z", "Lcom/yandex/div2/DivShadow;", "o", "(Lcom/yandex/div2/DivShadow;Lcom/yandex/div2/DivShadow;)Z", "H", "(Lcom/yandex/div2/DivShadow;)Z", "Lcom/yandex/div2/DivPoint;", "l", "(Lcom/yandex/div2/DivPoint;Lcom/yandex/div2/DivPoint;)Z", "E", "(Lcom/yandex/div2/DivPoint;)Z", "Lcom/yandex/div2/DivDimension;", "e", "(Lcom/yandex/div2/DivDimension;Lcom/yandex/div2/DivDimension;)Z", "x", "(Lcom/yandex/div2/DivDimension;)Z", "Lcom/yandex/div2/DivBackground;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivBackground;Lcom/yandex/div2/DivBackground;)Z", "u", "(Lcom/yandex/div2/DivBackground;)Z", "Lcom/yandex/div2/DivRadialGradientCenter;", "m", "(Lcom/yandex/div2/DivRadialGradientCenter;Lcom/yandex/div2/DivRadialGradientCenter;)Z", "F", "(Lcom/yandex/div2/DivRadialGradientCenter;)Z", "Lcom/yandex/div2/DivRadialGradientRadius;", C13832nb.f102296q, "(Lcom/yandex/div2/DivRadialGradientRadius;Lcom/yandex/div2/DivRadialGradientRadius;)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/yandex/div2/DivRadialGradientRadius;)Z", "Lcom/yandex/div2/DivInput$NativeInterface;", "j", "(Lcom/yandex/div2/DivInput$NativeInterface;Lcom/yandex/div2/DivInput$NativeInterface;)Z", "C", "(Lcom/yandex/div2/DivInput$NativeInterface;)Z", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivDataExtensionsKt {
    /* JADX INFO: renamed from: A */
    public static final boolean m120717A(DivFilter divFilter) {
        if (divFilter == null || (divFilter instanceof DivFilter.RtlMirror)) {
            return true;
        }
        if (divFilter instanceof DivFilter.Blur) {
            return ExpressionsKt.m124199c(((DivFilter.Blur) divFilter).getValue().radius);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m120718B(DivFixedSize divFixedSize) {
        if (divFixedSize == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divFixedSize.value) && ExpressionsKt.m124199c(divFixedSize.unit);
    }

    /* JADX INFO: renamed from: C */
    public static final boolean m120719C(DivInput.NativeInterface nativeInterface) {
        if (nativeInterface == null) {
            return true;
        }
        return ExpressionsKt.m124199c(nativeInterface.color);
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m120720D(DivPivot divPivot) {
        if (divPivot == null) {
            return true;
        }
        if (divPivot instanceof DivPivot.Fixed) {
            DivPivot.Fixed fixed = (DivPivot.Fixed) divPivot;
            return ExpressionsKt.m124201e(fixed.getValue().value) && ExpressionsKt.m124201e(fixed.getValue().value);
        }
        if (divPivot instanceof DivPivot.Percentage) {
            return ExpressionsKt.m124199c(((DivPivot.Percentage) divPivot).getValue().value);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m120721E(DivPoint divPoint) {
        if (divPoint == null) {
            return true;
        }
        return m120752x(divPoint.x) && m120752x(divPoint.y);
    }

    /* JADX INFO: renamed from: F */
    public static final boolean m120722F(DivRadialGradientCenter divRadialGradientCenter) {
        if (divRadialGradientCenter == null) {
            return true;
        }
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Fixed) {
            DivRadialGradientCenter.Fixed fixed = (DivRadialGradientCenter.Fixed) divRadialGradientCenter;
            return ExpressionsKt.m124199c(fixed.getValue().unit) && ExpressionsKt.m124199c(fixed.getValue().value);
        }
        if (divRadialGradientCenter instanceof DivRadialGradientCenter.Relative) {
            return ExpressionsKt.m124199c(((DivRadialGradientCenter.Relative) divRadialGradientCenter).getValue().value);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m120723G(DivRadialGradientRadius divRadialGradientRadius) {
        if (divRadialGradientRadius == null) {
            return true;
        }
        if (divRadialGradientRadius instanceof DivRadialGradientRadius.FixedSize) {
            DivRadialGradientRadius.FixedSize fixedSize = (DivRadialGradientRadius.FixedSize) divRadialGradientRadius;
            return ExpressionsKt.m124199c(fixedSize.getValue().unit) && ExpressionsKt.m124199c(fixedSize.getValue().value);
        }
        if (divRadialGradientRadius instanceof DivRadialGradientRadius.Relative) {
            return ExpressionsKt.m124199c(((DivRadialGradientRadius.Relative) divRadialGradientRadius).getValue().value);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m120724H(DivShadow divShadow) {
        if (divShadow == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divShadow.alpha) && ExpressionsKt.m124199c(divShadow.blur) && ExpressionsKt.m124199c(divShadow.color) && m120721E(divShadow.offset);
    }

    /* JADX INFO: renamed from: I */
    public static final boolean m120725I(DivShape divShape) {
        DivStroke divStroke;
        if (divShape == null) {
            return true;
        }
        if (divShape instanceof DivShape.RoundedRectangle) {
            DivShape.RoundedRectangle roundedRectangle = (DivShape.RoundedRectangle) divShape;
            if (ExpressionsKt.m124201e(roundedRectangle.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String) && m120727K(roundedRectangle.getValue().stroke) && m120718B(roundedRectangle.getValue().itemWidth) && m120718B(roundedRectangle.getValue().itemHeight) && m120718B(roundedRectangle.getValue().cornerRadius)) {
                return true;
            }
        } else {
            if (!(divShape instanceof DivShape.Circle)) {
                throw new NoWhenBranchMatchedException();
            }
            DivShape.Circle circle = (DivShape.Circle) divShape;
            if (ExpressionsKt.m124201e(circle.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String) && (((divStroke = circle.getValue().stroke) == null || m120727K(divStroke)) && m120718B(circle.getValue().radius))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m120726J(DivSize divSize) {
        if (divSize == null) {
            return true;
        }
        if (divSize instanceof DivSize.Fixed) {
            DivSize.Fixed fixed = (DivSize.Fixed) divSize;
            if (ExpressionsKt.m124199c(fixed.getValue().value) && ExpressionsKt.m124199c(fixed.getValue().unit)) {
                return true;
            }
        } else {
            if (divSize instanceof DivSize.MatchParent) {
                return ExpressionsKt.m124201e(((DivSize.MatchParent) divSize).getValue().weight);
            }
            if (!(divSize instanceof DivSize.WrapContent)) {
                throw new NoWhenBranchMatchedException();
            }
            DivSize.WrapContent wrapContent = (DivSize.WrapContent) divSize;
            if (ExpressionsKt.m124201e(wrapContent.getValue().constrained)) {
                DivWrapContentSize.ConstraintSize constraintSize = wrapContent.getValue().minSize;
                if (ExpressionsKt.m124201e(constraintSize != null ? constraintSize.value : null)) {
                    DivWrapContentSize.ConstraintSize constraintSize2 = wrapContent.getValue().minSize;
                    if (ExpressionsKt.m124201e(constraintSize2 != null ? constraintSize2.unit : null)) {
                        DivWrapContentSize.ConstraintSize constraintSize3 = wrapContent.getValue().maxSize;
                        if (ExpressionsKt.m124201e(constraintSize3 != null ? constraintSize3.value : null)) {
                            DivWrapContentSize.ConstraintSize constraintSize4 = wrapContent.getValue().maxSize;
                            if (ExpressionsKt.m124201e(constraintSize4 != null ? constraintSize4.unit : null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m120727K(DivStroke divStroke) {
        if (divStroke == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divStroke.color) && ExpressionsKt.m124199c(divStroke.width) && ExpressionsKt.m124199c(divStroke.unit);
    }

    /* JADX INFO: renamed from: L */
    public static final boolean m120728L(DivTransform divTransform) {
        if (divTransform == null) {
            return true;
        }
        return ExpressionsKt.m124201e(divTransform.rotation) && m120720D(divTransform.pivotX) && m120720D(divTransform.pivotY);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m120729a(DivAbsoluteEdgeInsets divAbsoluteEdgeInsets, DivAbsoluteEdgeInsets divAbsoluteEdgeInsets2) {
        if (divAbsoluteEdgeInsets == null && divAbsoluteEdgeInsets2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divAbsoluteEdgeInsets != null ? divAbsoluteEdgeInsets.left : null, divAbsoluteEdgeInsets2 != null ? divAbsoluteEdgeInsets2.left : null)) {
            if (ExpressionsKt.m124197a(divAbsoluteEdgeInsets != null ? divAbsoluteEdgeInsets.top : null, divAbsoluteEdgeInsets2 != null ? divAbsoluteEdgeInsets2.top : null)) {
                if (ExpressionsKt.m124197a(divAbsoluteEdgeInsets != null ? divAbsoluteEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String : null, divAbsoluteEdgeInsets2 != null ? divAbsoluteEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String : null)) {
                    if (ExpressionsKt.m124197a(divAbsoluteEdgeInsets != null ? divAbsoluteEdgeInsets.bottom : null, divAbsoluteEdgeInsets2 != null ? divAbsoluteEdgeInsets2.bottom : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m120730b(DivBackground divBackground, DivBackground divBackground2) {
        if (divBackground == null) {
            if (divBackground2 != null) {
                return false;
            }
        } else if (divBackground instanceof DivBackground.Solid) {
            if (!(divBackground2 instanceof DivBackground.Solid) || !ExpressionsKt.m124197a(((DivBackground.Solid) divBackground).getValue().color, ((DivBackground.Solid) divBackground2).getValue().color)) {
                return false;
            }
        } else if (divBackground instanceof DivBackground.Image) {
            DivBackground.Image image = (DivBackground.Image) divBackground;
            List listN = image.getValue().filters;
            if (listN == null) {
                listN = CollectionsKt.m151042n();
            }
            if (!(divBackground2 instanceof DivBackground.Image)) {
                return false;
            }
            DivBackground.Image image2 = (DivBackground.Image) divBackground2;
            if (!ExpressionsKt.m124197a(image.getValue().alpha, image2.getValue().alpha) || !ExpressionsKt.m124197a(image.getValue().contentAlignmentHorizontal, image2.getValue().contentAlignmentHorizontal) || !ExpressionsKt.m124197a(image.getValue().contentAlignmentVertical, image2.getValue().contentAlignmentVertical)) {
                return false;
            }
            List listN2 = image2.getValue().filters;
            if (listN2 == null) {
                listN2 = CollectionsKt.m151042n();
            }
            if (listN.size() != listN2.size()) {
                return false;
            }
            int i3 = 0;
            for (Object obj : listN) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                if (!m120736h((DivFilter) obj, (DivFilter) listN2.get(i3))) {
                    return false;
                }
                i3 = i4;
            }
            if (!ExpressionsKt.m124197a(image.getValue().imageUrl, image2.getValue().imageUrl) || !ExpressionsKt.m124197a(image.getValue().preloadRequired, image2.getValue().preloadRequired) || !ExpressionsKt.m124197a(image.getValue().scale, image2.getValue().scale)) {
                return false;
            }
        } else if (divBackground instanceof DivBackground.LinearGradient) {
            if (!(divBackground2 instanceof DivBackground.LinearGradient)) {
                return false;
            }
            DivBackground.LinearGradient linearGradient = (DivBackground.LinearGradient) divBackground;
            DivBackground.LinearGradient linearGradient2 = (DivBackground.LinearGradient) divBackground2;
            if (!ExpressionsKt.m124197a(linearGradient.getValue().angle, linearGradient2.getValue().angle) || !ExpressionsKt.m124198b(linearGradient.getValue().colors, linearGradient2.getValue().colors)) {
                return false;
            }
        } else if (divBackground instanceof DivBackground.RadialGradient) {
            if (!(divBackground2 instanceof DivBackground.RadialGradient)) {
                return false;
            }
            DivBackground.RadialGradient radialGradient = (DivBackground.RadialGradient) divBackground;
            DivBackground.RadialGradient radialGradient2 = (DivBackground.RadialGradient) divBackground2;
            if (!m120741m(radialGradient.getValue().centerX, radialGradient2.getValue().centerX) || !m120741m(radialGradient.getValue().centerY, radialGradient2.getValue().centerY) || !ExpressionsKt.m124198b(radialGradient.getValue().colors, radialGradient2.getValue().colors) || !m120742n(radialGradient.getValue().radius, radialGradient2.getValue().radius)) {
                return false;
            }
        } else {
            if (!(divBackground instanceof DivBackground.NinePatch)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divBackground2 instanceof DivBackground.NinePatch)) {
                return false;
            }
            DivBackground.NinePatch ninePatch = (DivBackground.NinePatch) divBackground;
            DivBackground.NinePatch ninePatch2 = (DivBackground.NinePatch) divBackground2;
            if (!ExpressionsKt.m124197a(ninePatch.getValue().imageUrl, ninePatch2.getValue().imageUrl) || !m120729a(ninePatch.getValue().insets, ninePatch2.getValue().insets)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m120731c(DivBorder divBorder, DivBorder divBorder2) {
        if (divBorder == null && divBorder2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divBorder != null ? divBorder.cornerRadius : null, divBorder2 != null ? divBorder2.cornerRadius : null)) {
            if (m120732d(divBorder != null ? divBorder.cornersRadius : null, divBorder2 != null ? divBorder2.cornersRadius : null)) {
                if (ExpressionsKt.m124197a(divBorder != null ? divBorder.hasShadow : null, divBorder2 != null ? divBorder2.hasShadow : null)) {
                    if (m120743o(divBorder != null ? divBorder.shadow : null, divBorder2 != null ? divBorder2.shadow : null)) {
                        if (m120746r(divBorder != null ? divBorder.stroke : null, divBorder2 != null ? divBorder2.stroke : null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m120732d(DivCornersRadius divCornersRadius, DivCornersRadius divCornersRadius2) {
        if (divCornersRadius == null && divCornersRadius2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divCornersRadius != null ? divCornersRadius.topLeft : null, divCornersRadius2 != null ? divCornersRadius2.topLeft : null)) {
            if (ExpressionsKt.m124197a(divCornersRadius != null ? divCornersRadius.topRight : null, divCornersRadius2 != null ? divCornersRadius2.topRight : null)) {
                if (ExpressionsKt.m124197a(divCornersRadius != null ? divCornersRadius.bottomRight : null, divCornersRadius2 != null ? divCornersRadius2.bottomRight : null)) {
                    if (ExpressionsKt.m124197a(divCornersRadius != null ? divCornersRadius.bottomLeft : null, divCornersRadius2 != null ? divCornersRadius2.bottomLeft : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m120733e(DivDimension divDimension, DivDimension divDimension2) {
        if (divDimension == null && divDimension2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divDimension != null ? divDimension.unit : null, divDimension2 != null ? divDimension2.unit : null)) {
            if (ExpressionsKt.m124197a(divDimension != null ? divDimension.value : null, divDimension2 != null ? divDimension2.value : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m120734f(DivDrawable divDrawable, DivDrawable divDrawable2) {
        if (divDrawable == null) {
            if (divDrawable2 != null) {
                return false;
            }
        } else {
            if (!(divDrawable instanceof DivDrawable.Shape)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divDrawable2 instanceof DivDrawable.Shape)) {
                return false;
            }
            DivDrawable.Shape shape = (DivDrawable.Shape) divDrawable;
            DivDrawable.Shape shape2 = (DivDrawable.Shape) divDrawable2;
            if (!ExpressionsKt.m124197a(shape.getValue().color, shape2.getValue().color) || !m120744p(shape.getValue().shape, shape2.getValue().shape) || !m120746r(shape.getValue().stroke, shape2.getValue().stroke)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m120735g(DivEdgeInsets divEdgeInsets, DivEdgeInsets divEdgeInsets2) {
        if (divEdgeInsets == null && divEdgeInsets2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String : null, divEdgeInsets2 != null ? divEdgeInsets2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String : null)) {
            if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.top : null, divEdgeInsets2 != null ? divEdgeInsets2.top : null)) {
                if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.right : null, divEdgeInsets2 != null ? divEdgeInsets2.right : null)) {
                    if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.bottom : null, divEdgeInsets2 != null ? divEdgeInsets2.bottom : null)) {
                        if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.start : null, divEdgeInsets2 != null ? divEdgeInsets2.start : null)) {
                            if (ExpressionsKt.m124197a(divEdgeInsets != null ? divEdgeInsets.end : null, divEdgeInsets2 != null ? divEdgeInsets2.end : null)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m120736h(DivFilter divFilter, DivFilter divFilter2) {
        if (divFilter == null) {
            if (divFilter2 != null) {
                return false;
            }
        } else {
            if (divFilter instanceof DivFilter.RtlMirror) {
                return divFilter2 instanceof DivFilter.RtlMirror;
            }
            if (!(divFilter instanceof DivFilter.Blur)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divFilter2 instanceof DivFilter.Blur) || !ExpressionsKt.m124197a(((DivFilter.Blur) divFilter).getValue().radius, ((DivFilter.Blur) divFilter2).getValue().radius)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m120737i(DivFixedSize divFixedSize, DivFixedSize divFixedSize2) {
        if (divFixedSize == null && divFixedSize2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divFixedSize != null ? divFixedSize.value : null, divFixedSize2 != null ? divFixedSize2.value : null)) {
            if (ExpressionsKt.m124197a(divFixedSize != null ? divFixedSize.unit : null, divFixedSize2 != null ? divFixedSize2.unit : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m120738j(DivInput.NativeInterface nativeInterface, DivInput.NativeInterface nativeInterface2) {
        if (nativeInterface == null && nativeInterface2 == null) {
            return true;
        }
        return ExpressionsKt.m124197a(nativeInterface != null ? nativeInterface.color : null, nativeInterface2 != null ? nativeInterface2.color : null);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m120739k(DivPivot divPivot, DivPivot divPivot2) {
        if (divPivot == null) {
            if (divPivot2 != null) {
                return false;
            }
        } else if (divPivot instanceof DivPivot.Fixed) {
            if (!(divPivot2 instanceof DivPivot.Fixed)) {
                return false;
            }
            DivPivot.Fixed fixed = (DivPivot.Fixed) divPivot;
            DivPivot.Fixed fixed2 = (DivPivot.Fixed) divPivot2;
            if (!ExpressionsKt.m124197a(fixed.getValue().value, fixed2.getValue().value) || !ExpressionsKt.m124197a(fixed.getValue().unit, fixed2.getValue().unit)) {
                return false;
            }
        } else {
            if (!(divPivot instanceof DivPivot.Percentage)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divPivot2 instanceof DivPivot.Percentage) || !ExpressionsKt.m124197a(((DivPivot.Percentage) divPivot).getValue().value, ((DivPivot.Percentage) divPivot2).getValue().value)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m120740l(DivPoint divPoint, DivPoint divPoint2) {
        if (divPoint == null && divPoint2 == null) {
            return true;
        }
        if (m120733e(divPoint != null ? divPoint.x : null, divPoint2 != null ? divPoint2.x : null)) {
            if (m120733e(divPoint != null ? divPoint.y : null, divPoint2 != null ? divPoint2.y : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m120741m(DivRadialGradientCenter divRadialGradientCenter, DivRadialGradientCenter divRadialGradientCenter2) {
        if (divRadialGradientCenter == null) {
            if (divRadialGradientCenter2 != null) {
                return false;
            }
        } else if (divRadialGradientCenter instanceof DivRadialGradientCenter.Fixed) {
            if (!(divRadialGradientCenter2 instanceof DivRadialGradientCenter.Fixed)) {
                return false;
            }
            DivRadialGradientCenter.Fixed fixed = (DivRadialGradientCenter.Fixed) divRadialGradientCenter;
            DivRadialGradientCenter.Fixed fixed2 = (DivRadialGradientCenter.Fixed) divRadialGradientCenter2;
            if (!ExpressionsKt.m124197a(fixed.getValue().unit, fixed2.getValue().unit) || !ExpressionsKt.m124197a(fixed.getValue().value, fixed2.getValue().value)) {
                return false;
            }
        } else {
            if (!(divRadialGradientCenter instanceof DivRadialGradientCenter.Relative)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divRadialGradientCenter2 instanceof DivRadialGradientCenter.Relative) || !ExpressionsKt.m124197a(((DivRadialGradientCenter.Relative) divRadialGradientCenter).getValue().value, ((DivRadialGradientCenter.Relative) divRadialGradientCenter2).getValue().value)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m120742n(DivRadialGradientRadius divRadialGradientRadius, DivRadialGradientRadius divRadialGradientRadius2) {
        if (divRadialGradientRadius == null) {
            if (divRadialGradientRadius2 != null) {
                return false;
            }
        } else if (divRadialGradientRadius instanceof DivRadialGradientRadius.FixedSize) {
            if (!(divRadialGradientRadius2 instanceof DivRadialGradientRadius.FixedSize)) {
                return false;
            }
            DivRadialGradientRadius.FixedSize fixedSize = (DivRadialGradientRadius.FixedSize) divRadialGradientRadius;
            DivRadialGradientRadius.FixedSize fixedSize2 = (DivRadialGradientRadius.FixedSize) divRadialGradientRadius2;
            if (!ExpressionsKt.m124197a(fixedSize.getValue().unit, fixedSize2.getValue().unit) || !ExpressionsKt.m124197a(fixedSize.getValue().value, fixedSize2.getValue().value)) {
                return false;
            }
        } else {
            if (!(divRadialGradientRadius instanceof DivRadialGradientRadius.Relative)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divRadialGradientRadius2 instanceof DivRadialGradientRadius.Relative) || !ExpressionsKt.m124197a(((DivRadialGradientRadius.Relative) divRadialGradientRadius).getValue().value, ((DivRadialGradientRadius.Relative) divRadialGradientRadius2).getValue().value)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m120743o(DivShadow divShadow, DivShadow divShadow2) {
        if (divShadow == null && divShadow2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divShadow != null ? divShadow.alpha : null, divShadow2 != null ? divShadow2.alpha : null)) {
            if (ExpressionsKt.m124197a(divShadow != null ? divShadow.blur : null, divShadow2 != null ? divShadow2.blur : null)) {
                if (ExpressionsKt.m124197a(divShadow != null ? divShadow.color : null, divShadow2 != null ? divShadow2.color : null)) {
                    if (m120740l(divShadow != null ? divShadow.offset : null, divShadow2 != null ? divShadow2.offset : null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m120744p(DivShape divShape, DivShape divShape2) {
        if (divShape == null) {
            if (divShape2 != null) {
                return false;
            }
        } else if (divShape instanceof DivShape.RoundedRectangle) {
            if (!(divShape2 instanceof DivShape.RoundedRectangle)) {
                return false;
            }
            DivShape.RoundedRectangle roundedRectangle = (DivShape.RoundedRectangle) divShape;
            DivShape.RoundedRectangle roundedRectangle2 = (DivShape.RoundedRectangle) divShape2;
            if (!ExpressionsKt.m124197a(roundedRectangle.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String, roundedRectangle2.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String) || !m120746r(roundedRectangle.getValue().stroke, roundedRectangle2.getValue().stroke) || !m120737i(roundedRectangle.getValue().itemWidth, roundedRectangle2.getValue().itemWidth) || !m120737i(roundedRectangle.getValue().itemHeight, roundedRectangle2.getValue().itemHeight) || !m120737i(roundedRectangle.getValue().cornerRadius, roundedRectangle2.getValue().cornerRadius)) {
                return false;
            }
        } else {
            if (!(divShape instanceof DivShape.Circle)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divShape2 instanceof DivShape.Circle)) {
                return false;
            }
            DivShape.Circle circle = (DivShape.Circle) divShape;
            DivShape.Circle circle2 = (DivShape.Circle) divShape2;
            if (!ExpressionsKt.m124197a(circle.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String, circle2.getValue().com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_BACKGROUND_COLOR java.lang.String) || !m120746r(circle.getValue().stroke, circle2.getValue().stroke) || !m120737i(circle.getValue().radius, circle2.getValue().radius)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m120745q(DivSize divSize, DivSize divSize2) {
        if (divSize == null) {
            if (divSize2 != null) {
                return false;
            }
        } else if (divSize instanceof DivSize.Fixed) {
            if (!(divSize2 instanceof DivSize.Fixed)) {
                return false;
            }
            DivSize.Fixed fixed = (DivSize.Fixed) divSize;
            DivSize.Fixed fixed2 = (DivSize.Fixed) divSize2;
            if (!ExpressionsKt.m124197a(fixed.getValue().value, fixed2.getValue().value) || !ExpressionsKt.m124197a(fixed.getValue().unit, fixed2.getValue().unit)) {
                return false;
            }
        } else if (divSize instanceof DivSize.MatchParent) {
            if (!(divSize2 instanceof DivSize.MatchParent) || !ExpressionsKt.m124197a(((DivSize.MatchParent) divSize).getValue().weight, ((DivSize.MatchParent) divSize2).getValue().weight)) {
                return false;
            }
        } else {
            if (!(divSize instanceof DivSize.WrapContent)) {
                throw new NoWhenBranchMatchedException();
            }
            if (!(divSize2 instanceof DivSize.WrapContent)) {
                return false;
            }
            DivSize.WrapContent wrapContent = (DivSize.WrapContent) divSize;
            DivSize.WrapContent wrapContent2 = (DivSize.WrapContent) divSize2;
            if (!ExpressionsKt.m124197a(wrapContent.getValue().constrained, wrapContent2.getValue().constrained)) {
                return false;
            }
            DivWrapContentSize.ConstraintSize constraintSize = wrapContent.getValue().minSize;
            Expression expression = constraintSize != null ? constraintSize.value : null;
            DivWrapContentSize.ConstraintSize constraintSize2 = wrapContent2.getValue().minSize;
            if (!ExpressionsKt.m124197a(expression, constraintSize2 != null ? constraintSize2.value : null)) {
                return false;
            }
            DivWrapContentSize.ConstraintSize constraintSize3 = wrapContent.getValue().minSize;
            Expression expression2 = constraintSize3 != null ? constraintSize3.unit : null;
            DivWrapContentSize.ConstraintSize constraintSize4 = wrapContent2.getValue().minSize;
            if (!ExpressionsKt.m124197a(expression2, constraintSize4 != null ? constraintSize4.unit : null)) {
                return false;
            }
            DivWrapContentSize.ConstraintSize constraintSize5 = wrapContent.getValue().maxSize;
            Expression expression3 = constraintSize5 != null ? constraintSize5.value : null;
            DivWrapContentSize.ConstraintSize constraintSize6 = wrapContent2.getValue().maxSize;
            if (!ExpressionsKt.m124197a(expression3, constraintSize6 != null ? constraintSize6.value : null)) {
                return false;
            }
            DivWrapContentSize.ConstraintSize constraintSize7 = wrapContent.getValue().maxSize;
            Expression expression4 = constraintSize7 != null ? constraintSize7.unit : null;
            DivWrapContentSize.ConstraintSize constraintSize8 = wrapContent2.getValue().maxSize;
            if (!ExpressionsKt.m124197a(expression4, constraintSize8 != null ? constraintSize8.unit : null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m120746r(DivStroke divStroke, DivStroke divStroke2) {
        if (divStroke == null && divStroke2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divStroke != null ? divStroke.color : null, divStroke2 != null ? divStroke2.color : null)) {
            if (ExpressionsKt.m124197a(divStroke != null ? divStroke.width : null, divStroke2 != null ? divStroke2.width : null)) {
                if (ExpressionsKt.m124197a(divStroke != null ? divStroke.unit : null, divStroke2 != null ? divStroke2.unit : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m120747s(DivTransform divTransform, DivTransform divTransform2) {
        if (divTransform == null && divTransform2 == null) {
            return true;
        }
        if (ExpressionsKt.m124197a(divTransform != null ? divTransform.rotation : null, divTransform2 != null ? divTransform2.rotation : null)) {
            if (m120739k(divTransform != null ? divTransform.pivotX : null, divTransform2 != null ? divTransform2.pivotX : null)) {
                if (m120739k(divTransform != null ? divTransform.pivotY : null, divTransform2 != null ? divTransform2.pivotY : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m120748t(DivAbsoluteEdgeInsets divAbsoluteEdgeInsets) {
        if (divAbsoluteEdgeInsets == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divAbsoluteEdgeInsets.left) && ExpressionsKt.m124199c(divAbsoluteEdgeInsets.top) && ExpressionsKt.m124199c(divAbsoluteEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String) && ExpressionsKt.m124199c(divAbsoluteEdgeInsets.bottom);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX INFO: renamed from: u */
    public static final boolean m120749u(DivBackground divBackground) {
        if (divBackground == null) {
            return true;
        }
        if (divBackground instanceof DivBackground.Solid) {
            return ExpressionsKt.m124199c(((DivBackground.Solid) divBackground).getValue().color);
        }
        if (divBackground instanceof DivBackground.Image) {
            DivBackground.Image image = (DivBackground.Image) divBackground;
            if (ExpressionsKt.m124199c(image.getValue().alpha) && ExpressionsKt.m124199c(image.getValue().contentAlignmentHorizontal) && ExpressionsKt.m124199c(image.getValue().contentAlignmentVertical)) {
                List list = image.getValue().filters;
                if (list != null) {
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (!m120717A((DivFilter) it.next())) {
                            }
                        }
                        if (!ExpressionsKt.m124199c(image.getValue().imageUrl) && ExpressionsKt.m124199c(image.getValue().preloadRequired) && ExpressionsKt.m124199c(image.getValue().scale)) {
                            return true;
                        }
                    } else if (!ExpressionsKt.m124199c(image.getValue().imageUrl)) {
                    }
                } else if (!ExpressionsKt.m124199c(image.getValue().imageUrl)) {
                }
            }
        } else if (divBackground instanceof DivBackground.LinearGradient) {
            DivBackground.LinearGradient linearGradient = (DivBackground.LinearGradient) divBackground;
            if (ExpressionsKt.m124199c(linearGradient.getValue().angle) && ExpressionsKt.m124200d(linearGradient.getValue().colors)) {
                return true;
            }
        } else if (divBackground instanceof DivBackground.RadialGradient) {
            DivBackground.RadialGradient radialGradient = (DivBackground.RadialGradient) divBackground;
            if (m120722F(radialGradient.getValue().centerX) && m120722F(radialGradient.getValue().centerY) && ExpressionsKt.m124200d(radialGradient.getValue().colors) && m120723G(radialGradient.getValue().radius)) {
                return true;
            }
        } else {
            if (!(divBackground instanceof DivBackground.NinePatch)) {
                throw new NoWhenBranchMatchedException();
            }
            DivBackground.NinePatch ninePatch = (DivBackground.NinePatch) divBackground;
            if (ExpressionsKt.m124199c(ninePatch.getValue().imageUrl) && m120748t(ninePatch.getValue().insets)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m120750v(DivBorder divBorder) {
        if (divBorder == null) {
            return true;
        }
        return ExpressionsKt.m124201e(divBorder.cornerRadius) && m120751w(divBorder.cornersRadius) && ExpressionsKt.m124199c(divBorder.hasShadow) && m120724H(divBorder.shadow) && m120727K(divBorder.stroke);
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m120751w(DivCornersRadius divCornersRadius) {
        if (divCornersRadius == null) {
            return true;
        }
        return ExpressionsKt.m124201e(divCornersRadius.topLeft) && ExpressionsKt.m124201e(divCornersRadius.topRight) && ExpressionsKt.m124201e(divCornersRadius.bottomRight) && ExpressionsKt.m124201e(divCornersRadius.bottomLeft);
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m120752x(DivDimension divDimension) {
        if (divDimension == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divDimension.unit) && ExpressionsKt.m124199c(divDimension.value);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m120753y(DivDrawable divDrawable) {
        if (divDrawable == null) {
            return true;
        }
        if (!(divDrawable instanceof DivDrawable.Shape)) {
            throw new NoWhenBranchMatchedException();
        }
        DivDrawable.Shape shape = (DivDrawable.Shape) divDrawable;
        return ExpressionsKt.m124199c(shape.getValue().color) && m120725I(shape.getValue().shape) && m120727K(shape.getValue().stroke);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m120754z(DivEdgeInsets divEdgeInsets) {
        if (divEdgeInsets == null) {
            return true;
        }
        return ExpressionsKt.m124199c(divEdgeInsets.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String) && ExpressionsKt.m124199c(divEdgeInsets.top) && ExpressionsKt.m124199c(divEdgeInsets.right) && ExpressionsKt.m124199c(divEdgeInsets.bottom) && ExpressionsKt.m124201e(divEdgeInsets.start) && ExpressionsKt.m124201e(divEdgeInsets.end);
    }
}

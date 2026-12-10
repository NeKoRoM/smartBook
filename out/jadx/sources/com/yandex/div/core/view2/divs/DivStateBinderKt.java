package com.yandex.div.core.view2.divs;

import androidx.transition.Transition;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.animations.Fade;
import com.yandex.div.core.view2.animations.Scale;
import com.yandex.div.core.view2.animations.VerticalTranslation;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAnimation;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivAnimation;", "", "incoming", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Landroidx/transition/Transition;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivAnimation;ZLcom/yandex/div/json/expressions/ExpressionResolver;)Landroidx/transition/Transition;", "", "", "e", "(Ljava/lang/Double;)Ljava/lang/Float;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivStateBinderKt {

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133473a;

        static {
            int[] iArr = new int[DivAnimation.Name.values().length];
            try {
                iArr[DivAnimation.Name.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAnimation.Name.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAnimation.Name.NO_ANIMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133473a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final Float m121899b(Double d3) {
        if (d3 != null) {
            return Float.valueOf(RangesKt.m151911l((float) d3.doubleValue(), 0.0f, 1.0f));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static final Float m121900c(Double d3) {
        if (d3 != null) {
            return Float.valueOf(RangesKt.m151902c((float) d3.doubleValue(), 0.0f));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX INFO: renamed from: d */
    public static final Transition m121901d(DivAnimation divAnimation, boolean z2, ExpressionResolver expressionResolver) {
        Float fM121902e;
        Float fM121902e2;
        Float fM121900c;
        Float fM121899b;
        int i3 = WhenMappings.f133473a[((DivAnimation.Name) divAnimation.name.mo124184c(expressionResolver)).ordinal()];
        Transition verticalTranslation = null;
        if (i3 != 1) {
            if (i3 == 2) {
                if (z2) {
                    Expression expression = divAnimation.startValue;
                    fM121900c = m121900c(expression != null ? (Double) expression.mo124184c(expressionResolver) : null);
                } else {
                    Expression expression2 = divAnimation.endValue;
                    fM121900c = m121900c(expression2 != null ? (Double) expression2.mo124184c(expressionResolver) : null);
                }
                verticalTranslation = new Scale(fM121900c != null ? fM121900c.floatValue() : 1.0f, 0.0f, 0.0f, 6, null);
            } else if (i3 != 3) {
                if (z2) {
                    Expression expression3 = divAnimation.startValue;
                    fM121899b = m121899b(expression3 != null ? (Double) expression3.mo124184c(expressionResolver) : null);
                } else {
                    Expression expression4 = divAnimation.endValue;
                    fM121899b = m121899b(expression4 != null ? (Double) expression4.mo124184c(expressionResolver) : null);
                }
                Fade fade = new Fade(fM121899b != null ? fM121899b.floatValue() : 1.0f);
                fade.m41113z0(z2 ? 1 : 2);
                verticalTranslation = fade;
            }
        } else {
            if (z2) {
                Expression expression5 = divAnimation.startValue;
                if (expression5 != null) {
                    fM121902e = m121902e(Double.valueOf(((Number) expression5.mo124184c(expressionResolver)).doubleValue()));
                } else {
                    fM121902e = null;
                }
            } else {
                Expression expression6 = divAnimation.endValue;
                if (expression6 != null) {
                    fM121902e = m121902e(Double.valueOf(((Number) expression6.mo124184c(expressionResolver)).doubleValue()));
                } else {
                    fM121902e = null;
                }
            }
            if (z2) {
                Expression expression7 = divAnimation.endValue;
                fM121902e2 = m121902e(expression7 != null ? (Double) expression7.mo124184c(expressionResolver) : null);
            } else {
                Expression expression8 = divAnimation.startValue;
                fM121902e2 = m121902e(expression8 != null ? (Double) expression8.mo124184c(expressionResolver) : null);
            }
            verticalTranslation = new VerticalTranslation(fM121902e != null ? fM121902e.floatValue() : -1.0f, fM121902e2 != null ? fM121902e2.floatValue() : 0.0f);
        }
        return verticalTranslation;
    }

    /* JADX INFO: renamed from: e */
    private static final Float m121902e(Double d3) {
        if (d3 != null) {
            return Float.valueOf(RangesKt.m151911l((float) d3.doubleValue(), -1.0f, 1.0f));
        }
        return null;
    }
}

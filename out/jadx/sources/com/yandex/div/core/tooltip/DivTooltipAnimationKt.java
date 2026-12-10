package com.yandex.div.core.tooltip;

import android.R;
import android.animation.TimeInterpolator;
import android.os.Build;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionSet;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.animation.SpringInterpolator;
import com.yandex.div.core.util.DivUtilKt;
import com.yandex.div.core.util.SafePopupWindow;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAnimation;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivTooltip;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\t\u001a'\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/util/SafePopupWindow;", "Lcom/yandex/div2/DivTooltip;", "divTooltip", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/util/SafePopupWindow;Lcom/yandex/div2/DivTooltip;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "a", "(Lcom/yandex/div/core/util/SafePopupWindow;)V", "c", "Landroid/transition/TransitionSet;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivTooltip;Lcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/transition/TransitionSet;", "Lcom/yandex/div2/DivAnimation;", "Lcom/yandex/div2/DivTooltip$Position;", C14170v8.h.f104147L, "", "incoming", "Landroid/transition/Transition;", "e", "(Lcom/yandex/div2/DivAnimation;Lcom/yandex/div2/DivTooltip$Position;ZLcom/yandex/div/json/expressions/ExpressionResolver;)Landroid/transition/Transition;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivTooltipAnimationKt {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132321a;

        static {
            int[] iArr = new int[DivAnimation.Name.values().length];
            try {
                iArr[DivAnimation.Name.FADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAnimation.Name.TRANSLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAnimation.Name.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivAnimation.Name.SET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DivAnimation.Name.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DivAnimation.Name.NO_ANIMATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f132321a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m120669a(SafePopupWindow safePopupWindow) {
        Intrinsics.m151744j(safePopupWindow, "<this>");
        if (Build.VERSION.SDK_INT >= 23) {
            m120671c(safePopupWindow);
        } else {
            safePopupWindow.setAnimationStyle(0);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final TransitionSet m120670b(DivTooltip divTooltip, ExpressionResolver expressionResolver) {
        return new TransitionSet().addTransition(new Fade()).addTransition(new TranslateAnimation((DivTooltip.Position) divTooltip.com.ironsource.v8.h.L java.lang.String.mo124184c(expressionResolver), null, 2, null)).setInterpolator((TimeInterpolator) new SpringInterpolator());
    }

    /* JADX INFO: renamed from: c */
    private static final void m120671c(SafePopupWindow safePopupWindow) {
        safePopupWindow.setEnterTransition(null);
        safePopupWindow.setExitTransition(null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m120672d(SafePopupWindow safePopupWindow, DivTooltip divTooltip, ExpressionResolver resolver) {
        Intrinsics.m151744j(safePopupWindow, "<this>");
        Intrinsics.m151744j(divTooltip, "divTooltip");
        Intrinsics.m151744j(resolver, "resolver");
        if (Build.VERSION.SDK_INT < 23) {
            safePopupWindow.setAnimationStyle(R.style.Animation.Dialog);
            return;
        }
        DivAnimation divAnimation = divTooltip.animationIn;
        safePopupWindow.setEnterTransition(divAnimation != null ? m120673e(divAnimation, (DivTooltip.Position) divTooltip.com.ironsource.v8.h.L java.lang.String.mo124184c(resolver), true, resolver) : m120670b(divTooltip, resolver));
        DivAnimation divAnimation2 = divTooltip.animationOut;
        safePopupWindow.setExitTransition(divAnimation2 != null ? m120673e(divAnimation2, (DivTooltip.Position) divTooltip.com.ironsource.v8.h.L java.lang.String.mo124184c(resolver), false, resolver) : m120670b(divTooltip, resolver));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.transition.Fade] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.yandex.div.core.tooltip.TranslateAnimation] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.yandex.div.core.tooltip.Scale] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.transition.TransitionSet] */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.transition.Transition] */
    /* JADX INFO: renamed from: e */
    private static final Transition m120673e(DivAnimation divAnimation, DivTooltip.Position position, boolean z2, ExpressionResolver expressionResolver) {
        ?? fade;
        Transition duration;
        switch (WhenMappings.f132321a[((DivAnimation.Name) divAnimation.name.mo124184c(expressionResolver)).ordinal()]) {
            case 1:
                fade = new Fade();
                break;
            case 2:
                Expression expression = z2 ? divAnimation.startValue : divAnimation.endValue;
                fade = new TranslateAnimation(position, expression != null ? Float.valueOf((float) ((Number) expression.mo124184c(expressionResolver)).doubleValue()) : null);
                break;
            case 3:
                Expression expression2 = z2 ? divAnimation.startValue : divAnimation.endValue;
                fade = new Scale(expression2 != null ? (float) ((Number) expression2.mo124184c(expressionResolver)).doubleValue() : 1.0f);
                break;
            case 4:
                fade = new TransitionSet();
                List list = divAnimation.items;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        fade.addTransition(m120673e((DivAnimation) it.next(), position, z2, expressionResolver));
                    }
                }
                break;
            case 5:
            case 6:
                fade = 0;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (fade == 0 || (duration = fade.setDuration(((Number) divAnimation.com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_DURATION java.lang.String.mo124184c(expressionResolver)).longValue())) == null) {
            return null;
        }
        return duration.setInterpolator(DivUtilKt.m120769c((DivAnimationInterpolator) divAnimation.interpolator.mo124184c(expressionResolver)));
    }
}

package com.yandex.div.core.util;

import android.util.DisplayMetrics;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.animation.EaseInInterpolator;
import com.yandex.div.core.animation.EaseInOutInterpolator;
import com.yandex.div.core.animation.EaseInterpolator;
import com.yandex.div.core.animation.EaseOutInterpolator;
import com.yandex.div.core.animation.SpringInterpolator;
import com.yandex.div.core.expression.variables.DivVariablesParserKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.core.DivCollectionExtensionsKt;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.Div;
import com.yandex.div2.DivAnimationInterpolator;
import com.yandex.div2.DivBase;
import com.yandex.div2.DivBorder;
import com.yandex.div2.DivCornersRadius;
import com.yandex.div2.DivImage;
import com.yandex.div2.DivState;
import com.yandex.div2.DivVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a3\u0010\u000e\u001a\u00020\r*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0016*\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u00020\u001b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0018\u0010#\u001a\u00020 *\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0018\u0010&\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0018\u0010(\u001a\u00020\u0004*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)"}, m150671d2 = {"Lcom/yandex/div2/Div;", "other", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "a", "(Lcom/yandex/div2/Div;Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivBorder;", "", "widthPx", "heightPx", "Landroid/util/DisplayMetrics;", "metrics", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div2/DivBorder;FFLandroid/util/DisplayMetrics;Lcom/yandex/div/json/expressions/ExpressionResolver;)[F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/Div;Lcom/yandex/div/json/expressions/ExpressionResolver;)Z", "Lcom/yandex/div2/DivState;", "Lcom/yandex/div2/DivState$State;", "e", "(Lcom/yandex/div2/DivState;Lcom/yandex/div/json/expressions/ExpressionResolver;)Lcom/yandex/div2/DivState$State;", "", "Lcom/yandex/div2/DivVariable;", "Lcom/yandex/div/data/Variable;", "i", "(Ljava/util/List;)Ljava/util/List;", "", "f", "(Lcom/yandex/div2/Div;)Ljava/lang/String;", "type", "Lcom/yandex/div2/DivAnimationInterpolator;", "Landroid/view/animation/Interpolator;", "c", "(Lcom/yandex/div2/DivAnimationInterpolator;)Landroid/view/animation/Interpolator;", "androidInterpolator", "g", "(Lcom/yandex/div2/Div;)Z", "isBranch", "h", "isLeaf", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivUtilKt {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132399a;

        static {
            int[] iArr = new int[DivAnimationInterpolator.values().length];
            try {
                iArr[DivAnimationInterpolator.LINEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAnimationInterpolator.EASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAnimationInterpolator.EASE_IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivAnimationInterpolator.EASE_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DivAnimationInterpolator.EASE_IN_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DivAnimationInterpolator.SPRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f132399a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m120767a(Div div, Div other, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "<this>");
        Intrinsics.m151744j(other, "other");
        Intrinsics.m151744j(resolver, "resolver");
        if (!Intrinsics.m151739e(m120772f(div), m120772f(other))) {
            return false;
        }
        DivBase divBaseM124531d = div.m124531d();
        DivBase divBaseM124531d2 = other.m124531d();
        if ((divBaseM124531d instanceof DivImage) && (divBaseM124531d2 instanceof DivImage)) {
            return Intrinsics.m151739e(((DivImage) divBaseM124531d).imageUrl.mo124184c(resolver), ((DivImage) divBaseM124531d2).imageUrl.mo124184c(resolver));
        }
        return divBaseM124531d.getIo.appmetrica.analytics.impl.G2.g java.lang.String() == divBaseM124531d2.getIo.appmetrica.analytics.impl.G2.g java.lang.String();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m120768b(Div div, ExpressionResolver resolver) {
        Intrinsics.m151744j(div, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        DivBase divBaseM124531d = div.m124531d();
        if (divBaseM124531d.getTransitionIn() != null || divBaseM124531d.getTransitionChange() != null || divBaseM124531d.getTransitionOut() != null) {
            return true;
        }
        if (div instanceof Div.Container) {
            List<DivItemBuilderResult> listM123261c = DivCollectionExtensionsKt.m123261c(((Div.Container) div).getValue(), resolver);
            if (!(listM123261c instanceof Collection) || !listM123261c.isEmpty()) {
                for (DivItemBuilderResult divItemBuilderResult : listM123261c) {
                    if (m120768b(divItemBuilderResult.m123281c(), divItemBuilderResult.m123282d())) {
                        return true;
                    }
                }
            }
        } else if (div instanceof Div.Grid) {
            List listM123272n = DivCollectionExtensionsKt.m123272n(((Div.Grid) div).getValue());
            if (!(listM123272n instanceof Collection) || !listM123272n.isEmpty()) {
                Iterator it = listM123272n.iterator();
                while (it.hasNext()) {
                    if (m120768b((Div) it.next(), resolver)) {
                        return true;
                    }
                }
            }
        } else if (!(div instanceof Div.Text) && !(div instanceof Div.Image) && !(div instanceof Div.GifImage) && !(div instanceof Div.Separator) && !(div instanceof Div.Indicator) && !(div instanceof Div.State) && !(div instanceof Div.Gallery) && !(div instanceof Div.Pager) && !(div instanceof Div.Tabs) && !(div instanceof Div.Custom) && !(div instanceof Div.Select) && !(div instanceof Div.Slider) && !(div instanceof Div.Video) && !(div instanceof Div.Input)) {
            throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final Interpolator m120769c(DivAnimationInterpolator divAnimationInterpolator) {
        Intrinsics.m151744j(divAnimationInterpolator, "<this>");
        switch (WhenMappings.f132399a[divAnimationInterpolator.ordinal()]) {
            case 1:
                return new LinearInterpolator();
            case 2:
                return new EaseInterpolator();
            case 3:
                return new EaseInInterpolator();
            case 4:
                return new EaseOutInterpolator();
            case 5:
                return new EaseInOutInterpolator();
            case 6:
                return new SpringInterpolator();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float[] m120770d(DivBorder divBorder, float f3, float f4, DisplayMetrics metrics, ExpressionResolver resolver) {
        Expression expression;
        Expression expression2;
        Expression expression3;
        Expression expression4;
        Intrinsics.m151744j(divBorder, "<this>");
        Intrinsics.m151744j(metrics, "metrics");
        Intrinsics.m151744j(resolver, "resolver");
        DivCornersRadius divCornersRadius = divBorder.cornersRadius;
        if (divCornersRadius == null || (expression = divCornersRadius.topLeft) == null) {
            expression = divBorder.cornerRadius;
        }
        float fM121325H = BaseDivViewExtensionsKt.m121325H(expression != null ? (Long) expression.mo124184c(resolver) : null, metrics);
        DivCornersRadius divCornersRadius2 = divBorder.cornersRadius;
        if (divCornersRadius2 == null || (expression2 = divCornersRadius2.topRight) == null) {
            expression2 = divBorder.cornerRadius;
        }
        float fM121325H2 = BaseDivViewExtensionsKt.m121325H(expression2 != null ? (Long) expression2.mo124184c(resolver) : null, metrics);
        DivCornersRadius divCornersRadius3 = divBorder.cornersRadius;
        if (divCornersRadius3 == null || (expression3 = divCornersRadius3.bottomLeft) == null) {
            expression3 = divBorder.cornerRadius;
        }
        float fM121325H3 = BaseDivViewExtensionsKt.m121325H(expression3 != null ? (Long) expression3.mo124184c(resolver) : null, metrics);
        DivCornersRadius divCornersRadius4 = divBorder.cornersRadius;
        if (divCornersRadius4 == null || (expression4 = divCornersRadius4.bottomRight) == null) {
            expression4 = divBorder.cornerRadius;
        }
        float fM121325H4 = BaseDivViewExtensionsKt.m121325H(expression4 != null ? (Long) expression4.mo124184c(resolver) : null, metrics);
        Float f5 = (Float) Collections.min(CollectionsKt.m151045q(Float.valueOf(f3 / (fM121325H + fM121325H2)), Float.valueOf(f3 / (fM121325H3 + fM121325H4)), Float.valueOf(f4 / (fM121325H + fM121325H3)), Float.valueOf(f4 / (fM121325H2 + fM121325H4))));
        Intrinsics.m151743i(f5, "f");
        if (f5.floatValue() > 0.0f && f5.floatValue() < 1.0f) {
            fM121325H *= f5.floatValue();
            fM121325H2 *= f5.floatValue();
            fM121325H3 *= f5.floatValue();
            fM121325H4 *= f5.floatValue();
        }
        return new float[]{fM121325H, fM121325H, fM121325H2, fM121325H2, fM121325H4, fM121325H4, fM121325H3, fM121325H3};
    }

    /* JADX INFO: renamed from: e */
    public static final DivState.State m120771e(DivState divState, ExpressionResolver resolver) {
        Object next;
        Intrinsics.m151744j(divState, "<this>");
        Intrinsics.m151744j(resolver, "resolver");
        Expression expression = divState.defaultStateId;
        if (expression != null) {
            Iterator it = divState.states.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((DivState.State) next).stateId, expression.mo124184c(resolver)));
            DivState.State state = (DivState.State) next;
            if (state != null) {
                return state;
            }
        }
        return (DivState.State) CollectionsKt.m151152w0(divState.states);
    }

    /* JADX INFO: renamed from: f */
    public static final String m120772f(Div div) {
        Intrinsics.m151744j(div, "<this>");
        if (div instanceof Div.Text) {
            return "text";
        }
        if (div instanceof Div.Image) {
            return "image";
        }
        if (div instanceof Div.GifImage) {
            return "gif";
        }
        if (div instanceof Div.Separator) {
            return "separator";
        }
        if (div instanceof Div.Indicator) {
            return "indicator";
        }
        if (div instanceof Div.Slider) {
            return "slider";
        }
        if (div instanceof Div.Input) {
            return "input";
        }
        if (div instanceof Div.Video) {
            return "video";
        }
        if (div instanceof Div.Container) {
            return "container";
        }
        if (div instanceof Div.Grid) {
            return "grid";
        }
        if (div instanceof Div.State) {
            return "state";
        }
        if (div instanceof Div.Gallery) {
            return "gallery";
        }
        if (div instanceof Div.Pager) {
            return "pager";
        }
        if (div instanceof Div.Tabs) {
            return "tabs";
        }
        if (div instanceof Div.Custom) {
            return "custom";
        }
        if (div instanceof Div.Select) {
            return "select";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m120773g(Div div) {
        Intrinsics.m151744j(div, "<this>");
        boolean z2 = false;
        if (!(div instanceof Div.Text) && !(div instanceof Div.Image) && !(div instanceof Div.GifImage) && !(div instanceof Div.Separator) && !(div instanceof Div.Indicator) && !(div instanceof Div.Slider) && !(div instanceof Div.Input) && !(div instanceof Div.Custom) && !(div instanceof Div.Select) && !(div instanceof Div.Video)) {
            z2 = true;
            if (!(div instanceof Div.Container) && !(div instanceof Div.Grid) && !(div instanceof Div.Gallery) && !(div instanceof Div.Pager) && !(div instanceof Div.Tabs) && !(div instanceof Div.State)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m120774h(Div div) {
        Intrinsics.m151744j(div, "<this>");
        return !m120773g(div);
    }

    /* JADX INFO: renamed from: i */
    public static final List m120775i(List list) {
        Intrinsics.m151744j(list, "<this>");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(DivVariablesParserKt.m120461a((DivVariable) it.next()));
        }
        return arrayList;
    }
}

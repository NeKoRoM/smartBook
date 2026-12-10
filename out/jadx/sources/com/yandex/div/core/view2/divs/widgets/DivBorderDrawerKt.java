package com.yandex.div.core.view2.divs.widgets;

import android.util.DisplayMetrics;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivSizeUnit;
import com.yandex.div2.DivStroke;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/yandex/div2/DivStroke;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "Landroid/util/DisplayMetrics;", "metrics", "", "a", "(Lcom/yandex/div2/DivStroke;Lcom/yandex/div/json/expressions/ExpressionResolver;Landroid/util/DisplayMetrics;)F", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivBorderDrawerKt {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133948a;

        static {
            int[] iArr = new int[DivSizeUnit.values().length];
            try {
                iArr[DivSizeUnit.DP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivSizeUnit.SP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivSizeUnit.PX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133948a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final float m122290a(DivStroke divStroke, ExpressionResolver expressionResolver, DisplayMetrics metrics) {
        double dDoubleValue;
        Expression expression;
        Expression expression2;
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        Intrinsics.m151744j(metrics, "metrics");
        DivSizeUnit divSizeUnit = (divStroke == null || (expression2 = divStroke.unit) == null) ? null : (DivSizeUnit) expression2.mo124184c(expressionResolver);
        int i3 = divSizeUnit == null ? -1 : WhenMappings.f133948a[divSizeUnit.ordinal()];
        if (i3 == 1) {
            return BaseDivViewExtensionsKt.m121329J((Number) divStroke.width.mo124184c(expressionResolver), metrics);
        }
        if (i3 == 2) {
            return BaseDivViewExtensionsKt.m121387r0((Number) divStroke.width.mo124184c(expressionResolver), metrics);
        }
        if (i3 == 3) {
            dDoubleValue = ((Number) divStroke.width.mo124184c(expressionResolver)).doubleValue();
        } else {
            if (divStroke == null || (expression = divStroke.width) == null) {
                return 0.0f;
            }
            dDoubleValue = ((Number) expression.mo124184c(expressionResolver)).doubleValue();
        }
        return (float) dDoubleValue;
    }
}

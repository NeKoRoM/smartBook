package com.yandex.div.json.expressions;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a!\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a!\u0010\b\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000b\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\r\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/expressions/Expression;", "", "c", "(Lcom/yandex/div/json/expressions/Expression;)Z", "e", "Lcom/yandex/div/json/expressions/ExpressionList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/json/expressions/ExpressionList;)Z", "other", "a", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/expressions/ExpressionList;Lcom/yandex/div/json/expressions/ExpressionList;)Z", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ExpressionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m124197a(Expression expression, Expression expression2) {
        if (expression == null && expression2 == null) {
            return true;
        }
        return expression != null && m124199c(expression) && expression2 != null && m124199c(expression2) && Intrinsics.m151739e(expression.getRawValue(), expression2.getRawValue());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m124198b(ExpressionList expressionList, ExpressionList expressionList2) {
        if (expressionList == null && expressionList2 == null) {
            return true;
        }
        return expressionList != null && (expressionList instanceof ConstantExpressionList) && expressionList2 != null && (expressionList2 instanceof ConstantExpressionList) && Intrinsics.m151739e(((ConstantExpressionList) expressionList).getValues(), ((ConstantExpressionList) expressionList2).getValues());
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m124199c(Expression expression) {
        Intrinsics.m151744j(expression, "<this>");
        return expression instanceof Expression.ConstantExpression;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m124200d(ExpressionList expressionList) {
        Intrinsics.m151744j(expressionList, "<this>");
        return expressionList instanceof ConstantExpressionList;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m124201e(Expression expression) {
        return expression == null || m124199c(expression);
    }
}

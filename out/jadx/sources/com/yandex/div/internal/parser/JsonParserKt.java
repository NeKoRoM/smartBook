package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.expressions.ConstantExpressionList;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionList;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.json.expressions.MutableExpressionList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\r\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\f\u001aS\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002$\b\u0002\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\u000fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000`\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u0016\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017\u001aW\u0010\u0018\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00152\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00000\u000fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000`\u0010¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001b\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a]\u0010\u001e\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u001d*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0010¢\u0006\u0004\b\u001e\u0010\u001f\u001a]\u0010!\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u001d*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0010¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONObject;", "", C14170v8.h.f104159W, "Lcom/yandex/div/internal/parser/ValueValidator;", "validator", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "a", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/internal/parser/ValueValidator;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/json/ParsingEnvironment;)Ljava/lang/Object;", "c", "value", "Lkotlin/Function1;", "Lcom/yandex/div/internal/parser/Converter;", "converter", "", "e", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "", "f", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;)V", "g", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/json/expressions/Expression;", "i", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;)V", "R", "j", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/json/expressions/Expression;Lkotlin/jvm/functions/Function1;)V", "Lcom/yandex/div/json/expressions/ExpressionList;", CampaignEx.JSON_KEY_AD_K, "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/json/expressions/ExpressionList;Lkotlin/jvm/functions/Function1;)V", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonParserKt {
    /* JADX INFO: renamed from: a */
    public static final Object m123394a(JSONObject jSONObject, String key, ValueValidator validator, ParsingErrorLogger logger, ParsingEnvironment env) {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(env, "env");
        Object objM123391b = JsonParserInternalsKt.m123391b(jSONObject, key);
        if (objM123391b == null) {
            throw ParsingExceptionKt.m124156l(jSONObject, key);
        }
        if (validator.mo123489a(objM123391b)) {
            return objM123391b;
        }
        throw ParsingExceptionKt.m124152h(jSONObject, key, objM123391b);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m123395b(JSONObject jSONObject, String str, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            valueValidator = JsonParser.m123367e();
            Intrinsics.m151743i(valueValidator, "alwaysValid()");
        }
        return m123394a(jSONObject, str, valueValidator, parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m123396c(JSONObject jSONObject, String key, ValueValidator validator, ParsingErrorLogger logger, ParsingEnvironment env) {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(logger, "logger");
        Intrinsics.m151744j(env, "env");
        Object objM123391b = JsonParserInternalsKt.m123391b(jSONObject, key);
        if (objM123391b == null) {
            return null;
        }
        if (validator.mo123489a(objM123391b)) {
            return objM123391b;
        }
        logger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, key, objM123391b));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m123397d(JSONObject jSONObject, String str, ValueValidator valueValidator, ParsingErrorLogger parsingErrorLogger, ParsingEnvironment parsingEnvironment, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            valueValidator = JsonParser.m123367e();
            Intrinsics.m151743i(valueValidator, "alwaysValid()");
        }
        return m123396c(jSONObject, str, valueValidator, parsingErrorLogger, parsingEnvironment);
    }

    /* JADX INFO: renamed from: e */
    public static final void m123398e(JSONObject jSONObject, String key, Object obj, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (obj != null) {
            jSONObject.put(key, converter.invoke(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m123399f(JSONObject jSONObject, String key, List list) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        if (list != null) {
            List list2 = list;
            if (list2.isEmpty()) {
                return;
            }
            if (CollectionsKt.m151148u0(list) instanceof JSONSerializable) {
                jSONObject.put(key, JsonParserInternalsKt.m123392c(list));
            } else {
                jSONObject.put(key, new JSONArray((Collection) list2));
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m123400g(JSONObject jSONObject, String key, List list, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (list == null || list.isEmpty()) {
            return;
        }
        if (CollectionsKt.m151148u0(list) instanceof JSONSerializable) {
            jSONObject.put(key, JsonParserInternalsKt.m123392c(list));
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(converter.invoke(it.next()));
        }
        jSONObject.put(key, new JSONArray((Collection) arrayList));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m123401h(JSONObject jSONObject, String str, Object obj, Function1 function1, int i3, Object obj2) throws JSONException {
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.yandex.div.internal.parser.JsonParserKt$write$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return it;
                }
            };
        }
        m123398e(jSONObject, str, obj, function1);
    }

    /* JADX INFO: renamed from: i */
    public static final void m123402i(JSONObject jSONObject, String key, Expression expression) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        m123403j(jSONObject, key, expression, new Function1<Object, Object>() { // from class: com.yandex.div.internal.parser.JsonParserKt$writeExpression$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return it;
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static final void m123403j(JSONObject jSONObject, String key, Expression expression, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (expression == null) {
            return;
        }
        Object objMo124185d = expression.getRawValue();
        if (Expression.INSTANCE.m124189b(objMo124185d)) {
            jSONObject.put(key, objMo124185d);
        } else {
            Intrinsics.m151742h(objMo124185d, "null cannot be cast to non-null type T of com.yandex.div.internal.parser.JsonParserKt.writeExpression");
            jSONObject.put(key, converter.invoke(objMo124185d));
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m123404k(JSONObject jSONObject, String key, ExpressionList expressionList, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (expressionList == null) {
            return;
        }
        if (!(expressionList instanceof MutableExpressionList)) {
            if (expressionList instanceof ConstantExpressionList) {
                List listMo124178a = ((ConstantExpressionList) expressionList).mo124178a(ExpressionResolver.f136345b);
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo124178a, 10));
                Iterator it = listMo124178a.iterator();
                while (it.hasNext()) {
                    arrayList.add(converter.invoke(it.next()));
                }
                jSONObject.put(key, new JSONArray((Collection) arrayList));
                return;
            }
            return;
        }
        List listM124203c = ((MutableExpressionList) expressionList).getExpressions();
        if (listM124203c.isEmpty()) {
            return;
        }
        List<Expression> list = listM124203c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (Expression expression : list) {
            arrayList2.add(expression instanceof Expression.ConstantExpression ? converter.invoke(expression.mo124184c(ExpressionResolver.f136345b)) : expression.getRawValue());
        }
        jSONObject.put(key, new JSONArray((Collection) arrayList2));
    }
}

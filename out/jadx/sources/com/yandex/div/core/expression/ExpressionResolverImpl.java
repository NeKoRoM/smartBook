package com.yandex.div.core.expression;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.ObserverList;
import com.yandex.div.core.expression.variables.LocalVariableController;
import com.yandex.div.core.expression.variables.VariableController;
import com.yandex.div.core.expression.variables.VariableSource;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.Variable;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.EvaluationContext;
import com.yandex.div.evaluable.Evaluator;
import com.yandex.div.evaluable.MissingVariableException;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.ParsingExceptionReason;
import com.yandex.div.json.expressions.ExpressionResolver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001RB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0083\u0001\u0010\u001b\u001a\u00028\u0001\"\b\b\u0000\u0010\r*\u00020\f\"\b\b\u0001\u0010\u000e*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122*\u0010\u0016\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u0014j\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u0001`\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"Jo\u0010$\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2*\u0010\u0016\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u0014j\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u0001`\u00152\u0006\u0010#\u001a\u00028\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0019H\u0002¢\u0006\u0004\b$\u0010%J;\u0010(\u001a\u00020'\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010&\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J\u0087\u0001\u0010,\u001a\u00028\u0001\"\u0004\b\u0000\u0010\r\"\b\b\u0001\u0010\u000e*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122*\u0010\u0016\u001a&\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u0014j\u0012\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u0001`\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020'2\u0006\u0010 \u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J3\u00106\u001a\u0002052\u0006\u0010\u0011\u001a\u00020\u000f2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\f\u00104\u001a\b\u0012\u0004\u0012\u00020'03H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020'H\u0000¢\u0006\u0004\b8\u00109J\u0018\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:H\u0086\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010>\u001a\u00020\f2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR&\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0N0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010LR,\u0010Q\u001a\u001a\u0012\u0004\u0012\u00020\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'030P0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010L¨\u0006S"}, m150671d2 = {"Lcom/yandex/div/core/expression/ExpressionResolverImpl;", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "Lcom/yandex/div/evaluable/Evaluator;", "evaluator", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "onCreateCallback", "<init>", "(Lcom/yandex/div/core/expression/variables/VariableController;Lcom/yandex/div/evaluable/Evaluator;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;)V", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "expressionKey", "rawExpression", "Lcom/yandex/div/evaluable/Evaluable;", "evaluable", "Lkotlin/Function1;", "Lcom/yandex/div/internal/parser/Converter;", "converter", "Lcom/yandex/div/internal/parser/ValueValidator;", "validator", "Lcom/yandex/div/internal/parser/TypeHelper;", "fieldType", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/evaluable/Evaluable;Lkotlin/jvm/functions/Function1;Lcom/yandex/div/internal/parser/ValueValidator;Lcom/yandex/div/internal/parser/TypeHelper;)Ljava/lang/Object;", "h", "(Ljava/lang/String;Lcom/yandex/div/evaluable/Evaluable;)Ljava/lang/Object;", "Lcom/yandex/div/evaluable/EvaluableException;", "e", "o", "(Lcom/yandex/div/evaluable/EvaluableException;)Ljava/lang/String;", "rawValue", "j", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lcom/yandex/div/internal/parser/TypeHelper;)Ljava/lang/Object;", "convertedValue", "", "l", "(Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/internal/parser/ValueValidator;Ljava/lang/Object;)V", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/evaluable/Evaluable;Lkotlin/jvm/functions/Function1;Lcom/yandex/div/internal/parser/ValueValidator;Lcom/yandex/div/internal/parser/TypeHelper;Lcom/yandex/div/json/ParsingErrorLogger;)Ljava/lang/Object;", "Lcom/yandex/div/json/ParsingException;", "c", "(Lcom/yandex/div/json/ParsingException;)V", "", "variableNames", "Lkotlin/Function0;", "callback", "Lcom/yandex/div/core/Disposable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lcom/yandex/div/core/Disposable;", "m", "()V", "Lcom/yandex/div/core/expression/variables/VariableSource;", "variableSource", "i", "(Lcom/yandex/div/core/expression/variables/VariableSource;)Lcom/yandex/div/core/expression/ExpressionResolverImpl;", "element", "", "index", "Lorg/json/JSONObject;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Object;I)Lorg/json/JSONObject;", "Lcom/yandex/div/core/expression/variables/VariableController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/evaluable/Evaluator;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "f", "Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "", "g", "Ljava/util/Map;", "evaluationsCache", "", "varToExpressions", "Lcom/yandex/div/core/ObserverList;", "expressionObservers", "OnCreateCallback", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ExpressionResolverImpl implements ExpressionResolver {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final VariableController variableController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Evaluator evaluator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final OnCreateCallback onCreateCallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Map evaluationsCache;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Map varToExpressions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Map expressionObservers;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/expression/ExpressionResolverImpl$OnCreateCallback;", "", "Lcom/yandex/div/core/expression/ExpressionResolverImpl;", "resolver", "Lcom/yandex/div/core/expression/variables/VariableController;", "variableController", "", "a", "(Lcom/yandex/div/core/expression/ExpressionResolverImpl;Lcom/yandex/div/core/expression/variables/VariableController;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public interface OnCreateCallback {
        /* JADX INFO: renamed from: a */
        void mo120373a(ExpressionResolverImpl resolver, VariableController variableController);
    }

    public ExpressionResolverImpl(VariableController variableController, Evaluator evaluator, ErrorCollector errorCollector, OnCreateCallback onCreateCallback) {
        Intrinsics.m151744j(variableController, "variableController");
        Intrinsics.m151744j(evaluator, "evaluator");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        Intrinsics.m151744j(onCreateCallback, "onCreateCallback");
        this.variableController = variableController;
        this.evaluator = evaluator;
        this.errorCollector = errorCollector;
        this.onCreateCallback = onCreateCallback;
        this.evaluationsCache = new LinkedHashMap();
        this.varToExpressions = new LinkedHashMap();
        this.expressionObservers = new LinkedHashMap();
        onCreateCallback.mo120373a(this, variableController);
    }

    /* JADX INFO: renamed from: h */
    private final Object m120360h(String rawExpression, Evaluable evaluable) {
        Object objM122909d = this.evaluationsCache.get(rawExpression);
        if (objM122909d == null) {
            objM122909d = this.evaluator.m122909d(evaluable);
            if (evaluable.getIsCacheable()) {
                for (String str : evaluable.getVariables()) {
                    Map map = this.varToExpressions;
                    Object linkedHashSet = map.get(str);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        map.put(str, linkedHashSet);
                    }
                    ((Set) linkedHashSet).add(rawExpression);
                }
                this.evaluationsCache.put(rawExpression, objM122909d);
            }
        }
        return objM122909d;
    }

    /* JADX INFO: renamed from: j */
    private final Object m120361j(String expressionKey, String rawExpression, Function1 converter, Object rawValue, TypeHelper fieldType) {
        if (converter != null) {
            try {
                rawValue = converter.invoke(rawValue);
            } catch (ClassCastException e3) {
                throw ParsingExceptionKt.m124165u(expressionKey, rawExpression, rawValue, e3);
            } catch (Exception e4) {
                throw ParsingExceptionKt.m124149e(expressionKey, rawExpression, rawValue, e4);
            }
        } else if (rawValue == null) {
            rawValue = null;
        }
        return m120362k(fieldType, rawValue) ? String.valueOf(rawValue) : rawValue;
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m120362k(TypeHelper typeHelper, Object obj) {
        return (obj == null || !(typeHelper.getTypeDefault() instanceof String) || typeHelper.mo123480b(obj)) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    private final void m120363l(String expressionKey, String rawExpression, ValueValidator validator, Object convertedValue) {
        try {
            if (validator.mo123489a(convertedValue)) {
            } else {
                throw ParsingExceptionKt.m124147c(rawExpression, convertedValue);
            }
        } catch (ClassCastException e3) {
            throw ParsingExceptionKt.m124165u(expressionKey, rawExpression, convertedValue, e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m120364n(ExpressionResolverImpl this$0, String rawExpression, Function0 callback) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(rawExpression, "$rawExpression");
        Intrinsics.m151744j(callback, "$callback");
        ObserverList observerList = (ObserverList) this$0.expressionObservers.get(rawExpression);
        if (observerList != null) {
            observerList.m120099m(callback);
        }
    }

    /* JADX INFO: renamed from: o */
    private final String m120365o(EvaluableException e3) {
        if (e3 instanceof MissingVariableException) {
            return ((MissingVariableException) e3).getVariableName();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private final Object m120366p(String expressionKey, String rawExpression, Evaluable evaluable, Function1 converter, ValueValidator validator, TypeHelper fieldType) {
        try {
            Object objM120360h = m120360h(rawExpression, evaluable);
            if (fieldType.mo123480b(objM120360h)) {
                Intrinsics.m151742h(objM120360h, "null cannot be cast to non-null type T of com.yandex.div.core.expression.ExpressionResolverImpl.tryResolve");
            } else {
                Object objM120361j = m120361j(expressionKey, rawExpression, converter, objM120360h, fieldType);
                if (objM120361j == null) {
                    throw ParsingExceptionKt.m124148d(expressionKey, rawExpression, objM120360h);
                }
                objM120360h = objM120361j;
            }
            m120363l(expressionKey, rawExpression, validator, objM120360h);
            return objM120360h;
        } catch (EvaluableException e3) {
            String strM120365o = m120365o(e3);
            if (strM120365o != null) {
                throw ParsingExceptionKt.m124157m(expressionKey, rawExpression, strM120365o, e3);
            }
            throw ParsingExceptionKt.m124160p(expressionKey, rawExpression, e3);
        }
    }

    @Override // com.yandex.div.json.expressions.ExpressionResolver
    /* JADX INFO: renamed from: a */
    public Object mo120367a(String expressionKey, String rawExpression, Evaluable evaluable, Function1 converter, ValueValidator validator, TypeHelper fieldType, ParsingErrorLogger logger) {
        Intrinsics.m151744j(expressionKey, "expressionKey");
        Intrinsics.m151744j(rawExpression, "rawExpression");
        Intrinsics.m151744j(evaluable, "evaluable");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(fieldType, "fieldType");
        Intrinsics.m151744j(logger, "logger");
        try {
            return m120366p(expressionKey, rawExpression, evaluable, converter, validator, fieldType);
        } catch (ParsingException e3) {
            if (e3.getReason() == ParsingExceptionReason.MISSING_VARIABLE) {
                throw e3;
            }
            logger.mo123477a(e3);
            this.errorCollector.m122380e(e3);
            return m120366p(expressionKey, rawExpression, evaluable, converter, validator, fieldType);
        }
    }

    @Override // com.yandex.div.json.expressions.ExpressionResolver
    /* JADX INFO: renamed from: b */
    public Disposable mo120368b(final String rawExpression, List variableNames, final Function0 callback) {
        Intrinsics.m151744j(rawExpression, "rawExpression");
        Intrinsics.m151744j(variableNames, "variableNames");
        Intrinsics.m151744j(callback, "callback");
        Iterator it = variableNames.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = this.varToExpressions;
            Object linkedHashSet = map.get(str);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                map.put(str, linkedHashSet);
            }
            ((Set) linkedHashSet).add(rawExpression);
        }
        Map map2 = this.expressionObservers;
        Object observerList = map2.get(rawExpression);
        if (observerList == null) {
            observerList = new ObserverList();
            map2.put(rawExpression, observerList);
        }
        ((ObserverList) observerList).m120098f(callback);
        return new Disposable() { // from class: com.yandex.div.core.expression.a
            @Override // com.yandex.div.core.Disposable, java.lang.AutoCloseable, java.io.Closeable
            public final void close() {
                ExpressionResolverImpl.m120364n(this.f132040b, rawExpression, callback);
            }
        };
    }

    @Override // com.yandex.div.json.expressions.ExpressionResolver
    /* JADX INFO: renamed from: c */
    public void mo120369c(ParsingException e3) {
        Intrinsics.m151744j(e3, "e");
        this.errorCollector.m122380e(e3);
    }

    /* JADX INFO: renamed from: i */
    public final ExpressionResolverImpl m120370i(VariableSource variableSource) {
        Intrinsics.m151744j(variableSource, "variableSource");
        LocalVariableController localVariableController = new LocalVariableController(this.variableController, variableSource);
        return new ExpressionResolverImpl(localVariableController, new Evaluator(new EvaluationContext(localVariableController, this.evaluator.getEvaluationContext().getStoredValueProvider(), this.evaluator.getEvaluationContext().getFunctionProvider(), this.evaluator.getEvaluationContext().getWarningSender())), this.errorCollector, this.onCreateCallback);
    }

    /* JADX INFO: renamed from: m */
    public final void m120371m() {
        this.variableController.mo120471f(new Function1<Variable, Unit>() { // from class: com.yandex.div.core.expression.ExpressionResolverImpl$subscribeOnVariables$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120374b(Variable v2) {
                Intrinsics.m151744j(v2, "v");
                Set set = (Set) this.f132025g.varToExpressions.get(v2.getName());
                List<String> listO1 = set != null ? CollectionsKt.m151137o1(set) : null;
                if (listO1 != null) {
                    ExpressionResolverImpl expressionResolverImpl = this.f132025g;
                    for (String str : listO1) {
                        expressionResolverImpl.evaluationsCache.remove(str);
                        ObserverList observerList = (ObserverList) expressionResolverImpl.expressionObservers.get(str);
                        if (observerList != null) {
                            Iterator<E> it = observerList.iterator();
                            while (it.hasNext()) {
                                ((Function0) it.next()).invoke();
                            }
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120374b((Variable) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final JSONObject m120372q(Object element, int index) {
        Intrinsics.m151744j(element, "element");
        JSONObject jSONObject = element instanceof JSONObject ? (JSONObject) element : null;
        if (jSONObject != null) {
            return jSONObject;
        }
        this.errorCollector.m122380e(ParsingExceptionKt.m124164t(index, element));
        return null;
    }
}

package com.yandex.div.json.expressions;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.Disposable;
import com.yandex.div.evaluable.Evaluable;
import com.yandex.div.evaluable.EvaluableException;
import com.yandex.div.evaluable.internal.LiteralsEscaper;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionKt;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b&\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u001b\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div/json/expressions/Expression;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "<init>", "()V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "c", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "callback", "Lcom/yandex/div/core/Disposable;", "f", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "g", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "rawValue", "a", "Companion", "ConstantExpression", "MutableExpression", "StringConstantExpression", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class Expression<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final ConcurrentHashMap f136325b = new ConcurrentHashMap(1000);

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\u0005\u001a\u00028\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/json/expressions/Expression$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lcom/yandex/div/json/expressions/Expression;", "a", "(Ljava/lang/Object;)Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Z", "Ljava/util/concurrent/ConcurrentHashMap;", "pool", "Ljava/util/concurrent/ConcurrentHashMap;", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Expression m124188a(Object value) {
            Intrinsics.m151744j(value, "value");
            ConcurrentHashMap concurrentHashMap = Expression.f136325b;
            Object constantExpression = concurrentHashMap.get(value);
            if (constantExpression == null) {
                if (value instanceof String) {
                    constantExpression = new StringConstantExpression((String) value, null, null, 6, null);
                } else {
                    constantExpression = new ConstantExpression(value);
                }
                Object objPutIfAbsent = concurrentHashMap.putIfAbsent(value, constantExpression);
                if (objPutIfAbsent != null) {
                    constantExpression = objPutIfAbsent;
                }
            }
            Expression expression = (Expression) constantExpression;
            Intrinsics.m151742h(expression, "null cannot be cast to non-null type com.yandex.div.json.expressions.Expression<T of com.yandex.div.json.expressions.Expression.Companion.constant>");
            return expression;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m124189b(Object value) {
            return (value instanceof String) && StringsKt.m158007W((CharSequence) value, "@{", false, 2, null);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0004\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/json/expressions/Expression$ConstantExpression;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/expressions/Expression;", "value", "<init>", "(Ljava/lang/Object;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "c", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "callback", "Lcom/yandex/div/core/Disposable;", "f", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "g", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Object;", "rawValue", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ConstantExpression<T> extends Expression<T> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Object value;

        public ConstantExpression(Object value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: c */
        public Object mo124184c(ExpressionResolver resolver) {
            Intrinsics.m151744j(resolver, "resolver");
            return this.value;
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: d */
        public Object mo124185d() {
            Object obj = this.value;
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Any");
            return obj;
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: f */
        public Disposable mo124186f(ExpressionResolver resolver, Function1 callback) {
            Intrinsics.m151744j(resolver, "resolver");
            Intrinsics.m151744j(callback, "callback");
            return Disposable.f131685v8;
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: g */
        public Disposable mo124187g(ExpressionResolver resolver, Function1 callback) {
            Intrinsics.m151744j(resolver, "resolver");
            Intrinsics.m151744j(callback, "callback");
            callback.invoke(this.value);
            return Disposable.f131685v8;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00020\u0004By\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012*\u0010\n\u001a&\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0002\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0002\u0018\u0001`\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00028\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00028\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00028\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0017J+\u0010$\u001a\u00020#2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u001a0\bH\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050&¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R8\u0010\n\u001a&\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0002\u0018\u00010\bj\u0012\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0002\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b0\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00104R\u0018\u00107\u001a\u0004\u0018\u00018\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00106¨\u00068"}, m150671d2 = {"Lcom/yandex/div/json/expressions/Expression$MutableExpression;", "R", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/json/expressions/Expression;", "", "expressionKey", "rawExpression", "Lkotlin/Function1;", "Lcom/yandex/div/internal/parser/Converter;", "converter", "Lcom/yandex/div/internal/parser/ValueValidator;", "validator", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "Lcom/yandex/div/internal/parser/TypeHelper;", "typeHelper", "fieldDefaultValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/yandex/div/internal/parser/ValueValidator;Lcom/yandex/div/json/ParsingErrorLogger;Lcom/yandex/div/internal/parser/TypeHelper;Lcom/yandex/div/json/expressions/Expression;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "m", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/Object;", "Lcom/yandex/div/json/ParsingException;", "e", "", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/json/ParsingException;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "l", "Lcom/yandex/div/evaluable/Evaluable;", "h", "()Lcom/yandex/div/evaluable/Evaluable;", "c", "callback", "Lcom/yandex/div/core/Disposable;", "f", "(Lcom/yandex/div/json/expressions/ExpressionResolver;Lkotlin/jvm/functions/Function1;)Lcom/yandex/div/core/Disposable;", "", "j", "()Ljava/util/List;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "Lcom/yandex/div/internal/parser/ValueValidator;", "g", "Lcom/yandex/div/json/ParsingErrorLogger;", "Lcom/yandex/div/internal/parser/TypeHelper;", "i", "Lcom/yandex/div/json/expressions/Expression;", "()Ljava/lang/String;", "rawValue", "Lcom/yandex/div/evaluable/Evaluable;", "evaluable", "Ljava/lang/Object;", "lastValidValue", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class MutableExpression<R, T> extends Expression<T> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String expressionKey;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String rawExpression;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Function1 converter;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ValueValidator validator;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final ParsingErrorLogger logger;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final TypeHelper typeHelper;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final Expression fieldDefaultValue;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final String rawValue;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private Evaluable evaluable;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private Object lastValidValue;

        public MutableExpression(String expressionKey, String rawExpression, Function1 function1, ValueValidator validator, ParsingErrorLogger logger, TypeHelper typeHelper, Expression expression) {
            Intrinsics.m151744j(expressionKey, "expressionKey");
            Intrinsics.m151744j(rawExpression, "rawExpression");
            Intrinsics.m151744j(validator, "validator");
            Intrinsics.m151744j(logger, "logger");
            Intrinsics.m151744j(typeHelper, "typeHelper");
            this.expressionKey = expressionKey;
            this.rawExpression = rawExpression;
            this.converter = function1;
            this.validator = validator;
            this.logger = logger;
            this.typeHelper = typeHelper;
            this.fieldDefaultValue = expression;
            this.rawValue = rawExpression;
        }

        /* JADX INFO: renamed from: h */
        private final Evaluable m124190h() {
            Evaluable evaluable = this.evaluable;
            if (evaluable != null) {
                return evaluable;
            }
            try {
                Evaluable evaluableM122868a = Evaluable.INSTANCE.m122868a(this.rawExpression);
                this.evaluable = evaluableM122868a;
                return evaluableM122868a;
            } catch (EvaluableException e3) {
                throw ParsingExceptionKt.m124160p(this.expressionKey, this.rawExpression, e3);
            }
        }

        /* JADX INFO: renamed from: k */
        private final void m124191k(ParsingException e3, ExpressionResolver resolver) {
            this.logger.mo123477a(e3);
            resolver.mo120369c(e3);
        }

        /* JADX INFO: renamed from: l */
        private final Object m124192l(ExpressionResolver resolver) {
            Object objMo120367a = resolver.mo120367a(this.expressionKey, this.rawExpression, m124190h(), this.converter, this.validator, this.typeHelper, this.logger);
            if (objMo120367a == null) {
                throw ParsingExceptionKt.m124161q(this.expressionKey, this.rawExpression, null, 4, null);
            }
            if (this.typeHelper.mo123480b(objMo120367a)) {
                return objMo120367a;
            }
            throw ParsingExceptionKt.m124168x(this.expressionKey, this.rawExpression, objMo120367a, null, 8, null);
        }

        /* JADX INFO: renamed from: m */
        private final Object m124193m(ExpressionResolver resolver) {
            Object objMo124184c;
            try {
                Object objM124192l = m124192l(resolver);
                this.lastValidValue = objM124192l;
                return objM124192l;
            } catch (ParsingException e3) {
                m124191k(e3, resolver);
                Object obj = this.lastValidValue;
                if (obj != null) {
                    return obj;
                }
                try {
                    Expression expression = this.fieldDefaultValue;
                    if (expression == null || (objMo124184c = expression.mo124184c(resolver)) == null) {
                        return this.typeHelper.getTypeDefault();
                    }
                    this.lastValidValue = objMo124184c;
                    return objMo124184c;
                } catch (ParsingException e4) {
                    m124191k(e4, resolver);
                    throw e4;
                }
            }
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: c */
        public Object mo124184c(ExpressionResolver resolver) {
            Intrinsics.m151744j(resolver, "resolver");
            return m124193m(resolver);
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: f */
        public Disposable mo124186f(final ExpressionResolver resolver, final Function1 callback) {
            Intrinsics.m151744j(resolver, "resolver");
            Intrinsics.m151744j(callback, "callback");
            try {
                List listM124195j = m124195j();
                return listM124195j.isEmpty() ? Disposable.f131685v8 : resolver.mo120368b(this.rawExpression, listM124195j, new Function0<Unit>() { // from class: com.yandex.div.json.expressions.Expression$MutableExpression$observe$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168509invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168509invoke() {
                        callback.invoke(this.mo124184c(resolver));
                    }
                });
            } catch (Exception e3) {
                m124191k(ParsingExceptionKt.m124160p(this.expressionKey, this.rawExpression, e3), resolver);
                return Disposable.f131685v8;
            }
        }

        @Override // com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: i, reason: from getter and merged with bridge method [inline-methods] */
        public String mo124185d() {
            return this.rawValue;
        }

        /* JADX INFO: renamed from: j */
        public final List m124195j() {
            return m124190h().getVariables();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div/json/expressions/Expression$StringConstantExpression;", "Lcom/yandex/div/json/expressions/Expression$ConstantExpression;", "", "value", "defaultValue", "Lcom/yandex/div/json/ParsingErrorLogger;", "logger", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/yandex/div/json/ParsingErrorLogger;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "h", "(Lcom/yandex/div/json/expressions/ExpressionResolver;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "f", "Lcom/yandex/div/json/ParsingErrorLogger;", "g", "cachedValue", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class StringConstantExpression extends ConstantExpression<String> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String defaultValue;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ParsingErrorLogger logger;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private String cachedValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringConstantExpression(String value, String defaultValue, ParsingErrorLogger logger) {
            super(value);
            Intrinsics.m151744j(value, "value");
            Intrinsics.m151744j(defaultValue, "defaultValue");
            Intrinsics.m151744j(logger, "logger");
            this.value = value;
            this.defaultValue = defaultValue;
            this.logger = logger;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ StringConstantExpression(String str, String str2, ParsingErrorLogger LOG, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            str2 = (i3 & 2) != 0 ? "" : str2;
            if ((i3 & 4) != 0) {
                LOG = ParsingErrorLogger.f136306a;
                Intrinsics.m151743i(LOG, "LOG");
            }
            this(str, str2, LOG);
        }

        @Override // com.yandex.div.json.expressions.Expression.ConstantExpression, com.yandex.div.json.expressions.Expression
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String mo124184c(ExpressionResolver resolver) {
            Intrinsics.m151744j(resolver, "resolver");
            String str = this.cachedValue;
            if (str != null) {
                return str;
            }
            try {
                String strM123018e = LiteralsEscaper.m123018e(LiteralsEscaper.f135334a, this.value, null, 2, null);
                this.cachedValue = strM123018e;
                return strM123018e;
            } catch (EvaluableException e3) {
                this.logger.mo123477a(e3);
                String str2 = this.defaultValue;
                this.cachedValue = str2;
                return str2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Expression m124182b(Object obj) {
        return INSTANCE.m124188a(obj);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m124183e(Object obj) {
        return INSTANCE.m124189b(obj);
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo124184c(ExpressionResolver resolver);

    /* JADX INFO: renamed from: d */
    public abstract Object mo124185d();

    public boolean equals(Object other) {
        if (other instanceof Expression) {
            return Intrinsics.m151739e(mo124185d(), ((Expression) other).mo124185d());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract Disposable mo124186f(ExpressionResolver resolver, Function1 callback);

    /* JADX INFO: renamed from: g */
    public Disposable mo124187g(ExpressionResolver resolver, Function1 callback) {
        Object objMo124184c;
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(callback, "callback");
        try {
            objMo124184c = mo124184c(resolver);
        } catch (ParsingException unused) {
            objMo124184c = null;
        }
        if (objMo124184c != null) {
            callback.invoke(objMo124184c);
        }
        return mo124186f(resolver, callback);
    }

    public int hashCode() {
        return mo124185d().hashCode() * 16;
    }
}

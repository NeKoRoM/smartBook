package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\r\b\u0016\u0018\u0000 #2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001$B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016¨\u0006%"}, m150671d2 = {"Lcom/yandex/div2/DivPageTransformationOverlapTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivPageTransformationOverlap;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivPageTransformationOverlapTemplate;ZLorg/json/JSONObject;)V", "rawData", "D", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPageTransformationOverlap;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAnimationInterpolator;", "a", "Lcom/yandex/div/internal/template/Field;", "interpolator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "nextPageAlpha", "c", "nextPageScale", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "previousPageAlpha", "e", "previousPageScale", "f", "reversedStackingOrder", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPageTransformationOverlapTemplate implements JSONSerializable, JsonTemplate<DivPageTransformationOverlap> {

    /* JADX INFO: renamed from: A */
    private static final Function3 f140642A;

    /* JADX INFO: renamed from: B */
    private static final Function3 f140643B;

    /* JADX INFO: renamed from: C */
    private static final Function3 f140644C;

    /* JADX INFO: renamed from: D */
    private static final Function2 f140645D;

    /* JADX INFO: renamed from: h */
    private static final Expression f140647h;

    /* JADX INFO: renamed from: i */
    private static final Expression f140648i;

    /* JADX INFO: renamed from: j */
    private static final Expression f140649j;

    /* JADX INFO: renamed from: k */
    private static final Expression f140650k;

    /* JADX INFO: renamed from: l */
    private static final Expression f140651l;

    /* JADX INFO: renamed from: m */
    private static final Expression f140652m;

    /* JADX INFO: renamed from: n */
    private static final TypeHelper f140653n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f140654o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f140655p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f140656q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f140657r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f140658s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f140659t;

    /* JADX INFO: renamed from: u */
    private static final ValueValidator f140660u;

    /* JADX INFO: renamed from: v */
    private static final ValueValidator f140661v;

    /* JADX INFO: renamed from: w */
    private static final Function3 f140662w;

    /* JADX INFO: renamed from: x */
    private static final Function3 f140663x;

    /* JADX INFO: renamed from: y */
    private static final Function3 f140664y;

    /* JADX INFO: renamed from: z */
    private static final Function3 f140665z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field interpolator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field nextPageAlpha;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field nextPageScale;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field previousPageAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field previousPageScale;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field reversedStackingOrder;

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f140647h = companion.m124188a(DivAnimationInterpolator.EASE_IN_OUT);
        Double dValueOf = Double.valueOf(1.0d);
        f140648i = companion.m124188a(dValueOf);
        f140649j = companion.m124188a(dValueOf);
        f140650k = companion.m124188a(dValueOf);
        f140651l = companion.m124188a(dValueOf);
        f140652m = companion.m124188a(Boolean.FALSE);
        f140653n = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivAnimationInterpolator.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$TYPE_HELPER_INTERPOLATOR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAnimationInterpolator);
            }
        });
        f140654o = new ValueValidator() { // from class: com.yandex.div2.w8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127181j(((Double) obj).doubleValue());
            }
        };
        f140655p = new ValueValidator() { // from class: com.yandex.div2.x8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127182k(((Double) obj).doubleValue());
            }
        };
        f140656q = new ValueValidator() { // from class: com.yandex.div2.y8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127183l(((Double) obj).doubleValue());
            }
        };
        f140657r = new ValueValidator() { // from class: com.yandex.div2.z8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127184m(((Double) obj).doubleValue());
            }
        };
        f140658s = new ValueValidator() { // from class: com.yandex.div2.a9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127185n(((Double) obj).doubleValue());
            }
        };
        f140659t = new ValueValidator() { // from class: com.yandex.div2.b9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127186o(((Double) obj).doubleValue());
            }
        };
        f140660u = new ValueValidator() { // from class: com.yandex.div2.c9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127187p(((Double) obj).doubleValue());
            }
        };
        f140661v = new ValueValidator() { // from class: com.yandex.div2.d9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlapTemplate.m127188q(((Double) obj).doubleValue());
            }
        };
        f140662w = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAnimationInterpolator>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$INTERPOLATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAnimationInterpolator.INSTANCE.m124827a(), env.getLogger(), env, DivPageTransformationOverlapTemplate.f140647h, DivPageTransformationOverlapTemplate.f140653n);
                return expressionM123356N == null ? DivPageTransformationOverlapTemplate.f140647h : expressionM123356N;
            }
        };
        f140663x = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$NEXT_PAGE_ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationOverlapTemplate.f140655p, env.getLogger(), env, DivPageTransformationOverlapTemplate.f140648i, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationOverlapTemplate.f140648i : expressionM123354L;
            }
        };
        f140664y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$NEXT_PAGE_SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationOverlapTemplate.f140657r, env.getLogger(), env, DivPageTransformationOverlapTemplate.f140649j, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationOverlapTemplate.f140649j : expressionM123354L;
            }
        };
        f140665z = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$PREVIOUS_PAGE_ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationOverlapTemplate.f140659t, env.getLogger(), env, DivPageTransformationOverlapTemplate.f140650k, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationOverlapTemplate.f140650k : expressionM123354L;
            }
        };
        f140642A = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$PREVIOUS_PAGE_SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationOverlapTemplate.f140661v, env.getLogger(), env, DivPageTransformationOverlapTemplate.f140651l, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationOverlapTemplate.f140651l : expressionM123354L;
            }
        };
        f140643B = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$REVERSED_STACKING_ORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivPageTransformationOverlapTemplate.f140652m, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivPageTransformationOverlapTemplate.f140652m : expressionM123356N;
            }
        };
        f140644C = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$TYPE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Object objM123377o = JsonParser.m123377o(json, key, env.getLogger(), env);
                Intrinsics.m151743i(objM123377o, "read(json, key, env.logger, env)");
                return (String) objM123377o;
            }
        };
        f140645D = new Function2<ParsingEnvironment, JSONObject, DivPageTransformationOverlapTemplate>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPageTransformationOverlapTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivPageTransformationOverlapTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivPageTransformationOverlapTemplate(ParsingEnvironment env, DivPageTransformationOverlapTemplate divPageTransformationOverlapTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "interpolator", z2, divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.interpolator : null, DivAnimationInterpolator.INSTANCE.m124827a(), logger, env, f140653n);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…TYPE_HELPER_INTERPOLATOR)");
        this.interpolator = fieldM123439w;
        Field field = divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.nextPageAlpha : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator = f140654o;
        TypeHelper typeHelper = TypeHelpersKt.f135654d;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "next_page_alpha", z2, field, function1M123465c, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.nextPageAlpha = fieldM123438v;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "next_page_scale", z2, divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.nextPageScale : null, ParsingConvertersKt.m123465c(), f140656q, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.nextPageScale = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "previous_page_alpha", z2, divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.previousPageAlpha : null, ParsingConvertersKt.m123465c(), f140658s, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.previousPageAlpha = fieldM123438v3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "previous_page_scale", z2, divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.previousPageScale : null, ParsingConvertersKt.m123465c(), f140660u, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.previousPageScale = fieldM123438v4;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "reversed_stacking_order", z2, divPageTransformationOverlapTemplate != null ? divPageTransformationOverlapTemplate.reversedStackingOrder : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.reversedStackingOrder = fieldM123439w2;
    }

    public /* synthetic */ DivPageTransformationOverlapTemplate(ParsingEnvironment parsingEnvironment, DivPageTransformationOverlapTemplate divPageTransformationOverlapTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divPageTransformationOverlapTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m127181j(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m127182k(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m127183l(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m127184m(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m127185n(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m127186o(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m127187p(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m127188q(double d3) {
        return d3 >= 0.0d;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public DivPageTransformationOverlap mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.interpolator, env, "interpolator", rawData, f140662w);
        if (expression == null) {
            expression = f140647h;
        }
        Expression expression2 = expression;
        Expression expression3 = (Expression) FieldKt.m123515e(this.nextPageAlpha, env, "next_page_alpha", rawData, f140663x);
        if (expression3 == null) {
            expression3 = f140648i;
        }
        Expression expression4 = expression3;
        Expression expression5 = (Expression) FieldKt.m123515e(this.nextPageScale, env, "next_page_scale", rawData, f140664y);
        if (expression5 == null) {
            expression5 = f140649j;
        }
        Expression expression6 = expression5;
        Expression expression7 = (Expression) FieldKt.m123515e(this.previousPageAlpha, env, "previous_page_alpha", rawData, f140665z);
        if (expression7 == null) {
            expression7 = f140650k;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.previousPageScale, env, "previous_page_scale", rawData, f140642A);
        if (expression9 == null) {
            expression9 = f140651l;
        }
        Expression expression10 = expression9;
        Expression expression11 = (Expression) FieldKt.m123515e(this.reversedStackingOrder, env, "reversed_stacking_order", rawData, f140643B);
        if (expression11 == null) {
            expression11 = f140652m;
        }
        return new DivPageTransformationOverlap(expression2, expression4, expression6, expression8, expression10, expression11);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123448f(jSONObject, "interpolator", this.interpolator, new Function1<DivAnimationInterpolator, String>() { // from class: com.yandex.div2.DivPageTransformationOverlapTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAnimationInterpolator v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAnimationInterpolator.INSTANCE.m124828b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "next_page_alpha", this.nextPageAlpha);
        JsonTemplateParserKt.m123447e(jSONObject, "next_page_scale", this.nextPageScale);
        JsonTemplateParserKt.m123447e(jSONObject, "previous_page_alpha", this.previousPageAlpha);
        JsonTemplateParserKt.m123447e(jSONObject, "previous_page_scale", this.previousPageScale);
        JsonTemplateParserKt.m123447e(jSONObject, "reversed_stacking_order", this.reversedStackingOrder);
        JsonParserKt.m123401h(jSONObject, "type", "overlap", null, 4, null);
        return jSONObject;
    }
}

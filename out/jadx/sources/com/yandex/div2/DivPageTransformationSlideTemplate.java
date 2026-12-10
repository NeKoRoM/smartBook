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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0016\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\"B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivPageTransformationSlideTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivPageTransformationSlide;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivPageTransformationSlideTemplate;ZLorg/json/JSONObject;)V", "rawData", "C", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPageTransformationSlide;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAnimationInterpolator;", "a", "Lcom/yandex/div/internal/template/Field;", "interpolator", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "nextPageAlpha", "c", "nextPageScale", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "previousPageAlpha", "e", "previousPageScale", "f", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPageTransformationSlideTemplate implements JSONSerializable, JsonTemplate<DivPageTransformationSlide> {

    /* JADX INFO: renamed from: A */
    private static final Function2 f140703A;

    /* JADX INFO: renamed from: g */
    private static final Expression f140705g;

    /* JADX INFO: renamed from: h */
    private static final Expression f140706h;

    /* JADX INFO: renamed from: i */
    private static final Expression f140707i;

    /* JADX INFO: renamed from: j */
    private static final Expression f140708j;

    /* JADX INFO: renamed from: k */
    private static final Expression f140709k;

    /* JADX INFO: renamed from: l */
    private static final TypeHelper f140710l;

    /* JADX INFO: renamed from: m */
    private static final ValueValidator f140711m;

    /* JADX INFO: renamed from: n */
    private static final ValueValidator f140712n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f140713o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f140714p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f140715q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f140716r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f140717s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f140718t;

    /* JADX INFO: renamed from: u */
    private static final Function3 f140719u;

    /* JADX INFO: renamed from: v */
    private static final Function3 f140720v;

    /* JADX INFO: renamed from: w */
    private static final Function3 f140721w;

    /* JADX INFO: renamed from: x */
    private static final Function3 f140722x;

    /* JADX INFO: renamed from: y */
    private static final Function3 f140723y;

    /* JADX INFO: renamed from: z */
    private static final Function3 f140724z;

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

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f140705g = companion.m124188a(DivAnimationInterpolator.EASE_IN_OUT);
        Double dValueOf = Double.valueOf(1.0d);
        f140706h = companion.m124188a(dValueOf);
        f140707i = companion.m124188a(dValueOf);
        f140708j = companion.m124188a(dValueOf);
        f140709k = companion.m124188a(dValueOf);
        f140710l = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivAnimationInterpolator.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$TYPE_HELPER_INTERPOLATOR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAnimationInterpolator);
            }
        });
        f140711m = new ValueValidator() { // from class: com.yandex.div2.i9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127240j(((Double) obj).doubleValue());
            }
        };
        f140712n = new ValueValidator() { // from class: com.yandex.div2.j9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127241k(((Double) obj).doubleValue());
            }
        };
        f140713o = new ValueValidator() { // from class: com.yandex.div2.k9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127242l(((Double) obj).doubleValue());
            }
        };
        f140714p = new ValueValidator() { // from class: com.yandex.div2.l9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127243m(((Double) obj).doubleValue());
            }
        };
        f140715q = new ValueValidator() { // from class: com.yandex.div2.m9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127244n(((Double) obj).doubleValue());
            }
        };
        f140716r = new ValueValidator() { // from class: com.yandex.div2.n9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127245o(((Double) obj).doubleValue());
            }
        };
        f140717s = new ValueValidator() { // from class: com.yandex.div2.o9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127246p(((Double) obj).doubleValue());
            }
        };
        f140718t = new ValueValidator() { // from class: com.yandex.div2.p9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationSlideTemplate.m127247q(((Double) obj).doubleValue());
            }
        };
        f140719u = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAnimationInterpolator>>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$INTERPOLATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAnimationInterpolator.INSTANCE.m124827a(), env.getLogger(), env, DivPageTransformationSlideTemplate.f140705g, DivPageTransformationSlideTemplate.f140710l);
                return expressionM123356N == null ? DivPageTransformationSlideTemplate.f140705g : expressionM123356N;
            }
        };
        f140720v = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$NEXT_PAGE_ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationSlideTemplate.f140712n, env.getLogger(), env, DivPageTransformationSlideTemplate.f140706h, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationSlideTemplate.f140706h : expressionM123354L;
            }
        };
        f140721w = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$NEXT_PAGE_SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationSlideTemplate.f140714p, env.getLogger(), env, DivPageTransformationSlideTemplate.f140707i, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationSlideTemplate.f140707i : expressionM123354L;
            }
        };
        f140722x = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$PREVIOUS_PAGE_ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationSlideTemplate.f140716r, env.getLogger(), env, DivPageTransformationSlideTemplate.f140708j, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationSlideTemplate.f140708j : expressionM123354L;
            }
        };
        f140723y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$PREVIOUS_PAGE_SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPageTransformationSlideTemplate.f140718t, env.getLogger(), env, DivPageTransformationSlideTemplate.f140709k, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPageTransformationSlideTemplate.f140709k : expressionM123354L;
            }
        };
        f140724z = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$TYPE_READER$1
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
        f140703A = new Function2<ParsingEnvironment, JSONObject, DivPageTransformationSlideTemplate>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPageTransformationSlideTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivPageTransformationSlideTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivPageTransformationSlideTemplate(ParsingEnvironment env, DivPageTransformationSlideTemplate divPageTransformationSlideTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "interpolator", z2, divPageTransformationSlideTemplate != null ? divPageTransformationSlideTemplate.interpolator : null, DivAnimationInterpolator.INSTANCE.m124827a(), logger, env, f140710l);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…TYPE_HELPER_INTERPOLATOR)");
        this.interpolator = fieldM123439w;
        Field field = divPageTransformationSlideTemplate != null ? divPageTransformationSlideTemplate.nextPageAlpha : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator = f140711m;
        TypeHelper typeHelper = TypeHelpersKt.f135654d;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "next_page_alpha", z2, field, function1M123465c, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.nextPageAlpha = fieldM123438v;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "next_page_scale", z2, divPageTransformationSlideTemplate != null ? divPageTransformationSlideTemplate.nextPageScale : null, ParsingConvertersKt.m123465c(), f140713o, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.nextPageScale = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "previous_page_alpha", z2, divPageTransformationSlideTemplate != null ? divPageTransformationSlideTemplate.previousPageAlpha : null, ParsingConvertersKt.m123465c(), f140715q, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.previousPageAlpha = fieldM123438v3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "previous_page_scale", z2, divPageTransformationSlideTemplate != null ? divPageTransformationSlideTemplate.previousPageScale : null, ParsingConvertersKt.m123465c(), f140717s, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.previousPageScale = fieldM123438v4;
    }

    public /* synthetic */ DivPageTransformationSlideTemplate(ParsingEnvironment parsingEnvironment, DivPageTransformationSlideTemplate divPageTransformationSlideTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divPageTransformationSlideTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m127240j(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m127241k(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m127242l(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m127243m(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m127244n(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m127245o(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m127246p(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m127247q(double d3) {
        return d3 >= 0.0d;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public DivPageTransformationSlide mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.interpolator, env, "interpolator", rawData, f140719u);
        if (expression == null) {
            expression = f140705g;
        }
        Expression expression2 = expression;
        Expression expression3 = (Expression) FieldKt.m123515e(this.nextPageAlpha, env, "next_page_alpha", rawData, f140720v);
        if (expression3 == null) {
            expression3 = f140706h;
        }
        Expression expression4 = expression3;
        Expression expression5 = (Expression) FieldKt.m123515e(this.nextPageScale, env, "next_page_scale", rawData, f140721w);
        if (expression5 == null) {
            expression5 = f140707i;
        }
        Expression expression6 = expression5;
        Expression expression7 = (Expression) FieldKt.m123515e(this.previousPageAlpha, env, "previous_page_alpha", rawData, f140722x);
        if (expression7 == null) {
            expression7 = f140708j;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.previousPageScale, env, "previous_page_scale", rawData, f140723y);
        if (expression9 == null) {
            expression9 = f140709k;
        }
        return new DivPageTransformationSlide(expression2, expression4, expression6, expression8, expression9);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123448f(jSONObject, "interpolator", this.interpolator, new Function1<DivAnimationInterpolator, String>() { // from class: com.yandex.div2.DivPageTransformationSlideTemplate$writeToJSON$1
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
        JsonParserKt.m123401h(jSONObject, "type", "slide", null, 4, null);
        return jSONObject;
    }
}

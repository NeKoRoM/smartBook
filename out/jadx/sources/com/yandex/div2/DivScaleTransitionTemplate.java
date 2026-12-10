package com.yandex.div2;

import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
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
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0016\u0018\u0000 $2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001%B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0016R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0016¨\u0006&"}, m150671d2 = {"Lcom/yandex/div2/DivScaleTransitionTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivScaleTransition;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivScaleTransitionTemplate;ZLorg/json/JSONObject;)V", "rawData", "I", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivScaleTransition;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", IronSourceConstants.EVENTS_DURATION, "Lcom/yandex/div2/DivAnimationInterpolator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "interpolator", "", "c", "pivotX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "pivotY", "e", "scale", "f", "startDelay", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivScaleTransitionTemplate implements JSONSerializable, JsonTemplate<DivScaleTransition> {

    /* JADX INFO: renamed from: A */
    private static final Function3 f141318A;

    /* JADX INFO: renamed from: B */
    private static final Function3 f141319B;

    /* JADX INFO: renamed from: C */
    private static final Function3 f141320C;

    /* JADX INFO: renamed from: D */
    private static final Function3 f141321D;

    /* JADX INFO: renamed from: E */
    private static final Function3 f141322E;

    /* JADX INFO: renamed from: F */
    private static final Function2 f141323F;

    /* JADX INFO: renamed from: h */
    private static final Expression f141325h;

    /* JADX INFO: renamed from: i */
    private static final Expression f141326i;

    /* JADX INFO: renamed from: j */
    private static final Expression f141327j;

    /* JADX INFO: renamed from: k */
    private static final Expression f141328k;

    /* JADX INFO: renamed from: l */
    private static final Expression f141329l;

    /* JADX INFO: renamed from: m */
    private static final Expression f141330m;

    /* JADX INFO: renamed from: n */
    private static final TypeHelper f141331n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f141332o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f141333p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f141334q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f141335r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f141336s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f141337t;

    /* JADX INFO: renamed from: u */
    private static final ValueValidator f141338u;

    /* JADX INFO: renamed from: v */
    private static final ValueValidator f141339v;

    /* JADX INFO: renamed from: w */
    private static final ValueValidator f141340w;

    /* JADX INFO: renamed from: x */
    private static final ValueValidator f141341x;

    /* JADX INFO: renamed from: y */
    private static final Function3 f141342y;

    /* JADX INFO: renamed from: z */
    private static final Function3 f141343z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field interpolator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field pivotX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field pivotY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field scale;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field startDelay;

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141325h = companion.m124188a(200L);
        f141326i = companion.m124188a(DivAnimationInterpolator.EASE_IN_OUT);
        Double dValueOf = Double.valueOf(0.5d);
        f141327j = companion.m124188a(dValueOf);
        f141328k = companion.m124188a(dValueOf);
        f141329l = companion.m124188a(Double.valueOf(0.0d));
        f141330m = companion.m124188a(0L);
        f141331n = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivAnimationInterpolator.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$TYPE_HELPER_INTERPOLATOR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAnimationInterpolator);
            }
        });
        f141332o = new ValueValidator() { // from class: com.yandex.div2.ta
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127704l(((Long) obj).longValue());
            }
        };
        f141333p = new ValueValidator() { // from class: com.yandex.div2.ua
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127705m(((Long) obj).longValue());
            }
        };
        f141334q = new ValueValidator() { // from class: com.yandex.div2.va
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127706n(((Double) obj).doubleValue());
            }
        };
        f141335r = new ValueValidator() { // from class: com.yandex.div2.wa
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127707o(((Double) obj).doubleValue());
            }
        };
        f141336s = new ValueValidator() { // from class: com.yandex.div2.xa
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127708p(((Double) obj).doubleValue());
            }
        };
        f141337t = new ValueValidator() { // from class: com.yandex.div2.ya
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127709q(((Double) obj).doubleValue());
            }
        };
        f141338u = new ValueValidator() { // from class: com.yandex.div2.za
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127710r(((Double) obj).doubleValue());
            }
        };
        f141339v = new ValueValidator() { // from class: com.yandex.div2.ab
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127711s(((Double) obj).doubleValue());
            }
        };
        f141340w = new ValueValidator() { // from class: com.yandex.div2.bb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127712t(((Long) obj).longValue());
            }
        };
        f141341x = new ValueValidator() { // from class: com.yandex.div2.cb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivScaleTransitionTemplate.m127713v(((Long) obj).longValue());
            }
        };
        f141342y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$DURATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivScaleTransitionTemplate.f141333p, env.getLogger(), env, DivScaleTransitionTemplate.f141325h, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivScaleTransitionTemplate.f141325h : expressionM123354L;
            }
        };
        f141343z = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAnimationInterpolator>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$INTERPOLATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAnimationInterpolator.INSTANCE.m124827a(), env.getLogger(), env, DivScaleTransitionTemplate.f141326i, DivScaleTransitionTemplate.f141331n);
                return expressionM123356N == null ? DivScaleTransitionTemplate.f141326i : expressionM123356N;
            }
        };
        f141318A = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$PIVOT_X_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivScaleTransitionTemplate.f141335r, env.getLogger(), env, DivScaleTransitionTemplate.f141327j, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivScaleTransitionTemplate.f141327j : expressionM123354L;
            }
        };
        f141319B = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$PIVOT_Y_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivScaleTransitionTemplate.f141337t, env.getLogger(), env, DivScaleTransitionTemplate.f141328k, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivScaleTransitionTemplate.f141328k : expressionM123354L;
            }
        };
        f141320C = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivScaleTransitionTemplate.f141339v, env.getLogger(), env, DivScaleTransitionTemplate.f141329l, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivScaleTransitionTemplate.f141329l : expressionM123354L;
            }
        };
        f141321D = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$START_DELAY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivScaleTransitionTemplate.f141341x, env.getLogger(), env, DivScaleTransitionTemplate.f141330m, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivScaleTransitionTemplate.f141330m : expressionM123354L;
            }
        };
        f141322E = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$TYPE_READER$1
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
        f141323F = new Function2<ParsingEnvironment, JSONObject, DivScaleTransitionTemplate>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivScaleTransitionTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivScaleTransitionTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivScaleTransitionTemplate(ParsingEnvironment env, DivScaleTransitionTemplate divScaleTransitionTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divScaleTransitionTemplate != null ? divScaleTransitionTemplate.duration : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f141332o;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, IronSourceConstants.EVENTS_DURATION, z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.duration = fieldM123438v;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "interpolator", z2, divScaleTransitionTemplate != null ? divScaleTransitionTemplate.interpolator : null, DivAnimationInterpolator.INSTANCE.m124827a(), logger, env, f141331n);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…TYPE_HELPER_INTERPOLATOR)");
        this.interpolator = fieldM123439w;
        Field field2 = divScaleTransitionTemplate != null ? divScaleTransitionTemplate.pivotX : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator2 = f141334q;
        TypeHelper typeHelper2 = TypeHelpersKt.f135654d;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "pivot_x", z2, field2, function1M123465c, valueValidator2, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.pivotX = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "pivot_y", z2, divScaleTransitionTemplate != null ? divScaleTransitionTemplate.pivotY : null, ParsingConvertersKt.m123465c(), f141336s, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.pivotY = fieldM123438v3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "scale", z2, divScaleTransitionTemplate != null ? divScaleTransitionTemplate.scale : null, ParsingConvertersKt.m123465c(), f141338u, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.scale = fieldM123438v4;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "start_delay", z2, divScaleTransitionTemplate != null ? divScaleTransitionTemplate.startDelay : null, ParsingConvertersKt.m123466d(), f141340w, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.startDelay = fieldM123438v5;
    }

    public /* synthetic */ DivScaleTransitionTemplate(ParsingEnvironment parsingEnvironment, DivScaleTransitionTemplate divScaleTransitionTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divScaleTransitionTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m127704l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m127705m(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m127706n(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m127707o(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m127708p(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m127709q(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m127710r(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m127711s(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m127712t(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m127713v(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public DivScaleTransition mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.duration, env, IronSourceConstants.EVENTS_DURATION, rawData, f141342y);
        if (expression == null) {
            expression = f141325h;
        }
        Expression expression2 = expression;
        Expression expression3 = (Expression) FieldKt.m123515e(this.interpolator, env, "interpolator", rawData, f141343z);
        if (expression3 == null) {
            expression3 = f141326i;
        }
        Expression expression4 = expression3;
        Expression expression5 = (Expression) FieldKt.m123515e(this.pivotX, env, "pivot_x", rawData, f141318A);
        if (expression5 == null) {
            expression5 = f141327j;
        }
        Expression expression6 = expression5;
        Expression expression7 = (Expression) FieldKt.m123515e(this.pivotY, env, "pivot_y", rawData, f141319B);
        if (expression7 == null) {
            expression7 = f141328k;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.scale, env, "scale", rawData, f141320C);
        if (expression9 == null) {
            expression9 = f141329l;
        }
        Expression expression10 = expression9;
        Expression expression11 = (Expression) FieldKt.m123515e(this.startDelay, env, "start_delay", rawData, f141321D);
        if (expression11 == null) {
            expression11 = f141330m;
        }
        return new DivScaleTransition(expression2, expression4, expression6, expression8, expression10, expression11);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, IronSourceConstants.EVENTS_DURATION, this.duration);
        JsonTemplateParserKt.m123448f(jSONObject, "interpolator", this.interpolator, new Function1<DivAnimationInterpolator, String>() { // from class: com.yandex.div2.DivScaleTransitionTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAnimationInterpolator v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAnimationInterpolator.INSTANCE.m124828b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "pivot_x", this.pivotX);
        JsonTemplateParserKt.m123447e(jSONObject, "pivot_y", this.pivotY);
        JsonTemplateParserKt.m123447e(jSONObject, "scale", this.scale);
        JsonTemplateParserKt.m123447e(jSONObject, "start_delay", this.startDelay);
        JsonParserKt.m123401h(jSONObject, "type", "scale", null, 4, null);
        return jSONObject;
    }
}

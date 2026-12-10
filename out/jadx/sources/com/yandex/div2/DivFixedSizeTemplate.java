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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001cB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivFixedSizeTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivFixedSizeTemplate;ZLorg/json/JSONObject;)V", "rawData", "j", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivFixedSize;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivSizeUnit;", "a", "Lcom/yandex/div/internal/template/Field;", "unit", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "value", "c", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivFixedSizeTemplate implements JSONSerializable, JsonTemplate<DivFixedSize> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Expression f138582d = Expression.INSTANCE.m124188a(DivSizeUnit.DP);

    /* JADX INFO: renamed from: e */
    private static final TypeHelper f138583e = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivFixedSizeTemplate$Companion$TYPE_HELPER_UNIT$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object it) {
            Intrinsics.m151744j(it, "it");
            return Boolean.valueOf(it instanceof DivSizeUnit);
        }
    });

    /* JADX INFO: renamed from: f */
    private static final ValueValidator f138584f = new ValueValidator() { // from class: com.yandex.div2.a4
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivFixedSizeTemplate.m125861d(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: g */
    private static final ValueValidator f138585g = new ValueValidator() { // from class: com.yandex.div2.b4
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivFixedSizeTemplate.m125862e(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: h */
    private static final Function3 f138586h = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivFixedSizeTemplate$Companion$TYPE_READER$1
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

    /* JADX INFO: renamed from: i */
    private static final Function3 f138587i = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivFixedSizeTemplate$Companion$UNIT_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivFixedSizeTemplate.f138582d, DivFixedSizeTemplate.f138583e);
            return expressionM123356N == null ? DivFixedSizeTemplate.f138582d : expressionM123356N;
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Function3 f138588j = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivFixedSizeTemplate$Companion$VALUE_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123384v = JsonParser.m123384v(json, key, ParsingConvertersKt.m123466d(), DivFixedSizeTemplate.f138585g, env.getLogger(), env, TypeHelpersKt.f135652b);
            Intrinsics.m151743i(expressionM123384v, "readExpression(json, key…er, env, TYPE_HELPER_INT)");
            return expressionM123384v;
        }
    };

    /* JADX INFO: renamed from: k */
    private static final Function2 f138589k = new Function2<ParsingEnvironment, JSONObject, DivFixedSizeTemplate>() { // from class: com.yandex.div2.DivFixedSizeTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivFixedSizeTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivFixedSizeTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field unit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field value;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div2/DivFixedSizeTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivFixedSizeTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivSizeUnit;", "TYPE_HELPER_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div/json/expressions/Expression;", "UNIT_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "VALUE_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "VALUE_VALIDATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m125868a() {
            return DivFixedSizeTemplate.f138589k;
        }
    }

    public DivFixedSizeTemplate(ParsingEnvironment env, DivFixedSizeTemplate divFixedSizeTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "unit", z2, divFixedSizeTemplate != null ? divFixedSizeTemplate.unit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f138583e);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…r, env, TYPE_HELPER_UNIT)");
        this.unit = fieldM123439w;
        Field fieldM123427k = JsonTemplateParser.m123427k(json, "value", z2, divFixedSizeTemplate != null ? divFixedSizeTemplate.value : null, ParsingConvertersKt.m123466d(), f138584f, logger, env, TypeHelpersKt.f135652b);
        Intrinsics.m151743i(fieldM123427k, "readFieldWithExpression(…er, env, TYPE_HELPER_INT)");
        this.value = fieldM123427k;
    }

    public /* synthetic */ DivFixedSizeTemplate(ParsingEnvironment parsingEnvironment, DivFixedSizeTemplate divFixedSizeTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divFixedSizeTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m125861d(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m125862e(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public DivFixedSize mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.unit, env, "unit", rawData, f138587i);
        if (expression == null) {
            expression = f138582d;
        }
        return new DivFixedSize(expression, (Expression) FieldKt.m123512b(this.value, env, "value", rawData, f138588j));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123401h(jSONObject, "type", "fixed", null, 4, null);
        JsonTemplateParserKt.m123448f(jSONObject, "unit", this.unit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivFixedSizeTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "value", this.value);
        return jSONObject;
    }
}

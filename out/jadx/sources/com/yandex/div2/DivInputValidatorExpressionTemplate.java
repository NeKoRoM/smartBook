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
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001d2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001eB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivInputValidatorExpressionTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivInputValidatorExpression;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivInputValidatorExpressionTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivInputValidatorExpression;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "a", "Lcom/yandex/div/internal/template/Field;", "allowEmpty", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "condition", "", "labelId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "variable", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivInputValidatorExpressionTemplate implements JSONSerializable, JsonTemplate<DivInputValidatorExpression> {

    /* JADX INFO: renamed from: f */
    private static final Expression f140458f = Expression.INSTANCE.m124188a(Boolean.FALSE);

    /* JADX INFO: renamed from: g */
    private static final Function3 f140459g = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$ALLOW_EMPTY_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivInputValidatorExpressionTemplate.f140458f, TypeHelpersKt.f135651a);
            return expressionM123356N == null ? DivInputValidatorExpressionTemplate.f140458f : expressionM123356N;
        }
    };

    /* JADX INFO: renamed from: h */
    private static final Function3 f140460h = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$CONDITION_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123385w = JsonParser.m123385w(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, TypeHelpersKt.f135651a);
            Intrinsics.m151743i(expressionM123385w, "readExpression(json, key…env, TYPE_HELPER_BOOLEAN)");
            return expressionM123385w;
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Function3 f140461i = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$LABEL_ID_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123383u = JsonParser.m123383u(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(expressionM123383u, "readExpression(json, key… env, TYPE_HELPER_STRING)");
            return expressionM123383u;
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Function3 f140462j = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$TYPE_READER$1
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

    /* JADX INFO: renamed from: k */
    private static final Function3 f140463k = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$VARIABLE_READER$1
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

    /* JADX INFO: renamed from: l */
    private static final Function2 f140464l = new Function2<ParsingEnvironment, JSONObject, DivInputValidatorExpressionTemplate>() { // from class: com.yandex.div2.DivInputValidatorExpressionTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivInputValidatorExpressionTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivInputValidatorExpressionTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field allowEmpty;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field condition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field labelId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field variable;

    public DivInputValidatorExpressionTemplate(ParsingEnvironment env, DivInputValidatorExpressionTemplate divInputValidatorExpressionTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divInputValidatorExpressionTemplate != null ? divInputValidatorExpressionTemplate.allowEmpty : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper = TypeHelpersKt.f135651a;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "allow_empty", z2, field, function1M123463a, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.allowEmpty = fieldM123439w;
        Field fieldM123428l = JsonTemplateParser.m123428l(json, "condition", z2, divInputValidatorExpressionTemplate != null ? divInputValidatorExpressionTemplate.condition : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…env, TYPE_HELPER_BOOLEAN)");
        this.condition = fieldM123428l;
        Field fieldM123426j = JsonTemplateParser.m123426j(json, "label_id", z2, divInputValidatorExpressionTemplate != null ? divInputValidatorExpressionTemplate.labelId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
        this.labelId = fieldM123426j;
        Field fieldM123420d = JsonTemplateParser.m123420d(json, "variable", z2, divInputValidatorExpressionTemplate != null ? divInputValidatorExpressionTemplate.variable : null, logger, env);
        Intrinsics.m151743i(fieldM123420d, "readField(json, \"variabl…t?.variable, logger, env)");
        this.variable = fieldM123420d;
    }

    public /* synthetic */ DivInputValidatorExpressionTemplate(ParsingEnvironment parsingEnvironment, DivInputValidatorExpressionTemplate divInputValidatorExpressionTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divInputValidatorExpressionTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public DivInputValidatorExpression mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.allowEmpty, env, "allow_empty", rawData, f140459g);
        if (expression == null) {
            expression = f140458f;
        }
        return new DivInputValidatorExpression(expression, (Expression) FieldKt.m123512b(this.condition, env, "condition", rawData, f140460h), (Expression) FieldKt.m123512b(this.labelId, env, "label_id", rawData, f140461i), (String) FieldKt.m123512b(this.variable, env, "variable", rawData, f140463k));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "allow_empty", this.allowEmpty);
        JsonTemplateParserKt.m123447e(jSONObject, "condition", this.condition);
        JsonTemplateParserKt.m123447e(jSONObject, "label_id", this.labelId);
        JsonParserKt.m123401h(jSONObject, "type", "expression", null, 4, null);
        JsonTemplateParserKt.m123446d(jSONObject, "variable", this.variable, null, 4, null);
        return jSONObject;
    }
}

package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001d2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001eB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivActionArrayInsertValueTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivActionArrayInsertValue;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivActionArrayInsertValueTemplate;ZLorg/json/JSONObject;)V", "rawData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivActionArrayInsertValue;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "index", "Lcom/yandex/div2/DivTypedValueTemplate;", "value", "", "c", "variableName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivActionArrayInsertValueTemplate implements JSONSerializable, JsonTemplate<DivActionArrayInsertValue> {

    /* JADX INFO: renamed from: e */
    private static final Function3 f137006e = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivActionArrayInsertValueTemplate$Companion$INDEX_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return JsonParser.m123355M(json, key, ParsingConvertersKt.m123466d(), env.getLogger(), env, TypeHelpersKt.f135652b);
        }
    };

    /* JADX INFO: renamed from: f */
    private static final Function3 f137007f = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivActionArrayInsertValueTemplate$Companion$TYPE_READER$1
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

    /* JADX INFO: renamed from: g */
    private static final Function3 f137008g = new Function3<String, JSONObject, ParsingEnvironment, DivTypedValue>() { // from class: com.yandex.div2.DivActionArrayInsertValueTemplate$Companion$VALUE_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivTypedValue invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Object objM123381s = JsonParser.m123381s(json, key, DivTypedValue.INSTANCE.m129441b(), env.getLogger(), env);
            Intrinsics.m151743i(objM123381s, "read(json, key, DivTyped…CREATOR, env.logger, env)");
            return (DivTypedValue) objM123381s;
        }
    };

    /* JADX INFO: renamed from: h */
    private static final Function3 f137009h = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivActionArrayInsertValueTemplate$Companion$VARIABLE_NAME_READER$1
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

    /* JADX INFO: renamed from: i */
    private static final Function2 f137010i = new Function2<ParsingEnvironment, JSONObject, DivActionArrayInsertValueTemplate>() { // from class: com.yandex.div2.DivActionArrayInsertValueTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivActionArrayInsertValueTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivActionArrayInsertValueTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field variableName;

    public DivActionArrayInsertValueTemplate(ParsingEnvironment env, DivActionArrayInsertValueTemplate divActionArrayInsertValueTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "index", z2, divActionArrayInsertValueTemplate != null ? divActionArrayInsertValueTemplate.index : null, ParsingConvertersKt.m123466d(), logger, env, TypeHelpersKt.f135652b);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.index = fieldM123439w;
        Field fieldM123424h = JsonTemplateParser.m123424h(json, "value", z2, divActionArrayInsertValueTemplate != null ? divActionArrayInsertValueTemplate.value : null, DivTypedValueTemplate.INSTANCE.m129456a(), logger, env);
        Intrinsics.m151743i(fieldM123424h, "readField(json, \"value\",…ate.CREATOR, logger, env)");
        this.value = fieldM123424h;
        Field fieldM123426j = JsonTemplateParser.m123426j(json, "variable_name", z2, divActionArrayInsertValueTemplate != null ? divActionArrayInsertValueTemplate.variableName : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
        this.variableName = fieldM123426j;
    }

    public /* synthetic */ DivActionArrayInsertValueTemplate(ParsingEnvironment parsingEnvironment, DivActionArrayInsertValueTemplate divActionArrayInsertValueTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divActionArrayInsertValueTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DivActionArrayInsertValue mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        return new DivActionArrayInsertValue((Expression) FieldKt.m123515e(this.index, env, "index", rawData, f137006e), (DivTypedValue) FieldKt.m123521k(this.value, env, "value", rawData, f137008g), (Expression) FieldKt.m123512b(this.variableName, env, "variable_name", rawData, f137009h));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "index", this.index);
        JsonParserKt.m123401h(jSONObject, "type", "array_insert_value", null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "value", this.value);
        JsonTemplateParserKt.m123447e(jSONObject, "variable_name", this.variableName);
        return jSONObject;
    }
}

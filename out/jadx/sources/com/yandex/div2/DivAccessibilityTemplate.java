package com.yandex.div2;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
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
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001$B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0016¨\u0006%"}, m150671d2 = {"Lcom/yandex/div2/DivAccessibilityTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivAccessibility;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivAccessibilityTemplate;ZLorg/json/JSONObject;)V", "rawData", "g", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivAccessibility;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "description", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "hint", "Lcom/yandex/div2/DivAccessibility$Mode;", "c", C14170v8.a.f104004s, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "muteAfterAction", "e", "stateDescription", "Lcom/yandex/div2/DivAccessibility$Type;", "f", "type", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivAccessibilityTemplate implements JSONSerializable, JsonTemplate<DivAccessibility> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final Expression f136939h;

    /* JADX INFO: renamed from: i */
    private static final Expression f136940i;

    /* JADX INFO: renamed from: j */
    private static final DivAccessibility.Type f136941j;

    /* JADX INFO: renamed from: k */
    private static final TypeHelper f136942k;

    /* JADX INFO: renamed from: l */
    private static final Function3 f136943l;

    /* JADX INFO: renamed from: m */
    private static final Function3 f136944m;

    /* JADX INFO: renamed from: n */
    private static final Function3 f136945n;

    /* JADX INFO: renamed from: o */
    private static final Function3 f136946o;

    /* JADX INFO: renamed from: p */
    private static final Function3 f136947p;

    /* JADX INFO: renamed from: q */
    private static final Function3 f136948q;

    /* JADX INFO: renamed from: r */
    private static final Function2 f136949r;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field description;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field hint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field mode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field muteAfterAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field stateDescription;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field type;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivAccessibilityTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAccessibility$Mode;", "MODE_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "", "MUTE_AFTER_ACTION_DEFAULT_VALUE", "Lcom/yandex/div2/DivAccessibility$Type;", "TYPE_DEFAULT_VALUE", "Lcom/yandex/div2/DivAccessibility$Type;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_MODE", "Lcom/yandex/div/internal/parser/TypeHelper;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m124632a() {
            return DivAccessibilityTemplate.f136949r;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f136939h = companion.m124188a(DivAccessibility.Mode.DEFAULT);
        f136940i = companion.m124188a(Boolean.FALSE);
        f136941j = DivAccessibility.Type.AUTO;
        f136942k = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivAccessibility.Mode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$TYPE_HELPER_MODE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAccessibility.Mode);
            }
        });
        f136943l = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$DESCRIPTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f136944m = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$HINT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f136945n = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAccessibility.Mode>>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$MODE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAccessibility.Mode.INSTANCE.m124615a(), env.getLogger(), env, DivAccessibilityTemplate.f136939h, DivAccessibilityTemplate.f136942k);
                return expressionM123356N == null ? DivAccessibilityTemplate.f136939h : expressionM123356N;
            }
        };
        f136946o = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$MUTE_AFTER_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivAccessibilityTemplate.f136940i, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivAccessibilityTemplate.f136940i : expressionM123356N;
            }
        };
        f136947p = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$STATE_DESCRIPTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f136948q = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility.Type>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$TYPE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility.Type invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivAccessibility.Type type = (DivAccessibility.Type) JsonParser.m123349G(json, key, DivAccessibility.Type.INSTANCE.m124621a(), env.getLogger(), env);
                return type == null ? DivAccessibilityTemplate.f136941j : type;
            }
        };
        f136949r = new Function2<ParsingEnvironment, JSONObject, DivAccessibilityTemplate>() { // from class: com.yandex.div2.DivAccessibilityTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibilityTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivAccessibilityTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivAccessibilityTemplate(ParsingEnvironment env, DivAccessibilityTemplate divAccessibilityTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divAccessibilityTemplate != null ? divAccessibilityTemplate.description : null;
        TypeHelper typeHelper = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "description", z2, field, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.description = fieldM123437u;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "hint", z2, divAccessibilityTemplate != null ? divAccessibilityTemplate.hint : null, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.hint = fieldM123437u2;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, C14170v8.a.f104004s, z2, divAccessibilityTemplate != null ? divAccessibilityTemplate.mode : null, DivAccessibility.Mode.INSTANCE.m124615a(), logger, env, f136942k);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…r, env, TYPE_HELPER_MODE)");
        this.mode = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "mute_after_action", z2, divAccessibilityTemplate != null ? divAccessibilityTemplate.muteAfterAction : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.muteAfterAction = fieldM123439w2;
        Field fieldM123437u3 = JsonTemplateParser.m123437u(json, "state_description", z2, divAccessibilityTemplate != null ? divAccessibilityTemplate.stateDescription : null, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123437u3, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.stateDescription = fieldM123437u3;
        Field fieldM123433q = JsonTemplateParser.m123433q(json, "type", z2, divAccessibilityTemplate != null ? divAccessibilityTemplate.type : null, DivAccessibility.Type.INSTANCE.m124621a(), logger, env);
        Intrinsics.m151743i(fieldM123433q, "readOptionalField(json, …FROM_STRING, logger, env)");
        this.type = fieldM123433q;
    }

    public /* synthetic */ DivAccessibilityTemplate(ParsingEnvironment parsingEnvironment, DivAccessibilityTemplate divAccessibilityTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divAccessibilityTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public DivAccessibility mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.description, env, "description", rawData, f136943l);
        Expression expression2 = (Expression) FieldKt.m123515e(this.hint, env, "hint", rawData, f136944m);
        Expression expression3 = (Expression) FieldKt.m123515e(this.mode, env, C14170v8.a.f104004s, rawData, f136945n);
        if (expression3 == null) {
            expression3 = f136939h;
        }
        Expression expression4 = expression3;
        Expression expression5 = (Expression) FieldKt.m123515e(this.muteAfterAction, env, "mute_after_action", rawData, f136946o);
        if (expression5 == null) {
            expression5 = f136940i;
        }
        Expression expression6 = expression5;
        Expression expression7 = (Expression) FieldKt.m123515e(this.stateDescription, env, "state_description", rawData, f136947p);
        DivAccessibility.Type type = (DivAccessibility.Type) FieldKt.m123515e(this.type, env, "type", rawData, f136948q);
        if (type == null) {
            type = f136941j;
        }
        return new DivAccessibility(expression, expression2, expression4, expression6, expression7, type);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "description", this.description);
        JsonTemplateParserKt.m123447e(jSONObject, "hint", this.hint);
        JsonTemplateParserKt.m123448f(jSONObject, C14170v8.a.f104004s, this.mode, new Function1<DivAccessibility.Mode, String>() { // from class: com.yandex.div2.DivAccessibilityTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAccessibility.Mode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAccessibility.Mode.INSTANCE.m124616b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "mute_after_action", this.muteAfterAction);
        JsonTemplateParserKt.m123447e(jSONObject, "state_description", this.stateDescription);
        JsonTemplateParserKt.m123445c(jSONObject, "type", this.type, new Function1<DivAccessibility.Type, Object>() { // from class: com.yandex.div2.DivAccessibilityTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivAccessibility.Type v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAccessibility.Type.INSTANCE.m124622b(v2);
            }
        });
        return jSONObject;
    }
}

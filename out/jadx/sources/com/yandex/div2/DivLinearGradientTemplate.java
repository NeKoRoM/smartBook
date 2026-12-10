package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001c2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001dB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div2/DivLinearGradientTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivLinearGradient;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivLinearGradientTemplate;ZLorg/json/JSONObject;)V", "rawData", "m", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivLinearGradient;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "angle", "Lcom/yandex/div/json/expressions/ExpressionList;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "colors", "c", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivLinearGradientTemplate implements JSONSerializable, JsonTemplate<DivLinearGradient> {

    /* JADX INFO: renamed from: d */
    private static final Expression f140539d = Expression.INSTANCE.m124188a(0L);

    /* JADX INFO: renamed from: e */
    private static final ValueValidator f140540e = new ValueValidator() { // from class: com.yandex.div2.l8
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivLinearGradientTemplate.m127095f(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: f */
    private static final ValueValidator f140541f = new ValueValidator() { // from class: com.yandex.div2.m8
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivLinearGradientTemplate.m127096g(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: g */
    private static final ListValidator f140542g = new ListValidator() { // from class: com.yandex.div2.n8
        @Override // com.yandex.div.internal.parser.ListValidator
        public final boolean isValid(List list) {
            return DivLinearGradientTemplate.m127098i(list);
        }
    };

    /* JADX INFO: renamed from: h */
    private static final ListValidator f140543h = new ListValidator() { // from class: com.yandex.div2.o8
        @Override // com.yandex.div.internal.parser.ListValidator
        public final boolean isValid(List list) {
            return DivLinearGradientTemplate.m127097h(list);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Function3 f140544i = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivLinearGradientTemplate$Companion$ANGLE_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivLinearGradientTemplate.f140541f, env.getLogger(), env, DivLinearGradientTemplate.f140539d, TypeHelpersKt.f135652b);
            return expressionM123354L == null ? DivLinearGradientTemplate.f140539d : expressionM123354L;
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Function3 f140545j = new Function3<String, JSONObject, ParsingEnvironment, ExpressionList<Integer>>() { // from class: com.yandex.div2.DivLinearGradientTemplate$Companion$COLORS_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExpressionList invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            ExpressionList expressionListM123388z = JsonParser.m123388z(json, key, ParsingConvertersKt.m123467e(), DivLinearGradientTemplate.f140542g, env.getLogger(), env, TypeHelpersKt.f135656f);
            Intrinsics.m151743i(expressionListM123388z, "readExpressionList(json,…, env, TYPE_HELPER_COLOR)");
            return expressionListM123388z;
        }
    };

    /* JADX INFO: renamed from: k */
    private static final Function3 f140546k = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivLinearGradientTemplate$Companion$TYPE_READER$1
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
    private static final Function2 f140547l = new Function2<ParsingEnvironment, JSONObject, DivLinearGradientTemplate>() { // from class: com.yandex.div2.DivLinearGradientTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivLinearGradientTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivLinearGradientTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field angle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field colors;

    public DivLinearGradientTemplate(ParsingEnvironment env, DivLinearGradientTemplate divLinearGradientTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "angle", z2, divLinearGradientTemplate != null ? divLinearGradientTemplate.angle : null, ParsingConvertersKt.m123466d(), f140540e, logger, env, TypeHelpersKt.f135652b);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.angle = fieldM123438v;
        Field fieldM123419c = JsonTemplateParser.m123419c(json, "colors", z2, divLinearGradientTemplate != null ? divLinearGradientTemplate.colors : null, ParsingConvertersKt.m123467e(), f140543h, logger, env, TypeHelpersKt.f135656f);
        Intrinsics.m151743i(fieldM123419c, "readExpressionListField(…, env, TYPE_HELPER_COLOR)");
        this.colors = fieldM123419c;
    }

    public /* synthetic */ DivLinearGradientTemplate(ParsingEnvironment parsingEnvironment, DivLinearGradientTemplate divLinearGradientTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divLinearGradientTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m127095f(long j3) {
        return j3 >= 0 && j3 <= 360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m127096g(long j3) {
        return j3 >= 0 && j3 <= 360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m127097h(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m127098i(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 2;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public DivLinearGradient mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.angle, env, "angle", rawData, f140544i);
        if (expression == null) {
            expression = f140539d;
        }
        return new DivLinearGradient(expression, FieldKt.m123514d(this.colors, env, "colors", rawData, f140545j));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "angle", this.angle);
        JsonTemplateParserKt.m123444b(jSONObject, "colors", this.colors, ParsingConvertersKt.m123464b());
        JsonParserKt.m123401h(jSONObject, "type", "gradient", null, 4, null);
        return jSONObject;
    }
}

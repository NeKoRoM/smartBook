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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000  2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001!B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015¨\u0006\""}, m150671d2 = {"Lcom/yandex/div2/DivRadialGradientTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivRadialGradient;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivRadialGradientTemplate;ZLorg/json/JSONObject;)V", "rawData", "j", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivRadialGradient;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivRadialGradientCenterTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "centerX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "centerY", "Lcom/yandex/div/json/expressions/ExpressionList;", "", "c", "colors", "Lcom/yandex/div2/DivRadialGradientRadiusTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "radius", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivRadialGradientTemplate implements JSONSerializable, JsonTemplate<DivRadialGradient> {

    /* JADX INFO: renamed from: f */
    private static final DivRadialGradientCenter.Relative f141238f;

    /* JADX INFO: renamed from: g */
    private static final DivRadialGradientCenter.Relative f141239g;

    /* JADX INFO: renamed from: h */
    private static final DivRadialGradientRadius.Relative f141240h;

    /* JADX INFO: renamed from: i */
    private static final ListValidator f141241i;

    /* JADX INFO: renamed from: j */
    private static final ListValidator f141242j;

    /* JADX INFO: renamed from: k */
    private static final Function3 f141243k;

    /* JADX INFO: renamed from: l */
    private static final Function3 f141244l;

    /* JADX INFO: renamed from: m */
    private static final Function3 f141245m;

    /* JADX INFO: renamed from: n */
    private static final Function3 f141246n;

    /* JADX INFO: renamed from: o */
    private static final Function3 f141247o;

    /* JADX INFO: renamed from: p */
    private static final Function2 f141248p;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field centerX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field centerY;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field colors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field radius;

    static {
        Expression.Companion companion = Expression.INSTANCE;
        Double dValueOf = Double.valueOf(0.5d);
        f141238f = new DivRadialGradientCenter.Relative(new DivRadialGradientRelativeCenter(companion.m124188a(dValueOf)));
        f141239g = new DivRadialGradientCenter.Relative(new DivRadialGradientRelativeCenter(companion.m124188a(dValueOf)));
        f141240h = new DivRadialGradientRadius.Relative(new DivRadialGradientRelativeRadius(companion.m124188a(DivRadialGradientRelativeRadius.Value.FARTHEST_CORNER)));
        f141241i = new ListValidator() { // from class: com.yandex.div2.ma
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivRadialGradientTemplate.m127625e(list);
            }
        };
        f141242j = new ListValidator() { // from class: com.yandex.div2.na
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivRadialGradientTemplate.m127624d(list);
            }
        };
        f141243k = new Function3<String, JSONObject, ParsingEnvironment, DivRadialGradientCenter>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$CENTER_X_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRadialGradientCenter invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivRadialGradientCenter divRadialGradientCenter = (DivRadialGradientCenter) JsonParser.m123345C(json, key, DivRadialGradientCenter.INSTANCE.m127553b(), env.getLogger(), env);
                return divRadialGradientCenter == null ? DivRadialGradientTemplate.f141238f : divRadialGradientCenter;
            }
        };
        f141244l = new Function3<String, JSONObject, ParsingEnvironment, DivRadialGradientCenter>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$CENTER_Y_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRadialGradientCenter invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivRadialGradientCenter divRadialGradientCenter = (DivRadialGradientCenter) JsonParser.m123345C(json, key, DivRadialGradientCenter.INSTANCE.m127553b(), env.getLogger(), env);
                return divRadialGradientCenter == null ? DivRadialGradientTemplate.f141239g : divRadialGradientCenter;
            }
        };
        f141245m = new Function3<String, JSONObject, ParsingEnvironment, ExpressionList<Integer>>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$COLORS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ExpressionList invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                ExpressionList expressionListM123388z = JsonParser.m123388z(json, key, ParsingConvertersKt.m123467e(), DivRadialGradientTemplate.f141241i, env.getLogger(), env, TypeHelpersKt.f135656f);
                Intrinsics.m151743i(expressionListM123388z, "readExpressionList(json,…, env, TYPE_HELPER_COLOR)");
                return expressionListM123388z;
            }
        };
        f141246n = new Function3<String, JSONObject, ParsingEnvironment, DivRadialGradientRadius>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$RADIUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRadialGradientRadius invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivRadialGradientRadius divRadialGradientRadius = (DivRadialGradientRadius) JsonParser.m123345C(json, key, DivRadialGradientRadius.INSTANCE.m127584b(), env.getLogger(), env);
                return divRadialGradientRadius == null ? DivRadialGradientTemplate.f141240h : divRadialGradientRadius;
            }
        };
        f141247o = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$TYPE_READER$1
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
        f141248p = new Function2<ParsingEnvironment, JSONObject, DivRadialGradientTemplate>() { // from class: com.yandex.div2.DivRadialGradientTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRadialGradientTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivRadialGradientTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivRadialGradientTemplate(ParsingEnvironment env, DivRadialGradientTemplate divRadialGradientTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divRadialGradientTemplate != null ? divRadialGradientTemplate.centerX : null;
        DivRadialGradientCenterTemplate.Companion companion = DivRadialGradientCenterTemplate.INSTANCE;
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "center_x", z2, field, companion.m127562a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.centerX = fieldM123435s;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "center_y", z2, divRadialGradientTemplate != null ? divRadialGradientTemplate.centerY : null, companion.m127562a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.centerY = fieldM123435s2;
        Field fieldM123419c = JsonTemplateParser.m123419c(json, "colors", z2, divRadialGradientTemplate != null ? divRadialGradientTemplate.colors : null, ParsingConvertersKt.m123467e(), f141242j, logger, env, TypeHelpersKt.f135656f);
        Intrinsics.m151743i(fieldM123419c, "readExpressionListField(…, env, TYPE_HELPER_COLOR)");
        this.colors = fieldM123419c;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "radius", z2, divRadialGradientTemplate != null ? divRadialGradientTemplate.radius : null, DivRadialGradientRadiusTemplate.INSTANCE.m127593a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.radius = fieldM123435s3;
    }

    public /* synthetic */ DivRadialGradientTemplate(ParsingEnvironment parsingEnvironment, DivRadialGradientTemplate divRadialGradientTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divRadialGradientTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m127624d(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m127625e(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 2;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public DivRadialGradient mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivRadialGradientCenter divRadialGradientCenter = (DivRadialGradientCenter) FieldKt.m123518h(this.centerX, env, "center_x", rawData, f141243k);
        if (divRadialGradientCenter == null) {
            divRadialGradientCenter = f141238f;
        }
        DivRadialGradientCenter divRadialGradientCenter2 = (DivRadialGradientCenter) FieldKt.m123518h(this.centerY, env, "center_y", rawData, f141244l);
        if (divRadialGradientCenter2 == null) {
            divRadialGradientCenter2 = f141239g;
        }
        ExpressionList expressionListM123514d = FieldKt.m123514d(this.colors, env, "colors", rawData, f141245m);
        DivRadialGradientRadius divRadialGradientRadius = (DivRadialGradientRadius) FieldKt.m123518h(this.radius, env, "radius", rawData, f141246n);
        if (divRadialGradientRadius == null) {
            divRadialGradientRadius = f141240h;
        }
        return new DivRadialGradient(divRadialGradientCenter, divRadialGradientCenter2, expressionListM123514d, divRadialGradientRadius);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "center_x", this.centerX);
        JsonTemplateParserKt.m123451i(jSONObject, "center_y", this.centerY);
        JsonTemplateParserKt.m123444b(jSONObject, "colors", this.colors, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123451i(jSONObject, "radius", this.radius);
        JsonParserKt.m123401h(jSONObject, "type", "radial_gradient", null, 4, null);
        return jSONObject;
    }
}

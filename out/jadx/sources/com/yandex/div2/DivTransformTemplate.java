package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001d2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001eB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivTransformTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTransform;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTransformTemplate;ZLorg/json/JSONObject;)V", "rawData", "e", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTransform;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivPivotTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "pivotX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "pivotY", "Lcom/yandex/div/json/expressions/Expression;", "", "c", "rotation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivTransformTemplate implements JSONSerializable, JsonTemplate<DivTransform> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final DivPivot.Percentage f143802e;

    /* JADX INFO: renamed from: f */
    private static final DivPivot.Percentage f143803f;

    /* JADX INFO: renamed from: g */
    private static final Function3 f143804g;

    /* JADX INFO: renamed from: h */
    private static final Function3 f143805h;

    /* JADX INFO: renamed from: i */
    private static final Function3 f143806i;

    /* JADX INFO: renamed from: j */
    private static final Function2 f143807j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field pivotX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field pivotY;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field rotation;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivTransformTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTransformTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivPivot$Percentage;", "PIVOT_X_DEFAULT_VALUE", "Lcom/yandex/div2/DivPivot$Percentage;", "PIVOT_Y_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m129386a() {
            return DivTransformTemplate.f143807j;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        Double dValueOf = Double.valueOf(50.0d);
        f143802e = new DivPivot.Percentage(new DivPivotPercentage(companion.m124188a(dValueOf)));
        f143803f = new DivPivot.Percentage(new DivPivotPercentage(companion.m124188a(dValueOf)));
        f143804g = new Function3<String, JSONObject, ParsingEnvironment, DivPivot>() { // from class: com.yandex.div2.DivTransformTemplate$Companion$PIVOT_X_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPivot invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivPivot divPivot = (DivPivot) JsonParser.m123345C(json, key, DivPivot.INSTANCE.m127498b(), env.getLogger(), env);
                return divPivot == null ? DivTransformTemplate.f143802e : divPivot;
            }
        };
        f143805h = new Function3<String, JSONObject, ParsingEnvironment, DivPivot>() { // from class: com.yandex.div2.DivTransformTemplate$Companion$PIVOT_Y_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPivot invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivPivot divPivot = (DivPivot) JsonParser.m123345C(json, key, DivPivot.INSTANCE.m127498b(), env.getLogger(), env);
                return divPivot == null ? DivTransformTemplate.f143803f : divPivot;
            }
        };
        f143806i = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTransformTemplate$Companion$ROTATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, TypeHelpersKt.f135654d);
            }
        };
        f143807j = new Function2<ParsingEnvironment, JSONObject, DivTransformTemplate>() { // from class: com.yandex.div2.DivTransformTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransformTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivTransformTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivTransformTemplate(ParsingEnvironment env, DivTransformTemplate divTransformTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divTransformTemplate != null ? divTransformTemplate.pivotX : null;
        DivPivotTemplate.Companion companion = DivPivotTemplate.INSTANCE;
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "pivot_x", z2, field, companion.m127528a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.pivotX = fieldM123435s;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "pivot_y", z2, divTransformTemplate != null ? divTransformTemplate.pivotY : null, companion.m127528a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.pivotY = fieldM123435s2;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "rotation", z2, divTransformTemplate != null ? divTransformTemplate.rotation : null, ParsingConvertersKt.m123465c(), logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.rotation = fieldM123439w;
    }

    public /* synthetic */ DivTransformTemplate(ParsingEnvironment parsingEnvironment, DivTransformTemplate divTransformTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divTransformTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public DivTransform mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivPivot divPivot = (DivPivot) FieldKt.m123518h(this.pivotX, env, "pivot_x", rawData, f143804g);
        if (divPivot == null) {
            divPivot = f143802e;
        }
        DivPivot divPivot2 = (DivPivot) FieldKt.m123518h(this.pivotY, env, "pivot_y", rawData, f143805h);
        if (divPivot2 == null) {
            divPivot2 = f143803f;
        }
        return new DivTransform(divPivot, divPivot2, (Expression) FieldKt.m123515e(this.rotation, env, "rotation", rawData, f143806i));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "pivot_x", this.pivotX);
        JsonTemplateParserKt.m123451i(jSONObject, "pivot_y", this.pivotY);
        JsonTemplateParserKt.m123447e(jSONObject, "rotation", this.rotation);
        return jSONObject;
    }
}

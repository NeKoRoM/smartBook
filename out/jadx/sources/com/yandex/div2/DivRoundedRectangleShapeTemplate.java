package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\"B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0016¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivRoundedRectangleShapeTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivRoundedRectangleShape;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivRoundedRectangleShapeTemplate;ZLorg/json/JSONObject;)V", "rawData", "f", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivRoundedRectangleShape;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/yandex/div2/DivFixedSizeTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "cornerRadius", "c", "itemHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "itemWidth", "Lcom/yandex/div2/DivStrokeTemplate;", "e", "stroke", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivRoundedRectangleShapeTemplate implements JSONSerializable, JsonTemplate<DivRoundedRectangleShape> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final DivFixedSize f141272g;

    /* JADX INFO: renamed from: h */
    private static final DivFixedSize f141273h;

    /* JADX INFO: renamed from: i */
    private static final DivFixedSize f141274i;

    /* JADX INFO: renamed from: j */
    private static final Function3 f141275j;

    /* JADX INFO: renamed from: k */
    private static final Function3 f141276k;

    /* JADX INFO: renamed from: l */
    private static final Function3 f141277l;

    /* JADX INFO: renamed from: m */
    private static final Function3 f141278m;

    /* JADX INFO: renamed from: n */
    private static final Function3 f141279n;

    /* JADX INFO: renamed from: o */
    private static final Function3 f141280o;

    /* JADX INFO: renamed from: p */
    private static final Function2 f141281p;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field cornerRadius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field itemHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field itemWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field stroke;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/yandex/div2/DivRoundedRectangleShapeTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivRoundedRectangleShapeTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "CORNER_RADIUS_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "ITEM_HEIGHT_DEFAULT_VALUE", "ITEM_WIDTH_DEFAULT_VALUE", "", "TYPE", "Ljava/lang/String;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m127649a() {
            return DivRoundedRectangleShapeTemplate.f141281p;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141272g = new DivFixedSize(null, companion.m124188a(5L), 1, null);
        f141273h = new DivFixedSize(null, companion.m124188a(10L), 1, null);
        f141274i = new DivFixedSize(null, companion.m124188a(10L), 1, null);
        f141275j = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$BACKGROUND_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
            }
        };
        f141276k = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$CORNER_RADIUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                return divFixedSize == null ? DivRoundedRectangleShapeTemplate.f141272g : divFixedSize;
            }
        };
        f141277l = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$ITEM_HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                return divFixedSize == null ? DivRoundedRectangleShapeTemplate.f141273h : divFixedSize;
            }
        };
        f141278m = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$ITEM_WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                return divFixedSize == null ? DivRoundedRectangleShapeTemplate.f141274i : divFixedSize;
            }
        };
        f141279n = new Function3<String, JSONObject, ParsingEnvironment, DivStroke>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$STROKE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivStroke invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivStroke) JsonParser.m123345C(json, key, DivStroke.INSTANCE.m128523b(), env.getLogger(), env);
            }
        };
        f141280o = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$TYPE_READER$1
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
        f141281p = new Function2<ParsingEnvironment, JSONObject, DivRoundedRectangleShapeTemplate>() { // from class: com.yandex.div2.DivRoundedRectangleShapeTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRoundedRectangleShapeTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivRoundedRectangleShapeTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivRoundedRectangleShapeTemplate(ParsingEnvironment env, DivRoundedRectangleShapeTemplate divRoundedRectangleShapeTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "background_color", z2, divRoundedRectangleShapeTemplate != null ? divRoundedRectangleShapeTemplate.backgroundColor : null, ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.backgroundColor = fieldM123439w;
        Field field = divRoundedRectangleShapeTemplate != null ? divRoundedRectangleShapeTemplate.cornerRadius : null;
        DivFixedSizeTemplate.Companion companion = DivFixedSizeTemplate.INSTANCE;
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "corner_radius", z2, field, companion.m125868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.cornerRadius = fieldM123435s;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "item_height", z2, divRoundedRectangleShapeTemplate != null ? divRoundedRectangleShapeTemplate.itemHeight : null, companion.m125868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemHeight = fieldM123435s2;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "item_width", z2, divRoundedRectangleShapeTemplate != null ? divRoundedRectangleShapeTemplate.itemWidth : null, companion.m125868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemWidth = fieldM123435s3;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "stroke", z2, divRoundedRectangleShapeTemplate != null ? divRoundedRectangleShapeTemplate.stroke : null, DivStrokeTemplate.INSTANCE.m128537a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.stroke = fieldM123435s4;
    }

    public /* synthetic */ DivRoundedRectangleShapeTemplate(ParsingEnvironment parsingEnvironment, DivRoundedRectangleShapeTemplate divRoundedRectangleShapeTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divRoundedRectangleShapeTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public DivRoundedRectangleShape mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.backgroundColor, env, "background_color", rawData, f141275j);
        DivFixedSize divFixedSize = (DivFixedSize) FieldKt.m123518h(this.cornerRadius, env, "corner_radius", rawData, f141276k);
        if (divFixedSize == null) {
            divFixedSize = f141272g;
        }
        DivFixedSize divFixedSize2 = divFixedSize;
        DivFixedSize divFixedSize3 = (DivFixedSize) FieldKt.m123518h(this.itemHeight, env, "item_height", rawData, f141277l);
        if (divFixedSize3 == null) {
            divFixedSize3 = f141273h;
        }
        DivFixedSize divFixedSize4 = divFixedSize3;
        DivFixedSize divFixedSize5 = (DivFixedSize) FieldKt.m123518h(this.itemWidth, env, "item_width", rawData, f141278m);
        if (divFixedSize5 == null) {
            divFixedSize5 = f141274i;
        }
        return new DivRoundedRectangleShape(expression, divFixedSize2, divFixedSize4, divFixedSize5, (DivStroke) FieldKt.m123518h(this.stroke, env, "stroke", rawData, f141279n));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123448f(jSONObject, "background_color", this.backgroundColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123451i(jSONObject, "corner_radius", this.cornerRadius);
        JsonTemplateParserKt.m123451i(jSONObject, "item_height", this.itemHeight);
        JsonTemplateParserKt.m123451i(jSONObject, "item_width", this.itemWidth);
        JsonTemplateParserKt.m123451i(jSONObject, "stroke", this.stroke);
        JsonParserKt.m123401h(jSONObject, "type", "rounded_rectangle", null, 4, null);
        return jSONObject;
    }
}

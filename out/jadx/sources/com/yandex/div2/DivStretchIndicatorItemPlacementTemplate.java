package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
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
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001cB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivStretchIndicatorItemPlacementTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivStretchIndicatorItemPlacement;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivStretchIndicatorItemPlacementTemplate;ZLorg/json/JSONObject;)V", "rawData", "i", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivStretchIndicatorItemPlacement;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivFixedSizeTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "itemSpacing", "Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "maxVisibleItems", "c", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivStretchIndicatorItemPlacementTemplate implements JSONSerializable, JsonTemplate<DivStretchIndicatorItemPlacement> {

    /* JADX INFO: renamed from: d */
    private static final DivFixedSize f142569d;

    /* JADX INFO: renamed from: e */
    private static final Expression f142570e;

    /* JADX INFO: renamed from: f */
    private static final ValueValidator f142571f;

    /* JADX INFO: renamed from: g */
    private static final ValueValidator f142572g;

    /* JADX INFO: renamed from: h */
    private static final Function3 f142573h;

    /* JADX INFO: renamed from: i */
    private static final Function3 f142574i;

    /* JADX INFO: renamed from: j */
    private static final Function3 f142575j;

    /* JADX INFO: renamed from: k */
    private static final Function2 f142576k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field itemSpacing;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field maxVisibleItems;

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f142569d = new DivFixedSize(null, companion.m124188a(5L), 1, null);
        f142570e = companion.m124188a(10L);
        f142571f = new ValueValidator() { // from class: com.yandex.div2.he
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivStretchIndicatorItemPlacementTemplate.m128505d(((Long) obj).longValue());
            }
        };
        f142572g = new ValueValidator() { // from class: com.yandex.div2.ie
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivStretchIndicatorItemPlacementTemplate.m128506e(((Long) obj).longValue());
            }
        };
        f142573h = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivStretchIndicatorItemPlacementTemplate$Companion$ITEM_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                return divFixedSize == null ? DivStretchIndicatorItemPlacementTemplate.f142569d : divFixedSize;
            }
        };
        f142574i = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivStretchIndicatorItemPlacementTemplate$Companion$MAX_VISIBLE_ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivStretchIndicatorItemPlacementTemplate.f142572g, env.getLogger(), env, DivStretchIndicatorItemPlacementTemplate.f142570e, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivStretchIndicatorItemPlacementTemplate.f142570e : expressionM123354L;
            }
        };
        f142575j = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivStretchIndicatorItemPlacementTemplate$Companion$TYPE_READER$1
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
        f142576k = new Function2<ParsingEnvironment, JSONObject, DivStretchIndicatorItemPlacementTemplate>() { // from class: com.yandex.div2.DivStretchIndicatorItemPlacementTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivStretchIndicatorItemPlacementTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivStretchIndicatorItemPlacementTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivStretchIndicatorItemPlacementTemplate(ParsingEnvironment env, DivStretchIndicatorItemPlacementTemplate divStretchIndicatorItemPlacementTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "item_spacing", z2, divStretchIndicatorItemPlacementTemplate != null ? divStretchIndicatorItemPlacementTemplate.itemSpacing : null, DivFixedSizeTemplate.INSTANCE.m125868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemSpacing = fieldM123435s;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "max_visible_items", z2, divStretchIndicatorItemPlacementTemplate != null ? divStretchIndicatorItemPlacementTemplate.maxVisibleItems : null, ParsingConvertersKt.m123466d(), f142571f, logger, env, TypeHelpersKt.f135652b);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.maxVisibleItems = fieldM123438v;
    }

    public /* synthetic */ DivStretchIndicatorItemPlacementTemplate(ParsingEnvironment parsingEnvironment, DivStretchIndicatorItemPlacementTemplate divStretchIndicatorItemPlacementTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divStretchIndicatorItemPlacementTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m128505d(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m128506e(long j3) {
        return j3 > 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public DivStretchIndicatorItemPlacement mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivFixedSize divFixedSize = (DivFixedSize) FieldKt.m123518h(this.itemSpacing, env, "item_spacing", rawData, f142573h);
        if (divFixedSize == null) {
            divFixedSize = f142569d;
        }
        Expression expression = (Expression) FieldKt.m123515e(this.maxVisibleItems, env, "max_visible_items", rawData, f142574i);
        if (expression == null) {
            expression = f142570e;
        }
        return new DivStretchIndicatorItemPlacement(divFixedSize, expression);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "item_spacing", this.itemSpacing);
        JsonTemplateParserKt.m123447e(jSONObject, "max_visible_items", this.maxVisibleItems);
        JsonParserKt.m123401h(jSONObject, "type", "stretch", null, 4, null);
        return jSONObject;
    }
}

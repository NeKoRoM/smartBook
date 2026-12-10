package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eBE\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivRoundedRectangleShape;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/yandex/div2/DivFixedSize;", "cornerRadius", "itemHeight", "itemWidth", "Lcom/yandex/div2/DivStroke;", "stroke", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div2/DivStroke;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivFixedSize;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lcom/yandex/div2/DivStroke;", "f", "Ljava/lang/Integer;", "_hash", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivRoundedRectangleShape implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final DivFixedSize f141260h;

    /* JADX INFO: renamed from: i */
    private static final DivFixedSize f141261i;

    /* JADX INFO: renamed from: j */
    private static final DivFixedSize f141262j;

    /* JADX INFO: renamed from: k */
    private static final Function2 f141263k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DivFixedSize cornerRadius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DivFixedSize itemHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DivFixedSize itemWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DivStroke stroke;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivRoundedRectangleShape$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivRoundedRectangleShape;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivRoundedRectangleShape;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "CORNER_RADIUS_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "ITEM_HEIGHT_DEFAULT_VALUE", "ITEM_WIDTH_DEFAULT_VALUE", "", "TYPE", "Ljava/lang/String;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivRoundedRectangleShape m127641a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Expression expressionM123355M = JsonParser.m123355M(json, "background_color", ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
            DivFixedSize.Companion companion = DivFixedSize.INSTANCE;
            DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, "corner_radius", companion.m125855b(), logger, env);
            if (divFixedSize == null) {
                divFixedSize = DivRoundedRectangleShape.f141260h;
            }
            Intrinsics.m151743i(divFixedSize, "JsonParser.readOptional(…RNER_RADIUS_DEFAULT_VALUE");
            DivFixedSize divFixedSize2 = (DivFixedSize) JsonParser.m123345C(json, "item_height", companion.m125855b(), logger, env);
            if (divFixedSize2 == null) {
                divFixedSize2 = DivRoundedRectangleShape.f141261i;
            }
            Intrinsics.m151743i(divFixedSize2, "JsonParser.readOptional(…ITEM_HEIGHT_DEFAULT_VALUE");
            DivFixedSize divFixedSize3 = (DivFixedSize) JsonParser.m123345C(json, "item_width", companion.m125855b(), logger, env);
            if (divFixedSize3 == null) {
                divFixedSize3 = DivRoundedRectangleShape.f141262j;
            }
            DivFixedSize divFixedSize4 = divFixedSize3;
            Intrinsics.m151743i(divFixedSize4, "JsonParser.readOptional(… ITEM_WIDTH_DEFAULT_VALUE");
            return new DivRoundedRectangleShape(expressionM123355M, divFixedSize, divFixedSize2, divFixedSize4, (DivStroke) JsonParser.m123345C(json, "stroke", DivStroke.INSTANCE.m128523b(), logger, env));
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m127642b() {
            return DivRoundedRectangleShape.f141263k;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141260h = new DivFixedSize(null, companion.m124188a(5L), 1, null);
        f141261i = new DivFixedSize(null, companion.m124188a(10L), 1, null);
        f141262j = new DivFixedSize(null, companion.m124188a(10L), 1, null);
        f141263k = new Function2<ParsingEnvironment, JSONObject, DivRoundedRectangleShape>() { // from class: com.yandex.div2.DivRoundedRectangleShape$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivRoundedRectangleShape invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivRoundedRectangleShape.INSTANCE.m127641a(env, it);
            }
        };
    }

    public DivRoundedRectangleShape(Expression expression, DivFixedSize cornerRadius, DivFixedSize itemHeight, DivFixedSize itemWidth, DivStroke divStroke) {
        Intrinsics.m151744j(cornerRadius, "cornerRadius");
        Intrinsics.m151744j(itemHeight, "itemHeight");
        Intrinsics.m151744j(itemWidth, "itemWidth");
        this.backgroundColor = expression;
        this.cornerRadius = cornerRadius;
        this.itemHeight = itemHeight;
        this.itemWidth = itemWidth;
        this.stroke = divStroke;
    }

    public /* synthetic */ DivRoundedRectangleShape(Expression expression, DivFixedSize divFixedSize, DivFixedSize divFixedSize2, DivFixedSize divFixedSize3, DivStroke divStroke, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : expression, (i3 & 2) != 0 ? f141260h : divFixedSize, (i3 & 4) != 0 ? f141261i : divFixedSize2, (i3 & 8) != 0 ? f141262j : divFixedSize3, (i3 & 16) != 0 ? null : divStroke);
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        Expression expression = this.backgroundColor;
        int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.cornerRadius.mo122799c() + this.itemHeight.mo122799c() + this.itemWidth.mo122799c();
        DivStroke divStroke = this.stroke;
        int iMo122799c = iHashCode2 + (divStroke != null ? divStroke.mo122799c() : 0);
        this._hash = Integer.valueOf(iMo122799c);
        return iMo122799c;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123403j(jSONObject, "background_color", this.backgroundColor, ParsingConvertersKt.m123464b());
        DivFixedSize divFixedSize = this.cornerRadius;
        if (divFixedSize != null) {
            jSONObject.put("corner_radius", divFixedSize.mo124139u());
        }
        DivFixedSize divFixedSize2 = this.itemHeight;
        if (divFixedSize2 != null) {
            jSONObject.put("item_height", divFixedSize2.mo124139u());
        }
        DivFixedSize divFixedSize3 = this.itemWidth;
        if (divFixedSize3 != null) {
            jSONObject.put("item_width", divFixedSize3.mo124139u());
        }
        DivStroke divStroke = this.stroke;
        if (divStroke != null) {
            jSONObject.put("stroke", divStroke.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "type", "rounded_rectangle", null, 4, null);
        return jSONObject;
    }
}

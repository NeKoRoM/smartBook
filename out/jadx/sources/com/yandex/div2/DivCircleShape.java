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
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u001aB1\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div2/DivCircleShape;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/yandex/div2/DivFixedSize;", "radius", "Lcom/yandex/div2/DivStroke;", "stroke", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivFixedSize;Lcom/yandex/div2/DivStroke;)V", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div2/DivStroke;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Integer;", "_hash", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivCircleShape implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final DivFixedSize f137510f = new DivFixedSize(null, Expression.INSTANCE.m124188a(10L), 1, null);

    /* JADX INFO: renamed from: g */
    private static final Function2 f137511g = new Function2<ParsingEnvironment, JSONObject, DivCircleShape>() { // from class: com.yandex.div2.DivCircleShape$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivCircleShape invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivCircleShape.INSTANCE.m125075a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression backgroundColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DivFixedSize radius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DivStroke stroke;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/div2/DivCircleShape$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivCircleShape;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivCircleShape;", "Lcom/yandex/div2/DivFixedSize;", "RADIUS_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "", "TYPE", "Ljava/lang/String;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivCircleShape m125075a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Expression expressionM123355M = JsonParser.m123355M(json, "background_color", ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
            DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, "radius", DivFixedSize.INSTANCE.m125855b(), logger, env);
            if (divFixedSize == null) {
                divFixedSize = DivCircleShape.f137510f;
            }
            Intrinsics.m151743i(divFixedSize, "JsonParser.readOptional(…) ?: RADIUS_DEFAULT_VALUE");
            return new DivCircleShape(expressionM123355M, divFixedSize, (DivStroke) JsonParser.m123345C(json, "stroke", DivStroke.INSTANCE.m128523b(), logger, env));
        }
    }

    public DivCircleShape(Expression expression, DivFixedSize radius, DivStroke divStroke) {
        Intrinsics.m151744j(radius, "radius");
        this.backgroundColor = expression;
        this.radius = radius;
        this.stroke = divStroke;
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
        int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.radius.mo122799c();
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
        DivFixedSize divFixedSize = this.radius;
        if (divFixedSize != null) {
            jSONObject.put("radius", divFixedSize.mo124139u());
        }
        DivStroke divStroke = this.stroke;
        if (divStroke != null) {
            jSONObject.put("stroke", divStroke.mo124139u());
        }
        JsonParserKt.m123401h(jSONObject, "type", "circle", null, 4, null);
        return jSONObject;
    }
}

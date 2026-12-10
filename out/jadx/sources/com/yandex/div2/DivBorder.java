package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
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
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\"BO\b\u0007\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivBorder;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "cornerRadius", "Lcom/yandex/div2/DivCornersRadius;", "cornersRadius", "", "hasShadow", "Lcom/yandex/div2/DivShadow;", "shadow", "Lcom/yandex/div2/DivStroke;", "stroke", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivCornersRadius;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivShadow;Lcom/yandex/div2/DivStroke;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivCornersRadius;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivShadow;", "e", "Lcom/yandex/div2/DivStroke;", "f", "Ljava/lang/Integer;", "_hash", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivBorder implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final Expression f137411h = Expression.INSTANCE.m124188a(Boolean.FALSE);

    /* JADX INFO: renamed from: i */
    private static final ValueValidator f137412i = new ValueValidator() { // from class: com.yandex.div2.b0
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivBorder.m124982b(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Function2 f137413j = new Function2<ParsingEnvironment, JSONObject, DivBorder>() { // from class: com.yandex.div2.DivBorder$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivBorder invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivBorder.INSTANCE.m124986a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression cornerRadius;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DivCornersRadius cornersRadius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression hasShadow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DivShadow shadow;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DivStroke stroke;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivBorder$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivBorder;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivBorder;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "CORNER_RADIUS_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div/json/expressions/Expression;", "", "HAS_SHADOW_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivBorder m124986a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Expression expressionM123353K = JsonParser.m123353K(json, "corner_radius", ParsingConvertersKt.m123466d(), DivBorder.f137412i, logger, env, TypeHelpersKt.f135652b);
            DivCornersRadius divCornersRadius = (DivCornersRadius) JsonParser.m123345C(json, "corners_radius", DivCornersRadius.INSTANCE.m125325b(), logger, env);
            Expression expressionM123356N = JsonParser.m123356N(json, "has_shadow", ParsingConvertersKt.m123463a(), logger, env, DivBorder.f137411h, TypeHelpersKt.f135651a);
            if (expressionM123356N == null) {
                expressionM123356N = DivBorder.f137411h;
            }
            return new DivBorder(expressionM123353K, divCornersRadius, expressionM123356N, (DivShadow) JsonParser.m123345C(json, "shadow", DivShadow.INSTANCE.m128050b(), logger, env), (DivStroke) JsonParser.m123345C(json, "stroke", DivStroke.INSTANCE.m128523b(), logger, env));
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m124987b() {
            return DivBorder.f137413j;
        }
    }

    public DivBorder(Expression expression, DivCornersRadius divCornersRadius, Expression hasShadow, DivShadow divShadow, DivStroke divStroke) {
        Intrinsics.m151744j(hasShadow, "hasShadow");
        this.cornerRadius = expression;
        this.cornersRadius = divCornersRadius;
        this.hasShadow = hasShadow;
        this.shadow = divShadow;
        this.stroke = divStroke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final boolean m124982b(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        Expression expression = this.cornerRadius;
        int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0);
        DivCornersRadius divCornersRadius = this.cornersRadius;
        int iMo122799c = iHashCode2 + (divCornersRadius != null ? divCornersRadius.mo122799c() : 0) + this.hasShadow.hashCode();
        DivShadow divShadow = this.shadow;
        int iMo122799c2 = iMo122799c + (divShadow != null ? divShadow.mo122799c() : 0);
        DivStroke divStroke = this.stroke;
        int iMo122799c3 = iMo122799c2 + (divStroke != null ? divStroke.mo122799c() : 0);
        this._hash = Integer.valueOf(iMo122799c3);
        return iMo122799c3;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123402i(jSONObject, "corner_radius", this.cornerRadius);
        DivCornersRadius divCornersRadius = this.cornersRadius;
        if (divCornersRadius != null) {
            jSONObject.put("corners_radius", divCornersRadius.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "has_shadow", this.hasShadow);
        DivShadow divShadow = this.shadow;
        if (divShadow != null) {
            jSONObject.put("shadow", divShadow.mo124139u());
        }
        DivStroke divStroke = this.stroke;
        if (divStroke != null) {
            jSONObject.put("stroke", divStroke.mo124139u());
        }
        return jSONObject;
    }
}

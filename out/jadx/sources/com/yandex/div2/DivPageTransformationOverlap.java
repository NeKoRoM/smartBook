package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.data.Hashable;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fBi\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m150671d2 = {"Lcom/yandex/div2/DivPageTransformationOverlap;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAnimationInterpolator;", "interpolator", "", "nextPageAlpha", "nextPageScale", "previousPageAlpha", "previousPageScale", "", "reversedStackingOrder", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "Ljava/lang/Integer;", "_hash", "h", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPageTransformationOverlap implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final Expression f140620i;

    /* JADX INFO: renamed from: j */
    private static final Expression f140621j;

    /* JADX INFO: renamed from: k */
    private static final Expression f140622k;

    /* JADX INFO: renamed from: l */
    private static final Expression f140623l;

    /* JADX INFO: renamed from: m */
    private static final Expression f140624m;

    /* JADX INFO: renamed from: n */
    private static final Expression f140625n;

    /* JADX INFO: renamed from: o */
    private static final TypeHelper f140626o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f140627p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f140628q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f140629r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f140630s;

    /* JADX INFO: renamed from: t */
    private static final Function2 f140631t;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression interpolator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Expression nextPageAlpha;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression nextPageScale;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Expression previousPageAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Expression previousPageScale;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Expression reversedStackingOrder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m150671d2 = {"Lcom/yandex/div2/DivPageTransformationOverlap$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivPageTransformationOverlap;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPageTransformationOverlap;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAnimationInterpolator;", "INTERPOLATOR_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "", "NEXT_PAGE_ALPHA_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ValueValidator;", "NEXT_PAGE_ALPHA_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "NEXT_PAGE_SCALE_DEFAULT_VALUE", "NEXT_PAGE_SCALE_VALIDATOR", "PREVIOUS_PAGE_ALPHA_DEFAULT_VALUE", "PREVIOUS_PAGE_ALPHA_VALIDATOR", "PREVIOUS_PAGE_SCALE_DEFAULT_VALUE", "PREVIOUS_PAGE_SCALE_VALIDATOR", "", "REVERSED_STACKING_ORDER_DEFAULT_VALUE", "", "TYPE", "Ljava/lang/String;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_INTERPOLATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivPageTransformationOverlap m127166a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Expression expressionM123356N = JsonParser.m123356N(json, "interpolator", DivAnimationInterpolator.INSTANCE.m124827a(), logger, env, DivPageTransformationOverlap.f140620i, DivPageTransformationOverlap.f140626o);
            if (expressionM123356N == null) {
                expressionM123356N = DivPageTransformationOverlap.f140620i;
            }
            Expression expression = expressionM123356N;
            Function1 function1M123465c = ParsingConvertersKt.m123465c();
            ValueValidator valueValidator = DivPageTransformationOverlap.f140627p;
            Expression expression2 = DivPageTransformationOverlap.f140621j;
            TypeHelper typeHelper = TypeHelpersKt.f135654d;
            Expression expressionM123354L = JsonParser.m123354L(json, "next_page_alpha", function1M123465c, valueValidator, logger, env, expression2, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivPageTransformationOverlap.f140621j;
            }
            Expression expression3 = expressionM123354L;
            Expression expressionM123354L2 = JsonParser.m123354L(json, "next_page_scale", ParsingConvertersKt.m123465c(), DivPageTransformationOverlap.f140628q, logger, env, DivPageTransformationOverlap.f140622k, typeHelper);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivPageTransformationOverlap.f140622k;
            }
            Expression expression4 = expressionM123354L2;
            Expression expressionM123354L3 = JsonParser.m123354L(json, "previous_page_alpha", ParsingConvertersKt.m123465c(), DivPageTransformationOverlap.f140629r, logger, env, DivPageTransformationOverlap.f140623l, typeHelper);
            if (expressionM123354L3 == null) {
                expressionM123354L3 = DivPageTransformationOverlap.f140623l;
            }
            Expression expression5 = expressionM123354L3;
            Expression expressionM123354L4 = JsonParser.m123354L(json, "previous_page_scale", ParsingConvertersKt.m123465c(), DivPageTransformationOverlap.f140630s, logger, env, DivPageTransformationOverlap.f140624m, typeHelper);
            if (expressionM123354L4 == null) {
                expressionM123354L4 = DivPageTransformationOverlap.f140624m;
            }
            Expression expression6 = expressionM123354L4;
            Expression expressionM123356N2 = JsonParser.m123356N(json, "reversed_stacking_order", ParsingConvertersKt.m123463a(), logger, env, DivPageTransformationOverlap.f140625n, TypeHelpersKt.f135651a);
            if (expressionM123356N2 == null) {
                expressionM123356N2 = DivPageTransformationOverlap.f140625n;
            }
            return new DivPageTransformationOverlap(expression, expression3, expression4, expression5, expression6, expressionM123356N2);
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f140620i = companion.m124188a(DivAnimationInterpolator.EASE_IN_OUT);
        Double dValueOf = Double.valueOf(1.0d);
        f140621j = companion.m124188a(dValueOf);
        f140622k = companion.m124188a(dValueOf);
        f140623l = companion.m124188a(dValueOf);
        f140624m = companion.m124188a(dValueOf);
        f140625n = companion.m124188a(Boolean.FALSE);
        f140626o = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivAnimationInterpolator.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPageTransformationOverlap$Companion$TYPE_HELPER_INTERPOLATOR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAnimationInterpolator);
            }
        });
        f140627p = new ValueValidator() { // from class: com.yandex.div2.s8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlap.m127151f(((Double) obj).doubleValue());
            }
        };
        f140628q = new ValueValidator() { // from class: com.yandex.div2.t8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlap.m127152g(((Double) obj).doubleValue());
            }
        };
        f140629r = new ValueValidator() { // from class: com.yandex.div2.u8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlap.m127153h(((Double) obj).doubleValue());
            }
        };
        f140630s = new ValueValidator() { // from class: com.yandex.div2.v8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPageTransformationOverlap.m127154i(((Double) obj).doubleValue());
            }
        };
        f140631t = new Function2<ParsingEnvironment, JSONObject, DivPageTransformationOverlap>() { // from class: com.yandex.div2.DivPageTransformationOverlap$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPageTransformationOverlap invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivPageTransformationOverlap.INSTANCE.m127166a(env, it);
            }
        };
    }

    public DivPageTransformationOverlap(Expression interpolator, Expression nextPageAlpha, Expression nextPageScale, Expression previousPageAlpha, Expression previousPageScale, Expression reversedStackingOrder) {
        Intrinsics.m151744j(interpolator, "interpolator");
        Intrinsics.m151744j(nextPageAlpha, "nextPageAlpha");
        Intrinsics.m151744j(nextPageScale, "nextPageScale");
        Intrinsics.m151744j(previousPageAlpha, "previousPageAlpha");
        Intrinsics.m151744j(previousPageScale, "previousPageScale");
        Intrinsics.m151744j(reversedStackingOrder, "reversedStackingOrder");
        this.interpolator = interpolator;
        this.nextPageAlpha = nextPageAlpha;
        this.nextPageScale = nextPageScale;
        this.previousPageAlpha = previousPageAlpha;
        this.previousPageScale = previousPageScale;
        this.reversedStackingOrder = reversedStackingOrder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m127151f(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m127152g(double d3) {
        return d3 >= 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m127153h(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m127154i(double d3) {
        return d3 >= 0.0d;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.interpolator.hashCode() + this.nextPageAlpha.hashCode() + this.nextPageScale.hashCode() + this.previousPageAlpha.hashCode() + this.previousPageScale.hashCode() + this.reversedStackingOrder.hashCode();
        this._hash = Integer.valueOf(iHashCode);
        return iHashCode;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123403j(jSONObject, "interpolator", this.interpolator, new Function1<DivAnimationInterpolator, String>() { // from class: com.yandex.div2.DivPageTransformationOverlap$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAnimationInterpolator v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAnimationInterpolator.INSTANCE.m124828b(v2);
            }
        });
        JsonParserKt.m123402i(jSONObject, "next_page_alpha", this.nextPageAlpha);
        JsonParserKt.m123402i(jSONObject, "next_page_scale", this.nextPageScale);
        JsonParserKt.m123402i(jSONObject, "previous_page_alpha", this.previousPageAlpha);
        JsonParserKt.m123402i(jSONObject, "previous_page_scale", this.previousPageScale);
        JsonParserKt.m123402i(jSONObject, "reversed_stacking_order", this.reversedStackingOrder);
        JsonParserKt.m123401h(jSONObject, "type", "overlap", null, 4, null);
        return jSONObject;
    }
}

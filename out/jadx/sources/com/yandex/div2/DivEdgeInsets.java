package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B}\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, m150671d2 = {"Lcom/yandex/div2/DivEdgeInsets;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", "bottom", TtmlNode.END, TtmlNode.LEFT, TtmlNode.RIGHT, "start", "top", "Lcom/yandex/div2/DivSizeUnit;", "unit", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "Ljava/lang/Integer;", "_hash", "i", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivEdgeInsets implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    private static final Expression f138346j;

    /* JADX INFO: renamed from: k */
    private static final Expression f138347k;

    /* JADX INFO: renamed from: l */
    private static final Expression f138348l;

    /* JADX INFO: renamed from: m */
    private static final Expression f138349m;

    /* JADX INFO: renamed from: n */
    private static final Expression f138350n;

    /* JADX INFO: renamed from: o */
    private static final TypeHelper f138351o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f138352p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f138353q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f138354r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f138355s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f138356t;

    /* JADX INFO: renamed from: u */
    private static final ValueValidator f138357u;

    /* JADX INFO: renamed from: v */
    private static final Function2 f138358v;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression bottom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Expression end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression left;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Expression right;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Expression start;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Expression top;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Expression unit;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0013¨\u0006$"}, m150671d2 = {"Lcom/yandex/div2/DivEdgeInsets$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivEdgeInsets;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivEdgeInsets;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "BOTTOM_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "BOTTOM_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "END_VALIDATOR", "LEFT_DEFAULT_VALUE", "LEFT_VALIDATOR", "RIGHT_DEFAULT_VALUE", "RIGHT_VALIDATOR", "START_VALIDATOR", "TOP_DEFAULT_VALUE", "TOP_VALIDATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivSizeUnit;", "TYPE_HELPER_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "UNIT_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivEdgeInsets m125647a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivEdgeInsets.f138352p;
            Expression expression = DivEdgeInsets.f138346j;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123354L = JsonParser.m123354L(json, "bottom", function1M123466d, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivEdgeInsets.f138346j;
            }
            Expression expression2 = expressionM123354L;
            Expression expressionM123353K = JsonParser.m123353K(json, TtmlNode.END, ParsingConvertersKt.m123466d(), DivEdgeInsets.f138353q, logger, env, typeHelper);
            Expression expressionM123354L2 = JsonParser.m123354L(json, TtmlNode.LEFT, ParsingConvertersKt.m123466d(), DivEdgeInsets.f138354r, logger, env, DivEdgeInsets.f138347k, typeHelper);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivEdgeInsets.f138347k;
            }
            Expression expression3 = expressionM123354L2;
            Expression expressionM123354L3 = JsonParser.m123354L(json, TtmlNode.RIGHT, ParsingConvertersKt.m123466d(), DivEdgeInsets.f138355s, logger, env, DivEdgeInsets.f138348l, typeHelper);
            if (expressionM123354L3 == null) {
                expressionM123354L3 = DivEdgeInsets.f138348l;
            }
            Expression expression4 = expressionM123354L3;
            Expression expressionM123353K2 = JsonParser.m123353K(json, "start", ParsingConvertersKt.m123466d(), DivEdgeInsets.f138356t, logger, env, typeHelper);
            Expression expressionM123354L4 = JsonParser.m123354L(json, "top", ParsingConvertersKt.m123466d(), DivEdgeInsets.f138357u, logger, env, DivEdgeInsets.f138349m, typeHelper);
            if (expressionM123354L4 == null) {
                expressionM123354L4 = DivEdgeInsets.f138349m;
            }
            Expression expression5 = expressionM123354L4;
            Expression expressionM123356N = JsonParser.m123356N(json, "unit", DivSizeUnit.INSTANCE.m128119a(), logger, env, DivEdgeInsets.f138350n, DivEdgeInsets.f138351o);
            if (expressionM123356N == null) {
                expressionM123356N = DivEdgeInsets.f138350n;
            }
            return new DivEdgeInsets(expression2, expressionM123353K, expression3, expression4, expressionM123353K2, expression5, expressionM123356N);
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m125648b() {
            return DivEdgeInsets.f138358v;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f138346j = companion.m124188a(0L);
        f138347k = companion.m124188a(0L);
        f138348l = companion.m124188a(0L);
        f138349m = companion.m124188a(0L);
        f138350n = companion.m124188a(DivSizeUnit.DP);
        f138351o = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivEdgeInsets$Companion$TYPE_HELPER_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f138352p = new ValueValidator() { // from class: com.yandex.div2.m2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125629h(((Long) obj).longValue());
            }
        };
        f138353q = new ValueValidator() { // from class: com.yandex.div2.n2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125630i(((Long) obj).longValue());
            }
        };
        f138354r = new ValueValidator() { // from class: com.yandex.div2.o2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125631j(((Long) obj).longValue());
            }
        };
        f138355s = new ValueValidator() { // from class: com.yandex.div2.p2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125632k(((Long) obj).longValue());
            }
        };
        f138356t = new ValueValidator() { // from class: com.yandex.div2.q2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125633l(((Long) obj).longValue());
            }
        };
        f138357u = new ValueValidator() { // from class: com.yandex.div2.r2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsets.m125634m(((Long) obj).longValue());
            }
        };
        f138358v = new Function2<ParsingEnvironment, JSONObject, DivEdgeInsets>() { // from class: com.yandex.div2.DivEdgeInsets$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivEdgeInsets.INSTANCE.m125647a(env, it);
            }
        };
    }

    public DivEdgeInsets(Expression bottom, Expression expression, Expression left, Expression right, Expression expression2, Expression top, Expression unit) {
        Intrinsics.m151744j(bottom, "bottom");
        Intrinsics.m151744j(left, "left");
        Intrinsics.m151744j(right, "right");
        Intrinsics.m151744j(top, "top");
        Intrinsics.m151744j(unit, "unit");
        this.bottom = bottom;
        this.end = expression;
        this.left = left;
        this.right = right;
        this.start = expression2;
        this.top = top;
        this.unit = unit;
    }

    public /* synthetic */ DivEdgeInsets(Expression expression, Expression expression2, Expression expression3, Expression expression4, Expression expression5, Expression expression6, Expression expression7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? f138346j : expression, (i3 & 2) != 0 ? null : expression2, (i3 & 4) != 0 ? f138347k : expression3, (i3 & 8) != 0 ? f138348l : expression4, (i3 & 16) == 0 ? expression5 : null, (i3 & 32) != 0 ? f138349m : expression6, (i3 & 64) != 0 ? f138350n : expression7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m125629h(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m125630i(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m125631j(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m125632k(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m125633l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m125634m(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.bottom.hashCode();
        Expression expression = this.end;
        int iHashCode2 = iHashCode + (expression != null ? expression.hashCode() : 0) + this.left.hashCode() + this.right.hashCode();
        Expression expression2 = this.start;
        int iHashCode3 = iHashCode2 + (expression2 != null ? expression2.hashCode() : 0) + this.top.hashCode() + this.unit.hashCode();
        this._hash = Integer.valueOf(iHashCode3);
        return iHashCode3;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123402i(jSONObject, "bottom", this.bottom);
        JsonParserKt.m123402i(jSONObject, TtmlNode.END, this.end);
        JsonParserKt.m123402i(jSONObject, TtmlNode.LEFT, this.left);
        JsonParserKt.m123402i(jSONObject, TtmlNode.RIGHT, this.right);
        JsonParserKt.m123402i(jSONObject, "start", this.start);
        JsonParserKt.m123402i(jSONObject, "top", this.top);
        JsonParserKt.m123403j(jSONObject, "unit", this.unit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivEdgeInsets$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        return jSONObject;
    }
}

package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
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
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 %2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001&B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0016R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016¨\u0006'"}, m150671d2 = {"Lcom/yandex/div2/DivEdgeInsetsTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivEdgeInsets;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivEdgeInsetsTemplate;ZLorg/json/JSONObject;)V", "rawData", "N", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivEdgeInsets;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "bottom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TtmlNode.END, "c", TtmlNode.LEFT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.RIGHT, "e", "start", "f", "top", "Lcom/yandex/div2/DivSizeUnit;", "g", "unit", "h", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivEdgeInsetsTemplate implements JSONSerializable, JsonTemplate<DivEdgeInsets> {

    /* JADX INFO: renamed from: A */
    private static final Function3 f138370A;

    /* JADX INFO: renamed from: B */
    private static final Function3 f138371B;

    /* JADX INFO: renamed from: C */
    private static final Function3 f138372C;

    /* JADX INFO: renamed from: D */
    private static final Function3 f138373D;

    /* JADX INFO: renamed from: E */
    private static final Function3 f138374E;

    /* JADX INFO: renamed from: F */
    private static final Function3 f138375F;

    /* JADX INFO: renamed from: G */
    private static final Function3 f138376G;

    /* JADX INFO: renamed from: H */
    private static final Function2 f138377H;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final Expression f138379i;

    /* JADX INFO: renamed from: j */
    private static final Expression f138380j;

    /* JADX INFO: renamed from: k */
    private static final Expression f138381k;

    /* JADX INFO: renamed from: l */
    private static final Expression f138382l;

    /* JADX INFO: renamed from: m */
    private static final Expression f138383m;

    /* JADX INFO: renamed from: n */
    private static final TypeHelper f138384n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f138385o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f138386p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f138387q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f138388r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f138389s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f138390t;

    /* JADX INFO: renamed from: u */
    private static final ValueValidator f138391u;

    /* JADX INFO: renamed from: v */
    private static final ValueValidator f138392v;

    /* JADX INFO: renamed from: w */
    private static final ValueValidator f138393w;

    /* JADX INFO: renamed from: x */
    private static final ValueValidator f138394x;

    /* JADX INFO: renamed from: y */
    private static final ValueValidator f138395y;

    /* JADX INFO: renamed from: z */
    private static final ValueValidator f138396z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field bottom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field end;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field left;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field right;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field start;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field top;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field unit;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0012R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u000f¨\u0006&"}, m150671d2 = {"Lcom/yandex/div2/DivEdgeInsetsTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "BOTTOM_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "BOTTOM_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "BOTTOM_VALIDATOR", "END_TEMPLATE_VALIDATOR", "END_VALIDATOR", "LEFT_DEFAULT_VALUE", "LEFT_TEMPLATE_VALIDATOR", "LEFT_VALIDATOR", "RIGHT_DEFAULT_VALUE", "RIGHT_TEMPLATE_VALIDATOR", "RIGHT_VALIDATOR", "START_TEMPLATE_VALIDATOR", "START_VALIDATOR", "TOP_DEFAULT_VALUE", "TOP_TEMPLATE_VALIDATOR", "TOP_VALIDATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivSizeUnit;", "TYPE_HELPER_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "UNIT_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m125690a() {
            return DivEdgeInsetsTemplate.f138377H;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f138379i = companion.m124188a(0L);
        f138380j = companion.m124188a(0L);
        f138381k = companion.m124188a(0L);
        f138382l = companion.m124188a(0L);
        f138383m = companion.m124188a(DivSizeUnit.DP);
        f138384n = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$TYPE_HELPER_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f138385o = new ValueValidator() { // from class: com.yandex.div2.s2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125677n(((Long) obj).longValue());
            }
        };
        f138386p = new ValueValidator() { // from class: com.yandex.div2.x2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125678o(((Long) obj).longValue());
            }
        };
        f138387q = new ValueValidator() { // from class: com.yandex.div2.y2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125679p(((Long) obj).longValue());
            }
        };
        f138388r = new ValueValidator() { // from class: com.yandex.div2.z2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125680q(((Long) obj).longValue());
            }
        };
        f138389s = new ValueValidator() { // from class: com.yandex.div2.a3
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125681r(((Long) obj).longValue());
            }
        };
        f138390t = new ValueValidator() { // from class: com.yandex.div2.b3
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125682s(((Long) obj).longValue());
            }
        };
        f138391u = new ValueValidator() { // from class: com.yandex.div2.c3
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125683t(((Long) obj).longValue());
            }
        };
        f138392v = new ValueValidator() { // from class: com.yandex.div2.d3
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125684v(((Long) obj).longValue());
            }
        };
        f138393w = new ValueValidator() { // from class: com.yandex.div2.t2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125685w(((Long) obj).longValue());
            }
        };
        f138394x = new ValueValidator() { // from class: com.yandex.div2.u2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125686x(((Long) obj).longValue());
            }
        };
        f138395y = new ValueValidator() { // from class: com.yandex.div2.v2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125687y(((Long) obj).longValue());
            }
        };
        f138396z = new ValueValidator() { // from class: com.yandex.div2.w2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivEdgeInsetsTemplate.m125688z(((Long) obj).longValue());
            }
        };
        f138370A = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$BOTTOM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138386p, env.getLogger(), env, DivEdgeInsetsTemplate.f138379i, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivEdgeInsetsTemplate.f138379i : expressionM123354L;
            }
        };
        f138371B = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$END_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138388r, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138372C = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$LEFT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138390t, env.getLogger(), env, DivEdgeInsetsTemplate.f138380j, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivEdgeInsetsTemplate.f138380j : expressionM123354L;
            }
        };
        f138373D = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$RIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138392v, env.getLogger(), env, DivEdgeInsetsTemplate.f138381k, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivEdgeInsetsTemplate.f138381k : expressionM123354L;
            }
        };
        f138374E = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$START_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138394x, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138375F = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$TOP_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivEdgeInsetsTemplate.f138396z, env.getLogger(), env, DivEdgeInsetsTemplate.f138382l, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivEdgeInsetsTemplate.f138382l : expressionM123354L;
            }
        };
        f138376G = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$UNIT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivEdgeInsetsTemplate.f138383m, DivEdgeInsetsTemplate.f138384n);
                return expressionM123356N == null ? DivEdgeInsetsTemplate.f138383m : expressionM123356N;
            }
        };
        f138377H = new Function2<ParsingEnvironment, JSONObject, DivEdgeInsetsTemplate>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsetsTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivEdgeInsetsTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivEdgeInsetsTemplate(ParsingEnvironment env, DivEdgeInsetsTemplate divEdgeInsetsTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.bottom : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f138385o;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "bottom", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.bottom = fieldM123438v;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, TtmlNode.END, z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.end : null, ParsingConvertersKt.m123466d(), f138387q, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.end = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, TtmlNode.LEFT, z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.left : null, ParsingConvertersKt.m123466d(), f138389s, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.left = fieldM123438v3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, TtmlNode.RIGHT, z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.right : null, ParsingConvertersKt.m123466d(), f138391u, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.right = fieldM123438v4;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "start", z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.start : null, ParsingConvertersKt.m123466d(), f138393w, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.start = fieldM123438v5;
        Field fieldM123438v6 = JsonTemplateParser.m123438v(json, "top", z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.top : null, ParsingConvertersKt.m123466d(), f138395y, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v6, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.top = fieldM123438v6;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "unit", z2, divEdgeInsetsTemplate != null ? divEdgeInsetsTemplate.unit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f138384n);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…r, env, TYPE_HELPER_UNIT)");
        this.unit = fieldM123439w;
    }

    public /* synthetic */ DivEdgeInsetsTemplate(ParsingEnvironment parsingEnvironment, DivEdgeInsetsTemplate divEdgeInsetsTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divEdgeInsetsTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m125677n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m125678o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m125679p(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m125680q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m125681r(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m125682s(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m125683t(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m125684v(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m125685w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m125686x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m125687y(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m125688z(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public DivEdgeInsets mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.bottom, env, "bottom", rawData, f138370A);
        if (expression == null) {
            expression = f138379i;
        }
        Expression expression2 = expression;
        Expression expression3 = (Expression) FieldKt.m123515e(this.end, env, TtmlNode.END, rawData, f138371B);
        Expression expression4 = (Expression) FieldKt.m123515e(this.left, env, TtmlNode.LEFT, rawData, f138372C);
        if (expression4 == null) {
            expression4 = f138380j;
        }
        Expression expression5 = expression4;
        Expression expression6 = (Expression) FieldKt.m123515e(this.right, env, TtmlNode.RIGHT, rawData, f138373D);
        if (expression6 == null) {
            expression6 = f138381k;
        }
        Expression expression7 = expression6;
        Expression expression8 = (Expression) FieldKt.m123515e(this.start, env, "start", rawData, f138374E);
        Expression expression9 = (Expression) FieldKt.m123515e(this.top, env, "top", rawData, f138375F);
        if (expression9 == null) {
            expression9 = f138382l;
        }
        Expression expression10 = expression9;
        Expression expression11 = (Expression) FieldKt.m123515e(this.unit, env, "unit", rawData, f138376G);
        if (expression11 == null) {
            expression11 = f138383m;
        }
        return new DivEdgeInsets(expression2, expression3, expression5, expression7, expression8, expression10, expression11);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "bottom", this.bottom);
        JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.END, this.end);
        JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.LEFT, this.left);
        JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.RIGHT, this.right);
        JsonTemplateParserKt.m123447e(jSONObject, "start", this.start);
        JsonTemplateParserKt.m123447e(jSONObject, "top", this.top);
        JsonTemplateParserKt.m123448f(jSONObject, "unit", this.unit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivEdgeInsetsTemplate$writeToJSON$1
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

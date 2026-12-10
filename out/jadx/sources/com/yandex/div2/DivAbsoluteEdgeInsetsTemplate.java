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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0016\u0018\u0000 \u001e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001fB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016¨\u0006 "}, m150671d2 = {"Lcom/yandex/div2/DivAbsoluteEdgeInsetsTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivAbsoluteEdgeInsets;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivAbsoluteEdgeInsetsTemplate;ZLorg/json/JSONObject;)V", "rawData", "B", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivAbsoluteEdgeInsets;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "bottom", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TtmlNode.LEFT, "c", TtmlNode.RIGHT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "top", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivAbsoluteEdgeInsetsTemplate implements JSONSerializable, JsonTemplate<DivAbsoluteEdgeInsets> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final Expression f136872f;

    /* JADX INFO: renamed from: g */
    private static final Expression f136873g;

    /* JADX INFO: renamed from: h */
    private static final Expression f136874h;

    /* JADX INFO: renamed from: i */
    private static final Expression f136875i;

    /* JADX INFO: renamed from: j */
    private static final ValueValidator f136876j;

    /* JADX INFO: renamed from: k */
    private static final ValueValidator f136877k;

    /* JADX INFO: renamed from: l */
    private static final ValueValidator f136878l;

    /* JADX INFO: renamed from: m */
    private static final ValueValidator f136879m;

    /* JADX INFO: renamed from: n */
    private static final ValueValidator f136880n;

    /* JADX INFO: renamed from: o */
    private static final ValueValidator f136881o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f136882p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f136883q;

    /* JADX INFO: renamed from: r */
    private static final Function3 f136884r;

    /* JADX INFO: renamed from: s */
    private static final Function3 f136885s;

    /* JADX INFO: renamed from: t */
    private static final Function3 f136886t;

    /* JADX INFO: renamed from: u */
    private static final Function3 f136887u;

    /* JADX INFO: renamed from: v */
    private static final Function2 f136888v;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field bottom;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field left;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field right;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field top;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivAbsoluteEdgeInsetsTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivAbsoluteEdgeInsetsTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "BOTTOM_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "BOTTOM_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "BOTTOM_VALIDATOR", "LEFT_DEFAULT_VALUE", "LEFT_TEMPLATE_VALIDATOR", "LEFT_VALIDATOR", "RIGHT_DEFAULT_VALUE", "RIGHT_TEMPLATE_VALIDATOR", "RIGHT_VALIDATOR", "TOP_DEFAULT_VALUE", "TOP_TEMPLATE_VALIDATOR", "TOP_VALIDATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m124597a() {
            return DivAbsoluteEdgeInsetsTemplate.f136888v;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f136872f = companion.m124188a(0L);
        f136873g = companion.m124188a(0L);
        f136874h = companion.m124188a(0L);
        f136875i = companion.m124188a(0L);
        f136876j = new ValueValidator() { // from class: com.yandex.div2.e
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124580j(((Long) obj).longValue());
            }
        };
        f136877k = new ValueValidator() { // from class: com.yandex.div2.f
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124581k(((Long) obj).longValue());
            }
        };
        f136878l = new ValueValidator() { // from class: com.yandex.div2.g
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124582l(((Long) obj).longValue());
            }
        };
        f136879m = new ValueValidator() { // from class: com.yandex.div2.h
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124583m(((Long) obj).longValue());
            }
        };
        f136880n = new ValueValidator() { // from class: com.yandex.div2.i
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124584n(((Long) obj).longValue());
            }
        };
        f136881o = new ValueValidator() { // from class: com.yandex.div2.j
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124585o(((Long) obj).longValue());
            }
        };
        f136882p = new ValueValidator() { // from class: com.yandex.div2.k
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124586p(((Long) obj).longValue());
            }
        };
        f136883q = new ValueValidator() { // from class: com.yandex.div2.l
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivAbsoluteEdgeInsetsTemplate.m124587q(((Long) obj).longValue());
            }
        };
        f136884r = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivAbsoluteEdgeInsetsTemplate$Companion$BOTTOM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivAbsoluteEdgeInsetsTemplate.f136877k, env.getLogger(), env, DivAbsoluteEdgeInsetsTemplate.f136872f, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivAbsoluteEdgeInsetsTemplate.f136872f : expressionM123354L;
            }
        };
        f136885s = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivAbsoluteEdgeInsetsTemplate$Companion$LEFT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivAbsoluteEdgeInsetsTemplate.f136879m, env.getLogger(), env, DivAbsoluteEdgeInsetsTemplate.f136873g, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivAbsoluteEdgeInsetsTemplate.f136873g : expressionM123354L;
            }
        };
        f136886t = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivAbsoluteEdgeInsetsTemplate$Companion$RIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivAbsoluteEdgeInsetsTemplate.f136881o, env.getLogger(), env, DivAbsoluteEdgeInsetsTemplate.f136874h, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivAbsoluteEdgeInsetsTemplate.f136874h : expressionM123354L;
            }
        };
        f136887u = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivAbsoluteEdgeInsetsTemplate$Companion$TOP_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivAbsoluteEdgeInsetsTemplate.f136883q, env.getLogger(), env, DivAbsoluteEdgeInsetsTemplate.f136875i, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivAbsoluteEdgeInsetsTemplate.f136875i : expressionM123354L;
            }
        };
        f136888v = new Function2<ParsingEnvironment, JSONObject, DivAbsoluteEdgeInsetsTemplate>() { // from class: com.yandex.div2.DivAbsoluteEdgeInsetsTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAbsoluteEdgeInsetsTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivAbsoluteEdgeInsetsTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivAbsoluteEdgeInsetsTemplate(ParsingEnvironment env, DivAbsoluteEdgeInsetsTemplate divAbsoluteEdgeInsetsTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divAbsoluteEdgeInsetsTemplate != null ? divAbsoluteEdgeInsetsTemplate.bottom : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f136876j;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "bottom", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.bottom = fieldM123438v;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, TtmlNode.LEFT, z2, divAbsoluteEdgeInsetsTemplate != null ? divAbsoluteEdgeInsetsTemplate.left : null, ParsingConvertersKt.m123466d(), f136878l, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.left = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, TtmlNode.RIGHT, z2, divAbsoluteEdgeInsetsTemplate != null ? divAbsoluteEdgeInsetsTemplate.right : null, ParsingConvertersKt.m123466d(), f136880n, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.right = fieldM123438v3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "top", z2, divAbsoluteEdgeInsetsTemplate != null ? divAbsoluteEdgeInsetsTemplate.top : null, ParsingConvertersKt.m123466d(), f136882p, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.top = fieldM123438v4;
    }

    public /* synthetic */ DivAbsoluteEdgeInsetsTemplate(ParsingEnvironment parsingEnvironment, DivAbsoluteEdgeInsetsTemplate divAbsoluteEdgeInsetsTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divAbsoluteEdgeInsetsTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m124580j(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m124581k(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m124582l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m124583m(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m124584n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m124585o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m124586p(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m124587q(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public DivAbsoluteEdgeInsets mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        Expression expression = (Expression) FieldKt.m123515e(this.bottom, env, "bottom", rawData, f136884r);
        if (expression == null) {
            expression = f136872f;
        }
        Expression expression2 = (Expression) FieldKt.m123515e(this.left, env, TtmlNode.LEFT, rawData, f136885s);
        if (expression2 == null) {
            expression2 = f136873g;
        }
        Expression expression3 = (Expression) FieldKt.m123515e(this.right, env, TtmlNode.RIGHT, rawData, f136886t);
        if (expression3 == null) {
            expression3 = f136874h;
        }
        Expression expression4 = (Expression) FieldKt.m123515e(this.top, env, "top", rawData, f136887u);
        if (expression4 == null) {
            expression4 = f136875i;
        }
        return new DivAbsoluteEdgeInsets(expression, expression2, expression3, expression4);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123447e(jSONObject, "bottom", this.bottom);
        JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.LEFT, this.left);
        JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.RIGHT, this.right);
        JsonTemplateParserKt.m123447e(jSONObject, "top", this.top);
        return jSONObject;
    }
}

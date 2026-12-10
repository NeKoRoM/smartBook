package com.yandex.div2;

import android.net.Uri;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 .2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001/B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0015R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0015¨\u00060"}, m150671d2 = {"Lcom/yandex/div2/DivVisibilityActionTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivVisibilityAction;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivVisibilityActionTemplate;ZLorg/json/JSONObject;)V", "rawData", "w", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivVisibilityAction;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivDownloadCallbacksTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "downloadCallbacks", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isEnabled", "", "c", "logId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "logLimit", "e", "payload", "Landroid/net/Uri;", "f", "referer", "Lcom/yandex/div2/DivActionTypedTemplate;", "g", "typed", "h", "url", "i", "visibilityDuration", "j", "visibilityPercentage", CampaignEx.JSON_KEY_AD_K, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivVisibilityActionTemplate implements JSONSerializable, JsonTemplate<DivVisibilityAction> {

    /* JADX INFO: renamed from: A */
    private static final Function3 f144248A;

    /* JADX INFO: renamed from: B */
    private static final Function3 f144249B;

    /* JADX INFO: renamed from: C */
    private static final Function3 f144250C;

    /* JADX INFO: renamed from: D */
    private static final Function3 f144251D;

    /* JADX INFO: renamed from: E */
    private static final Function3 f144252E;

    /* JADX INFO: renamed from: F */
    private static final Function2 f144253F;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    private static final Expression f144255l;

    /* JADX INFO: renamed from: m */
    private static final Expression f144256m;

    /* JADX INFO: renamed from: n */
    private static final Expression f144257n;

    /* JADX INFO: renamed from: o */
    private static final Expression f144258o;

    /* JADX INFO: renamed from: p */
    private static final ValueValidator f144259p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f144260q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f144261r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f144262s;

    /* JADX INFO: renamed from: t */
    private static final ValueValidator f144263t;

    /* JADX INFO: renamed from: u */
    private static final ValueValidator f144264u;

    /* JADX INFO: renamed from: v */
    private static final Function3 f144265v;

    /* JADX INFO: renamed from: w */
    private static final Function3 f144266w;

    /* JADX INFO: renamed from: x */
    private static final Function3 f144267x;

    /* JADX INFO: renamed from: y */
    private static final Function3 f144268y;

    /* JADX INFO: renamed from: z */
    private static final Function3 f144269z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field downloadCallbacks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field isEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field logId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field logLimit;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field payload;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field referer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field typed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field url;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field visibilityDuration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field visibilityPercentage;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div2/DivVisibilityActionTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "IS_ENABLED_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "", "LOG_LIMIT_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ValueValidator;", "LOG_LIMIT_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "LOG_LIMIT_VALIDATOR", "VISIBILITY_DURATION_DEFAULT_VALUE", "VISIBILITY_DURATION_TEMPLATE_VALIDATOR", "VISIBILITY_DURATION_VALIDATOR", "VISIBILITY_PERCENTAGE_DEFAULT_VALUE", "VISIBILITY_PERCENTAGE_TEMPLATE_VALIDATOR", "VISIBILITY_PERCENTAGE_VALIDATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m129720a() {
            return DivVisibilityActionTemplate.f144253F;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f144255l = companion.m124188a(Boolean.TRUE);
        f144256m = companion.m124188a(1L);
        f144257n = companion.m124188a(800L);
        f144258o = companion.m124188a(50L);
        f144259p = new ValueValidator() { // from class: com.yandex.div2.cj
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129705h(((Long) obj).longValue());
            }
        };
        f144260q = new ValueValidator() { // from class: com.yandex.div2.dj
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129706i(((Long) obj).longValue());
            }
        };
        f144261r = new ValueValidator() { // from class: com.yandex.div2.ej
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129707j(((Long) obj).longValue());
            }
        };
        f144262s = new ValueValidator() { // from class: com.yandex.div2.fj
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129708k(((Long) obj).longValue());
            }
        };
        f144263t = new ValueValidator() { // from class: com.yandex.div2.gj
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129709l(((Long) obj).longValue());
            }
        };
        f144264u = new ValueValidator() { // from class: com.yandex.div2.hj
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVisibilityActionTemplate.m129710m(((Long) obj).longValue());
            }
        };
        f144265v = new Function3<String, JSONObject, ParsingEnvironment, DivDownloadCallbacks>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$DOWNLOAD_CALLBACKS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDownloadCallbacks invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDownloadCallbacks) JsonParser.m123345C(json, key, DivDownloadCallbacks.INSTANCE.m125600b(), env.getLogger(), env);
            }
        };
        f144266w = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$IS_ENABLED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivVisibilityActionTemplate.f144255l, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivVisibilityActionTemplate.f144255l : expressionM123356N;
            }
        };
        f144267x = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$LOG_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123383u = JsonParser.m123383u(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, key… env, TYPE_HELPER_STRING)");
                return expressionM123383u;
            }
        };
        f144268y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$LOG_LIMIT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivVisibilityActionTemplate.f144260q, env.getLogger(), env, DivVisibilityActionTemplate.f144256m, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivVisibilityActionTemplate.f144256m : expressionM123354L;
            }
        };
        f144269z = new Function3<String, JSONObject, ParsingEnvironment, JSONObject>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$PAYLOAD_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JSONObject invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (JSONObject) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f144248A = new Function3<String, JSONObject, ParsingEnvironment, Expression<Uri>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$REFERER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123468f(), env.getLogger(), env, TypeHelpersKt.f135655e);
            }
        };
        f144249B = new Function3<String, JSONObject, ParsingEnvironment, DivActionTyped>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$TYPED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivActionTyped invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivActionTyped) JsonParser.m123345C(json, key, DivActionTyped.INSTANCE.m124763b(), env.getLogger(), env);
            }
        };
        f144250C = new Function3<String, JSONObject, ParsingEnvironment, Expression<Uri>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$URL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123468f(), env.getLogger(), env, TypeHelpersKt.f135655e);
            }
        };
        f144251D = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$VISIBILITY_DURATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivVisibilityActionTemplate.f144262s, env.getLogger(), env, DivVisibilityActionTemplate.f144257n, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivVisibilityActionTemplate.f144257n : expressionM123354L;
            }
        };
        f144252E = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$VISIBILITY_PERCENTAGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivVisibilityActionTemplate.f144264u, env.getLogger(), env, DivVisibilityActionTemplate.f144258o, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivVisibilityActionTemplate.f144258o : expressionM123354L;
            }
        };
        f144253F = new Function2<ParsingEnvironment, JSONObject, DivVisibilityActionTemplate>() { // from class: com.yandex.div2.DivVisibilityActionTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityActionTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivVisibilityActionTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivVisibilityActionTemplate(ParsingEnvironment env, DivVisibilityActionTemplate divVisibilityActionTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "download_callbacks", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.downloadCallbacks : null, DivDownloadCallbacksTemplate.INSTANCE.m125604a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.downloadCallbacks = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "is_enabled", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.isEnabled : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.isEnabled = fieldM123439w;
        Field fieldM123426j = JsonTemplateParser.m123426j(json, "log_id", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.logId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
        this.logId = fieldM123426j;
        Field field = divVisibilityActionTemplate != null ? divVisibilityActionTemplate.logLimit : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f144259p;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "log_limit", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.logLimit = fieldM123438v;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "payload", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.payload : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, …nt?.payload, logger, env)");
        this.payload = fieldM123431o;
        Field field2 = divVisibilityActionTemplate != null ? divVisibilityActionTemplate.referer : null;
        Function1 function1M123468f = ParsingConvertersKt.m123468f();
        TypeHelper typeHelper2 = TypeHelpersKt.f135655e;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "referer", z2, field2, function1M123468f, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_URI)");
        this.referer = fieldM123439w2;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "typed", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.typed : null, DivActionTypedTemplate.INSTANCE.m124778a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.typed = fieldM123435s2;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "url", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.url : null, ParsingConvertersKt.m123468f(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_URI)");
        this.url = fieldM123439w3;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "visibility_duration", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.visibilityDuration : null, ParsingConvertersKt.m123466d(), f144261r, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.visibilityDuration = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "visibility_percentage", z2, divVisibilityActionTemplate != null ? divVisibilityActionTemplate.visibilityPercentage : null, ParsingConvertersKt.m123466d(), f144263t, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.visibilityPercentage = fieldM123438v3;
    }

    public /* synthetic */ DivVisibilityActionTemplate(ParsingEnvironment parsingEnvironment, DivVisibilityActionTemplate divVisibilityActionTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divVisibilityActionTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m129705h(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m129706i(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m129707j(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m129708k(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m129709l(long j3) {
        return j3 > 0 && j3 <= 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m129710m(long j3) {
        return j3 > 0 && j3 <= 100;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "download_callbacks", this.downloadCallbacks);
        JsonTemplateParserKt.m123447e(jSONObject, "is_enabled", this.isEnabled);
        JsonTemplateParserKt.m123447e(jSONObject, "log_id", this.logId);
        JsonTemplateParserKt.m123447e(jSONObject, "log_limit", this.logLimit);
        JsonTemplateParserKt.m123446d(jSONObject, "payload", this.payload, null, 4, null);
        JsonTemplateParserKt.m123448f(jSONObject, "referer", this.referer, ParsingConvertersKt.m123469g());
        JsonTemplateParserKt.m123451i(jSONObject, "typed", this.typed);
        JsonTemplateParserKt.m123448f(jSONObject, "url", this.url, ParsingConvertersKt.m123469g());
        JsonTemplateParserKt.m123447e(jSONObject, "visibility_duration", this.visibilityDuration);
        JsonTemplateParserKt.m123447e(jSONObject, "visibility_percentage", this.visibilityPercentage);
        return jSONObject;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public DivVisibilityAction mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivDownloadCallbacks divDownloadCallbacks = (DivDownloadCallbacks) FieldKt.m123518h(this.downloadCallbacks, env, "download_callbacks", rawData, f144265v);
        Expression expression = (Expression) FieldKt.m123515e(this.isEnabled, env, "is_enabled", rawData, f144266w);
        if (expression == null) {
            expression = f144255l;
        }
        Expression expression2 = expression;
        Expression expression3 = (Expression) FieldKt.m123512b(this.logId, env, "log_id", rawData, f144267x);
        Expression expression4 = (Expression) FieldKt.m123515e(this.logLimit, env, "log_limit", rawData, f144268y);
        if (expression4 == null) {
            expression4 = f144256m;
        }
        Expression expression5 = expression4;
        JSONObject jSONObject = (JSONObject) FieldKt.m123515e(this.payload, env, "payload", rawData, f144269z);
        Expression expression6 = (Expression) FieldKt.m123515e(this.referer, env, "referer", rawData, f144248A);
        DivActionTyped divActionTyped = (DivActionTyped) FieldKt.m123518h(this.typed, env, "typed", rawData, f144249B);
        Expression expression7 = (Expression) FieldKt.m123515e(this.url, env, "url", rawData, f144250C);
        Expression expression8 = (Expression) FieldKt.m123515e(this.visibilityDuration, env, "visibility_duration", rawData, f144251D);
        if (expression8 == null) {
            expression8 = f144257n;
        }
        Expression expression9 = expression8;
        Expression expression10 = (Expression) FieldKt.m123515e(this.visibilityPercentage, env, "visibility_percentage", rawData, f144252E);
        if (expression10 == null) {
            expression10 = f144258o;
        }
        return new DivVisibilityAction(divDownloadCallbacks, expression2, expression3, expression5, jSONObject, expression6, divActionTyped, expression7, expression9, expression10);
    }
}

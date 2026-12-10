package com.yandex.div2;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001c\b\u0016\u0018\u0000 22\u00020\u00012\u00020\u00022\u00020\u0003:\u00013B\u009f\u0001\b\u0007\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\n\u0010\"R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u001f\u0010\"R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001cR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b%\u0010\"R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b$\u0010+R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010\"R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001eR\u0018\u00101\u001a\u0004\u0018\u00010\u00188\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, m150671d2 = {"Lcom/yandex/div2/DivDisappearAction;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivSightAction;", "Lcom/yandex/div/json/expressions/Expression;", "", "disappearDuration", "Lcom/yandex/div2/DivDownloadCallbacks;", "downloadCallbacks", "", "isEnabled", "", "logId", "logLimit", "Lorg/json/JSONObject;", "payload", "Landroid/net/Uri;", "referer", "Lcom/yandex/div2/DivActionTyped;", "typed", "url", "visibilityPercentage", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivDownloadCallbacks;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lorg/json/JSONObject;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivActionTyped;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div2/DivDownloadCallbacks;", "()Lcom/yandex/div2/DivDownloadCallbacks;", "()Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "Lorg/json/JSONObject;", "getPayload", "g", "h", "Lcom/yandex/div2/DivActionTyped;", "()Lcom/yandex/div2/DivActionTyped;", "i", "getUrl", "j", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/Integer;", "_hash", "l", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivDisappearAction implements JSONSerializable, Hashable, DivSightAction {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    private static final Expression f138258m;

    /* JADX INFO: renamed from: n */
    private static final Expression f138259n;

    /* JADX INFO: renamed from: o */
    private static final Expression f138260o;

    /* JADX INFO: renamed from: p */
    private static final Expression f138261p;

    /* JADX INFO: renamed from: q */
    private static final ValueValidator f138262q;

    /* JADX INFO: renamed from: r */
    private static final ValueValidator f138263r;

    /* JADX INFO: renamed from: s */
    private static final ValueValidator f138264s;

    /* JADX INFO: renamed from: t */
    private static final Function2 f138265t;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression disappearDuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivDownloadCallbacks downloadCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Expression isEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Expression logId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Expression logLimit;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final JSONObject payload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Expression referer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final DivActionTyped typed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Expression url;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Expression visibilityPercentage;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivDisappearAction$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivDisappearAction;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivDisappearAction;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "DISAPPEAR_DURATION_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "DISAPPEAR_DURATION_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "IS_ENABLED_DEFAULT_VALUE", "LOG_LIMIT_DEFAULT_VALUE", "LOG_LIMIT_VALIDATOR", "VISIBILITY_PERCENTAGE_DEFAULT_VALUE", "VISIBILITY_PERCENTAGE_VALIDATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivDisappearAction m125562a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivDisappearAction.f138262q;
            Expression expression = DivDisappearAction.f138258m;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123354L = JsonParser.m123354L(json, "disappear_duration", function1M123466d, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivDisappearAction.f138258m;
            }
            Expression expression2 = expressionM123354L;
            DivDownloadCallbacks divDownloadCallbacks = (DivDownloadCallbacks) JsonParser.m123345C(json, "download_callbacks", DivDownloadCallbacks.INSTANCE.m125600b(), logger, env);
            Expression expressionM123356N = JsonParser.m123356N(json, "is_enabled", ParsingConvertersKt.m123463a(), logger, env, DivDisappearAction.f138259n, TypeHelpersKt.f135651a);
            if (expressionM123356N == null) {
                expressionM123356N = DivDisappearAction.f138259n;
            }
            Expression expression3 = expressionM123356N;
            Expression expressionM123383u = JsonParser.m123383u(json, "log_id", logger, env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"lo… env, TYPE_HELPER_STRING)");
            Expression expressionM123354L2 = JsonParser.m123354L(json, "log_limit", ParsingConvertersKt.m123466d(), DivDisappearAction.f138263r, logger, env, DivDisappearAction.f138260o, typeHelper);
            if (expressionM123354L2 == null) {
                expressionM123354L2 = DivDisappearAction.f138260o;
            }
            Expression expression4 = expressionM123354L2;
            JSONObject jSONObject = (JSONObject) JsonParser.m123347E(json, "payload", logger, env);
            Function1 function1M123468f = ParsingConvertersKt.m123468f();
            TypeHelper typeHelper2 = TypeHelpersKt.f135655e;
            Expression expressionM123355M = JsonParser.m123355M(json, "referer", function1M123468f, logger, env, typeHelper2);
            DivActionTyped divActionTyped = (DivActionTyped) JsonParser.m123345C(json, "typed", DivActionTyped.INSTANCE.m124763b(), logger, env);
            Expression expressionM123355M2 = JsonParser.m123355M(json, "url", ParsingConvertersKt.m123468f(), logger, env, typeHelper2);
            Expression expressionM123354L3 = JsonParser.m123354L(json, "visibility_percentage", ParsingConvertersKt.m123466d(), DivDisappearAction.f138264s, logger, env, DivDisappearAction.f138261p, typeHelper);
            if (expressionM123354L3 == null) {
                expressionM123354L3 = DivDisappearAction.f138261p;
            }
            return new DivDisappearAction(expression2, divDownloadCallbacks, expression3, expressionM123383u, expression4, jSONObject, expressionM123355M, divActionTyped, expressionM123355M2, expressionM123354L3);
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m125563b() {
            return DivDisappearAction.f138265t;
        }
    }

    static {
        Expression.Companion companion = Expression.INSTANCE;
        f138258m = companion.m124188a(800L);
        f138259n = companion.m124188a(Boolean.TRUE);
        f138260o = companion.m124188a(1L);
        f138261p = companion.m124188a(0L);
        f138262q = new ValueValidator() { // from class: com.yandex.div2.d2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivDisappearAction.m125546j(((Long) obj).longValue());
            }
        };
        f138263r = new ValueValidator() { // from class: com.yandex.div2.e2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivDisappearAction.m125547k(((Long) obj).longValue());
            }
        };
        f138264s = new ValueValidator() { // from class: com.yandex.div2.f2
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivDisappearAction.m125548l(((Long) obj).longValue());
            }
        };
        f138265t = new Function2<ParsingEnvironment, JSONObject, DivDisappearAction>() { // from class: com.yandex.div2.DivDisappearAction$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDisappearAction invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivDisappearAction.INSTANCE.m125562a(env, it);
            }
        };
    }

    public DivDisappearAction(Expression disappearDuration, DivDownloadCallbacks divDownloadCallbacks, Expression isEnabled, Expression logId, Expression logLimit, JSONObject jSONObject, Expression expression, DivActionTyped divActionTyped, Expression expression2, Expression visibilityPercentage) {
        Intrinsics.m151744j(disappearDuration, "disappearDuration");
        Intrinsics.m151744j(isEnabled, "isEnabled");
        Intrinsics.m151744j(logId, "logId");
        Intrinsics.m151744j(logLimit, "logLimit");
        Intrinsics.m151744j(visibilityPercentage, "visibilityPercentage");
        this.disappearDuration = disappearDuration;
        this.downloadCallbacks = divDownloadCallbacks;
        this.isEnabled = isEnabled;
        this.logId = logId;
        this.logLimit = logLimit;
        this.payload = jSONObject;
        this.referer = expression;
        this.typed = divActionTyped;
        this.url = expression2;
        this.visibilityPercentage = visibilityPercentage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m125546j(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m125547k(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m125548l(long j3) {
        return j3 >= 0 && j3 < 100;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: a, reason: from getter */
    public DivDownloadCallbacks getDownloadCallbacks() {
        return this.downloadCallbacks;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: b, reason: from getter */
    public Expression getLogId() {
        return this.logId;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.disappearDuration.hashCode();
        DivDownloadCallbacks downloadCallbacks = getDownloadCallbacks();
        int iMo122799c = iHashCode + (downloadCallbacks != null ? downloadCallbacks.mo122799c() : 0) + getIsEnabled().hashCode() + getLogId().hashCode() + getLogLimit().hashCode();
        JSONObject payload = getPayload();
        int iHashCode2 = iMo122799c + (payload != null ? payload.hashCode() : 0);
        Expression referer = getReferer();
        int iHashCode3 = iHashCode2 + (referer != null ? referer.hashCode() : 0);
        DivActionTyped typed = getTyped();
        int iMo122799c2 = iHashCode3 + (typed != null ? typed.mo122799c() : 0);
        Expression url = getUrl();
        int iHashCode4 = iMo122799c2 + (url != null ? url.hashCode() : 0) + this.visibilityPercentage.hashCode();
        this._hash = Integer.valueOf(iHashCode4);
        return iHashCode4;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: d, reason: from getter */
    public Expression getLogLimit() {
        return this.logLimit;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: e, reason: from getter */
    public DivActionTyped getTyped() {
        return this.typed;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: f, reason: from getter */
    public Expression getReferer() {
        return this.referer;
    }

    @Override // com.yandex.div2.DivSightAction
    public JSONObject getPayload() {
        return this.payload;
    }

    @Override // com.yandex.div2.DivSightAction
    public Expression getUrl() {
        return this.url;
    }

    @Override // com.yandex.div2.DivSightAction
    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public Expression getIsEnabled() {
        return this.isEnabled;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123402i(jSONObject, "disappear_duration", this.disappearDuration);
        DivDownloadCallbacks downloadCallbacks = getDownloadCallbacks();
        if (downloadCallbacks != null) {
            jSONObject.put("download_callbacks", downloadCallbacks.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "is_enabled", getIsEnabled());
        JsonParserKt.m123402i(jSONObject, "log_id", getLogId());
        JsonParserKt.m123402i(jSONObject, "log_limit", getLogLimit());
        JsonParserKt.m123401h(jSONObject, "payload", getPayload(), null, 4, null);
        JsonParserKt.m123403j(jSONObject, "referer", getReferer(), ParsingConvertersKt.m123469g());
        DivActionTyped typed = getTyped();
        if (typed != null) {
            jSONObject.put("typed", typed.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "url", getUrl(), ParsingConvertersKt.m123469g());
        JsonParserKt.m123402i(jSONObject, "visibility_percentage", this.visibilityPercentage);
        return jSONObject;
    }
}

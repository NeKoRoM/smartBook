package com.yandex.div2;

import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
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
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 )2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001*B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0015R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001c0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0015¨\u0006+"}, m150671d2 = {"Lcom/yandex/div2/DivTooltipTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTooltip;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTooltipTemplate;ZLorg/json/JSONObject;)V", "rawData", "j", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTooltip;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAnimationTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "animationIn", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "animationOut", "Lcom/yandex/div2/DivTemplate;", "c", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, IronSourceConstants.EVENTS_DURATION, "", "e", "id", "Lcom/yandex/div2/DivPointTemplate;", "f", "offset", "Lcom/yandex/div2/DivTooltip$Position;", "g", C14170v8.h.f104147L, "h", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivTooltipTemplate implements JSONSerializable, JsonTemplate<DivTooltip> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final Expression f143763i = Expression.INSTANCE.m124188a(Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));

    /* JADX INFO: renamed from: j */
    private static final TypeHelper f143764j = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivTooltip.Position.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$TYPE_HELPER_POSITION$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object it) {
            Intrinsics.m151744j(it, "it");
            return Boolean.valueOf(it instanceof DivTooltip.Position);
        }
    });

    /* JADX INFO: renamed from: k */
    private static final ValueValidator f143765k = new ValueValidator() { // from class: com.yandex.div2.zh
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivTooltipTemplate.m129358d(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: l */
    private static final ValueValidator f143766l = new ValueValidator() { // from class: com.yandex.div2.ai
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivTooltipTemplate.m129359e(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: m */
    private static final Function3 f143767m = new Function3<String, JSONObject, ParsingEnvironment, DivAnimation>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$ANIMATION_IN_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivAnimation invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return (DivAnimation) JsonParser.m123345C(json, key, DivAnimation.INSTANCE.m124812b(), env.getLogger(), env);
        }
    };

    /* JADX INFO: renamed from: n */
    private static final Function3 f143768n = new Function3<String, JSONObject, ParsingEnvironment, DivAnimation>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$ANIMATION_OUT_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivAnimation invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return (DivAnimation) JsonParser.m123345C(json, key, DivAnimation.INSTANCE.m124812b(), env.getLogger(), env);
        }
    };

    /* JADX INFO: renamed from: o */
    private static final Function3 f143769o = new Function3<String, JSONObject, ParsingEnvironment, Div>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$DIV_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Div invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Object objM123381s = JsonParser.m123381s(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
            Intrinsics.m151743i(objM123381s, "read(json, key, Div.CREATOR, env.logger, env)");
            return (Div) objM123381s;
        }
    };

    /* JADX INFO: renamed from: p */
    private static final Function3 f143770p = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$DURATION_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTooltipTemplate.f143766l, env.getLogger(), env, DivTooltipTemplate.f143763i, TypeHelpersKt.f135652b);
            return expressionM123354L == null ? DivTooltipTemplate.f143763i : expressionM123354L;
        }
    };

    /* JADX INFO: renamed from: q */
    private static final Function3 f143771q = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$ID_READER$1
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

    /* JADX INFO: renamed from: r */
    private static final Function3 f143772r = new Function3<String, JSONObject, ParsingEnvironment, DivPoint>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$OFFSET_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivPoint invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return (DivPoint) JsonParser.m123345C(json, key, DivPoint.INSTANCE.m127535b(), env.getLogger(), env);
        }
    };

    /* JADX INFO: renamed from: s */
    private static final Function3 f143773s = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivTooltip.Position>>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$POSITION_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123385w = JsonParser.m123385w(json, key, DivTooltip.Position.INSTANCE.m129352a(), env.getLogger(), env, DivTooltipTemplate.f143764j);
            Intrinsics.m151743i(expressionM123385w, "readExpression(json, key…nv, TYPE_HELPER_POSITION)");
            return expressionM123385w;
        }
    };

    /* JADX INFO: renamed from: t */
    private static final Function2 f143774t = new Function2<ParsingEnvironment, JSONObject, DivTooltipTemplate>() { // from class: com.yandex.div2.DivTooltipTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivTooltipTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivTooltipTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field animationIn;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field animationOut;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field div;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field duration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field offset;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field position;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivTooltipTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTooltipTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "DURATION_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "DURATION_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "DURATION_VALIDATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivTooltip$Position;", "TYPE_HELPER_POSITION", "Lcom/yandex/div/internal/parser/TypeHelper;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Function2 m129365a() {
            return DivTooltipTemplate.f143774t;
        }
    }

    public DivTooltipTemplate(ParsingEnvironment env, DivTooltipTemplate divTooltipTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divTooltipTemplate != null ? divTooltipTemplate.animationIn : null;
        DivAnimationTemplate.Companion companion = DivAnimationTemplate.INSTANCE;
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "animation_in", z2, field, companion.m124848a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.animationIn = fieldM123435s;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "animation_out", z2, divTooltipTemplate != null ? divTooltipTemplate.animationOut : null, companion.m124848a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.animationOut = fieldM123435s2;
        Field fieldM123424h = JsonTemplateParser.m123424h(json, TtmlNode.TAG_DIV, z2, divTooltipTemplate != null ? divTooltipTemplate.div : null, DivTemplate.INSTANCE.m128843a(), logger, env);
        Intrinsics.m151743i(fieldM123424h, "readField(json, \"div\", t…ate.CREATOR, logger, env)");
        this.div = fieldM123424h;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, IronSourceConstants.EVENTS_DURATION, z2, divTooltipTemplate != null ? divTooltipTemplate.duration : null, ParsingConvertersKt.m123466d(), f143765k, logger, env, TypeHelpersKt.f135652b);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.duration = fieldM123438v;
        Field fieldM123420d = JsonTemplateParser.m123420d(json, "id", z2, divTooltipTemplate != null ? divTooltipTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123420d, "readField(json, \"id\", to… parent?.id, logger, env)");
        this.id = fieldM123420d;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "offset", z2, divTooltipTemplate != null ? divTooltipTemplate.offset : null, DivPointTemplate.INSTANCE.m127539a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.offset = fieldM123435s3;
        Field fieldM123428l = JsonTemplateParser.m123428l(json, C14170v8.h.f104147L, z2, divTooltipTemplate != null ? divTooltipTemplate.position : null, DivTooltip.Position.INSTANCE.m129352a(), logger, env, f143764j);
        Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…nv, TYPE_HELPER_POSITION)");
        this.position = fieldM123428l;
    }

    public /* synthetic */ DivTooltipTemplate(ParsingEnvironment parsingEnvironment, DivTooltipTemplate divTooltipTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divTooltipTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m129358d(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m129359e(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public DivTooltip mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAnimation divAnimation = (DivAnimation) FieldKt.m123518h(this.animationIn, env, "animation_in", rawData, f143767m);
        DivAnimation divAnimation2 = (DivAnimation) FieldKt.m123518h(this.animationOut, env, "animation_out", rawData, f143768n);
        Div div = (Div) FieldKt.m123521k(this.div, env, TtmlNode.TAG_DIV, rawData, f143769o);
        Expression expression = (Expression) FieldKt.m123515e(this.duration, env, IronSourceConstants.EVENTS_DURATION, rawData, f143770p);
        if (expression == null) {
            expression = f143763i;
        }
        return new DivTooltip(divAnimation, divAnimation2, div, expression, (String) FieldKt.m123512b(this.id, env, "id", rawData, f143771q), (DivPoint) FieldKt.m123518h(this.offset, env, "offset", rawData, f143772r), (Expression) FieldKt.m123512b(this.position, env, C14170v8.h.f104147L, rawData, f143773s));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "animation_in", this.animationIn);
        JsonTemplateParserKt.m123451i(jSONObject, "animation_out", this.animationOut);
        JsonTemplateParserKt.m123451i(jSONObject, TtmlNode.TAG_DIV, this.div);
        JsonTemplateParserKt.m123447e(jSONObject, IronSourceConstants.EVENTS_DURATION, this.duration);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "offset", this.offset);
        JsonTemplateParserKt.m123448f(jSONObject, C14170v8.h.f104147L, this.position, new Function1<DivTooltip.Position, String>() { // from class: com.yandex.div2.DivTooltipTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivTooltip.Position v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTooltip.Position.INSTANCE.m129353b(v2);
            }
        });
        return jSONObject;
    }
}

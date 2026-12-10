package com.yandex.div2;

import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\"Bc\b\u0007\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0016\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivTimer;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div/json/expressions/Expression;", "", IronSourceConstants.EVENTS_DURATION, "", "Lcom/yandex/div2/DivAction;", "endActions", "", "id", "tickActions", "tickInterval", "valueVariable", "<init>", "(Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;Ljava/lang/String;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "Ljava/lang/Integer;", "_hash", "h", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivTimer implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final Expression f143694i = Expression.INSTANCE.m124188a(0L);

    /* JADX INFO: renamed from: j */
    private static final ValueValidator f143695j = new ValueValidator() { // from class: com.yandex.div2.sh
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivTimer.m129309d(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: k */
    private static final ValueValidator f143696k = new ValueValidator() { // from class: com.yandex.div2.th
        @Override // com.yandex.div.internal.parser.ValueValidator
        /* JADX INFO: renamed from: a */
        public final boolean mo123489a(Object obj) {
            return DivTimer.m129310e(((Long) obj).longValue());
        }
    };

    /* JADX INFO: renamed from: l */
    private static final Function2 f143697l = new Function2<ParsingEnvironment, JSONObject, DivTimer>() { // from class: com.yandex.div2.DivTimer$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivTimer invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivTimer.INSTANCE.m129315a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Expression duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List endActions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List tickActions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Expression tickInterval;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String valueVariable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivTimer$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivTimer;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTimer;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "DURATION_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "DURATION_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "TICK_INTERVAL_VALIDATOR", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivTimer m129315a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = DivTimer.f143695j;
            Expression expression = DivTimer.f143694i;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Expression expressionM123354L = JsonParser.m123354L(json, IronSourceConstants.EVENTS_DURATION, function1M123466d, valueValidator, logger, env, expression, typeHelper);
            if (expressionM123354L == null) {
                expressionM123354L = DivTimer.f143694i;
            }
            Expression expression2 = expressionM123354L;
            DivAction.Companion companion = DivAction.INSTANCE;
            List listM123362T = JsonParser.m123362T(json, "end_actions", companion.m124647b(), logger, env);
            Object objM123377o = JsonParser.m123377o(json, "id", logger, env);
            Intrinsics.m151743i(objM123377o, "read(json, \"id\", logger, env)");
            return new DivTimer(expression2, listM123362T, (String) objM123377o, JsonParser.m123362T(json, "tick_actions", companion.m124647b(), logger, env), JsonParser.m123353K(json, "tick_interval", ParsingConvertersKt.m123466d(), DivTimer.f143696k, logger, env, typeHelper), (String) JsonParser.m123347E(json, "value_variable", logger, env));
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m129316b() {
            return DivTimer.f143697l;
        }
    }

    public DivTimer(Expression duration, List list, String id, List list2, Expression expression, String str) {
        Intrinsics.m151744j(duration, "duration");
        Intrinsics.m151744j(id, "id");
        this.duration = duration;
        this.endActions = list;
        this.id = id;
        this.tickActions = list2;
        this.tickInterval = expression;
        this.valueVariable = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m129309d(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m129310e(long j3) {
        return j3 > 0;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        int iMo122799c;
        int iMo122799c2;
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode() + this.duration.hashCode();
        List list = this.endActions;
        if (list != null) {
            Iterator it = list.iterator();
            iMo122799c = 0;
            while (it.hasNext()) {
                iMo122799c += ((DivAction) it.next()).mo122799c();
            }
        } else {
            iMo122799c = 0;
        }
        int iHashCode2 = iHashCode + iMo122799c + this.id.hashCode();
        List list2 = this.tickActions;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            iMo122799c2 = 0;
            while (it2.hasNext()) {
                iMo122799c2 += ((DivAction) it2.next()).mo122799c();
            }
        } else {
            iMo122799c2 = 0;
        }
        int i3 = iHashCode2 + iMo122799c2;
        Expression expression = this.tickInterval;
        int iHashCode3 = i3 + (expression != null ? expression.hashCode() : 0);
        String str = this.valueVariable;
        int iHashCode4 = iHashCode3 + (str != null ? str.hashCode() : 0);
        this._hash = Integer.valueOf(iHashCode4);
        return iHashCode4;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonParserKt.m123402i(jSONObject, IronSourceConstants.EVENTS_DURATION, this.duration);
        JsonParserKt.m123399f(jSONObject, "end_actions", this.endActions);
        JsonParserKt.m123401h(jSONObject, "id", this.id, null, 4, null);
        JsonParserKt.m123399f(jSONObject, "tick_actions", this.tickActions);
        JsonParserKt.m123402i(jSONObject, "tick_interval", this.tickInterval);
        JsonParserKt.m123401h(jSONObject, "value_variable", this.valueVariable, null, 4, null);
        return jSONObject;
    }
}

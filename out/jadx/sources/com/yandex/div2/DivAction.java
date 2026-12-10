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
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\b\u0016\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0003012B¥\u0001\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010!R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010!R\u0018\u0010.\u001a\u0004\u0018\u00010\u00198\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, m150671d2 = {"Lcom/yandex/div2/DivAction;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivDownloadCallbacks;", "downloadCallbacks", "Lcom/yandex/div/json/expressions/Expression;", "", "isEnabled", "", "logId", "Landroid/net/Uri;", "logUrl", "", "Lcom/yandex/div2/DivAction$MenuItem;", "menuItems", "Lorg/json/JSONObject;", "payload", "referer", "Lcom/yandex/div2/DivAction$Target;", "target", "Lcom/yandex/div2/DivActionTyped;", "typed", "url", "<init>", "(Lcom/yandex/div2/DivDownloadCallbacks;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Ljava/util/List;Lorg/json/JSONObject;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div2/DivActionTyped;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivDownloadCallbacks;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Ljava/util/List;", "f", "Lorg/json/JSONObject;", "g", "h", "i", "Lcom/yandex/div2/DivActionTyped;", "j", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/Integer;", "_hash", "l", "Companion", "MenuItem", "Target", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class DivAction implements JSONSerializable, Hashable {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    private static final Expression f136967m = Expression.INSTANCE.m124188a(Boolean.TRUE);

    /* JADX INFO: renamed from: n */
    private static final TypeHelper f136968n = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(Target.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivAction$Companion$TYPE_HELPER_TARGET$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object it) {
            Intrinsics.m151744j(it, "it");
            return Boolean.valueOf(it instanceof DivAction.Target);
        }
    });

    /* JADX INFO: renamed from: o */
    private static final Function2 f136969o = new Function2<ParsingEnvironment, JSONObject, DivAction>() { // from class: com.yandex.div2.DivAction$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivAction invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return DivAction.INSTANCE.m124646a(env, it);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DivDownloadCallbacks downloadCallbacks;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Expression isEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Expression logId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Expression logUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List menuItems;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final JSONObject payload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Expression referer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Expression target;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final DivActionTyped typed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Expression url;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Integer _hash;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div2/DivAction$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivAction;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivAction;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "IS_ENABLED_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivAction$Target;", "TYPE_HELPER_TARGET", "Lcom/yandex/div/internal/parser/TypeHelper;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DivAction m124646a(ParsingEnvironment env, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            DivDownloadCallbacks divDownloadCallbacks = (DivDownloadCallbacks) JsonParser.m123345C(json, "download_callbacks", DivDownloadCallbacks.INSTANCE.m125600b(), logger, env);
            Expression expressionM123356N = JsonParser.m123356N(json, "is_enabled", ParsingConvertersKt.m123463a(), logger, env, DivAction.f136967m, TypeHelpersKt.f135651a);
            if (expressionM123356N == null) {
                expressionM123356N = DivAction.f136967m;
            }
            Expression expressionM123383u = JsonParser.m123383u(json, "log_id", logger, env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"lo… env, TYPE_HELPER_STRING)");
            Function1 function1M123468f = ParsingConvertersKt.m123468f();
            TypeHelper typeHelper = TypeHelpersKt.f135655e;
            return new DivAction(divDownloadCallbacks, expressionM123356N, expressionM123383u, JsonParser.m123355M(json, "log_url", function1M123468f, logger, env, typeHelper), JsonParser.m123362T(json, "menu_items", MenuItem.INSTANCE.m124652b(), logger, env), (JSONObject) JsonParser.m123347E(json, "payload", logger, env), JsonParser.m123355M(json, "referer", ParsingConvertersKt.m123468f(), logger, env, typeHelper), JsonParser.m123355M(json, "target", Target.INSTANCE.m124657a(), logger, env, DivAction.f136968n), (DivActionTyped) JsonParser.m123345C(json, "typed", DivActionTyped.INSTANCE.m124763b(), logger, env), JsonParser.m123355M(json, "url", ParsingConvertersKt.m123468f(), logger, env, typeHelper));
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m124647b() {
            return DivAction.f136969o;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB5\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div2/DivAction$MenuItem;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/data/Hashable;", "Lcom/yandex/div2/DivAction;", "action", "", "actions", "Lcom/yandex/div/json/expressions/Expression;", "", "text", "<init>", "(Lcom/yandex/div2/DivAction;Ljava/util/List;Lcom/yandex/div/json/expressions/Expression;)V", "", "c", "()I", "Lorg/json/JSONObject;", "u", "()Lorg/json/JSONObject;", "a", "Lcom/yandex/div2/DivAction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Integer;", "_hash", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static class MenuItem implements JSONSerializable, Hashable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: f */
        private static final Function2 f136984f = new Function2<ParsingEnvironment, JSONObject, MenuItem>() { // from class: com.yandex.div2.DivAction$MenuItem$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction.MenuItem invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return DivAction.MenuItem.INSTANCE.m124651a(env, it);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DivAction action;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List actions;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Expression text;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Integer _hash;

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\t\u0010\nR)\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivAction$MenuItem$Companion;", "", "<init>", "()V", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "Lorg/json/JSONObject;", "json", "Lcom/yandex/div2/DivAction$MenuItem;", "a", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivAction$MenuItem;", "Lkotlin/Function2;", "CREATOR", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final MenuItem m124651a(ParsingEnvironment env, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Companion companion = DivAction.INSTANCE;
                DivAction divAction = (DivAction) JsonParser.m123345C(json, "action", companion.m124647b(), logger, env);
                List listM123362T = JsonParser.m123362T(json, "actions", companion.m124647b(), logger, env);
                Expression expressionM123383u = JsonParser.m123383u(json, "text", logger, env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, \"te… env, TYPE_HELPER_STRING)");
                return new MenuItem(divAction, listM123362T, expressionM123383u);
            }

            /* JADX INFO: renamed from: b */
            public final Function2 m124652b() {
                return MenuItem.f136984f;
            }
        }

        public MenuItem(DivAction divAction, List list, Expression text) {
            Intrinsics.m151744j(text, "text");
            this.action = divAction;
            this.actions = list;
            this.text = text;
        }

        @Override // com.yandex.div.data.Hashable
        /* JADX INFO: renamed from: c */
        public int mo122799c() {
            Integer num = this._hash;
            if (num != null) {
                return num.intValue();
            }
            int iHashCode = Reflection.m151767b(getClass()).hashCode();
            DivAction divAction = this.action;
            int iMo122799c = 0;
            int iMo122799c2 = iHashCode + (divAction != null ? divAction.mo122799c() : 0);
            List list = this.actions;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    iMo122799c += ((DivAction) it.next()).mo122799c();
                }
            }
            int iHashCode2 = iMo122799c2 + iMo122799c + this.text.hashCode();
            this._hash = Integer.valueOf(iHashCode2);
            return iHashCode2;
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            DivAction divAction = this.action;
            if (divAction != null) {
                jSONObject.put("action", divAction.mo124139u());
            }
            JsonParserKt.m123399f(jSONObject, "actions", this.actions);
            JsonParserKt.m123402i(jSONObject, "text", this.text);
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivAction$Target;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Converter", "f", "g", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum Target {
        SELF("_self"),
        BLANK("_blank");


        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function1 f136991d = new Function1<String, Target>() { // from class: com.yandex.div2.DivAction$Target$Converter$FROM_STRING$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction.Target invoke(String string) {
                Intrinsics.m151744j(string, "string");
                DivAction.Target target = DivAction.Target.SELF;
                if (Intrinsics.m151739e(string, target.value)) {
                    return target;
                }
                DivAction.Target target2 = DivAction.Target.BLANK;
                if (Intrinsics.m151739e(string, target2.value)) {
                    return target2;
                }
                return null;
            }
        };

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        /* JADX INFO: renamed from: com.yandex.div2.DivAction$Target$Converter, reason: from kotlin metadata */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div2/DivAction$Target$Converter;", "", "<init>", "()V", "Lcom/yandex/div2/DivAction$Target;", "obj", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div2/DivAction$Target;)Ljava/lang/String;", "Lkotlin/Function1;", "FROM_STRING", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function1 m124657a() {
                return Target.f136991d;
            }

            /* JADX INFO: renamed from: b */
            public final String m124658b(Target obj) {
                Intrinsics.m151744j(obj, "obj");
                return obj.value;
            }
        }

        Target(String str) {
            this.value = str;
        }
    }

    public DivAction(DivDownloadCallbacks divDownloadCallbacks, Expression isEnabled, Expression logId, Expression expression, List list, JSONObject jSONObject, Expression expression2, Expression expression3, DivActionTyped divActionTyped, Expression expression4) {
        Intrinsics.m151744j(isEnabled, "isEnabled");
        Intrinsics.m151744j(logId, "logId");
        this.downloadCallbacks = divDownloadCallbacks;
        this.isEnabled = isEnabled;
        this.logId = logId;
        this.logUrl = expression;
        this.menuItems = list;
        this.payload = jSONObject;
        this.referer = expression2;
        this.target = expression3;
        this.typed = divActionTyped;
        this.url = expression4;
    }

    @Override // com.yandex.div.data.Hashable
    /* JADX INFO: renamed from: c */
    public int mo122799c() {
        int iMo122799c;
        Integer num = this._hash;
        if (num != null) {
            return num.intValue();
        }
        int iHashCode = Reflection.m151767b(getClass()).hashCode();
        DivDownloadCallbacks divDownloadCallbacks = this.downloadCallbacks;
        int iMo122799c2 = iHashCode + (divDownloadCallbacks != null ? divDownloadCallbacks.mo122799c() : 0) + this.isEnabled.hashCode() + this.logId.hashCode();
        Expression expression = this.logUrl;
        int iHashCode2 = iMo122799c2 + (expression != null ? expression.hashCode() : 0);
        List list = this.menuItems;
        if (list != null) {
            Iterator it = list.iterator();
            iMo122799c = 0;
            while (it.hasNext()) {
                iMo122799c += ((MenuItem) it.next()).mo122799c();
            }
        } else {
            iMo122799c = 0;
        }
        int i3 = iHashCode2 + iMo122799c;
        JSONObject jSONObject = this.payload;
        int iHashCode3 = i3 + (jSONObject != null ? jSONObject.hashCode() : 0);
        Expression expression2 = this.referer;
        int iHashCode4 = iHashCode3 + (expression2 != null ? expression2.hashCode() : 0);
        Expression expression3 = this.target;
        int iHashCode5 = iHashCode4 + (expression3 != null ? expression3.hashCode() : 0);
        DivActionTyped divActionTyped = this.typed;
        int iMo122799c3 = iHashCode5 + (divActionTyped != null ? divActionTyped.mo122799c() : 0);
        Expression expression4 = this.url;
        int iHashCode6 = iMo122799c3 + (expression4 != null ? expression4.hashCode() : 0);
        this._hash = Integer.valueOf(iHashCode6);
        return iHashCode6;
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        DivDownloadCallbacks divDownloadCallbacks = this.downloadCallbacks;
        if (divDownloadCallbacks != null) {
            jSONObject.put("download_callbacks", divDownloadCallbacks.mo124139u());
        }
        JsonParserKt.m123402i(jSONObject, "is_enabled", this.isEnabled);
        JsonParserKt.m123402i(jSONObject, "log_id", this.logId);
        JsonParserKt.m123403j(jSONObject, "log_url", this.logUrl, ParsingConvertersKt.m123469g());
        JsonParserKt.m123399f(jSONObject, "menu_items", this.menuItems);
        JsonParserKt.m123401h(jSONObject, "payload", this.payload, null, 4, null);
        JsonParserKt.m123403j(jSONObject, "referer", this.referer, ParsingConvertersKt.m123469g());
        JsonParserKt.m123403j(jSONObject, "target", this.target, new Function1<Target, String>() { // from class: com.yandex.div2.DivAction$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAction.Target v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAction.Target.INSTANCE.m124658b(v2);
            }
        });
        DivActionTyped divActionTyped = this.typed;
        if (divActionTyped != null) {
            jSONObject.put("typed", divActionTyped.mo124139u());
        }
        JsonParserKt.m123403j(jSONObject, "url", this.url, ParsingConvertersKt.m123469g());
        return jSONObject;
    }
}

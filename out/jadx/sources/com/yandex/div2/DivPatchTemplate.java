package com.yandex.div2;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002\"#B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016¨\u0006$"}, m150671d2 = {"Lcom/yandex/div2/DivPatchTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivPatch;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivPatchTemplate;ZLorg/json/JSONObject;)V", "rawData", "i", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPatch;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "", "Lcom/yandex/div2/DivPatchTemplate$ChangeTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "changes", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivPatch$Mode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C14170v8.a.f104004s, "Lcom/yandex/div2/DivActionTemplate;", "c", "onAppliedActions", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "onFailedActions", "e", "ChangeTemplate", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPatchTemplate implements JSONSerializable, JsonTemplate<DivPatch> {

    /* JADX INFO: renamed from: f */
    private static final Expression f141015f = Expression.INSTANCE.m124188a(DivPatch.Mode.PARTIAL);

    /* JADX INFO: renamed from: g */
    private static final TypeHelper f141016g = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivPatch.Mode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$TYPE_HELPER_MODE$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object it) {
            Intrinsics.m151744j(it, "it");
            return Boolean.valueOf(it instanceof DivPatch.Mode);
        }
    });

    /* JADX INFO: renamed from: h */
    private static final ListValidator f141017h = new ListValidator() { // from class: com.yandex.div2.ga
        @Override // com.yandex.div.internal.parser.ListValidator
        public final boolean isValid(List list) {
            return DivPatchTemplate.m127453e(list);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final ListValidator f141018i = new ListValidator() { // from class: com.yandex.div2.ha
        @Override // com.yandex.div.internal.parser.ListValidator
        public final boolean isValid(List list) {
            return DivPatchTemplate.m127452d(list);
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Function3 f141019j = new Function3<String, JSONObject, ParsingEnvironment, List<DivPatch.Change>>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$CHANGES_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            List listM123344B = JsonParser.m123344B(json, key, DivPatch.Change.INSTANCE.m127438b(), DivPatchTemplate.f141017h, env.getLogger(), env);
            Intrinsics.m151743i(listM123344B, "readList(json, key, DivP…LIDATOR, env.logger, env)");
            return listM123344B;
        }
    };

    /* JADX INFO: renamed from: k */
    private static final Function3 f141020k = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivPatch.Mode>>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$MODE_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            Expression expressionM123356N = JsonParser.m123356N(json, key, DivPatch.Mode.INSTANCE.m127446a(), env.getLogger(), env, DivPatchTemplate.f141015f, DivPatchTemplate.f141016g);
            return expressionM123356N == null ? DivPatchTemplate.f141015f : expressionM123356N;
        }
    };

    /* JADX INFO: renamed from: l */
    private static final Function3 f141021l = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$ON_APPLIED_ACTIONS_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
        }
    };

    /* JADX INFO: renamed from: m */
    private static final Function3 f141022m = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$ON_FAILED_ACTIONS_READER$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(json, "json");
            Intrinsics.m151744j(env, "env");
            return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
        }
    };

    /* JADX INFO: renamed from: n */
    private static final Function2 f141023n = new Function2<ParsingEnvironment, JSONObject, DivPatchTemplate>() { // from class: com.yandex.div2.DivPatchTemplate$Companion$CREATOR$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DivPatchTemplate invoke(ParsingEnvironment env, JSONObject it) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(it, "it");
            return new DivPatchTemplate(env, null, false, it, 6, null);
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field changes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field mode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field onAppliedActions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field onFailedActions;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001bB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div2/DivPatchTemplate$ChangeTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivPatch$Change;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivPatchTemplate$ChangeTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPatch$Change;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "", "a", "Lcom/yandex/div/internal/template/Field;", "id", "", "Lcom/yandex/div2/DivTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "items", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ChangeTemplate implements JSONSerializable, JsonTemplate<DivPatch.Change> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function3 f141029d = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivPatchTemplate$ChangeTemplate$Companion$ID_READER$1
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

        /* JADX INFO: renamed from: e */
        private static final Function3 f141030e = new Function3<String, JSONObject, ParsingEnvironment, List<Div>>() { // from class: com.yandex.div2.DivPatchTemplate$ChangeTemplate$Companion$ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Function2 f141031f = new Function2<ParsingEnvironment, JSONObject, ChangeTemplate>() { // from class: com.yandex.div2.DivPatchTemplate$ChangeTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPatchTemplate.ChangeTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivPatchTemplate.ChangeTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field items;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivPatchTemplate$ChangeTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivPatchTemplate$ChangeTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m127460a() {
                return ChangeTemplate.f141031f;
            }
        }

        public ChangeTemplate(ParsingEnvironment env, ChangeTemplate changeTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123420d = JsonTemplateParser.m123420d(json, "id", z2, changeTemplate != null ? changeTemplate.id : null, logger, env);
            Intrinsics.m151743i(fieldM123420d, "readField(json, \"id\", to… parent?.id, logger, env)");
            this.id = fieldM123420d;
            Field fieldM123414A = JsonTemplateParser.m123414A(json, "items", z2, changeTemplate != null ? changeTemplate.items : null, DivTemplate.INSTANCE.m128843a(), logger, env);
            Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
            this.items = fieldM123414A;
        }

        public /* synthetic */ ChangeTemplate(ParsingEnvironment parsingEnvironment, ChangeTemplate changeTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : changeTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivPatch.Change mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivPatch.Change((String) FieldKt.m123512b(this.id, env, "id", rawData, f141029d), FieldKt.m123520j(this.items, env, "items", rawData, null, f141030e, 8, null));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
            JsonTemplateParserKt.m123449g(jSONObject, "items", this.items);
            return jSONObject;
        }
    }

    public DivPatchTemplate(ParsingEnvironment env, DivPatchTemplate divPatchTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123430n = JsonTemplateParser.m123430n(json, "changes", z2, divPatchTemplate != null ? divPatchTemplate.changes : null, ChangeTemplate.INSTANCE.m127460a(), f141018i, logger, env);
        Intrinsics.m151743i(fieldM123430n, "readListField(json, \"cha…E_VALIDATOR, logger, env)");
        this.changes = fieldM123430n;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, C14170v8.a.f104004s, z2, divPatchTemplate != null ? divPatchTemplate.mode : null, DivPatch.Mode.INSTANCE.m127446a(), logger, env, f141016g);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…r, env, TYPE_HELPER_MODE)");
        this.mode = fieldM123439w;
        Field field = divPatchTemplate != null ? divPatchTemplate.onAppliedActions : null;
        DivActionTemplate.Companion companion = DivActionTemplate.INSTANCE;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, "on_applied_actions", z2, field, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.onAppliedActions = fieldM123414A;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "on_failed_actions", z2, divPatchTemplate != null ? divPatchTemplate.onFailedActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.onFailedActions = fieldM123414A2;
    }

    public /* synthetic */ DivPatchTemplate(ParsingEnvironment parsingEnvironment, DivPatchTemplate divPatchTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divPatchTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m127452d(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m127453e(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public DivPatch mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        List listM123522l = FieldKt.m123522l(this.changes, env, "changes", rawData, f141017h, f141019j);
        Expression expression = (Expression) FieldKt.m123515e(this.mode, env, C14170v8.a.f104004s, rawData, f141020k);
        if (expression == null) {
            expression = f141015f;
        }
        return new DivPatch(listM123522l, expression, FieldKt.m123520j(this.onAppliedActions, env, "on_applied_actions", rawData, null, f141021l, 8, null), FieldKt.m123520j(this.onFailedActions, env, "on_failed_actions", rawData, null, f141022m, 8, null));
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123449g(jSONObject, "changes", this.changes);
        JsonTemplateParserKt.m123448f(jSONObject, C14170v8.a.f104004s, this.mode, new Function1<DivPatch.Mode, String>() { // from class: com.yandex.div2.DivPatchTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivPatch.Mode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivPatch.Mode.INSTANCE.m127447b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "on_applied_actions", this.onAppliedActions);
        JsonTemplateParserKt.m123449g(jSONObject, "on_failed_actions", this.onFailedActions);
        return jSONObject;
    }
}

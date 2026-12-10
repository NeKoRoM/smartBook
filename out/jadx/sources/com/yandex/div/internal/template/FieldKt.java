package com.yandex.div.internal.template;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionKt;
import com.yandex.div.json.expressions.ExpressionList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001an\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000627\u0010\f\u001a3\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0004\b\r\u0010\u000e\u001at\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062;\u0010\f\u001a7\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bj\n\u0012\u0006\u0012\u0004\u0018\u00018\u0000`\u000b¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u009e\u0001\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112G\u0010\f\u001aC\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00100\bj\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010`\u000b¢\u0006\u0004\b\u0013\u0010\u0014\u001az\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0015*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000627\u0010\f\u001a3\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\u000b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0080\u0001\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0015*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062;\u0010\f\u001a7\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00018\u00000\bj\n\u0012\u0006\u0012\u0004\u0018\u00018\u0000`\u000b¢\u0006\u0004\b\u0019\u0010\u0018\u001a¢\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0000*\u00020\u0015*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00100\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112C\u0010\f\u001a?\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010`\u000b¢\u0006\u0004\b\u001a\u0010\u0014\u001a¨\u0001\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010\"\b\b\u0000\u0010\u0000*\u00020\u0015*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u00100\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112G\u0010\f\u001aC\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00100\bj\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010`\u000b¢\u0006\u0004\b\u001b\u0010\u0014\u001a;\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u008a\u0001\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%\"\b\b\u0000\u0010\u0000*\u00020$*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%0\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062C\u0010\f\u001a?\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%0\bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%`\u000b¢\u0006\u0004\b&\u0010'*^\u0010(\u001a\u0004\b\u0000\u0010\u0000\")\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\b2)\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\b¨\u0006)"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "", C14170v8.h.f104159W, "Lorg/json/JSONObject;", "data", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lcom/yandex/div/internal/template/Reader;", "reader", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/internal/template/Field;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "e", "", "Lcom/yandex/div/internal/parser/ListValidator;", "validator", "g", "(Lcom/yandex/div/internal/template/Field;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/String;Lorg/json/JSONObject;Lcom/yandex/div/internal/parser/ListValidator;Lkotlin/jvm/functions/Function3;)Ljava/util/List;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/internal/template/Field;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function3;)Lcom/yandex/div/json/JSONSerializable;", "h", "l", "i", "c", "(Lcom/yandex/div/json/JsonTemplate;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/String;Lorg/json/JSONObject;)Lcom/yandex/div/json/JSONSerializable;", "f", "(Lcom/yandex/div/json/JsonTemplate;Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div/json/JSONSerializable;", "", "overridable", "a", "(Lcom/yandex/div/internal/template/Field;Z)Lcom/yandex/div/internal/template/Field;", "", "Lcom/yandex/div/json/expressions/ExpressionList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/internal/template/Field;Lcom/yandex/div/json/ParsingEnvironment;Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/jvm/functions/Function3;)Lcom/yandex/div/json/expressions/ExpressionList;", "Reader", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class FieldKt {
    /* JADX INFO: renamed from: a */
    public static final Field m123511a(Field field, boolean z2) {
        if (field == null || Intrinsics.m151739e(field, Field.Null.f135688c) || Intrinsics.m151739e(field, Field.Placeholder.f135689c)) {
            return Field.INSTANCE.m123508a(z2);
        }
        if (field instanceof Field.Value) {
            return new Field.Value(z2, ((Field.Value) field).getValue());
        }
        if (field instanceof Field.Reference) {
            return new Field.Reference(z2, ((Field.Reference) field).getReference());
        }
        throw new IllegalStateException("Unknown field type");
    }

    /* JADX INFO: renamed from: b */
    public static final Object m123512b(Field field, ParsingEnvironment env, String key, JSONObject data, Function3 reader) {
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            return reader.invoke(key, data, env);
        }
        if (field instanceof Field.Value) {
            return ((Field.Value) field).getValue();
        }
        if (field instanceof Field.Reference) {
            return reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        throw ParsingExceptionKt.m124156l(data, key);
    }

    /* JADX INFO: renamed from: c */
    public static final JSONSerializable m123513c(JsonTemplate jsonTemplate, ParsingEnvironment env, String key, JSONObject data) {
        Intrinsics.m151744j(jsonTemplate, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        try {
            return jsonTemplate.mo124140a(env, data);
        } catch (ParsingException e3) {
            throw ParsingExceptionKt.m124146b(data, key, e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final ExpressionList m123514d(Field field, ParsingEnvironment env, String key, JSONObject data, Function3 reader) {
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            return (ExpressionList) reader.invoke(key, data, env);
        }
        if (field instanceof Field.Value) {
            return (ExpressionList) ((Field.Value) field).getValue();
        }
        if (field instanceof Field.Reference) {
            return (ExpressionList) reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        throw ParsingExceptionKt.m124156l(data, key);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m123515e(Field field, ParsingEnvironment env, String key, JSONObject data, Function3 reader) {
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            return reader.invoke(key, data, env);
        }
        if (field instanceof Field.Value) {
            return ((Field.Value) field).getValue();
        }
        if (field instanceof Field.Reference) {
            return reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final JSONSerializable m123516f(JsonTemplate jsonTemplate, ParsingEnvironment env, JSONObject data) {
        Intrinsics.m151744j(jsonTemplate, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(data, "data");
        try {
            return jsonTemplate.mo124140a(env, data);
        } catch (ParsingException e3) {
            env.getLogger().mo123477a(e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final List m123517g(Field field, ParsingEnvironment env, String key, JSONObject data, ListValidator validator, Function3 reader) {
        List list;
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            list = (List) reader.invoke(key, data, env);
        } else if (field instanceof Field.Value) {
            list = (List) ((Field.Value) field).getValue();
        } else {
            list = field instanceof Field.Reference ? (List) reader.invoke(((Field.Reference) field).getReference(), data, env) : null;
        }
        if (list == null) {
            return null;
        }
        if (validator.isValid(list)) {
            return list;
        }
        env.getLogger().mo123477a(ParsingExceptionKt.m124152h(data, key, list));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final JSONSerializable m123518h(Field field, ParsingEnvironment env, String key, JSONObject data, Function3 reader) {
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            return (JSONSerializable) reader.invoke(key, data, env);
        }
        if (field instanceof Field.Value) {
            return m123516f((JsonTemplate) ((Field.Value) field).getValue(), env, data);
        }
        if (field instanceof Field.Reference) {
            return (JSONSerializable) reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final List m123519i(Field field, ParsingEnvironment env, String key, JSONObject data, ListValidator validator, Function3 reader) {
        List list;
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            list = (List) reader.invoke(key, data, env);
        } else if (field instanceof Field.Value) {
            Iterable iterable = (Iterable) ((Field.Value) field).getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                JSONSerializable jSONSerializableM123516f = m123516f((JsonTemplate) it.next(), env, data);
                if (jSONSerializableM123516f != null) {
                    arrayList.add(jSONSerializableM123516f);
                }
            }
            list = arrayList;
        } else {
            list = field instanceof Field.Reference ? (List) reader.invoke(((Field.Reference) field).getReference(), data, env) : null;
        }
        if (list == null) {
            return null;
        }
        if (validator.isValid(list)) {
            return list;
        }
        env.getLogger().mo123477a(ParsingExceptionKt.m124152h(data, key, list));
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m123520j(Field field, ParsingEnvironment parsingEnvironment, String str, JSONObject jSONObject, ListValidator listValidator, Function3 function3, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            listValidator = JsonParser.m123368f();
            Intrinsics.m151743i(listValidator, "alwaysValidList()");
        }
        return m123519i(field, parsingEnvironment, str, jSONObject, listValidator, function3);
    }

    /* JADX INFO: renamed from: k */
    public static final JSONSerializable m123521k(Field field, ParsingEnvironment env, String key, JSONObject data, Function3 reader) {
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            return (JSONSerializable) reader.invoke(key, data, env);
        }
        if (field instanceof Field.Value) {
            return m123513c((JsonTemplate) ((Field.Value) field).getValue(), env, key, data);
        }
        if (field instanceof Field.Reference) {
            return (JSONSerializable) reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        throw ParsingExceptionKt.m124156l(data, key);
    }

    /* JADX INFO: renamed from: l */
    public static final List m123522l(Field field, ParsingEnvironment env, String key, JSONObject data, ListValidator validator, Function3 reader) {
        List list;
        Intrinsics.m151744j(field, "<this>");
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(reader, "reader");
        if (field.getOverridable() && data.has(key)) {
            list = (List) reader.invoke(key, data, env);
        } else if (field instanceof Field.Value) {
            Iterable iterable = (Iterable) ((Field.Value) field).getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                JSONSerializable jSONSerializableM123516f = m123516f((JsonTemplate) it.next(), env, data);
                if (jSONSerializableM123516f != null) {
                    arrayList.add(jSONSerializableM123516f);
                }
            }
            list = arrayList;
        } else {
            if (!(field instanceof Field.Reference)) {
                throw ParsingExceptionKt.m124156l(data, key);
            }
            list = (List) reader.invoke(((Field.Reference) field).getReference(), data, env);
        }
        if (validator.isValid(list)) {
            return list;
        }
        throw ParsingExceptionKt.m124152h(data, key, list);
    }
}

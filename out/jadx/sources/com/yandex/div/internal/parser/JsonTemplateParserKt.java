package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.template.Field;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingException;
import com.yandex.div.json.ParsingExceptionReason;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aY\u0010\u000f\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n2$\b\u0002\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005`\r¢\u0006\u0004\b\u000f\u0010\u0010\u001ac\u0010\u0013\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005\"\u0004\b\u0001\u0010\u0011*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0018\u00010\n2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\r¢\u0006\u0004\b\u0013\u0010\u0010\u001a5\u0010\u0015\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0014*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u0001\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0018\u00010\n¢\u0006\u0004\b\u0001\u0010\u0016\u001a]\u0010\u0018\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0018\u00010\n2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005`\r¢\u0006\u0004\b\u0018\u0010\u0010\u001a;\u0010\u001a\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0018\u00010\nH\u0007¢\u0006\u0004\b\u001a\u0010\u0016\u001a_\u0010\u001b\u001a\u00020\u0002\"\b\b\u0000\u0010\u0006*\u00020\u0005*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0018\u00010\n2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005`\rH\u0007¢\u0006\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, m150671d2 = {"Lcom/yandex/div/json/ParsingException;", "e", "", "a", "(Lcom/yandex/div/json/ParsingException;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONObject;", "", C14170v8.h.f104159W, "Lcom/yandex/div/internal/template/Field;", "field", "Lkotlin/Function1;", "Lcom/yandex/div/internal/parser/Converter;", "converter", "c", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/internal/template/Field;Lkotlin/jvm/functions/Function1;)V", "R", "Lcom/yandex/div/json/expressions/Expression;", "f", "Lcom/yandex/div/json/JSONSerializable;", "i", "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/internal/template/Field;)V", "Lcom/yandex/div/json/expressions/ExpressionList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "g", "h", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonTemplateParserKt {
    /* JADX INFO: renamed from: a */
    public static final void m123443a(ParsingException e3) {
        Intrinsics.m151744j(e3, "e");
        if (e3.getReason() != ParsingExceptionReason.MISSING_VALUE) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m123444b(JSONObject jSONObject, String key, Field field, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (field instanceof Field.Value) {
            JsonParserKt.m123404k(jSONObject, key, (ExpressionList) ((Field.Value) field).getValue(), converter);
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m123445c(JSONObject jSONObject, String key, Field field, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (field instanceof Field.Value) {
            JsonParserKt.m123401h(jSONObject, key, converter.invoke(((Field.Value) field).getValue()), null, 4, null);
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m123446d(JSONObject jSONObject, String str, Field field, Function1 function1, int i3, Object obj) throws JSONException {
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.yandex.div.internal.parser.JsonTemplateParserKt$writeField$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return it;
                }
            };
        }
        m123445c(jSONObject, str, field, function1);
    }

    /* JADX INFO: renamed from: e */
    public static final void m123447e(JSONObject jSONObject, String key, Field field) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        if (field instanceof Field.Value) {
            JsonParserKt.m123402i(jSONObject, key, (Expression) ((Field.Value) field).getValue());
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m123448f(JSONObject jSONObject, String key, Field field, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (field instanceof Field.Value) {
            JsonParserKt.m123403j(jSONObject, key, (Expression) ((Field.Value) field).getValue(), converter);
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m123449g(JSONObject jSONObject, String key, Field field) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        if (field instanceof Field.Value) {
            JsonParserKt.m123399f(jSONObject, key, (List) ((Field.Value) field).getValue());
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m123450h(JSONObject jSONObject, String key, Field field, Function1 converter) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(converter, "converter");
        if (field instanceof Field.Value) {
            JsonParserKt.m123400g(jSONObject, key, (List) ((Field.Value) field).getValue(), converter);
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m123451i(JSONObject jSONObject, String key, Field field) throws JSONException {
        Intrinsics.m151744j(jSONObject, "<this>");
        Intrinsics.m151744j(key, "key");
        if (field instanceof Field.Value) {
            JsonParserKt.m123401h(jSONObject, key, ((JSONSerializable) ((Field.Value) field).getValue()).mo124139u(), null, 4, null);
        } else if (field instanceof Field.Reference) {
            JsonParserKt.m123401h(jSONObject, '$' + key, ((Field.Reference) field).getReference(), null, 4, null);
        }
    }
}

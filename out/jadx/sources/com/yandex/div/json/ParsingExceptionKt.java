package com.yandex.div.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.util.JsonArray;
import com.yandex.div.internal.util.JsonObject;
import com.yandex.div.internal.util.JsonUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b#\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0006\u001a+\u0010!\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\u0012\u001a3\u0010#\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b#\u0010\u001b\u001a\u0015\u0010$\u001a\u00020\u0002*\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010%\u001a3\u0010&\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b&\u0010'\u001a;\u0010(\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)\u001a3\u0010*\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b*\u0010\u0014\u001a#\u0010+\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b+\u0010,\u001a/\u0010-\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00028\u00002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b-\u0010.\u001a+\u0010/\u001a\u00020\u0004\"\u0004\b\u0000\u0010 2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b/\u00100\u001a1\u00103\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b3\u00104\u001a!\u00105\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b5\u00106\u001a%\u00107\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b7\u00108\u001a-\u00109\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:¨\u0006;"}, m150671d2 = {"Lorg/json/JSONObject;", "json", "", C14170v8.h.f104159W, "Lcom/yandex/div/json/ParsingException;", "l", "(Lorg/json/JSONObject;Ljava/lang/String;)Lcom/yandex/div/json/ParsingException;", "Lorg/json/JSONArray;", "", "index", CampaignEx.JSON_KEY_AD_K, "(Lorg/json/JSONArray;Ljava/lang/String;I)Lcom/yandex/div/json/ParsingException;", "path", "j", "(Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/json/ParsingException;", "", "value", "w", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)Lcom/yandex/div/json/ParsingException;", "v", "(Lorg/json/JSONArray;Ljava/lang/String;ILjava/lang/Object;)Lcom/yandex/div/json/ParsingException;", "expressionKey", "rawExpression", "wrongTypeValue", "", "cause", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", "t", "(ILjava/lang/Object;)Lcom/yandex/div/json/ParsingException;", "templateId", "r", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "h", "wrongValue", "e", "s", "(Ljava/lang/Object;)Ljava/lang/String;", "i", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", "g", "(Lorg/json/JSONArray;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", "f", "c", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/yandex/div/json/ParsingException;", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/yandex/div/json/ParsingException;", "expression", "variableName", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", C13832nb.f102296q, "(Ljava/lang/String;Ljava/lang/Throwable;)Lcom/yandex/div/json/ParsingException;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONObject;Ljava/lang/String;Lcom/yandex/div/json/ParsingException;)Lcom/yandex/div/json/ParsingException;", "a", "(Lorg/json/JSONArray;Ljava/lang/String;ILcom/yandex/div/json/ParsingException;)Lcom/yandex/div/json/ParsingException;", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ParsingExceptionKt {
    /* JADX INFO: renamed from: a */
    public static final ParsingException m124145a(JSONArray json, String key, int i3, ParsingException cause) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(cause, "cause");
        return new ParsingException(ParsingExceptionReason.DEPENDENCY_FAILED, "Value at " + i3 + " position of '" + key + "' is failed to create", cause, new JsonArray(json), JsonUtilsKt.m123541d(json, 0, 1, null));
    }

    /* JADX INFO: renamed from: b */
    public static final ParsingException m124146b(JSONObject json, String key, ParsingException cause) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(cause, "cause");
        return new ParsingException(ParsingExceptionReason.DEPENDENCY_FAILED, "Value for key '" + key + "' is failed to create", cause, new JsonObject(json), JsonUtilsKt.m123542e(json, 0, 1, null));
    }

    /* JADX INFO: renamed from: c */
    public static final ParsingException m124147c(String path, Object obj) {
        Intrinsics.m151744j(path, "path");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' at path '" + path + "' is not valid", null, null, null, 28, null);
    }

    /* JADX INFO: renamed from: d */
    public static final ParsingException m124148d(String key, String path, Object obj) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(path, "path");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' for key '" + key + "' at path '" + path + "' is not valid", null, null, null, 28, null);
    }

    /* JADX INFO: renamed from: e */
    public static final ParsingException m124149e(String expressionKey, String rawExpression, Object obj, Throwable th) {
        Intrinsics.m151744j(expressionKey, "expressionKey");
        Intrinsics.m151744j(rawExpression, "rawExpression");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Field '" + expressionKey + "' with expression '" + rawExpression + "' received wrong value: '" + obj + '\'', th, null, null, 24, null);
    }

    /* JADX INFO: renamed from: f */
    public static final ParsingException m124150f(JSONArray json, String key, int i3, Object obj) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' at " + i3 + " position of '" + key + "' is not valid", null, new JsonArray(json), JsonUtilsKt.m123541d(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: g */
    public static final ParsingException m124151g(JSONArray json, String key, int i3, Object obj, Throwable cause) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(cause, "cause");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' at " + i3 + " position of '" + key + "' is not valid", cause, new JsonArray(json), null, 16, null);
    }

    /* JADX INFO: renamed from: h */
    public static final ParsingException m124152h(JSONObject json, String key, Object obj) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' for key '" + key + "' is not valid", null, new JsonObject(json), JsonUtilsKt.m123542e(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: i */
    public static final ParsingException m124153i(JSONObject json, String key, Object obj, Throwable cause) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(cause, "cause");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' for key '" + key + "' is not valid", cause, new JsonObject(json), null, 16, null);
    }

    /* JADX INFO: renamed from: j */
    public static final ParsingException m124154j(String key, String path) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(path, "path");
        return new ParsingException(ParsingExceptionReason.MISSING_VALUE, "Value for key '" + key + "' at path '" + path + "' is missing", null, null, null, 28, null);
    }

    /* JADX INFO: renamed from: k */
    public static final ParsingException m124155k(JSONArray json, String key, int i3) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        return new ParsingException(ParsingExceptionReason.MISSING_VALUE, "Value at " + i3 + " position of '" + key + "' is missing", null, new JsonArray(json), JsonUtilsKt.m123541d(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: l */
    public static final ParsingException m124156l(JSONObject json, String key) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        return new ParsingException(ParsingExceptionReason.MISSING_VALUE, "Value for key '" + key + "' is missing", null, new JsonObject(json), JsonUtilsKt.m123542e(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: m */
    public static final ParsingException m124157m(String key, String expression, String variableName, Throwable th) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(expression, "expression");
        Intrinsics.m151744j(variableName, "variableName");
        return new ParsingException(ParsingExceptionReason.MISSING_VARIABLE, "Undefined variable '" + variableName + "' at \"" + key + "\": \"" + expression + '\"', th, null, null, 24, null);
    }

    /* JADX INFO: renamed from: n */
    public static final ParsingException m124158n(String variableName, Throwable th) {
        Intrinsics.m151744j(variableName, "variableName");
        return new ParsingException(ParsingExceptionReason.MISSING_VARIABLE, "No variable could be resolved for '" + variableName, th, null, null, 24, null);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ ParsingException m124159o(String str, Throwable th, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            th = null;
        }
        return m124158n(str, th);
    }

    /* JADX INFO: renamed from: p */
    public static final ParsingException m124160p(String key, Object obj, Throwable th) {
        Intrinsics.m151744j(key, "key");
        return new ParsingException(ParsingExceptionReason.INVALID_VALUE, "Value '" + m124163s(obj) + "' for key '" + key + "' could not be resolved", th, null, null, 24, null);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ ParsingException m124161q(String str, Object obj, Throwable th, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            th = null;
        }
        return m124160p(str, obj, th);
    }

    /* JADX INFO: renamed from: r */
    public static final ParsingException m124162r(JSONObject json, String templateId) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(templateId, "templateId");
        return new ParsingException(ParsingExceptionReason.MISSING_TEMPLATE, "Template '" + templateId + "' is missing!", null, new JsonObject(json), JsonUtilsKt.m123542e(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: s */
    private static final String m124163s(Object obj) {
        String strValueOf = String.valueOf(obj);
        if (strValueOf.length() <= 100) {
            return strValueOf;
        }
        return StringsKt.m158069E1(strValueOf, 97) + "...";
    }

    /* JADX INFO: renamed from: t */
    public static final ParsingException m124164t(int i3, Object value) {
        Intrinsics.m151744j(value, "value");
        return new ParsingException(ParsingExceptionReason.TYPE_MISMATCH, "Item builder data at " + i3 + " position has wrong type: " + value.getClass().getName(), null, null, null, 28, null);
    }

    /* JADX INFO: renamed from: u */
    public static final ParsingException m124165u(String expressionKey, String rawExpression, Object obj, Throwable th) {
        Intrinsics.m151744j(expressionKey, "expressionKey");
        Intrinsics.m151744j(rawExpression, "rawExpression");
        return new ParsingException(ParsingExceptionReason.TYPE_MISMATCH, "Expression '" + expressionKey + "': '" + rawExpression + "' received value of wrong type: '" + obj + '\'', th, null, null, 24, null);
    }

    /* JADX INFO: renamed from: v */
    public static final ParsingException m124166v(JSONArray json, String key, int i3, Object value) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        return new ParsingException(ParsingExceptionReason.TYPE_MISMATCH, "Value at " + i3 + " position of '" + key + "' has wrong type " + value.getClass().getName(), null, new JsonArray(json), JsonUtilsKt.m123541d(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: w */
    public static final ParsingException m124167w(JSONObject json, String key, Object value) {
        Intrinsics.m151744j(json, "json");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        return new ParsingException(ParsingExceptionReason.TYPE_MISMATCH, "Value for key '" + key + "' has wrong type " + value.getClass().getName(), null, new JsonObject(json), JsonUtilsKt.m123542e(json, 0, 1, null), 4, null);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ ParsingException m124168x(String str, String str2, Object obj, Throwable th, int i3, Object obj2) {
        if ((i3 & 8) != 0) {
            th = null;
        }
        return m124165u(str, str2, obj, th);
    }
}

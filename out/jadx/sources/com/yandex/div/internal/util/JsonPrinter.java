package com.yandex.div.internal.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/internal/util/JsonPrinter;", "", "", "indentSpaces", "nestingLimit", "<init>", "(II)V", "Lorg/json/JSONObject;", "nestingLevel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONObject;I)Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "a", "(Lorg/json/JSONArray;I)Lorg/json/JSONArray;", "json", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lorg/json/JSONObject;)Ljava/lang/String;", "c", "(Lorg/json/JSONArray;)Ljava/lang/String;", "I", "Companion", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonPrinter {

    /* JADX INFO: renamed from: c */
    private static final Companion f135698c = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int indentSpaces;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int nestingLimit;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/internal/util/JsonPrinter$Companion;", "", "()V", "ELLIPSIS", "", "div-json_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public JsonPrinter(int i3, int i4) {
        this.indentSpaces = i3;
        this.nestingLimit = i4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: a */
    private final JSONArray m123534a(JSONArray jSONArray, int i3) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            Object objOpt = jSONArray.opt(i4);
            if (objOpt instanceof JSONObject) {
                if (i3 == 0) {
                    objOpt = "...";
                } else {
                    objOpt = m123535b((JSONObject) objOpt, i3 - 1);
                }
            } else if (objOpt instanceof JSONArray) {
                if (i3 == 0) {
                    objOpt = "...";
                } else {
                    objOpt = m123534a((JSONArray) objOpt, i3 - 1);
                }
            }
            jSONArray2.put(objOpt);
        }
        return jSONArray2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    /* JADX INFO: renamed from: b */
    private final JSONObject m123535b(JSONObject jSONObject, int i3) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.m151743i(keys, "keys");
        while (keys.hasNext()) {
            String key = keys.next();
            Object objOpt = jSONObject.opt(key);
            Intrinsics.m151743i(key, "key");
            if (objOpt instanceof JSONObject) {
                if (i3 == 0) {
                    objOpt = "...";
                } else {
                    objOpt = m123535b((JSONObject) objOpt, i3 - 1);
                }
            } else if (objOpt instanceof JSONArray) {
                if (i3 == 0) {
                    objOpt = "...";
                } else {
                    objOpt = m123534a((JSONArray) objOpt, i3 - 1);
                }
            }
            jSONObject2.put(key, objOpt);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: c */
    public final String m123536c(JSONArray json) throws JSONException {
        String string;
        String str;
        Intrinsics.m151744j(json, "json");
        JSONArray jSONArrayM123534a = m123534a(json, this.nestingLimit);
        int i3 = this.indentSpaces;
        if (i3 == 0) {
            string = jSONArrayM123534a.toString();
            str = "copy.toString()";
        } else {
            string = jSONArrayM123534a.toString(i3);
            str = "copy.toString(indentSpaces)";
        }
        Intrinsics.m151743i(string, str);
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final String m123537d(JSONObject json) throws JSONException {
        String string;
        String str;
        Intrinsics.m151744j(json, "json");
        JSONObject jSONObjectM123535b = m123535b(json, this.nestingLimit);
        int i3 = this.indentSpaces;
        if (i3 == 0) {
            string = jSONObjectM123535b.toString();
            str = "copy.toString()";
        } else {
            string = jSONObjectM123535b.toString(i3);
            str = "copy.toString(indentSpaces)";
        }
        Intrinsics.m151743i(string, str);
        return string;
    }
}

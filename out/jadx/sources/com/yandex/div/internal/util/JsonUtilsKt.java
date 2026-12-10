package com.yandex.div.internal.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\t*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", "R", "Lorg/json/JSONArray;", "", "a", "(Lorg/json/JSONArray;)Ljava/util/List;", "Lorg/json/JSONObject;", "", "indentSpaces", "", "c", "(Lorg/json/JSONObject;I)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONArray;I)Ljava/lang/String;", "div-json_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class JsonUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final List m123538a(JSONArray jSONArray) throws JSONException {
        Intrinsics.m151744j(jSONArray, "<this>");
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = jSONArray.get(i3);
            Intrinsics.m151743i(obj, "get(i)");
            if (!(obj instanceof Object)) {
                obj = null;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final String m123539b(JSONArray jSONArray, int i3) {
        Intrinsics.m151744j(jSONArray, "<this>");
        return new JsonPrinter(i3, 1).m123536c(jSONArray);
    }

    /* JADX INFO: renamed from: c */
    public static final String m123540c(JSONObject jSONObject, int i3) {
        Intrinsics.m151744j(jSONObject, "<this>");
        return new JsonPrinter(i3, 1).m123537d(jSONObject);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m123541d(JSONArray jSONArray, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return m123539b(jSONArray, i3);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ String m123542e(JSONObject jSONObject, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i3 = 0;
        }
        return m123540c(jSONObject, i3);
    }
}

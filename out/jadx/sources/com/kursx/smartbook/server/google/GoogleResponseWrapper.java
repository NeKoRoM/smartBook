package com.kursx.smartbook.server.google;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleResponseWrapper;", "", "", "word", "Lcom/google/gson/JsonArray;", C13371cr.f99728n, "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonArray;)V", "json", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/JsonArray;", "a", "()Lcom/google/gson/JsonArray;", "setResponse", "(Lcom/google/gson/JsonArray;)V", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class GoogleResponseWrapper {

    @SerializedName(C13371cr.f99728n)
    @Nullable
    private JsonArray response;

    @SerializedName("word")
    @NotNull
    private final String word;

    public GoogleResponseWrapper(String word, JsonArray jsonArray) {
        Intrinsics.m151744j(word, "word");
        this.word = word;
        this.response = jsonArray;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoogleResponseWrapper(String word, String json) {
        this(word, JsonParser.m87135c(json).m87123d());
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(json, "json");
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final JsonArray getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: c */
    public final String m106313c() {
        JsonElement jsonElementM87121o;
        JsonArray jsonArrayM106356a;
        JsonElement jsonElementM87121o2;
        JsonArray jsonArray = this.response;
        if (jsonArray == null || (jsonElementM87121o = jsonArray.m87121o(0)) == null || (jsonArrayM106356a = GoogleWordTranslatorKt.m106356a(jsonElementM87121o)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArrayM106356a) {
            Intrinsics.m151741g(jsonElement);
            JsonArray jsonArrayM106356a2 = GoogleWordTranslatorKt.m106356a(jsonElement);
            String strM106357b = (jsonArrayM106356a2 == null || (jsonElementM87121o2 = jsonArrayM106356a2.m87121o(0)) == null) ? null : GoogleWordTranslatorKt.m106357b(jsonElementM87121o2);
            if (strM106357b != null) {
                arrayList.add(strM106357b);
            }
        }
        return CollectionsKt.m151091E0(arrayList, "", null, null, 0, null, null, 62, null);
    }
}

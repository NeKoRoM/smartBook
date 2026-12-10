package com.kursx.smartbook.server.google;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0000*\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/google/gson/JsonArray;", "", "index", "Lcom/google/gson/JsonElement;", "c", "(Lcom/google/gson/JsonArray;I)Lcom/google/gson/JsonElement;", "a", "(Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonArray;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/gson/JsonElement;)Ljava/lang/String;", "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GoogleWordTranslatorKt {
    /* JADX INFO: renamed from: a */
    public static final JsonArray m106356a(JsonElement jsonElement) {
        Intrinsics.m151744j(jsonElement, "<this>");
        if (jsonElement.m87127k()) {
            return null;
        }
        return jsonElement.m87123d();
    }

    /* JADX INFO: renamed from: b */
    public static final String m106357b(JsonElement jsonElement) {
        Intrinsics.m151744j(jsonElement, "<this>");
        if (jsonElement.m87129m()) {
            return jsonElement.mo87119h();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final JsonElement m106358c(JsonArray jsonArray, int i3) {
        Intrinsics.m151744j(jsonArray, "<this>");
        if (i3 < jsonArray.size()) {
            return jsonArray.m87121o(i3);
        }
        return null;
    }
}

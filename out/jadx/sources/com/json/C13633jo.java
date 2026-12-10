package com.json;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.jo */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/jo;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "Lorg/json/JSONObject;", "valueExtractor", "", "", "a", "Lorg/json/JSONArray;", "Lorg/json/JSONArray;", C13633jo.f100854c, "configuration", "<init>", "(Lorg/json/JSONObject;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13633jo {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final String f100854c = "placements";

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final String f100855d = "placementName";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final JSONArray placements;

    public C13633jo(@NotNull JSONObject configuration) {
        Intrinsics.m151744j(configuration, "configuration");
        this.placements = configuration.optJSONArray(f100854c);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final <T> Map<String, T> m95553a(@NotNull Function1<? super JSONObject, ? extends T> valueExtractor) throws JSONException {
        Intrinsics.m151744j(valueExtractor, "valueExtractor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = this.placements;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jsonObject = jSONArray.getJSONObject(i3);
                String key = jsonObject.optString(f100855d);
                Intrinsics.m151743i(jsonObject, "jsonObject");
                Object objInvoke = valueExtractor.invoke(jsonObject);
                Intrinsics.m151743i(key, "key");
                linkedHashMap.put(key, objInvoke);
            }
        }
        return linkedHashMap;
    }
}

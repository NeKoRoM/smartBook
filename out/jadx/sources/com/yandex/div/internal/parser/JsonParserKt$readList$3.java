package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"Lcom/yandex/div/json/JSONSerializable;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONArray;", "jsonArray", "", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONArray;I)Lcom/yandex/div/json/JSONSerializable;"}, m150672k = 3, m150673mv = {1, 5, 1})
final class JsonParserKt$readList$3 extends Lambda implements Function2<JSONArray, Integer, JSONSerializable> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f135599g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ParsingEnvironment f135600h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ParsingErrorLogger f135601i;

    /* JADX INFO: renamed from: b */
    public final JSONSerializable m123407b(JSONArray jsonArray, int i3) {
        JSONSerializable jSONSerializableM123393d;
        Intrinsics.m151744j(jsonArray, "jsonArray");
        JSONObject jSONObjectOptJSONObject = jsonArray.optJSONObject(i3);
        if (jSONObjectOptJSONObject == null || (jSONSerializableM123393d = JsonParserInternalsKt.m123393d(this.f135599g, this.f135600h, jSONObjectOptJSONObject, this.f135601i)) == null) {
            return null;
        }
        return jSONSerializableM123393d;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m123407b((JSONArray) obj, ((Number) obj2).intValue());
    }
}

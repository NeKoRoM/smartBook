package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingExceptionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"R", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONArray;", "jsonArray", "", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONArray;I)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
final class JsonParserKt$readOptionalList$2 extends Lambda implements Function2<JSONArray, Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f135605g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ParsingErrorLogger f135606h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ JSONObject f135607i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f135608j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ ValueValidator f135609k;

    /* JADX INFO: renamed from: b */
    public final Object m123409b(JSONArray jsonArray, int i3) {
        Object objInvoke;
        Intrinsics.m151744j(jsonArray, "jsonArray");
        Object objM123390a = JsonParserInternalsKt.m123390a(jsonArray, i3);
        if (objM123390a == null) {
            objM123390a = null;
        }
        if (objM123390a == null) {
            return null;
        }
        try {
            objInvoke = this.f135605g.invoke(objM123390a);
        } catch (Exception unused) {
            objInvoke = null;
        }
        ParsingErrorLogger parsingErrorLogger = this.f135606h;
        JSONObject jSONObject = this.f135607i;
        String str = this.f135608j;
        if (objInvoke == null) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124152h(jSONObject, str, objM123390a));
        }
        if (objInvoke == null) {
            return null;
        }
        Object obj = this.f135609k.mo123489a(objInvoke) ? objInvoke : null;
        ParsingErrorLogger parsingErrorLogger2 = this.f135606h;
        String str2 = this.f135608j;
        if (obj == null) {
            parsingErrorLogger2.mo123477a(ParsingExceptionKt.m124150f(jsonArray, str2, i3, objInvoke));
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m123409b((JSONArray) obj, ((Number) obj2).intValue());
    }
}

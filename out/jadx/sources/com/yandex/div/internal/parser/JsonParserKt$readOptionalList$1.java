package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.ParsingExceptionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONArray;", "jsonArray", "", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONArray;I)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
final class JsonParserKt$readOptionalList$1 extends Lambda implements Function2<JSONArray, Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ValueValidator f135602g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ParsingErrorLogger f135603h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ String f135604i;

    /* JADX INFO: renamed from: b */
    public final Object m123408b(JSONArray jsonArray, int i3) {
        Intrinsics.m151744j(jsonArray, "jsonArray");
        Object objM123390a = JsonParserInternalsKt.m123390a(jsonArray, i3);
        if (objM123390a == null) {
            objM123390a = null;
        }
        if (objM123390a == null) {
            return null;
        }
        Object obj = this.f135602g.mo123489a(objM123390a) ? objM123390a : null;
        ParsingErrorLogger parsingErrorLogger = this.f135603h;
        String str = this.f135604i;
        if (obj == null) {
            parsingErrorLogger.mo123477a(ParsingExceptionKt.m124150f(jsonArray, str, i3, objM123390a));
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m123408b((JSONArray) obj, ((Number) obj2).intValue());
    }
}

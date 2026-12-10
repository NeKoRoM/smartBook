package com.yandex.div.internal.parser;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.json.ParsingExceptionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"R", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/json/JSONArray;", "jsonArray", "", "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/json/JSONArray;I)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 5, 1})
@SourceDebugExtension
final class JsonParserKt$readStrictList$2 extends Lambda implements Function2<JSONArray, Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f135617g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f135618h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ ValueValidator f135619i;

    /* JADX INFO: renamed from: b */
    public final Object m123412b(JSONArray jsonArray, int i3) {
        Object objInvoke;
        Intrinsics.m151744j(jsonArray, "jsonArray");
        Object objM123390a = JsonParserInternalsKt.m123390a(jsonArray, i3);
        if (objM123390a == null) {
            throw ParsingExceptionKt.m124155k(jsonArray, this.f135617g, i3);
        }
        try {
            objInvoke = this.f135618h.invoke(objM123390a);
        } catch (Exception unused) {
            objInvoke = null;
        }
        if (objInvoke == null) {
            throw ParsingExceptionKt.m124150f(jsonArray, this.f135617g, i3, objM123390a);
        }
        Object obj = this.f135619i.mo123489a(objInvoke) ? objInvoke : null;
        if (obj != null) {
            return obj;
        }
        throw ParsingExceptionKt.m124150f(jsonArray, this.f135617g, i3, objInvoke);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m123412b((JSONArray) obj, ((Number) obj2).intValue());
    }
}

package com.json;

import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.et */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J-\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0007\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\tJ\u0016\u0010\u000b\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002J\n\u0010\u0005\u001a\u00020\r*\u00020\fJ\n\u0010\u0005\u001a\u00020\u000f*\u00020\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/et;", "", "", "list", "", "a", "elem", "", "items", "([Ljava/lang/Object;)Ljava/util/List;", "methodArgs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/mediation/LevelPlayAdInfo;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "Lcom/unity3d/mediation/LevelPlayAdError;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "Ljava/lang/String;", "CONST_COMMA", "c", "CONST_START_OF_ARRAY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "CONST_END_OF_ARRAY", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13454et {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13454et f100070a = new C13454et();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final String CONST_COMMA = ",";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final String CONST_START_OF_ARRAY = "[";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final String CONST_END_OF_ARRAY = "]";

    private C13454et() {
    }

    /* JADX INFO: renamed from: a */
    private final String m94493a(Object elem) {
        if (!(elem instanceof String)) {
            return String.valueOf(elem);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('\'');
        sb.append(elem);
        sb.append('\'');
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private final String m94494a(List<?> list) {
        Iterator<T> it = list.iterator();
        String str = "[";
        while (it.hasNext()) {
            str = str + f100070a.m94493a(it.next()) + ',';
        }
        return StringsKt.m157986F0(str, ",") + ']';
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final AdInfo m94495a(@NotNull LevelPlayAdInfo levelPlayAdInfo) throws JSONException {
        Intrinsics.m151744j(levelPlayAdInfo, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auctionId", levelPlayAdInfo.getAuctionId());
        jSONObject.put("adUnit", levelPlayAdInfo.getAdFormat());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, levelPlayAdInfo.getCountry());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_ABTEST, levelPlayAdInfo.getAb());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_SEGMENT_NAME, levelPlayAdInfo.getSegmentName());
        jSONObject.put("placement", levelPlayAdInfo.getPlacementName());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_AD_NETWORK, levelPlayAdInfo.getAdNetwork());
        jSONObject.put("instanceName", levelPlayAdInfo.getInstanceName());
        jSONObject.put("instanceId", levelPlayAdInfo.getInstanceId());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, levelPlayAdInfo.getPrecision());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_ENCRYPTED_CPM, levelPlayAdInfo.getEncryptedCPM());
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_REVENUE, levelPlayAdInfo.getRevenue());
        return new AdInfo(new ImpressionData(jSONObject));
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IronSourceError m94496a(@NotNull LevelPlayAdError levelPlayAdError) {
        Intrinsics.m151744j(levelPlayAdError, "<this>");
        return new IronSourceError(levelPlayAdError.getErrorCode(), levelPlayAdError.getErrorMessage());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<Object> m94497a(@NotNull Object... items) {
        Intrinsics.m151744j(items, "items");
        return CollectionsKt.m151045q(Arrays.copyOf(items, items.length));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m94498b(@NotNull List<? extends Object> methodArgs) {
        Intrinsics.m151744j(methodArgs, "methodArgs");
        String str = new String();
        for (Object obj : methodArgs) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(obj instanceof List ? f100070a.m94494a((List<?>) obj) : f100070a.m94493a(obj));
            str = sb.toString() + ',';
        }
        return StringsKt.m157986F0(str, ",");
    }
}

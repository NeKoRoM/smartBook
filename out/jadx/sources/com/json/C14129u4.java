package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.u4 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/u4;", "", "Lorg/json/JSONObject;", "tokenData", "a", "Lcom/ironsource/ad$a;", "Lcom/ironsource/ad$a;", "adUnit", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "mAuctionKeyList", "Lcom/ironsource/cd;", "c", "Lcom/ironsource/cd;", "mGlobalDataReader", "<init>", "(Lcom/ironsource/ad$a;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14129u4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final C12918ad.a adUnit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ArrayList<String> mAuctionKeyList = new ArrayList<>(new C14010s4().m97831a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13357cd mGlobalDataReader = new C13357cd();

    public C14129u4(@Nullable C12918ad.a aVar) {
        this.adUnit = aVar;
    }

    /* JADX INFO: renamed from: a */
    private final JSONObject m98483a(JSONObject tokenData) throws JSONException {
        JSONObject jSONObjectM94218b = C13394dd.m94218b(tokenData.optJSONObject(C12918ad.f95483s));
        if (jSONObjectM94218b != null) {
            tokenData.put(C12918ad.f95483s, jSONObjectM94218b);
        }
        return tokenData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final JSONObject m98484a() {
        C12918ad.a aVar = this.adUnit;
        JSONObject jSONObjectM93901a = aVar != null ? this.mGlobalDataReader.m93901a(this.mAuctionKeyList, aVar) : null;
        if (jSONObjectM93901a == null) {
            jSONObjectM93901a = this.mGlobalDataReader.m93900a(this.mAuctionKeyList);
            Intrinsics.m151743i(jSONObjectM93901a, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
        return m98483a(jSONObjectM93901a);
    }
}

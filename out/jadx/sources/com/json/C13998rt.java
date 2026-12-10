package com.json;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.rt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\u000e\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/rt;", "", "Lorg/json/JSONObject;", "tokenData", "a", "Landroid/content/Context;", "context", "", "", "[Ljava/lang/String;", "mTokenKeyList", "Lcom/ironsource/cd;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/cd;", "mGlobalDataReader", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13998rt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String[] mTokenKeyList = C13961qt.INSTANCE.m97657a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13357cd mGlobalDataReader = new C13357cd();

    /* JADX INFO: renamed from: a */
    private final JSONObject m97785a(JSONObject tokenData) throws JSONException {
        JSONObject jSONObjectM94218b = C13394dd.m94218b(tokenData.optJSONObject(C12918ad.f95483s));
        if (jSONObjectM94218b != null) {
            tokenData.put(C12918ad.f95483s, jSONObjectM94218b);
        }
        return tokenData;
    }

    @Deprecated
    @NotNull
    /* JADX INFO: renamed from: a */
    public final JSONObject m97786a() throws JSONException {
        JSONObject jSONObjectM93902a = this.mGlobalDataReader.m93902a(this.mTokenKeyList);
        Intrinsics.m151743i(jSONObjectM93902a, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return m97785a(jSONObjectM93902a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final JSONObject m97787a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        JSONObject jSONObjectM93899a = this.mGlobalDataReader.m93899a(context, this.mTokenKeyList);
        Intrinsics.m151743i(jSONObjectM93899a, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return m97785a(jSONObjectM93899a);
    }
}

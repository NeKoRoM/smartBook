package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xg */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/xg;", "", "Lorg/json/JSONObject;", "a", "Ljava/util/ArrayList;", "", "Ljava/util/ArrayList;", "mInitDeferredDataKeyList", "Lcom/ironsource/cd;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/cd;", "mGlobalDataReader", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14252xg {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ArrayList<String> mInitDeferredDataKeyList = new ArrayList<>(new C14215wg().m98770a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13357cd mGlobalDataReader = new C13357cd();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final JSONObject m98942a() throws JSONException {
        JSONObject jSONObjectM93900a = this.mGlobalDataReader.m93900a(this.mInitDeferredDataKeyList);
        Intrinsics.m151743i(jSONObjectM93900a, "mGlobalDataReader.getDat…mInitDeferredDataKeyList)");
        return jSONObjectM93900a;
    }
}

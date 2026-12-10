package com.json;

import com.json.sdk.utils.SDKUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ue */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/ue;", "", "", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14139ue {
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m98518a() {
        String OMID_LIB_VERSION = C14332zm.f104890f;
        Intrinsics.m151743i(OMID_LIB_VERSION, "OMID_LIB_VERSION");
        return OMID_LIB_VERSION;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m98519b() {
        return C14332zm.f104889e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m98520c() {
        String sDKVersion = SDKUtils.getSDKVersion();
        Intrinsics.m151743i(sDKVersion, "getSDKVersion()");
        return sDKVersion;
    }
}

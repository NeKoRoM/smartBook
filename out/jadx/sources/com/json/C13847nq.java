package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.nq */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0010J\u0006\u0010\u0003\u001a\u00020\u0002R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0011"}, m150671d2 = {"Lcom/ironsource/nq;", "", "", "c", "Lcom/ironsource/dq;", "a", "Lcom/ironsource/dq;", "()Lcom/ironsource/dq;", "error", "Lcom/ironsource/jq;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/jq;", "()Lcom/ironsource/jq;", "sdkInitResponse", "<init>", "(Lcom/ironsource/dq;)V", "(Lcom/ironsource/jq;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13847nq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final SdkError error;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final C13635jq sdkInitResponse;

    public C13847nq(@NotNull SdkError error) {
        Intrinsics.m151744j(error, "error");
        this.error = error;
        this.sdkInitResponse = null;
    }

    public C13847nq(@NotNull C13635jq sdkInitResponse) {
        Intrinsics.m151744j(sdkInitResponse, "sdkInitResponse");
        this.sdkInitResponse = sdkInitResponse;
        this.error = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final SdkError getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C13635jq getSdkInitResponse() {
        return this.sdkInitResponse;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m97155c() {
        C13635jq c13635jq;
        if (this.error == null && (c13635jq = this.sdkInitResponse) != null) {
            return c13635jq.getFullResponse().m94112p();
        }
        return false;
    }
}

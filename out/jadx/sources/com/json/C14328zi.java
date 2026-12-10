package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.zi */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fB\t\b\u0016¢\u0006\u0004\b\u000b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m150671d2 = {"Lcom/ironsource/zi;", "", "Lcom/ironsource/rf;", "a", "Lcom/ironsource/rf;", "()Lcom/ironsource/rf;", "error", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "isSuccess", "<init>", "(Lcom/ironsource/rf;)V", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14328zi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final C13984rf error;

    public C14328zi() {
        this(null);
    }

    public C14328zi(@Nullable C13984rf c13984rf) {
        this.error = c13984rf;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C13984rf getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m99145b() {
        return this.error == null;
    }
}

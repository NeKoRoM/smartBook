package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ja */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0005\u0010\u0007R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0003\u0010\u0007R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\u000b\u0010\u0007R\"\u0010\u0012\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010\"\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/ja;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "(Z)V", "shouldUseAppSet", "shouldUseAdvertisingId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "shouldReuseAdvertisingId", "", "e", "I", "()I", "(I)V", "userAgentExpirationThresholdInHours", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13619ja {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13619ja f100803a = new C13619ja();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static boolean shouldUseAppSet = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean shouldUseAdvertisingId = true;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static boolean shouldReuseAdvertisingId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static int userAgentExpirationThresholdInHours;

    private C13619ja() {
    }

    /* JADX INFO: renamed from: a */
    public final void m95479a(int i3) {
        userAgentExpirationThresholdInHours = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m95480a(boolean z2) {
        shouldReuseAdvertisingId = z2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m95481a() {
        return shouldReuseAdvertisingId;
    }

    /* JADX INFO: renamed from: b */
    public final void m95482b(boolean z2) {
        shouldUseAdvertisingId = z2;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m95483b() {
        return shouldUseAdvertisingId;
    }

    /* JADX INFO: renamed from: c */
    public final void m95484c(boolean z2) {
        shouldUseAppSet = z2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m95485c() {
        return shouldUseAppSet;
    }

    /* JADX INFO: renamed from: d */
    public final int m95486d() {
        return userAgentExpirationThresholdInHours;
    }
}

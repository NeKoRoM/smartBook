package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.KtorDsl;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@KtorDsl
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/client/engine/HttpClientEngineConfig;", "", "", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "setThreadsCount", "(I)V", "threadsCount", "", "Z", "()Z", "setPipelining", "(Z)V", "pipelining", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class HttpClientEngineConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int threadsCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean pipelining;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getPipelining() {
        return this.pipelining;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getThreadsCount() {
        return this.threadsCount;
    }
}

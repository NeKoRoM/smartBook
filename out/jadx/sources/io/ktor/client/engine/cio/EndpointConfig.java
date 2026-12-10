package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\"\u0010\u001a\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\u001b\u0010\bR*\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u0003\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, m150671d2 = {"Lio/ktor/client/engine/cio/EndpointConfig;", "", "", "a", "I", "e", "()I", "setMaxConnectionsPerRoute", "(I)V", "maxConnectionsPerRoute", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "setKeepAliveTime", "(J)V", "keepAliveTime", "c", "f", "setPipelineMaxSize", "pipelineMaxSize", "setConnectTimeout", "connectTimeout", "g", "setSocketTimeout", "socketTimeout", "setConnectAttempts", "connectAttempts", "", "<set-?>", "Z", "()Z", "setAllowHalfClose", "(Z)V", "allowHalfClose", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EndpointConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int maxConnectionsPerRoute;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long keepAliveTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pipelineMaxSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long connectTimeout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long socketTimeout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int connectAttempts;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean allowHalfClose;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAllowHalfClose() {
        return this.allowHalfClose;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getConnectAttempts() {
        return this.connectAttempts;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getConnectTimeout() {
        return this.connectTimeout;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getKeepAliveTime() {
        return this.keepAliveTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxConnectionsPerRoute() {
        return this.maxConnectionsPerRoute;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getPipelineMaxSize() {
        return this.pipelineMaxSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getSocketTimeout() {
        return this.socketTimeout;
    }
}

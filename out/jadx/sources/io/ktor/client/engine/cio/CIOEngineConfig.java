package io.ktor.client.engine.cio;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.network.tls.TLSConfigBuilder;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lio/ktor/client/engine/cio/CIOEngineConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "Lio/ktor/client/engine/cio/EndpointConfig;", "c", "Lio/ktor/client/engine/cio/EndpointConfig;", "()Lio/ktor/client/engine/cio/EndpointConfig;", C13832nb.f102297r, "Lio/ktor/network/tls/TLSConfigBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/ktor/network/tls/TLSConfigBuilder;", "()Lio/ktor/network/tls/TLSConfigBuilder;", HttpRequest.DEFAULT_SCHEME, "", "e", "J", "()J", "setRequestTimeout", "(J)V", "requestTimeout", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CIOEngineConfig extends HttpClientEngineConfig {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final EndpointConfig endpoint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TLSConfigBuilder https;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long requestTimeout;

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EndpointConfig getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TLSConfigBuilder getHttps() {
        return this.https;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getRequestTimeout() {
        return this.requestTimeout;
    }
}

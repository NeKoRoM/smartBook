package io.ktor.client.plugins.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.ClientUpgradeContent;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.util.Base64Kt;
import io.ktor.util.CryptoKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/client/plugins/websocket/WebSocketContent;", "Lio/ktor/client/request/ClientUpgradeContent;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "nonce", "Lio/ktor/http/Headers;", "c", "Lio/ktor/http/Headers;", "()Lio/ktor/http/Headers;", "headers", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WebSocketContent extends ClientUpgradeContent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Headers headers;

    public WebSocketContent() {
        String str = Base64Kt.m148055g(CryptoKt.m148084b(16));
        Intrinsics.m151743i(str, "StringBuilder().apply(builderAction).toString()");
        this.nonce = str;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        HttpHeaders httpHeaders = HttpHeaders.f167841a;
        headersBuilder.mo147284f(httpHeaders.m146996E(), "websocket");
        headersBuilder.mo147284f(httpHeaders.m147006g(), "upgrade");
        headersBuilder.mo147284f(httpHeaders.m147025z(), str);
        headersBuilder.mo147284f(httpHeaders.m146992A(), "13");
        this.headers = headersBuilder.m146979p();
    }

    @Override // io.ktor.http.content.OutgoingContent
    /* JADX INFO: renamed from: c, reason: from getter */
    public Headers getHeaders() {
        return this.headers;
    }

    public String toString() {
        return "WebSocketContent";
    }
}

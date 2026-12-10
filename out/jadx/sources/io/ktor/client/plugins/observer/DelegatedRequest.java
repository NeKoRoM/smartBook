package io.ktor.client.plugins.observer;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpMethod;
import io.ktor.http.Url;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lio/ktor/client/plugins/observer/DelegatedRequest;", "Lio/ktor/client/request/HttpRequest;", "Lio/ktor/client/call/HttpClientCall;", NotificationCompat.CATEGORY_CALL, "origin", "<init>", "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/client/request/HttpRequest;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/client/call/HttpClientCall;", "w0", "()Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/util/Attributes;", "Q", "()Lio/ktor/util/Attributes;", "attributes", "Lio/ktor/http/content/OutgoingContent;", "getContent", "()Lio/ktor/http/content/OutgoingContent;", "content", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/http/Headers;", "a", "()Lio/ktor/http/Headers;", "headers", "Lio/ktor/http/HttpMethod;", "s0", "()Lio/ktor/http/HttpMethod;", "method", "Lio/ktor/http/Url;", "getUrl", "()Lio/ktor/http/Url;", "url", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DelegatedRequest implements HttpRequest {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpClientCall call;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ HttpRequest f167274c;

    public DelegatedRequest(HttpClientCall call, HttpRequest origin) {
        Intrinsics.m151744j(call, "call");
        Intrinsics.m151744j(origin, "origin");
        this.call = call;
        this.f167274c = origin;
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: Q */
    public Attributes getAttributes() {
        return this.f167274c.getAttributes();
    }

    @Override // io.ktor.http.HttpMessage
    /* JADX INFO: renamed from: a */
    public Headers getHeaders() {
        return this.f167274c.getHeaders();
    }

    @Override // io.ktor.client.request.HttpRequest
    public OutgoingContent getContent() {
        return this.f167274c.getContent();
    }

    @Override // io.ktor.client.request.HttpRequest, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f167274c.getCoroutineContext();
    }

    @Override // io.ktor.client.request.HttpRequest
    public Url getUrl() {
        return this.f167274c.getUrl();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: s0 */
    public HttpMethod getMethod() {
        return this.f167274c.getMethod();
    }

    @Override // io.ktor.client.request.HttpRequest
    /* JADX INFO: renamed from: w0, reason: from getter */
    public HttpClientCall getCall() {
        return this.call;
    }
}

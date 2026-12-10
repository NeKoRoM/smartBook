package io.ktor.client.engine.cio;

import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestData;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lio/ktor/client/engine/cio/RequestTask;", "", "Lio/ktor/client/request/HttpRequestData;", "request", "Lkotlinx/coroutines/CompletableDeferred;", "Lio/ktor/client/request/HttpResponseData;", C13371cr.f99728n, "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lio/ktor/client/request/HttpRequestData;Lkotlinx/coroutines/CompletableDeferred;Lkotlin/coroutines/CoroutineContext;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/ktor/client/request/HttpRequestData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/client/request/HttpRequestData;", "Lkotlinx/coroutines/CompletableDeferred;", "c", "()Lkotlinx/coroutines/CompletableDeferred;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class RequestTask {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final HttpRequestData request;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final CompletableDeferred response;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final CoroutineContext context;

    public RequestTask(HttpRequestData request, CompletableDeferred response, CoroutineContext context) {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(response, "response");
        Intrinsics.m151744j(context, "context");
        this.request = request;
        this.response = response;
        this.context = context;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CoroutineContext getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HttpRequestData getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CompletableDeferred getResponse() {
        return this.response;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestTask)) {
            return false;
        }
        RequestTask requestTask = (RequestTask) other;
        return Intrinsics.m151739e(this.request, requestTask.request) && Intrinsics.m151739e(this.response, requestTask.response) && Intrinsics.m151739e(this.context, requestTask.context);
    }

    public int hashCode() {
        return (((this.request.hashCode() * 31) + this.response.hashCode()) * 31) + this.context.hashCode();
    }

    public String toString() {
        return "RequestTask(request=" + this.request + ", response=" + this.response + ", context=" + this.context + ')';
    }
}

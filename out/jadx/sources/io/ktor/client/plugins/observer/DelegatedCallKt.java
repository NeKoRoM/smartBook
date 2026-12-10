package io.ktor.client.plugins.observer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.utils.p391io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/utils/io/ByteReadChannel;", "content", "a", "(Lio/ktor/client/call/HttpClientCall;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/statement/HttpResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/statement/HttpResponse;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/client/statement/HttpResponse;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DelegatedCallKt {
    /* JADX INFO: renamed from: a */
    public static final HttpClientCall m146605a(HttpClientCall httpClientCall, ByteReadChannel content) {
        Intrinsics.m151744j(httpClientCall, "<this>");
        Intrinsics.m151744j(content, "content");
        return new DelegatedCall(httpClientCall.getClient(), content, httpClientCall);
    }

    /* JADX INFO: renamed from: b */
    public static final HttpResponse m146606b(HttpResponse httpResponse, ByteReadChannel content) {
        Intrinsics.m151744j(httpResponse, "<this>");
        Intrinsics.m151744j(content, "content");
        return new DelegatedResponse(httpResponse.getCall(), content, httpResponse);
    }
}

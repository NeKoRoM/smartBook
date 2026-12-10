package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;", "Lio/ktor/client/request/HttpRequest;", "<anonymous parameter 0>", "Lio/ktor/client/statement/HttpResponse;", "<anonymous parameter 1>", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;Lio/ktor/client/request/HttpRequest;Lio/ktor/client/statement/HttpResponse;)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpRequestRetry$Configuration$noRetry$1 extends Lambda implements Function3<HttpRequestRetry.ShouldRetryContext, HttpRequest, HttpResponse, Boolean> {

    /* JADX INFO: renamed from: g */
    public static final HttpRequestRetry$Configuration$noRetry$1 f166869g = new HttpRequestRetry$Configuration$noRetry$1();

    HttpRequestRetry$Configuration$noRetry$1() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(HttpRequestRetry.ShouldRetryContext shouldRetryContext, HttpRequest httpRequest, HttpResponse httpResponse) {
        Intrinsics.m151744j(shouldRetryContext, "$this$null");
        Intrinsics.m151744j(httpRequest, "<anonymous parameter 0>");
        Intrinsics.m151744j(httpResponse, "<anonymous parameter 1>");
        return Boolean.FALSE;
    }
}

package io.ktor.client.request;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.HttpMessageBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\"(\u0010\u000e\u001a\u00020\t*\u00020\b2\u0006\u0010\u0004\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/http/HttpMessageBuilder;", "", C14170v8.h.f104159W, "", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/HttpMessageBuilder;Ljava/lang/String;Ljava/lang/Object;)V", "Lio/ktor/client/request/HttpRequestBuilder;", "", "a", "(Lio/ktor/client/request/HttpRequestBuilder;)I", "setPort", "(Lio/ktor/client/request/HttpRequestBuilder;I)V", "port", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final int m146771a(HttpRequestBuilder httpRequestBuilder) {
        Intrinsics.m151744j(httpRequestBuilder, "<this>");
        return httpRequestBuilder.getUrl().getPort();
    }

    /* JADX INFO: renamed from: b */
    public static final void m146772b(HttpMessageBuilder httpMessageBuilder, String key, Object obj) {
        Intrinsics.m151744j(httpMessageBuilder, "<this>");
        Intrinsics.m151744j(key, "key");
        if (obj != null) {
            httpMessageBuilder.getHeaders().mo147284f(key, obj.toString());
            Unit unit = Unit.f175455a;
        }
    }
}

package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.client.plugins.HttpTimeout;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lio/ktor/client/request/HttpRequestData;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/request/HttpRequestData;)Z", "a", "ktor-client-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EngineTasksKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m146231a(HttpRequestData httpRequestData) {
        HttpTimeout.HttpTimeoutCapabilityConfiguration httpTimeoutCapabilityConfiguration = (HttpTimeout.HttpTimeoutCapabilityConfiguration) httpRequestData.m146739c(HttpTimeout.INSTANCE);
        if (httpTimeoutCapabilityConfiguration != null) {
            return (httpTimeoutCapabilityConfiguration.get_connectTimeoutMillis() == null && httpTimeoutCapabilityConfiguration.get_socketTimeoutMillis() == null) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m146232b(HttpRequestData httpRequestData) {
        HttpMethod.Companion companion;
        Intrinsics.m151744j(httpRequestData, "<this>");
        List<Headers> listQ = CollectionsKt.m151045q(httpRequestData.getHeaders(), httpRequestData.getBody().getHeaders());
        if ((listQ instanceof Collection) && listQ.isEmpty()) {
            companion = HttpMethod.INSTANCE;
            if (!CollectionsKt.m151045q(companion.m147041b(), companion.m147042c()).contains(httpRequestData.getMethod())) {
            }
        } else {
            for (Headers headers : listQ) {
                HttpHeaders httpHeaders = HttpHeaders.f167841a;
                if (Intrinsics.m151739e(headers.get(httpHeaders.m147006g()), CampaignEx.JSON_NATIVE_VIDEO_CLOSE) || headers.contains(httpHeaders.m146996E())) {
                }
            }
            companion = HttpMethod.INSTANCE;
            if (!CollectionsKt.m151045q(companion.m147041b(), companion.m147042c()).contains(httpRequestData.getMethod()) && !m146231a(httpRequestData)) {
                return false;
            }
        }
        return true;
    }
}

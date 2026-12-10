package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Lio/ktor/http/URLProtocol;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/URLProtocol;)Z", "a", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class URLProtocolKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m147245a(URLProtocol uRLProtocol) {
        Intrinsics.m151744j(uRLProtocol, "<this>");
        return Intrinsics.m151739e(uRLProtocol.getName(), HttpRequest.DEFAULT_SCHEME) || Intrinsics.m151739e(uRLProtocol.getName(), "wss");
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m147246b(URLProtocol uRLProtocol) {
        Intrinsics.m151744j(uRLProtocol, "<this>");
        return Intrinsics.m151739e(uRLProtocol.getName(), "ws") || Intrinsics.m151739e(uRLProtocol.getName(), "wss");
    }
}

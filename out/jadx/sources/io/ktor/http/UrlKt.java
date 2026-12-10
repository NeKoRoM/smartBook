package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, m150671d2 = {"Lio/ktor/http/Url;", "", "a", "(Lio/ktor/http/Url;)Ljava/lang/String;", "authority", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "encodedUserAndPassword", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UrlKt {
    /* JADX INFO: renamed from: a */
    public static final String m147290a(Url url) {
        Intrinsics.m151744j(url, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(m147291b(url));
        if (url.getSpecifiedPort() == 0 || url.getSpecifiedPort() == url.getProtocol().getDefaultPort()) {
            sb.append(url.getHost());
        } else {
            sb.append(URLUtilsKt.m147255i(url));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final String m147291b(Url url) {
        Intrinsics.m151744j(url, "<this>");
        StringBuilder sb = new StringBuilder();
        URLUtilsKt.m147253g(sb, url.m147264f(), url.m147261c());
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}

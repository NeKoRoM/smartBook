package io.ktor.client.plugins.cache.storage;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.Headers;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001c\u001a\u00020\u00002\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b%\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b)\u0010/R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b!\u00104¨\u00065"}, m150671d2 = {"Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "", "Lio/ktor/http/Url;", "url", "Lio/ktor/http/HttpStatusCode;", "statusCode", "Lio/ktor/util/date/GMTDate;", "requestTime", "responseTime", "Lio/ktor/http/HttpProtocolVersion;", "version", "expires", "Lio/ktor/http/Headers;", "headers", "", "", "varyKeys", "", "body", "<init>", "(Lio/ktor/http/Url;Lio/ktor/http/HttpStatusCode;Lio/ktor/util/date/GMTDate;Lio/ktor/util/date/GMTDate;Lio/ktor/http/HttpProtocolVersion;Lio/ktor/util/date/GMTDate;Lio/ktor/http/Headers;Ljava/util/Map;[B)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "(Ljava/util/Map;Lio/ktor/util/date/GMTDate;)Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "Lio/ktor/http/Url;", "h", "()Lio/ktor/http/Url;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/HttpStatusCode;", "g", "()Lio/ktor/http/HttpStatusCode;", "c", "Lio/ktor/util/date/GMTDate;", "e", "()Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Lio/ktor/http/HttpProtocolVersion;", "j", "()Lio/ktor/http/HttpProtocolVersion;", "Lio/ktor/http/Headers;", "()Lio/ktor/http/Headers;", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "[B", "()[B", "ktor-client-core"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CachedResponseData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Url url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HttpStatusCode statusCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final GMTDate requestTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final GMTDate responseTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final HttpProtocolVersion version;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final GMTDate expires;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Headers headers;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Map varyKeys;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final byte[] body;

    public CachedResponseData(Url url, HttpStatusCode statusCode, GMTDate requestTime, GMTDate responseTime, HttpProtocolVersion version, GMTDate expires, Headers headers, Map varyKeys, byte[] body) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(statusCode, "statusCode");
        Intrinsics.m151744j(requestTime, "requestTime");
        Intrinsics.m151744j(responseTime, "responseTime");
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(expires, "expires");
        Intrinsics.m151744j(headers, "headers");
        Intrinsics.m151744j(varyKeys, "varyKeys");
        Intrinsics.m151744j(body, "body");
        this.url = url;
        this.statusCode = statusCode;
        this.requestTime = requestTime;
        this.responseTime = responseTime;
        this.version = version;
        this.expires = expires;
        this.headers = headers;
        this.varyKeys = varyKeys;
        this.body = body;
    }

    /* JADX INFO: renamed from: a */
    public final CachedResponseData m146542a(Map varyKeys, GMTDate expires) {
        Intrinsics.m151744j(varyKeys, "varyKeys");
        Intrinsics.m151744j(expires, "expires");
        return new CachedResponseData(this.url, this.statusCode, this.requestTime, this.responseTime, this.version, expires, this.headers, varyKeys, this.body);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final GMTDate getExpires() {
        return this.expires;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Headers getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final GMTDate getRequestTime() {
        return this.requestTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedResponseData)) {
            return false;
        }
        CachedResponseData cachedResponseData = (CachedResponseData) other;
        return Intrinsics.m151739e(this.url, cachedResponseData.url) && Intrinsics.m151739e(this.varyKeys, cachedResponseData.varyKeys);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final GMTDate getResponseTime() {
        return this.responseTime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final HttpStatusCode getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Url getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + this.varyKeys.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Map getVaryKeys() {
        return this.varyKeys;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final HttpProtocolVersion getVersion() {
        return this.version;
    }
}

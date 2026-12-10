package io.ktor.client.plugins.cookies;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import io.ktor.http.Cookie;
import io.ktor.http.IpParserKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.Url;
import io.ktor.util.TextKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lio/ktor/http/Cookie;", "Lio/ktor/http/Url;", IronSourceConstants.REQUEST_URL, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/Cookie;Lio/ktor/http/Url;)Z", "a", "(Lio/ktor/http/Cookie;Lio/ktor/http/Url;)Lio/ktor/http/Cookie;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CookiesStorageKt {
    /* JADX INFO: renamed from: a */
    public static final Cookie m146585a(Cookie cookie, Url requestUrl) {
        Cookie cookieM146879a = cookie;
        Intrinsics.m151744j(cookie, "<this>");
        Intrinsics.m151744j(requestUrl, "requestUrl");
        String path = cookie.getPath();
        if (path == null || !StringsKt.m157971R(path, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, false, 2, null)) {
            cookieM146879a = cookie.m146879a((991 & 1) != 0 ? cookie.name : null, (991 & 2) != 0 ? cookie.value : null, (991 & 4) != 0 ? cookie.encoding : null, (991 & 8) != 0 ? cookie.maxAge : 0, (991 & 16) != 0 ? cookie.expires : null, (991 & 32) != 0 ? cookie.domain : null, (991 & 64) != 0 ? cookie.path : requestUrl.m147262d(), (991 & 128) != 0 ? cookie.secure : false, (991 & 256) != 0 ? cookie.httpOnly : false, (991 & 512) != 0 ? cookie.extensions : null);
        }
        String domain = cookieM146879a.getDomain();
        return (domain == null || StringsKt.m158041n0(domain)) ? cookieM146879a.m146879a((991 & 1) != 0 ? cookieM146879a.name : null, (991 & 2) != 0 ? cookieM146879a.value : null, (991 & 4) != 0 ? cookieM146879a.encoding : null, (991 & 8) != 0 ? cookieM146879a.maxAge : 0, (991 & 16) != 0 ? cookieM146879a.expires : null, (991 & 32) != 0 ? cookieM146879a.domain : requestUrl.getHost(), (991 & 64) != 0 ? cookieM146879a.path : null, (991 & 128) != 0 ? cookieM146879a.secure : false, (991 & 256) != 0 ? cookieM146879a.httpOnly : false, (991 & 512) != 0 ? cookieM146879a.extensions : null) : cookieM146879a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        if (kotlin.text.StringsKt.m157980z(r8, '.' + r2, false, 2, null) == false) goto L24;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m146586b(Cookie cookie, Url requestUrl) {
        String strM148170c;
        String strT1;
        Intrinsics.m151744j(cookie, "<this>");
        Intrinsics.m151744j(requestUrl, "requestUrl");
        String domain = cookie.getDomain();
        if (domain == null || (strM148170c = TextKt.m148170c(domain)) == null || (strT1 = StringsKt.m158054t1(strM148170c, '.')) == null) {
            throw new IllegalStateException("Domain field should have the default value");
        }
        cookie.getPath();
        String path = cookie.getPath();
        if (path == null) {
            throw new IllegalStateException("Path field should have the default value");
        }
        if (!StringsKt.m158015a0(path, '/', false, 2, null)) {
            path = cookie.getPath() + '/';
        }
        String strM148170c2 = TextKt.m148170c(requestUrl.getHost());
        String strM147262d = requestUrl.m147262d();
        if (!StringsKt.m158015a0(strM147262d, '/', false, 2, null)) {
            strM147262d = strM147262d + '/';
        }
        if (!Intrinsics.m151739e(strM148170c2, strT1)) {
            if (!IpParserKt.m147158a(strM148170c2)) {
            }
            return false;
        }
        if (Intrinsics.m151739e(path, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) || Intrinsics.m151739e(strM147262d, path) || StringsKt.m157971R(strM147262d, path, false, 2, null)) {
            return !cookie.getSecure() || URLProtocolKt.m147245a(requestUrl.getProtocol());
        }
        return false;
    }
}

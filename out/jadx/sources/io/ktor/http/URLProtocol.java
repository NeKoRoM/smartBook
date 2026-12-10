package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.network.model.HttpRequest;
import io.ktor.util.CharsetKt;
import io.ktor.util.TextKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u0018"}, m150671d2 = {"Lio/ktor/http/URLProtocol;", "", "", "name", "", "defaultPort", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "e", "c", "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class URLProtocol {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final URLProtocol f168010d;

    /* JADX INFO: renamed from: e */
    private static final URLProtocol f168011e;

    /* JADX INFO: renamed from: f */
    private static final URLProtocol f168012f;

    /* JADX INFO: renamed from: g */
    private static final URLProtocol f168013g;

    /* JADX INFO: renamed from: h */
    private static final URLProtocol f168014h;

    /* JADX INFO: renamed from: i */
    private static final Map f168015i;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int defaultPort;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/http/URLProtocol$Companion;", "", "<init>", "()V", "", "name", "Lio/ktor/http/URLProtocol;", "a", "(Ljava/lang/String;)Lio/ktor/http/URLProtocol;", "HTTP", "Lio/ktor/http/URLProtocol;", "c", "()Lio/ktor/http/URLProtocol;", "WS", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "WSS", "e", "", "byName", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final URLProtocol m147240a(String name) {
            Intrinsics.m151744j(name, "name");
            String strM148170c = TextKt.m148170c(name);
            URLProtocol uRLProtocol = (URLProtocol) URLProtocol.INSTANCE.m147241b().get(strM148170c);
            return uRLProtocol == null ? new URLProtocol(strM148170c, 0) : uRLProtocol;
        }

        /* JADX INFO: renamed from: b */
        public final Map m147241b() {
            return URLProtocol.f168015i;
        }

        /* JADX INFO: renamed from: c */
        public final URLProtocol m147242c() {
            return URLProtocol.f168010d;
        }

        /* JADX INFO: renamed from: d */
        public final URLProtocol m147243d() {
            return URLProtocol.f168012f;
        }

        /* JADX INFO: renamed from: e */
        public final URLProtocol m147244e() {
            return URLProtocol.f168013g;
        }
    }

    static {
        URLProtocol uRLProtocol = new URLProtocol("http", 80);
        f168010d = uRLProtocol;
        URLProtocol uRLProtocol2 = new URLProtocol(HttpRequest.DEFAULT_SCHEME, 443);
        f168011e = uRLProtocol2;
        URLProtocol uRLProtocol3 = new URLProtocol("ws", 80);
        f168012f = uRLProtocol3;
        URLProtocol uRLProtocol4 = new URLProtocol("wss", 443);
        f168013g = uRLProtocol4;
        URLProtocol uRLProtocol5 = new URLProtocol("socks", 1080);
        f168014h = uRLProtocol5;
        List listQ = CollectionsKt.m151045q(uRLProtocol, uRLProtocol2, uRLProtocol3, uRLProtocol4, uRLProtocol5);
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listQ, 10)), 16));
        for (Object obj : listQ) {
            linkedHashMap.put(((URLProtocol) obj).name, obj);
        }
        f168015i = linkedHashMap;
    }

    public URLProtocol(String name, int i3) {
        Intrinsics.m151744j(name, "name");
        this.name = name;
        this.defaultPort = i3;
        for (int i4 = 0; i4 < name.length(); i4++) {
            if (!CharsetKt.m148076a(name.charAt(i4))) {
                throw new IllegalArgumentException("All characters should be lower case");
            }
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getDefaultPort() {
        return this.defaultPort;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof URLProtocol)) {
            return false;
        }
        URLProtocol uRLProtocol = (URLProtocol) other;
        return Intrinsics.m151739e(this.name, uRLProtocol.name) && this.defaultPort == uRLProtocol.defaultPort;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.defaultPort;
    }

    public String toString() {
        return "URLProtocol(name=" + this.name + ", defaultPort=" + this.defaultPort + ')';
    }
}

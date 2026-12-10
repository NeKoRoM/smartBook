package io.ktor.http;

import com.json.C13293am;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/http/HttpMethod;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class HttpMethod {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final HttpMethod f167894c;

    /* JADX INFO: renamed from: d */
    private static final HttpMethod f167895d;

    /* JADX INFO: renamed from: e */
    private static final HttpMethod f167896e;

    /* JADX INFO: renamed from: f */
    private static final HttpMethod f167897f;

    /* JADX INFO: renamed from: g */
    private static final HttpMethod f167898g;

    /* JADX INFO: renamed from: h */
    private static final HttpMethod f167899h;

    /* JADX INFO: renamed from: i */
    private static final HttpMethod f167900i;

    /* JADX INFO: renamed from: j */
    private static final List f167901j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String value;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/http/HttpMethod$Companion;", "", "<init>", "()V", "Lio/ktor/http/HttpMethod;", "Get", "Lio/ktor/http/HttpMethod;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/http/HttpMethod;", "Head", "c", "", "DefaultMethods", "Ljava/util/List;", "a", "()Ljava/util/List;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m147040a() {
            return HttpMethod.f167901j;
        }

        /* JADX INFO: renamed from: b */
        public final HttpMethod m147041b() {
            return HttpMethod.f167894c;
        }

        /* JADX INFO: renamed from: c */
        public final HttpMethod m147042c() {
            return HttpMethod.f167899h;
        }
    }

    static {
        HttpMethod httpMethod = new HttpMethod(C13293am.f99294a);
        f167894c = httpMethod;
        HttpMethod httpMethod2 = new HttpMethod(C13293am.f99295b);
        f167895d = httpMethod2;
        HttpMethod httpMethod3 = new HttpMethod("PUT");
        f167896e = httpMethod3;
        HttpMethod httpMethod4 = new HttpMethod("PATCH");
        f167897f = httpMethod4;
        HttpMethod httpMethod5 = new HttpMethod("DELETE");
        f167898g = httpMethod5;
        HttpMethod httpMethod6 = new HttpMethod("HEAD");
        f167899h = httpMethod6;
        HttpMethod httpMethod7 = new HttpMethod("OPTIONS");
        f167900i = httpMethod7;
        f167901j = CollectionsKt.m151045q(httpMethod, httpMethod2, httpMethod3, httpMethod4, httpMethod5, httpMethod6, httpMethod7);
    }

    public HttpMethod(String value) {
        Intrinsics.m151744j(value, "value");
        this.value = value;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HttpMethod) && Intrinsics.m151739e(this.value, ((HttpMethod) other).value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return "HttpMethod(value=" + this.value + ')';
    }
}

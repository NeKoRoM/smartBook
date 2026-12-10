package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.StringValues;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/http/Headers;", "Lio/ktor/util/StringValues;", "a", "Companion", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface Headers extends StringValues {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f167786a;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/http/Headers$Companion;", "", "<init>", "()V", "Lio/ktor/http/Headers;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/Headers;", "a", "()Lio/ktor/http/Headers;", "getEmpty$annotations", "Empty", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f167786a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Headers Empty = EmptyHeaders.f167768c;

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Headers m146973a() {
            return Empty;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static boolean m146974a(Headers headers, String name) {
            Intrinsics.m151744j(name, "name");
            return StringValues.DefaultImpls.m148143a(headers, name);
        }

        /* JADX INFO: renamed from: b */
        public static void m146975b(Headers headers, Function2 body) {
            Intrinsics.m151744j(body, "body");
            StringValues.DefaultImpls.m148144b(headers, body);
        }

        /* JADX INFO: renamed from: c */
        public static String m146976c(Headers headers, String name) {
            Intrinsics.m151744j(name, "name");
            return StringValues.DefaultImpls.m148145c(headers, name);
        }
    }
}

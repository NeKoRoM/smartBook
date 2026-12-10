package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"", "Lio/ktor/http/HttpStatusCode;", "a", "()Ljava/util/List;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/HttpStatusCode;)Z", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpStatusCodeKt {
    /* JADX INFO: renamed from: a */
    public static final List m147155a() {
        HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
        return CollectionsKt.m151045q(companion.m147133e(), companion.m147119Q(), companion.m147109G(), companion.m147103A(), companion.m147134f(), companion.m147129a(), companion.m147150v(), companion.m147149u(), companion.m147115M(), companion.m147104B(), companion.m147147s(), companion.m147148t(), companion.m147146r(), companion.m147138j(), companion.m147116N(), companion.m147154z(), companion.m147126X(), companion.m147118P(), companion.m147120R(), companion.m147107E(), companion.m147131c(), companion.m147122T(), companion.m147106D(), companion.m147137i(), companion.m147152x(), companion.m147145q(), companion.m147151w(), companion.m147110H(), companion.m147112J(), companion.m147132d(), companion.m147140l(), companion.m147143o(), companion.m147108F(), companion.m147105C(), companion.m147113K(), companion.m147124V(), companion.m147114L(), companion.m147135g(), companion.m147123U(), companion.m147144p(), companion.m147136h(), companion.m147125W(), companion.m147121S(), companion.m147111I(), companion.m147142n(), companion.m147153y(), companion.m147130b(), companion.m147117O(), companion.m147139k(), companion.m147128Z(), companion.m147127Y(), companion.m147141m());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m147156b(HttpStatusCode httpStatusCode) {
        Intrinsics.m151744j(httpStatusCode, "<this>");
        int iM147102b0 = httpStatusCode.getValue();
        return 200 <= iM147102b0 && iM147102b0 < 300;
    }
}

package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.pool.DefaultPool;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "indent", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "", "c", "(Lio/ktor/http/cio/HttpHeadersMap;Ljava/lang/String;Ljava/lang/Appendable;)V", "", "a", "[I", "EMPTY_INT_LIST", "Lio/ktor/utils/io/pool/DefaultPool;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/pool/DefaultPool;", "IntArrayPool", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpHeadersMapKt {

    /* JADX INFO: renamed from: a */
    private static final int[] f168156a = new int[0];

    /* JADX INFO: renamed from: b */
    private static final DefaultPool f168157b = new DefaultPool<int[]>() { // from class: io.ktor.http.cio.HttpHeadersMapKt$IntArrayPool$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.p391io.pool.DefaultPool
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public int[] mo146819e() {
            return new int[512];
        }
    };

    /* JADX INFO: renamed from: c */
    public static final void m147359c(HttpHeadersMap httpHeadersMap, String indent, Appendable out) throws IOException {
        Intrinsics.m151744j(httpHeadersMap, "<this>");
        Intrinsics.m151744j(indent, "indent");
        Intrinsics.m151744j(out, "out");
        int iM147348e = httpHeadersMap.m147348e();
        for (int i3 = 0; i3 < iM147348e; i3++) {
            out.append(indent);
            out.append(httpHeadersMap.m147349f(i3));
            out.append(" => ");
            out.append(httpHeadersMap.m147352i(i3));
            out.append("\n");
        }
    }
}

package io.ktor.http.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteReadChannelJVMKt;
import io.ktor.utils.p391io.ByteWriteChannel;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0010\t\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a?\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"", "contentLength", "", "transferEncoding", "Lio/ktor/http/cio/ConnectionOptions;", "connectionOptions", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLjava/lang/CharSequence;Lio/ktor/http/cio/ConnectionOptions;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/lang/CharSequence;)Z", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpBodyKt {
    /* JADX INFO: renamed from: a */
    private static final boolean m147342a(CharSequence charSequence) {
        if (CharsKt.m147454b(charSequence, 0, 0, "chunked", 3, null)) {
            return true;
        }
        boolean z2 = false;
        if (CharsKt.m147454b(charSequence, 0, 0, "identity", 3, null)) {
            return false;
        }
        Iterator it = StringsKt.m157995O0(charSequence, new String[]{StringUtils.COMMA}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.m158044o1((String) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.m151739e(lowerCase, "chunked")) {
                if (z2) {
                    throw new IllegalArgumentException("Double-chunked TE is not supported: " + ((Object) charSequence));
                }
                z2 = true;
            } else if (!Intrinsics.m151739e(lowerCase, "identity")) {
                throw new IllegalArgumentException("Unsupported transfer encoding " + lowerCase);
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m147343b(long j3, CharSequence charSequence, ConnectionOptions connectionOptions, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) {
        if (charSequence != null && m147342a(charSequence)) {
            Object objM147318c = ChunkedTransferEncodingKt.m147318c(byteReadChannel, byteWriteChannel, continuation);
            return objM147318c == IntrinsicsKt.m151432f() ? objM147318c : Unit.f175455a;
        }
        if (j3 != -1) {
            Object objM148610c = ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannel, j3, continuation);
            return objM148610c == IntrinsicsKt.m151432f() ? objM148610c : Unit.f175455a;
        }
        if (connectionOptions == null || !connectionOptions.getClose()) {
            byteWriteChannel.mo148451f(new IllegalStateException("Failed to parse request body: request body length should be specified,\nchunked transfer encoding should be used or\nkeep-alive should be disabled (connection: close)"));
            return Unit.f175455a;
        }
        Object objM148610c2 = ByteReadChannelJVMKt.m148610c(byteReadChannel, byteWriteChannel, Long.MAX_VALUE, continuation);
        return objM148610c2 == IntrinsicsKt.m151432f() ? objM148610c2 : Unit.f175455a;
    }
}

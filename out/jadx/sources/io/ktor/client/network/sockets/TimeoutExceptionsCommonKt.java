package io.ktor.client.network.sockets;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.request.HttpRequestData;
import io.ktor.util.PlatformUtils;
import io.ktor.utils.p391io.ByteChannel;
import io.ktor.utils.p391io.ByteReadChannel;
import io.ktor.utils.p391io.ByteWriteChannel;
import io.ktor.utils.p391io.CoroutinesKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/client/request/HttpRequestData;", "request", "a", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/client/request/HttpRequestData;)Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/utils/io/ByteWriteChannel;", "output", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/client/request/HttpRequestData;)Lio/ktor/utils/io/ByteWriteChannel;", "ktor-client-core"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TimeoutExceptionsCommonKt {
    /* JADX INFO: renamed from: a */
    public static final ByteReadChannel m146250a(CoroutineScope coroutineScope, ByteReadChannel input, HttpRequestData request) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(request, "request");
        if (PlatformUtils.f169227a.m148139b()) {
            return input;
        }
        ByteChannel byteChannelM146254a = TimeoutExceptionsKt.m146254a(request);
        CoroutinesKt.m148660f(coroutineScope, null, byteChannelM146254a, new TimeoutExceptionsCommonKt$mapEngineExceptions$1(input, byteChannelM146254a, null), 1, null);
        return byteChannelM146254a;
    }

    /* JADX INFO: renamed from: b */
    public static final ByteWriteChannel m146251b(CoroutineScope coroutineScope, ByteWriteChannel output, HttpRequestData request) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(output, "output");
        Intrinsics.m151744j(request, "request");
        if (PlatformUtils.f169227a.m148139b()) {
            return output;
        }
        ByteChannel byteChannelM146254a = TimeoutExceptionsKt.m146254a(request);
        CoroutinesKt.m148660f(coroutineScope, null, byteChannelM146254a, new TimeoutExceptionsCommonKt$mapEngineExceptions$2(byteChannelM146254a, output, null), 1, null);
        return byteChannelM146254a;
    }
}

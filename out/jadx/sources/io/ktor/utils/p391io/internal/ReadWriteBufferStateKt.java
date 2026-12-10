package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m150671d2 = {"Ljava/nio/ByteBuffer;", "a", "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "EmptyByteBuffer", "Lio/ktor/utils/io/internal/RingBufferCapacity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/internal/RingBufferCapacity;", "()Lio/ktor/utils/io/internal/RingBufferCapacity;", "EmptyCapacity", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ReadWriteBufferStateKt {

    /* JADX INFO: renamed from: a */
    private static final ByteBuffer f170214a;

    /* JADX INFO: renamed from: b */
    private static final RingBufferCapacity f170215b;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        Intrinsics.m151743i(byteBufferAllocate, "allocate(0)");
        f170214a = byteBufferAllocate;
        f170215b = new RingBufferCapacity(0);
    }

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer m149092a() {
        return f170214a;
    }

    /* JADX INFO: renamed from: b */
    public static final RingBufferCapacity m149093b() {
        return f170215b;
    }
}

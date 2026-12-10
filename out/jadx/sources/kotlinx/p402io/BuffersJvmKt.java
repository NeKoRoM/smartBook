package kotlinx.p402io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlinx/io/Buffer;", "Ljava/nio/ByteBuffer;", "sink", "", "a", "(Lkotlinx/io/Buffer;Ljava/nio/ByteBuffer;)I", "source", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/io/Buffer;Ljava/nio/ByteBuffer;)Lkotlinx/io/Buffer;", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BuffersJvmKt {
    /* JADX INFO: renamed from: a */
    public static final int m159788a(Buffer buffer, ByteBuffer sink) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), segment.limit - segment.pos);
        sink.put(segment.data, segment.pos, iMin);
        segment.pos += iMin;
        buffer.m159783g(buffer.getSize() - ((long) iMin));
        if (segment.pos == segment.limit) {
            buffer.head = segment.m159792b();
            SegmentPool.m159798b(segment);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: b */
    public static final Buffer m159789b(Buffer buffer, ByteBuffer source) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        int iRemaining = source.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            Segment segmentM159784h = buffer.m159784h(1);
            int iMin = Math.min(i3, 8192 - segmentM159784h.limit);
            source.get(segmentM159784h.data, segmentM159784h.limit, iMin);
            i3 -= iMin;
            segmentM159784h.limit += iMin;
        }
        buffer.m159783g(buffer.getSize() + ((long) iRemaining));
        return buffer;
    }
}

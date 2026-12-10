package kotlinx.p402io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\nR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lkotlinx/io/PeekSource;", "Lkotlinx/io/RawSource;", "Lkotlinx/io/Buffer;", "sink", "", "byteCount", "J1", "(Lkotlinx/io/Buffer;J)J", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lkotlinx/io/Source;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/io/Source;", "upstream", "c", "Lkotlinx/io/Buffer;", "getBuffer$annotations", "buffer", "Lkotlinx/io/Segment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/io/Segment;", "expectedSegment", "", "f", "I", "expectedPos", "", "g", "Z", "closed", "h", "J", "pos", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PeekSource implements RawSource {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Source upstream;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Buffer buffer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Segment expectedSegment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int expectedPos;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long pos;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // kotlinx.p402io.RawSource
    /* JADX INFO: renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo159776J1(Buffer sink, long byteCount) {
        Segment segment;
        Intrinsics.m151744j(sink, "sink");
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount (" + byteCount + ") < 0").toString());
        }
        Segment segment2 = this.expectedSegment;
        if (segment2 != null) {
            Segment segment3 = this.buffer.head;
            if (segment2 == segment3) {
                int i3 = this.expectedPos;
                Intrinsics.m151741g(segment3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (!this.upstream.request(this.pos + 1)) {
            return -1L;
        }
        if (this.expectedSegment == null && (segment = this.buffer.head) != null) {
            this.expectedSegment = segment;
            Intrinsics.m151741g(segment);
            this.expectedPos = segment.pos;
        }
        long jMin = Math.min(byteCount, this.buffer.getSize() - this.pos);
        Buffer buffer = this.buffer;
        long j3 = this.pos;
        buffer.m159779c(sink, j3, j3 + jMin);
        this.pos += jMin;
        return jMin;
    }

    @Override // kotlinx.p402io.RawSource, java.lang.AutoCloseable, kotlinx.p402io.RawSink
    public void close() {
        this.closed = true;
    }
}

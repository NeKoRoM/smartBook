package kotlinx.p402io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kotlinx.io.InputStreamSource, reason: from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m150671d2 = {"Lkotlinx/io/InputStreamSource;", "Lkotlinx/io/RawSource;", "Lkotlinx/io/Buffer;", "sink", "", "byteCount", "J1", "(Lkotlinx/io/Buffer;J)J", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "toString", "()Ljava/lang/String;", "Ljava/io/InputStream;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/InputStream;", "input", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
class RawSource implements kotlinx.p402io.RawSource {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InputStream input;

    @Override // kotlinx.p402io.RawSource
    /* JADX INFO: renamed from: J1 */
    public long mo159776J1(Buffer sink, long byteCount) throws IOException {
        Intrinsics.m151744j(sink, "sink");
        if (byteCount == 0) {
            return 0L;
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount (" + byteCount + ") < 0").toString());
        }
        try {
            Segment segmentM159784h = sink.m159784h(1);
            int i3 = this.input.read(segmentM159784h.data, segmentM159784h.limit, (int) Math.min(byteCount, 8192 - segmentM159784h.limit));
            if (i3 != -1) {
                segmentM159784h.limit += i3;
                long j3 = i3;
                sink.m159783g(sink.getSize() + j3);
                return j3;
            }
            if (segmentM159784h.pos != segmentM159784h.limit) {
                return -1L;
            }
            sink.head = segmentM159784h.m159792b();
            SegmentPool.m159798b(segmentM159784h);
            return -1L;
        } catch (AssertionError e3) {
            if (JvmCoreKt.m159790a(e3)) {
                throw new IOException(e3);
            }
            throw e3;
        }
    }

    @Override // kotlinx.p402io.RawSource, java.lang.AutoCloseable, kotlinx.p402io.RawSink
    public void close() throws IOException {
        this.input.close();
    }

    public String toString() {
        return "RawSource(" + this.input + ')';
    }
}

package kotlinx.p402io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kotlinx.io.OutputStreamSink, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Lkotlinx/io/OutputStreamSink;", "Lkotlinx/io/RawSink;", "Lkotlinx/io/Buffer;", "source", "", "byteCount", "", "o", "(Lkotlinx/io/Buffer;J)V", "flush", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "toString", "()Ljava/lang/String;", "Ljava/io/OutputStream;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/OutputStream;", "out", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
class RawSink implements kotlinx.p402io.RawSink {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OutputStream out;

    @Override // kotlinx.p402io.RawSink
    public void close() throws IOException {
        this.out.close();
    }

    @Override // kotlinx.p402io.RawSink, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // kotlinx.p402io.RawSink
    /* JADX INFO: renamed from: o */
    public void mo159787o(Buffer source, long byteCount) throws IOException {
        Intrinsics.m151744j(source, "source");
        _UtilKt.m159809b(source.getSize(), 0L, byteCount);
        while (byteCount > 0) {
            Segment segment = source.head;
            Intrinsics.m151741g(segment);
            int iMin = (int) Math.min(byteCount, segment.limit - segment.pos);
            this.out.write(segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j3 = iMin;
            byteCount -= j3;
            source.m159783g(source.getSize() - j3);
            if (segment.pos == segment.limit) {
                source.head = segment.m159792b();
                SegmentPool.m159798b(segment);
            }
        }
    }

    public String toString() {
        return "RawSink(" + this.out + ')';
    }
}

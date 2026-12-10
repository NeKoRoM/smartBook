package kotlinx.p402io;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: kotlinx.io.RealSource, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\b,\u0010\u001a\u001a\u0004\b*\u0010+¨\u0006."}, m150671d2 = {"Lkotlinx/io/RealSource;", "Lkotlinx/io/Source;", "Lkotlinx/io/Buffer;", "sink", "", "byteCount", "J1", "(Lkotlinx/io/Buffer;J)J", "", "exhausted", "()Z", "", "require", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "", "startIndex", "endIndex", "F1", "([BII)I", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "toString", "()Ljava/lang/String;", "Lkotlinx/io/RawSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/io/RawSource;", "getSource", "()Lkotlinx/io/RawSource;", "source", "c", "Z", "closed", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/io/Buffer;", "bufferField", "getBuffer", "()Lkotlinx/io/Buffer;", "getBuffer$annotations", "buffer", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class buffered implements Source {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RawSource source;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Buffer bufferField;

    @Override // kotlinx.p402io.Source
    /* JADX INFO: renamed from: F1 */
    public int mo159775F1(byte[] sink, int startIndex, int endIndex) {
        Intrinsics.m151744j(sink, "sink");
        _UtilKt.m159808a(sink.length, startIndex, endIndex);
        if (this.bufferField.getSize() == 0 && this.source.mo159776J1(this.bufferField, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.bufferField.mo159775F1(sink, startIndex, ((int) Math.min(endIndex - startIndex, this.bufferField.getSize())) + startIndex);
    }

    @Override // kotlinx.p402io.RawSource
    /* JADX INFO: renamed from: J1 */
    public long mo159776J1(Buffer sink, long byteCount) {
        Intrinsics.m151744j(sink, "sink");
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.bufferField.getSize() == 0 && this.source.mo159776J1(this.bufferField, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.bufferField.mo159776J1(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // kotlinx.p402io.RawSource, java.lang.AutoCloseable, kotlinx.p402io.RawSink
    public void close() throws EOFException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.m159777a();
    }

    @Override // kotlinx.p402io.Source
    public boolean exhausted() {
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        return this.bufferField.exhausted() && this.source.mo159776J1(this.bufferField, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // kotlinx.p402io.Source, kotlinx.p402io.Sink
    /* JADX INFO: renamed from: getBuffer, reason: from getter */
    public Buffer getBufferField() {
        return this.bufferField;
    }

    @Override // kotlinx.p402io.Source
    public byte readByte() throws EOFException {
        require(1L);
        return this.bufferField.readByte();
    }

    @Override // kotlinx.p402io.Source
    public boolean request(long byteCount) {
        if (this.closed) {
            throw new IllegalStateException("Source is closed.");
        }
        if (byteCount >= 0) {
            while (this.bufferField.getSize() < byteCount) {
                if (this.source.mo159776J1(this.bufferField, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
    }

    @Override // kotlinx.p402io.Source
    public void require(long byteCount) throws EOFException {
        if (request(byteCount)) {
            return;
        }
        throw new EOFException("Source doesn't contain required number of bytes (" + byteCount + ").");
    }

    public String toString() {
        return "buffered(" + this.source + ')';
    }
}

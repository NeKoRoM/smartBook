package kotlinx.p402io;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\nJ'\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020!H\u0000¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020!H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0011J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u00010'8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0018\u00106R*\u0010<\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00109\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u0010\nR \u0010A\u001a\u00020\u00008\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010=\u0012\u0004\b@\u0010\u0011\u001a\u0004\b>\u0010?¨\u0006B"}, m150671d2 = {"Lkotlinx/io/Buffer;", "Lkotlinx/io/Source;", "Lkotlinx/io/Sink;", "", "exhausted", "()Z", "", "byteCount", "", "require", "(J)V", "request", "(J)Z", "", "readByte", "()B", "f0", "()V", "flush", "out", "startIndex", "endIndex", "c", "(Lkotlinx/io/Buffer;JJ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)B", "a", "skip", "", "sink", "", "F1", "([BII)I", "J1", "(Lkotlinx/io/Buffer;J)J", "minimumCapacity", "Lkotlinx/io/Segment;", "h", "(I)Lkotlinx/io/Segment;", "source", "i", "([BII)V", "o", "(Lkotlinx/io/Buffer;J)V", "byte", "j", "(B)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "toString", "()Ljava/lang/String;", "Lkotlinx/io/Segment;", TtmlNode.TAG_HEAD, "value", "J", "e", "g", "size", "Lkotlinx/io/Buffer;", "getBuffer", "()Lkotlinx/io/Buffer;", "getBuffer$annotations", "buffer", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Buffer implements Source, Sink {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Segment head;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Buffer buffer;

    @Override // kotlinx.p402io.Source
    /* JADX INFO: renamed from: F1 */
    public int mo159775F1(byte[] sink, int startIndex, int endIndex) {
        Intrinsics.m151744j(sink, "sink");
        _UtilKt.m159808a(sink.length, startIndex, endIndex);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(endIndex - startIndex, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i3 = segment.pos;
        ArraysKt.m150873j(bArr, sink, startIndex, i3, i3 + iMin);
        int i4 = segment.pos + iMin;
        segment.pos = i4;
        this.size -= (long) iMin;
        if (i4 == segment.limit) {
            this.head = segment.m159792b();
            SegmentPool.m159798b(segment);
        }
        return iMin;
    }

    @Override // kotlinx.p402io.RawSource
    /* JADX INFO: renamed from: J1 */
    public long mo159776J1(Buffer sink, long byteCount) {
        Intrinsics.m151744j(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount (" + byteCount + ") < 0").toString());
        }
        long j3 = this.size;
        if (j3 == 0) {
            return -1L;
        }
        if (byteCount > j3) {
            byteCount = j3;
        }
        sink.mo159787o(this, byteCount);
        return byteCount;
    }

    /* JADX INFO: renamed from: a */
    public final void m159777a() throws EOFException {
        skip(this.size);
    }

    /* JADX INFO: renamed from: b */
    public final long m159778b() {
        long j3 = this.size;
        if (j3 == 0) {
            return 0L;
        }
        Segment segment = this.head;
        Intrinsics.m151741g(segment);
        Segment segment2 = segment.prev;
        Intrinsics.m151741g(segment2);
        int i3 = segment2.limit;
        return (i3 >= 8192 || !segment2.owner) ? j3 : j3 - ((long) (i3 - segment2.pos));
    }

    /* JADX INFO: renamed from: c */
    public final void m159779c(Buffer out, long startIndex, long endIndex) {
        Intrinsics.m151744j(out, "out");
        _UtilKt.m159808a(this.size, startIndex, endIndex);
        if (startIndex == endIndex) {
            return;
        }
        long j3 = endIndex - startIndex;
        out.size += j3;
        Segment segment = this.head;
        while (true) {
            Intrinsics.m151741g(segment);
            int i3 = segment.limit;
            int i4 = segment.pos;
            if (startIndex < i3 - i4) {
                break;
            }
            startIndex -= (long) (i3 - i4);
            segment = segment.next;
        }
        while (j3 > 0) {
            Intrinsics.m151741g(segment);
            Segment segmentM159794d = segment.m159794d();
            int i5 = segmentM159794d.pos + ((int) startIndex);
            segmentM159794d.pos = i5;
            segmentM159794d.limit = Math.min(i5 + ((int) j3), segmentM159794d.limit);
            Segment segment2 = out.head;
            if (segment2 == null) {
                segmentM159794d.prev = segmentM159794d;
                segmentM159794d.next = segmentM159794d;
                out.head = segmentM159794d;
            } else {
                Intrinsics.m151741g(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.m151741g(segment3);
                segment3.m159793c(segmentM159794d);
            }
            j3 -= (long) (segmentM159794d.limit - segmentM159794d.pos);
            segment = segment.next;
            startIndex = 0;
        }
    }

    @Override // kotlinx.p402io.RawSource, java.lang.AutoCloseable, kotlinx.p402io.RawSink
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public final byte m159780d(long position) {
        long j3 = 0;
        if (position < 0 || position >= this.size) {
            throw new IndexOutOfBoundsException("position (" + position + ") is not within the range [0..size(" + this.size + "))");
        }
        Segment segment = this.head;
        if (segment == null) {
            Intrinsics.m151741g(null);
            throw null;
        }
        if (getSize() - position < position) {
            long size = getSize();
            while (size > position) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            Intrinsics.m151741g(segment);
            return segment.data[(int) ((((long) segment.pos) + position) - size)];
        }
        while (true) {
            long j4 = ((long) (segment.limit - segment.pos)) + j3;
            if (j4 > position) {
                Intrinsics.m151741g(segment);
                return segment.data[(int) ((((long) segment.pos) + position) - j3)];
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            j3 = j4;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // kotlinx.p402io.Source
    public boolean exhausted() {
        return this.size == 0;
    }

    @Override // kotlinx.p402io.Sink
    /* JADX INFO: renamed from: f0 */
    public void mo159782f0() {
    }

    @Override // kotlinx.p402io.Sink, kotlinx.p402io.RawSink, java.io.Flushable
    public void flush() {
    }

    /* JADX INFO: renamed from: g */
    public final void m159783g(long j3) {
        this.size = j3;
    }

    @Override // kotlinx.p402io.Source, kotlinx.p402io.Sink
    public Buffer getBuffer() {
        return this.buffer;
    }

    /* JADX INFO: renamed from: h */
    public final Segment m159784h(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = this.head;
        if (segment != null) {
            Intrinsics.m151741g(segment);
            Segment segment2 = segment.prev;
            Intrinsics.m151741g(segment2);
            return (segment2.limit + minimumCapacity > 8192 || !segment2.owner) ? segment2.m159793c(SegmentPool.m159799c()) : segment2;
        }
        Segment segmentM159799c = SegmentPool.m159799c();
        this.head = segmentM159799c;
        segmentM159799c.prev = segmentM159799c;
        segmentM159799c.next = segmentM159799c;
        return segmentM159799c;
    }

    /* JADX INFO: renamed from: i */
    public void m159785i(byte[] source, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        _UtilKt.m159808a(source.length, startIndex, endIndex);
        int i3 = startIndex;
        while (i3 < endIndex) {
            Segment segmentM159784h = m159784h(1);
            int iMin = Math.min(endIndex - i3, 8192 - segmentM159784h.limit);
            int i4 = i3 + iMin;
            ArraysKt.m150873j(source, segmentM159784h.data, segmentM159784h.limit, i3, i4);
            segmentM159784h.limit += iMin;
            i3 = i4;
        }
        this.size += (long) (endIndex - startIndex);
    }

    /* JADX INFO: renamed from: j */
    public void m159786j(byte b3) {
        Segment segmentM159784h = m159784h(1);
        byte[] bArr = segmentM159784h.data;
        int i3 = segmentM159784h.limit;
        segmentM159784h.limit = i3 + 1;
        bArr[i3] = b3;
        this.size++;
    }

    @Override // kotlinx.p402io.RawSink
    /* JADX INFO: renamed from: o */
    public void mo159787o(Buffer source, long byteCount) {
        Segment segment;
        Intrinsics.m151744j(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        _UtilKt.m159809b(source.size, 0L, byteCount);
        while (byteCount > 0) {
            Segment segment2 = source.head;
            Intrinsics.m151741g(segment2);
            int i3 = segment2.limit;
            Segment segment3 = source.head;
            Intrinsics.m151741g(segment3);
            if (byteCount < i3 - segment3.pos) {
                Segment segment4 = this.head;
                if (segment4 != null) {
                    Intrinsics.m151741g(segment4);
                    segment = segment4.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((((long) segment.limit) + byteCount) - ((long) (segment.shared ? 0 : segment.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        Segment segment5 = source.head;
                        Intrinsics.m151741g(segment5);
                        segment5.m159796f(segment, (int) byteCount);
                        source.size -= byteCount;
                        this.size += byteCount;
                        return;
                    }
                }
                Segment segment6 = source.head;
                Intrinsics.m151741g(segment6);
                source.head = segment6.m159795e((int) byteCount);
            }
            Segment segment7 = source.head;
            Intrinsics.m151741g(segment7);
            long j3 = segment7.limit - segment7.pos;
            source.head = segment7.m159792b();
            Segment segment8 = this.head;
            if (segment8 == null) {
                this.head = segment7;
                segment7.prev = segment7;
                segment7.next = segment7;
            } else {
                Intrinsics.m151741g(segment8);
                Segment segment9 = segment8.prev;
                Intrinsics.m151741g(segment9);
                segment9.m159793c(segment7).m159791a();
            }
            source.size -= j3;
            this.size += j3;
            byteCount -= j3;
        }
    }

    @Override // kotlinx.p402io.Source
    public byte readByte() throws EOFException {
        require(1L);
        Segment segment = this.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        int i4 = segment.limit;
        int i5 = i3 + 1;
        byte b3 = segment.data[i3];
        this.size--;
        if (i5 == i4) {
            this.head = segment.m159792b();
            SegmentPool.m159798b(segment);
        } else {
            segment.pos = i5;
        }
        return b3;
    }

    @Override // kotlinx.p402io.Source
    public boolean request(long byteCount) {
        if (byteCount >= 0) {
            return this.size >= byteCount;
        }
        throw new IllegalArgumentException(("byteCount: " + byteCount + " < 0").toString());
    }

    @Override // kotlinx.p402io.Source
    public void require(long byteCount) throws EOFException {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size >= byteCount) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.size + ", required: " + byteCount + ')');
    }

    public void skip(long byteCount) throws EOFException {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount (" + byteCount + ") < 0").toString());
        }
        long j3 = byteCount;
        while (j3 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException("Buffer exhausted before skipping " + byteCount + " bytes.");
            }
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            long j4 = iMin;
            this.size -= j4;
            j3 -= j4;
            int i3 = segment.pos + iMin;
            segment.pos = i3;
            if (i3 == segment.limit) {
                this.head = segment.m159792b();
                SegmentPool.m159798b(segment);
            }
        }
    }

    public String toString() {
        long j3 = this.size;
        if (j3 == 0) {
            return "Buffer(size=0)";
        }
        long j4 = 64;
        int iMin = (int) Math.min(j4, j3);
        int i3 = 0;
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.size > j4 ? 1 : 0));
        Segment segment = this.head;
        Intrinsics.m151741g(segment);
        int i4 = segment.pos;
        while (i3 < iMin) {
            if (i4 == segment.limit) {
                segment = segment.next;
                Intrinsics.m151741g(segment);
                i4 = segment.pos;
            }
            int i5 = i4 + 1;
            byte b3 = segment.data[i4];
            i3++;
            sb.append(_UtilKt.m159810c()[(b3 >> 4) & 15]);
            sb.append(_UtilKt.m159810c()[b3 & Ascii.f52489SI]);
            i4 = i5;
        }
        if (this.size > j4) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.size + " hex=" + ((Object) sb) + ')';
    }
}

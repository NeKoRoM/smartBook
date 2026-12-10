package kotlinx.p402io;

import com.json.C14128u3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001#B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006$"}, m150671d2 = {"Lkotlinx/io/Segment;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/io/Segment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C14128u3.f103866i, "c", "(Lkotlinx/io/Segment;)Lkotlinx/io/Segment;", "byteCount", "e", "(I)Lkotlinx/io/Segment;", "", "a", "sink", "f", "(Lkotlinx/io/Segment;I)V", "[B", "I", "Z", "Lkotlinx/io/Segment;", "next", "g", "prev", "h", "Companion", "kotlinx-io-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Segment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Segment next;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Segment prev;

    public Segment() {
        this.data = new byte[okio.Segment.SIZE];
        this.owner = true;
        this.shared = false;
    }

    public Segment(byte[] data, int i3, int i4, boolean z2, boolean z3) {
        Intrinsics.m151744j(data, "data");
        this.data = data;
        this.pos = i3;
        this.limit = i4;
        this.shared = z2;
        this.owner = z3;
    }

    /* JADX INFO: renamed from: a */
    public final void m159791a() {
        int i3;
        Segment segment = this.prev;
        if (segment == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.m151741g(segment);
        if (segment.owner) {
            int i4 = this.limit - this.pos;
            Segment segment2 = this.prev;
            Intrinsics.m151741g(segment2);
            int i5 = 8192 - segment2.limit;
            Segment segment3 = this.prev;
            Intrinsics.m151741g(segment3);
            if (segment3.shared) {
                i3 = 0;
            } else {
                Segment segment4 = this.prev;
                Intrinsics.m151741g(segment4);
                i3 = segment4.pos;
            }
            if (i4 > i5 + i3) {
                return;
            }
            Segment segment5 = this.prev;
            Intrinsics.m151741g(segment5);
            m159796f(segment5, i4);
            m159792b();
            SegmentPool.m159798b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Segment m159792b() {
        Segment segment = this.next;
        if (segment == this) {
            segment = null;
        }
        Segment segment2 = this.prev;
        Intrinsics.m151741g(segment2);
        segment2.next = this.next;
        Segment segment3 = this.next;
        Intrinsics.m151741g(segment3);
        segment3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return segment;
    }

    /* JADX INFO: renamed from: c */
    public final Segment m159793c(Segment segment) {
        Intrinsics.m151744j(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        Segment segment2 = this.next;
        Intrinsics.m151741g(segment2);
        segment2.prev = segment;
        this.next = segment;
        return segment;
    }

    /* JADX INFO: renamed from: d */
    public final Segment m159794d() {
        this.shared = true;
        return new Segment(this.data, this.pos, this.limit, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final Segment m159795e(int byteCount) {
        Segment segmentM159799c;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            segmentM159799c = m159794d();
        } else {
            segmentM159799c = SegmentPool.m159799c();
            byte[] bArr = this.data;
            byte[] bArr2 = segmentM159799c.data;
            int i3 = this.pos;
            ArraysKt.m150879p(bArr, bArr2, 0, i3, i3 + byteCount, 2, null);
        }
        segmentM159799c.limit = segmentM159799c.pos + byteCount;
        this.pos += byteCount;
        Segment segment = this.prev;
        Intrinsics.m151741g(segment);
        segment.m159793c(segmentM159799c);
        return segmentM159799c;
    }

    /* JADX INFO: renamed from: f */
    public final void m159796f(Segment sink, int byteCount) {
        Intrinsics.m151744j(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i3 = sink.limit;
        if (i3 + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i4 = sink.pos;
            if ((i3 + byteCount) - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            ArraysKt.m150879p(bArr, bArr, 0, i4, i3, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i5 = sink.limit;
        int i6 = this.pos;
        ArraysKt.m150873j(bArr2, bArr3, i5, i6, i6 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }
}

package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14128u3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.C28473SegmentedByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio._JvmPlatformKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-Buffer, reason: invalid class name */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\r\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0080\b\u001a\r\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0080\b\u001a\r\u0010\u0018\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\u0015*\u00020\u0015H\u0080\b\u001a%\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0017\u0010\u001e\u001a\u00020\f*\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0007*\u00020\u00172\u0006\u0010\"\u001a\u00020\nH\u0080\b\u001a\u0015\u0010#\u001a\u00020$*\u00020\u00152\u0006\u0010%\u001a\u00020\u0007H\u0080\b\u001a\r\u0010&\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a%\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010,\u001a\u00020\u0007*\u00020\u00152\u0006\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\r\u0010.\u001a\u00020\n*\u00020\u0017H\u0080\b\u001a-\u0010/\u001a\u00020\f*\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a%\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u00100\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00102\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u000203H\u0080\b\u001a\u0014\u00104\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\r\u00106\u001a\u00020$*\u00020\u0015H\u0080\b\u001a\r\u00107\u001a\u00020\u0001*\u00020\u0015H\u0080\b\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00108\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u00108\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\u0015\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010;\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010<\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\r\u0010=\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010>\u001a\u00020?*\u00020\u0015H\u0080\b\u001a\u0014\u0010@\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\u0015\u0010A\u001a\u00020B*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010C\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\u000f\u0010D\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0080\b\u001a\u0015\u0010E\u001a\u00020B*\u00020\u00152\u0006\u0010F\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010G\u001a\u00020\u0007*\u00020\u00172\u0006\u0010H\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010I\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010J\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020LH\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010N\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u0010N\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u000e*\u00020\u00152\u0006\u0010P\u001a\u00020\nH\u0080\b\u001a\u0015\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u0001H\u0080\b\u001a%\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0014*\u00020\u00152\u0006\u0010R\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a)\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010S\u001a\u00020+2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010U\u001a\u00020\u0007*\u00020\u00152\u0006\u0010R\u001a\u00020TH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0015*\u00020\u00152\u0006\u0010(\u001a\u00020\nH\u0080\b\u001a\u0015\u0010W\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Y\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Z\u001a\u00020\u0015*\u00020\u00152\u0006\u0010[\u001a\u00020\nH\u0080\b\u001a\u0015\u0010\\\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010]\u001a\u00020\u0015*\u00020\u00152\u0006\u0010^\u001a\u00020\nH\u0080\b\u001a%\u0010_\u001a\u00020\u0015*\u00020\u00152\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0080\b\u001a\u0015\u0010c\u001a\u00020\u0015*\u00020\u00152\u0006\u0010d\u001a\u00020\nH\u0080\b\u001a\u0014\u0010e\u001a\u00020B*\u00020\u00152\u0006\u0010f\u001a\u00020\u0007H\u0000\u001a?\u0010g\u001a\u0002Hh\"\u0004\b\u0000\u0010h*\u00020\u00152\u0006\u0010)\u001a\u00020\u00072\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002Hh0jH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010k\u001a\u001e\u0010l\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020\fH\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n"}, m150671d2 = {"HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES$annotations", "()V", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", C14128u3.f103866i, "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lokio/Buffer;", "commonClose", "Lokio/Buffer$UnsafeCursor;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", "", "commonExpandBuffer", "minByteCount", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonNext", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadAndWriteUnsafe", "unsafeCursor", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUnsafe", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonResizeBuffer", "newSize", "commonSeek", "commonSelect", "options", "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class Buffer {

    @NotNull
    private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final void commonClear(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        buffer.skip(buffer.size());
    }

    public static final void commonClose(@NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.m151744j(unsafeCursor, "<this>");
        if (unsafeCursor.buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        unsafeCursor.buffer = null;
        unsafeCursor.setSegment$okio(null);
        unsafeCursor.offset = -1L;
        unsafeCursor.data = null;
        unsafeCursor.start = -1;
        unsafeCursor.end = -1;
    }

    public static final long commonCompleteSegmentByteCount(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        long size = buffer.size();
        if (size == 0) {
            return 0L;
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        Segment segment2 = segment.prev;
        Intrinsics.m151741g(segment2);
        int i3 = segment2.limit;
        return (i3 >= 8192 || !segment2.owner) ? size : size - ((long) (i3 - segment2.pos));
    }

    @NotNull
    public static final okio.Buffer commonCopy(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        okio.Buffer buffer2 = new okio.Buffer();
        if (buffer.size() == 0) {
            return buffer2;
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        Segment segmentSharedCopy = segment.sharedCopy();
        buffer2.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
            Segment segment3 = segmentSharedCopy.prev;
            Intrinsics.m151741g(segment3);
            Intrinsics.m151741g(segment2);
            segment3.push(segment2.sharedCopy());
        }
        buffer2.setSize$okio(buffer.size());
        return buffer2;
    }

    @NotNull
    public static final okio.Buffer commonCopyTo(@NotNull okio.Buffer buffer, @NotNull okio.Buffer out, long j3, long j4) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(out, "out");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j3, j4);
        if (j4 == 0) {
            return buffer;
        }
        out.setSize$okio(out.size() + j4);
        Segment segment = buffer.head;
        while (true) {
            Intrinsics.m151741g(segment);
            int i3 = segment.limit;
            int i4 = segment.pos;
            if (j3 < i3 - i4) {
                break;
            }
            j3 -= (long) (i3 - i4);
            segment = segment.next;
        }
        while (j4 > 0) {
            Intrinsics.m151741g(segment);
            Segment segmentSharedCopy = segment.sharedCopy();
            int i5 = segmentSharedCopy.pos + ((int) j3);
            segmentSharedCopy.pos = i5;
            segmentSharedCopy.limit = Math.min(i5 + ((int) j4), segmentSharedCopy.limit);
            Segment segment2 = out.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                out.head = segmentSharedCopy;
            } else {
                Intrinsics.m151741g(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.m151741g(segment3);
                segment3.push(segmentSharedCopy);
            }
            j4 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j3 = 0;
        }
        return buffer;
    }

    public static final boolean commonEquals(@NotNull okio.Buffer buffer, @Nullable Object obj) {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer == obj) {
            return true;
        }
        if (!(obj instanceof okio.Buffer)) {
            return false;
        }
        okio.Buffer buffer2 = (okio.Buffer) obj;
        if (buffer.size() != buffer2.size()) {
            return false;
        }
        if (buffer.size() == 0) {
            return true;
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        Segment segment2 = buffer2.head;
        Intrinsics.m151741g(segment2);
        int i3 = segment.pos;
        int i4 = segment2.pos;
        long j3 = 0;
        while (j3 < buffer.size()) {
            long jMin = Math.min(segment.limit - i3, segment2.limit - i4);
            long j4 = 0;
            while (j4 < jMin) {
                int i5 = i3 + 1;
                int i6 = i4 + 1;
                if (segment.data[i3] != segment2.data[i4]) {
                    return false;
                }
                j4++;
                i3 = i5;
                i4 = i6;
            }
            if (i3 == segment.limit) {
                segment = segment.next;
                Intrinsics.m151741g(segment);
                i3 = segment.pos;
            }
            if (i4 == segment2.limit) {
                segment2 = segment2.next;
                Intrinsics.m151741g(segment2);
                i4 = segment2.pos;
            }
            j3 += jMin;
        }
        return true;
    }

    public static final long commonExpandBuffer(@NotNull okio.Buffer.UnsafeCursor unsafeCursor, int i3) {
        Intrinsics.m151744j(unsafeCursor, "<this>");
        if (i3 <= 0) {
            throw new IllegalArgumentException(("minByteCount <= 0: " + i3).toString());
        }
        if (i3 > 8192) {
            throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i3).toString());
        }
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i3);
        int i4 = 8192 - segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = Segment.SIZE;
        long j3 = i4;
        buffer.setSize$okio(size + j3);
        unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
        unsafeCursor.offset = size;
        unsafeCursor.data = segmentWritableSegment$okio.data;
        unsafeCursor.start = 8192 - i4;
        unsafeCursor.end = Segment.SIZE;
        return j3;
    }

    public static final byte commonGet(@NotNull okio.Buffer buffer, long j3) {
        Intrinsics.m151744j(buffer, "<this>");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), j3, 1L);
        Segment segment = buffer.head;
        if (segment == null) {
            Intrinsics.m151741g(null);
            throw null;
        }
        if (buffer.size() - j3 < j3) {
            long size = buffer.size();
            while (size > j3) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            Intrinsics.m151741g(segment);
            return segment.data[(int) ((((long) segment.pos) + j3) - size)];
        }
        long j4 = 0;
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + j4;
            if (j5 > j3) {
                Intrinsics.m151741g(segment);
                return segment.data[(int) ((((long) segment.pos) + j3) - j4)];
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            j4 = j5;
        }
    }

    public static final int commonHashCode(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        Segment segment = buffer.head;
        if (segment == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i4 = segment.limit;
            for (int i5 = segment.pos; i5 < i4; i5++) {
                i3 = (i3 * 31) + segment.data[i5];
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
        } while (segment != buffer.head);
        return i3;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, byte b3, long j3, long j4) {
        Segment segment;
        int i3;
        Intrinsics.m151744j(buffer, "<this>");
        long size = 0;
        if (0 > j3 || j3 > j4) {
            throw new IllegalArgumentException(("size=" + buffer.size() + " fromIndex=" + j3 + " toIndex=" + j4).toString());
        }
        if (j4 > buffer.size()) {
            j4 = buffer.size();
        }
        if (j3 == j4 || (segment = buffer.head) == null) {
            return -1L;
        }
        if (buffer.size() - j3 < j3) {
            size = buffer.size();
            while (size > j3) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            while (size < j4) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j4) - size);
                i3 = (int) ((((long) segment.pos) + j3) - size);
                while (i3 < iMin) {
                    if (bArr[i3] != b3) {
                        i3++;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.m151741g(segment);
                j3 = size;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + size;
            if (j5 > j3) {
                break;
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            size = j5;
        }
        while (size < j4) {
            byte[] bArr2 = segment.data;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j4) - size);
            i3 = (int) ((((long) segment.pos) + j3) - size);
            while (i3 < iMin2) {
                if (bArr2[i3] != b3) {
                    i3++;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.m151741g(segment);
            j3 = size;
        }
        return -1L;
        return ((long) (i3 - segment.pos)) + size;
    }

    public static final long commonIndexOf(@NotNull okio.Buffer buffer, @NotNull ByteString bytes, long j3) {
        long j4;
        long j5 = j3;
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j5 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j5).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j5 < j5) {
            size = buffer.size();
            while (size > j5) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b3 = bArrInternalArray$okio[0];
            int size2 = bytes.size();
            long size3 = (buffer.size() - ((long) size2)) + 1;
            while (size < size3) {
                byte[] bArr = segment.data;
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + size3) - size);
                for (int i3 = (int) ((((long) segment.pos) + j5) - size); i3 < iMin; i3++) {
                    if (bArr[i3] == b3 && rangeEquals(segment, i3 + 1, bArrInternalArray$okio, 1, size2)) {
                        j4 = i3 - segment.pos;
                    }
                }
                size += (long) (segment.limit - segment.pos);
                segment = segment.next;
                Intrinsics.m151741g(segment);
                j5 = size;
            }
            return -1L;
        }
        while (true) {
            long j6 = ((long) (segment.limit - segment.pos)) + size;
            if (j6 > j5) {
                break;
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            size = j6;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b4 = bArrInternalArray$okio2[0];
        int size4 = bytes.size();
        long size5 = (buffer.size() - ((long) size4)) + 1;
        while (size < size5) {
            byte[] bArr2 = segment.data;
            long j7 = j5;
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + size5) - size);
            for (int i4 = (int) ((((long) segment.pos) + j7) - size); i4 < iMin2; i4++) {
                if (bArr2[i4] == b4 && rangeEquals(segment, i4 + 1, bArrInternalArray$okio2, 1, size4)) {
                    j4 = i4 - segment.pos;
                }
            }
            size += (long) (segment.limit - segment.pos);
            segment = segment.next;
            Intrinsics.m151741g(segment);
            j5 = size;
        }
        return -1L;
        return j4 + size;
    }

    public static final long commonIndexOfElement(@NotNull okio.Buffer buffer, @NotNull ByteString targetBytes, long j3) {
        int i3;
        int i4;
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(targetBytes, "targetBytes");
        long size = 0;
        if (j3 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j3).toString());
        }
        Segment segment = buffer.head;
        if (segment == null) {
            return -1L;
        }
        if (buffer.size() - j3 < j3) {
            size = buffer.size();
            while (size > j3) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            if (targetBytes.size() == 2) {
                byte b3 = targetBytes.getByte(0);
                byte b4 = targetBytes.getByte(1);
                while (size < buffer.size()) {
                    byte[] bArr = segment.data;
                    i3 = (int) ((((long) segment.pos) + j3) - size);
                    int i5 = segment.limit;
                    while (true) {
                        if (i3 >= i5) {
                            size += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            Intrinsics.m151741g(segment);
                            j3 = size;
                        } else {
                            byte b5 = bArr[i3];
                            if (b5 == b3 || b5 == b4) {
                                i4 = segment.pos;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < buffer.size()) {
                    byte[] bArr2 = segment.data;
                    i3 = (int) ((((long) segment.pos) + j3) - size);
                    int i6 = segment.limit;
                    while (true) {
                        if (i3 < i6) {
                            byte b6 = bArr2[i3];
                            int length = bArrInternalArray$okio.length;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= length) {
                                    i3++;
                                } else if (b6 == bArrInternalArray$okio[i7]) {
                                    i4 = segment.pos;
                                } else {
                                    i7++;
                                }
                            }
                        } else {
                            size += (long) (segment.limit - segment.pos);
                            segment = segment.next;
                            Intrinsics.m151741g(segment);
                            j3 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (segment.limit - segment.pos)) + size;
            if (j4 > j3) {
                break;
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            size = j4;
        }
        if (targetBytes.size() == 2) {
            byte b7 = targetBytes.getByte(0);
            byte b8 = targetBytes.getByte(1);
            while (size < buffer.size()) {
                byte[] bArr3 = segment.data;
                i3 = (int) ((((long) segment.pos) + j3) - size);
                int i8 = segment.limit;
                while (true) {
                    if (i3 >= i8) {
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        Intrinsics.m151741g(segment);
                        j3 = size;
                    } else {
                        byte b9 = bArr3[i3];
                        if (b9 == b7 || b9 == b8) {
                            i4 = segment.pos;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < buffer.size()) {
                byte[] bArr4 = segment.data;
                i3 = (int) ((((long) segment.pos) + j3) - size);
                int i9 = segment.limit;
                while (true) {
                    if (i3 < i9) {
                        byte b10 = bArr4[i3];
                        int length2 = bArrInternalArray$okio2.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length2) {
                                i3++;
                            } else if (b10 == bArrInternalArray$okio2[i10]) {
                                i4 = segment.pos;
                            } else {
                                i10++;
                            }
                        }
                    } else {
                        size += (long) (segment.limit - segment.pos);
                        segment = segment.next;
                        Intrinsics.m151741g(segment);
                        j3 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i3 - i4)) + size;
    }

    public static final int commonNext(@NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.m151744j(unsafeCursor, "<this>");
        long j3 = unsafeCursor.offset;
        okio.Buffer buffer = unsafeCursor.buffer;
        Intrinsics.m151741g(buffer);
        if (j3 == buffer.size()) {
            throw new IllegalStateException("no more bytes");
        }
        long j4 = unsafeCursor.offset;
        return unsafeCursor.seek(j4 == -1 ? 0L : j4 + ((long) (unsafeCursor.end - unsafeCursor.start)));
    }

    public static final boolean commonRangeEquals(@NotNull okio.Buffer buffer, long j3, @NotNull ByteString bytes, int i3, int i4) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(bytes, "bytes");
        if (j3 < 0 || i3 < 0 || i4 < 0 || buffer.size() - j3 < i4 || bytes.size() - i3 < i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (buffer.getByte(((long) i5) + j3) != bytes.getByte(i3 + i5)) {
                return false;
            }
        }
        return true;
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        return buffer.read(sink, 0, sink.length);
    }

    public static final int commonRead(@NotNull okio.Buffer buffer, @NotNull byte[] sink, int i3, int i4) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        SegmentedByteString.checkOffsetAndCount(sink.length, i3, i4);
        Segment segment = buffer.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i4, segment.limit - segment.pos);
        byte[] bArr = segment.data;
        int i5 = segment.pos;
        ArraysKt.m150873j(bArr, sink, i3, i5, i5 + iMin);
        segment.pos += iMin;
        buffer.setSize$okio(buffer.size() - ((long) iMin));
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public static final long commonRead(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j3) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (buffer.size() == 0) {
            return -1L;
        }
        if (j3 > buffer.size()) {
            j3 = buffer.size();
        }
        sink.write(buffer, j3);
        return j3;
    }

    public static final long commonReadAll(@NotNull okio.Buffer buffer, @NotNull Sink sink) throws IOException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        long size = buffer.size();
        if (size > 0) {
            sink.write(buffer, size);
        }
        return size;
    }

    @NotNull
    public static final okio.Buffer.UnsafeCursor commonReadAndWriteUnsafe(@NotNull okio.Buffer buffer, @NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = true;
        return unsafeCursorResolveDefaultParameter;
    }

    public static final byte commonReadByte(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        int i4 = segment.limit;
        int i5 = i3 + 1;
        byte b3 = segment.data[i3];
        buffer.setSize$okio(buffer.size() - 1);
        if (i5 == i4) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i5;
        }
        return b3;
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        return buffer.readByteArray(buffer.size());
    }

    @NotNull
    public static final byte[] commonReadByteArray(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (buffer.size() < j3) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j3];
        buffer.readFully(bArr);
        return bArr;
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        return buffer.readByteString(buffer.size());
    }

    @NotNull
    public static final ByteString commonReadByteString(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (buffer.size() < j3) {
            throw new EOFException();
        }
        if (j3 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(buffer.readByteArray(j3));
        }
        ByteString byteStringSnapshot = buffer.snapshot((int) j3);
        buffer.skip(j3);
        return byteStringSnapshot;
    }

    public static final long commonReadDecimalLong(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i3 = 0;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        boolean z3 = false;
        do {
            Segment segment = buffer.head;
            Intrinsics.m151741g(segment);
            byte[] bArr = segment.data;
            int i4 = segment.pos;
            int i5 = segment.limit;
            while (i4 < i5) {
                byte b3 = bArr[i4];
                if (b3 >= 48 && b3 <= 57) {
                    int i6 = 48 - b3;
                    if (j3 < OVERFLOW_ZONE || (j3 == OVERFLOW_ZONE && i6 < j4)) {
                        okio.Buffer bufferWriteByte = new okio.Buffer().writeDecimalLong(j3).writeByte((int) b3);
                        if (!z2) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j3 = (j3 * 10) + ((long) i6);
                } else {
                    if (b3 != 45 || i3 != 0) {
                        z3 = true;
                        break;
                    }
                    j4--;
                    z2 = true;
                }
                i4++;
                i3++;
            }
            if (i4 == i5) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i4;
            }
            if (z3) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i3));
        if (i3 >= (z2 ? 2 : 1)) {
            return z2 ? j3 : -j3;
        }
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        throw new NumberFormatException((z2 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + SegmentedByteString.toHexString(buffer.getByte(0L)));
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull okio.Buffer sink, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        if (buffer.size() >= j3) {
            sink.write(buffer, j3);
        } else {
            sink.write(buffer, buffer.size());
            throw new EOFException();
        }
    }

    public static final void commonReadFully(@NotNull okio.Buffer buffer, @NotNull byte[] sink) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(sink, "sink");
        int i3 = 0;
        while (i3 < sink.length) {
            int i4 = buffer.read(sink, i3, sink.length - i3);
            if (i4 == -1) {
                throw new EOFException();
            }
            i3 += i4;
        }
    }

    public static final long commonReadHexadecimalUnsignedLong(@NotNull okio.Buffer buffer) throws EOFException {
        int i3;
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        int i4 = 0;
        long j3 = 0;
        boolean z2 = false;
        do {
            Segment segment = buffer.head;
            Intrinsics.m151741g(segment);
            byte[] bArr = segment.data;
            int i5 = segment.pos;
            int i6 = segment.limit;
            while (i5 < i6) {
                byte b3 = bArr[i5];
                if (b3 >= 48 && b3 <= 57) {
                    i3 = b3 - 48;
                } else if (b3 >= 97 && b3 <= 102) {
                    i3 = b3 - 87;
                } else {
                    if (b3 < 65 || b3 > 70) {
                        if (i4 != 0) {
                            z2 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + SegmentedByteString.toHexString(b3));
                    }
                    i3 = b3 - 55;
                }
                if (((-1152921504606846976L) & j3) != 0) {
                    throw new NumberFormatException("Number too large: " + new okio.Buffer().writeHexadecimalUnsignedLong(j3).writeByte((int) b3).readUtf8());
                }
                j3 = (j3 << 4) | ((long) i3);
                i5++;
                i4++;
            }
            if (i5 == i6) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i5;
            }
            if (z2) {
                break;
            }
        } while (buffer.head != null);
        buffer.setSize$okio(buffer.size() - ((long) i4));
        return j3;
    }

    public static final int commonReadInt(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() < 4) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 4) {
            return (buffer.readByte() & 255) | ((buffer.readByte() & 255) << 24) | ((buffer.readByte() & 255) << 16) | ((buffer.readByte() & 255) << 8);
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 3;
        int i6 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 2] & 255) << 8);
        int i7 = i3 + 4;
        int i8 = (bArr[i5] & 255) | i6;
        buffer.setSize$okio(buffer.size() - 4);
        if (i7 == i4) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i7;
        }
        return i8;
    }

    public static final long commonReadLong(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() < 8) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 8) {
            return ((((long) buffer.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) buffer.readInt()));
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 7;
        long j3 = ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
        int i6 = i3 + 8;
        long j4 = j3 | (((long) bArr[i5]) & 255);
        buffer.setSize$okio(buffer.size() - 8);
        if (i6 == i4) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i6;
        }
        return j4;
    }

    public static final short commonReadShort(@NotNull okio.Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() < 2) {
            throw new EOFException();
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 2) {
            return (short) ((buffer.readByte() & 255) | ((buffer.readByte() & 255) << 8));
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 1;
        int i6 = (bArr[i3] & 255) << 8;
        int i7 = i3 + 2;
        int i8 = (bArr[i5] & 255) | i6;
        buffer.setSize$okio(buffer.size() - 2);
        if (i7 == i4) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i7;
        }
        return (short) i8;
    }

    @NotNull
    public static final okio.Buffer.UnsafeCursor commonReadUnsafe(@NotNull okio.Buffer buffer, @NotNull okio.Buffer.UnsafeCursor unsafeCursor) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(unsafeCursor, "unsafeCursor");
        okio.Buffer.UnsafeCursor unsafeCursorResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(unsafeCursor);
        if (unsafeCursorResolveDefaultParameter.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursorResolveDefaultParameter.buffer = buffer;
        unsafeCursorResolveDefaultParameter.readWrite = false;
        return unsafeCursorResolveDefaultParameter;
    }

    @NotNull
    public static final String commonReadUtf8(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (buffer.size() < j3) {
            throw new EOFException();
        }
        if (j3 == 0) {
            return "";
        }
        Segment segment = buffer.head;
        Intrinsics.m151741g(segment);
        int i3 = segment.pos;
        if (((long) i3) + j3 > segment.limit) {
            return _Utf8Kt.commonToUtf8String$default(buffer.readByteArray(j3), 0, 0, 3, null);
        }
        int i4 = (int) j3;
        String strCommonToUtf8String = _Utf8Kt.commonToUtf8String(segment.data, i3, i3 + i4);
        segment.pos += i4;
        buffer.setSize$okio(buffer.size() - j3);
        if (segment.pos == segment.limit) {
            buffer.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return strCommonToUtf8String;
    }

    public static final int commonReadUtf8CodePoint(@NotNull okio.Buffer buffer) throws EOFException {
        int i3;
        int i4;
        int i5;
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() == 0) {
            throw new EOFException();
        }
        byte b3 = buffer.getByte(0L);
        if ((b3 & 128) == 0) {
            i3 = b3 & Ascii.DEL;
            i4 = 1;
            i5 = 0;
        } else if ((b3 & 224) == 192) {
            i3 = b3 & Ascii.f52492US;
            i4 = 2;
            i5 = 128;
        } else if ((b3 & 240) == 224) {
            i3 = b3 & Ascii.f52489SI;
            i4 = 3;
            i5 = C13781a.f101803n;
        } else {
            if ((b3 & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i3 = b3 & 7;
            i4 = 4;
            i5 = 65536;
        }
        long j3 = i4;
        if (buffer.size() < j3) {
            throw new EOFException("size < " + i4 + ": " + buffer.size() + " (to read code point prefixed 0x" + SegmentedByteString.toHexString(b3) + ')');
        }
        for (int i6 = 1; i6 < i4; i6++) {
            long j4 = i6;
            byte b4 = buffer.getByte(j4);
            if ((b4 & 192) != 128) {
                buffer.skip(j4);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i3 = (i3 << 6) | (b4 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j3);
        if (i3 > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        return ((55296 > i3 || i3 >= 57344) && i3 >= i5) ? i3 : Utf8.REPLACEMENT_CODE_POINT;
    }

    @Nullable
    public static final String commonReadUtf8Line(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        long jIndexOf = buffer.indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (buffer.size() != 0) {
            return buffer.readUtf8(buffer.size());
        }
        return null;
    }

    @NotNull
    public static final String commonReadUtf8LineStrict(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j3).toString());
        }
        long j4 = j3 != Long.MAX_VALUE ? j3 + 1 : Long.MAX_VALUE;
        long jIndexOf = buffer.indexOf((byte) 10, 0L, j4);
        if (jIndexOf != -1) {
            return readUtf8Line(buffer, jIndexOf);
        }
        if (j4 < buffer.size() && buffer.getByte(j4 - 1) == 13 && buffer.getByte(j4) == 10) {
            return readUtf8Line(buffer, j4);
        }
        okio.Buffer buffer2 = new okio.Buffer();
        buffer.copyTo(buffer2, 0L, Math.min(32, buffer.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(buffer.size(), j3) + " content=" + buffer2.readByteString().hex() + (char) 8230);
    }

    public static final long commonResizeBuffer(@NotNull okio.Buffer.UnsafeCursor unsafeCursor, long j3) {
        Intrinsics.m151744j(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!unsafeCursor.readWrite) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long size = buffer.size();
        if (j3 <= size) {
            if (j3 < 0) {
                throw new IllegalArgumentException(("newSize < 0: " + j3).toString());
            }
            long j4 = size - j3;
            while (j4 > 0) {
                Segment segment = buffer.head;
                Intrinsics.m151741g(segment);
                Segment segment2 = segment.prev;
                Intrinsics.m151741g(segment2);
                int i3 = segment2.limit;
                long j5 = i3 - segment2.pos;
                if (j5 > j4) {
                    segment2.limit = i3 - ((int) j4);
                    break;
                }
                buffer.head = segment2.pop();
                SegmentPool.recycle(segment2);
                j4 -= j5;
            }
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j3;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
        } else if (j3 > size) {
            long j6 = j3 - size;
            boolean z2 = true;
            for (long j7 = 0; j6 > j7; j7 = 0) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                int iMin = (int) Math.min(j6, 8192 - segmentWritableSegment$okio.limit);
                segmentWritableSegment$okio.limit += iMin;
                j6 -= (long) iMin;
                if (z2) {
                    unsafeCursor.setSegment$okio(segmentWritableSegment$okio);
                    unsafeCursor.offset = size;
                    unsafeCursor.data = segmentWritableSegment$okio.data;
                    int i4 = segmentWritableSegment$okio.limit;
                    unsafeCursor.start = i4 - iMin;
                    unsafeCursor.end = i4;
                    z2 = false;
                }
            }
        }
        buffer.setSize$okio(j3);
        return size;
    }

    public static final int commonSeek(@NotNull okio.Buffer.UnsafeCursor unsafeCursor, long j3) {
        Segment segmentPush;
        Intrinsics.m151744j(unsafeCursor, "<this>");
        okio.Buffer buffer = unsafeCursor.buffer;
        if (buffer == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j3 < -1 || j3 > buffer.size()) {
            throw new ArrayIndexOutOfBoundsException("offset=" + j3 + " > size=" + buffer.size());
        }
        if (j3 == -1 || j3 == buffer.size()) {
            unsafeCursor.setSegment$okio(null);
            unsafeCursor.offset = j3;
            unsafeCursor.data = null;
            unsafeCursor.start = -1;
            unsafeCursor.end = -1;
            return -1;
        }
        long size = buffer.size();
        Segment segment = buffer.head;
        long j4 = 0;
        if (unsafeCursor.getSegment() != null) {
            long j5 = unsafeCursor.offset;
            int i3 = unsafeCursor.start;
            Segment segment2 = unsafeCursor.getSegment();
            Intrinsics.m151741g(segment2);
            long j6 = j5 - ((long) (i3 - segment2.pos));
            if (j6 > j3) {
                segmentPush = segment;
                segment = unsafeCursor.getSegment();
                size = j6;
            } else {
                segmentPush = unsafeCursor.getSegment();
                j4 = j6;
            }
        } else {
            segmentPush = segment;
        }
        if (size - j3 > j3 - j4) {
            while (true) {
                Intrinsics.m151741g(segmentPush);
                int i4 = segmentPush.limit;
                int i5 = segmentPush.pos;
                if (j3 < ((long) (i4 - i5)) + j4) {
                    break;
                }
                j4 += (long) (i4 - i5);
                segmentPush = segmentPush.next;
            }
        } else {
            while (size > j3) {
                Intrinsics.m151741g(segment);
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            j4 = size;
            segmentPush = segment;
        }
        if (unsafeCursor.readWrite) {
            Intrinsics.m151741g(segmentPush);
            if (segmentPush.shared) {
                Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                if (buffer.head == segmentPush) {
                    buffer.head = segmentUnsharedCopy;
                }
                segmentPush = segmentPush.push(segmentUnsharedCopy);
                Segment segment3 = segmentPush.prev;
                Intrinsics.m151741g(segment3);
                segment3.pop();
            }
        }
        unsafeCursor.setSegment$okio(segmentPush);
        unsafeCursor.offset = j3;
        Intrinsics.m151741g(segmentPush);
        unsafeCursor.data = segmentPush.data;
        int i6 = segmentPush.pos + ((int) (j3 - j4));
        unsafeCursor.start = i6;
        int i7 = segmentPush.limit;
        unsafeCursor.end = i7;
        return i7 - i6;
    }

    public static final int commonSelect(@NotNull okio.Buffer buffer, @NotNull Options options) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(options, "options");
        int iSelectPrefix$default = selectPrefix$default(buffer, options, false, 2, null);
        if (iSelectPrefix$default == -1) {
            return -1;
        }
        buffer.skip(options.getByteStrings()[iSelectPrefix$default].size());
        return iSelectPrefix$default;
    }

    public static final void commonSkip(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        while (j3 > 0) {
            Segment segment = buffer.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            long j4 = iMin;
            buffer.setSize$okio(buffer.size() - j4);
            j3 -= j4;
            int i3 = segment.pos + iMin;
            segment.pos = i3;
            if (i3 == segment.limit) {
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer) {
        Intrinsics.m151744j(buffer, "<this>");
        if (buffer.size() <= 2147483647L) {
            return buffer.snapshot((int) buffer.size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + buffer.size()).toString());
    }

    @NotNull
    public static final ByteString commonSnapshot(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        if (i3 == 0) {
            return ByteString.EMPTY;
        }
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, i3);
        Segment segment = buffer.head;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            Intrinsics.m151741g(segment);
            int i7 = segment.limit;
            int i8 = segment.pos;
            if (i7 == i8) {
                throw new AssertionError("s.limit == s.pos");
            }
            i5 += i7 - i8;
            i6++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i6][];
        int[] iArr = new int[i6 * 2];
        Segment segment2 = buffer.head;
        int i9 = 0;
        while (i4 < i3) {
            Intrinsics.m151741g(segment2);
            bArr[i9] = segment2.data;
            i4 += segment2.limit - segment2.pos;
            iArr[i9] = Math.min(i4, i3);
            iArr[i9 + i6] = segment2.pos;
            segment2.shared = true;
            i9++;
            segment2 = segment2.next;
        }
        return new C28473SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final Segment commonWritableSegment(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        if (i3 < 1 || i3 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        Segment segment = buffer.head;
        if (segment != null) {
            Intrinsics.m151741g(segment);
            Segment segment2 = segment.prev;
            Intrinsics.m151741g(segment2);
            return (segment2.limit + i3 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        buffer.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull ByteString byteString, int i3, int i4) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(byteString, "byteString");
        byteString.write$okio(buffer, i3, i4);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull Source source, long j3) throws IOException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        while (j3 > 0) {
            long j4 = source.read(buffer, j3);
            if (j4 == -1) {
                throw new EOFException();
            }
            j3 -= j4;
        }
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        return buffer.write(source, 0, source.length);
    }

    @NotNull
    public static final okio.Buffer commonWrite(@NotNull okio.Buffer buffer, @NotNull byte[] source, int i3, int i4) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        long j3 = i4;
        SegmentedByteString.checkOffsetAndCount(source.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = Math.min(i5 - i3, 8192 - segmentWritableSegment$okio.limit);
            int i6 = i3 + iMin;
            ArraysKt.m150873j(source, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i3, i6);
            segmentWritableSegment$okio.limit += iMin;
            i3 = i6;
        }
        buffer.setSize$okio(buffer.size() + j3);
        return buffer;
    }

    public static final void commonWrite(@NotNull okio.Buffer buffer, @NotNull okio.Buffer source, long j3) {
        Segment segment;
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        if (source == buffer) {
            throw new IllegalArgumentException("source == this");
        }
        SegmentedByteString.checkOffsetAndCount(source.size(), 0L, j3);
        while (j3 > 0) {
            Segment segment2 = source.head;
            Intrinsics.m151741g(segment2);
            int i3 = segment2.limit;
            Segment segment3 = source.head;
            Intrinsics.m151741g(segment3);
            if (j3 < i3 - segment3.pos) {
                Segment segment4 = buffer.head;
                if (segment4 != null) {
                    Intrinsics.m151741g(segment4);
                    segment = segment4.prev;
                } else {
                    segment = null;
                }
                if (segment != null && segment.owner) {
                    if ((((long) segment.limit) + j3) - ((long) (segment.shared ? 0 : segment.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        Segment segment5 = source.head;
                        Intrinsics.m151741g(segment5);
                        segment5.writeTo(segment, (int) j3);
                        source.setSize$okio(source.size() - j3);
                        buffer.setSize$okio(buffer.size() + j3);
                        return;
                    }
                }
                Segment segment6 = source.head;
                Intrinsics.m151741g(segment6);
                source.head = segment6.split((int) j3);
            }
            Segment segment7 = source.head;
            Intrinsics.m151741g(segment7);
            long j4 = segment7.limit - segment7.pos;
            source.head = segment7.pop();
            Segment segment8 = buffer.head;
            if (segment8 == null) {
                buffer.head = segment7;
                segment7.prev = segment7;
                segment7.next = segment7;
            } else {
                Intrinsics.m151741g(segment8);
                Segment segment9 = segment8.prev;
                Intrinsics.m151741g(segment9);
                segment9.push(segment7).compact();
            }
            source.setSize$okio(source.size() - j4);
            buffer.setSize$okio(buffer.size() + j4);
            j3 -= j4;
        }
    }

    public static /* synthetic */ okio.Buffer commonWrite$default(okio.Buffer buffer, ByteString byteString, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = byteString.size();
        }
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(byteString, "byteString");
        byteString.write$okio(buffer, i3, i4);
        return buffer;
    }

    public static final long commonWriteAll(@NotNull okio.Buffer buffer, @NotNull Source source) throws IOException {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(source, "source");
        long j3 = 0;
        while (true) {
            long j4 = source.read(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j4 == -1) {
                return j3;
            }
            j3 += j4;
        }
    }

    @NotNull
    public static final okio.Buffer commonWriteByte(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i4 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i4 + 1;
        bArr[i4] = (byte) i3;
        buffer.setSize$okio(buffer.size() + 1);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteDecimalLong(@NotNull okio.Buffer buffer, long j3) {
        boolean z2;
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 == 0) {
            return buffer.writeByte(48);
        }
        int i3 = 1;
        if (j3 < 0) {
            j3 = -j3;
            if (j3 < 0) {
                return buffer.writeUtf8("-9223372036854775808");
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (j3 < 100000000) {
            if (j3 < 10000) {
                if (j3 >= 100) {
                    i3 = j3 < 1000 ? 3 : 4;
                } else if (j3 >= 10) {
                    i3 = 2;
                }
            } else if (j3 < 1000000) {
                i3 = j3 < 100000 ? 5 : 6;
            } else {
                i3 = j3 < 10000000 ? 7 : 8;
            }
        } else if (j3 < 1000000000000L) {
            if (j3 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i3 = j3 < C16907C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i3 = j3 < 100000000000L ? 11 : 12;
            }
        } else if (j3 < 1000000000000000L) {
            if (j3 < 10000000000000L) {
                i3 = 13;
            } else {
                i3 = j3 < 100000000000000L ? 14 : 15;
            }
        } else if (j3 < 100000000000000000L) {
            i3 = j3 < 10000000000000000L ? 16 : 17;
        } else {
            i3 = j3 < 1000000000000000000L ? 18 : 19;
        }
        if (z2) {
            i3++;
        }
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i3);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i4 = segmentWritableSegment$okio.limit + i3;
        while (j3 != 0) {
            long j4 = 10;
            i4--;
            bArr[i4] = getHEX_DIGIT_BYTES()[(int) (j3 % j4)];
            j3 /= j4;
        }
        if (z2) {
            bArr[i4 - 1] = 45;
        }
        segmentWritableSegment$okio.limit += i3;
        buffer.setSize$okio(buffer.size() + ((long) i3));
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteHexadecimalUnsignedLong(@NotNull okio.Buffer buffer, long j3) {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 == 0) {
            return buffer.writeByte(48);
        }
        long j4 = (j3 >>> 1) | j3;
        long j5 = j4 | (j4 >>> 2);
        long j6 = j5 | (j5 >>> 4);
        long j7 = j6 | (j6 >>> 8);
        long j8 = j7 | (j7 >>> 16);
        long j9 = j8 | (j8 >>> 32);
        long j10 = j9 - ((j9 >>> 1) & 6148914691236517205L);
        long j11 = ((j10 >>> 2) & 3689348814741910323L) + (j10 & 3689348814741910323L);
        long j12 = ((j11 >>> 4) + j11) & 1085102592571150095L;
        long j13 = j12 + (j12 >>> 8);
        long j14 = j13 + (j13 >>> 16);
        int i3 = (int) ((((j14 & 63) + ((j14 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i3);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i4 = segmentWritableSegment$okio.limit;
        for (int i5 = (i4 + i3) - 1; i5 >= i4; i5--) {
            bArr[i5] = getHEX_DIGIT_BYTES()[(int) (15 & j3)];
            j3 >>>= 4;
        }
        segmentWritableSegment$okio.limit += i3;
        buffer.setSize$okio(buffer.size() + ((long) i3));
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteInt(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(4);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i4 = segmentWritableSegment$okio.limit;
        bArr[i4] = (byte) ((i3 >>> 24) & 255);
        bArr[i4 + 1] = (byte) ((i3 >>> 16) & 255);
        bArr[i4 + 2] = (byte) ((i3 >>> 8) & 255);
        bArr[i4 + 3] = (byte) (i3 & 255);
        segmentWritableSegment$okio.limit = i4 + 4;
        buffer.setSize$okio(buffer.size() + 4);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteLong(@NotNull okio.Buffer buffer, long j3) {
        Intrinsics.m151744j(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(8);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i3 = segmentWritableSegment$okio.limit;
        bArr[i3] = (byte) ((j3 >>> 56) & 255);
        bArr[i3 + 1] = (byte) ((j3 >>> 48) & 255);
        bArr[i3 + 2] = (byte) ((j3 >>> 40) & 255);
        bArr[i3 + 3] = (byte) ((j3 >>> 32) & 255);
        bArr[i3 + 4] = (byte) ((j3 >>> 24) & 255);
        bArr[i3 + 5] = (byte) ((j3 >>> 16) & 255);
        bArr[i3 + 6] = (byte) ((j3 >>> 8) & 255);
        bArr[i3 + 7] = (byte) (j3 & 255);
        segmentWritableSegment$okio.limit = i3 + 8;
        buffer.setSize$okio(buffer.size() + 8);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteShort(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
        byte[] bArr = segmentWritableSegment$okio.data;
        int i4 = segmentWritableSegment$okio.limit;
        bArr[i4] = (byte) ((i3 >>> 8) & 255);
        bArr[i4 + 1] = (byte) (i3 & 255);
        segmentWritableSegment$okio.limit = i4 + 2;
        buffer.setSize$okio(buffer.size() + 2);
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8(@NotNull okio.Buffer buffer, @NotNull String string, int i3, int i4) {
        char cCharAt;
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(string, "string");
        if (i3 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i3).toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i4 + " < " + i3).toString());
        }
        if (i4 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i4 + " > " + string.length()).toString());
        }
        while (i3 < i4) {
            char cCharAt2 = string.charAt(i3);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                byte[] bArr = segmentWritableSegment$okio.data;
                int i5 = segmentWritableSegment$okio.limit - i3;
                int iMin = Math.min(i4, 8192 - i5);
                int i6 = i3 + 1;
                bArr[i3 + i5] = (byte) cCharAt2;
                while (true) {
                    i3 = i6;
                    if (i3 >= iMin || (cCharAt = string.charAt(i3)) >= 128) {
                        break;
                    }
                    i6 = i3 + 1;
                    bArr[i3 + i5] = (byte) cCharAt;
                }
                int i7 = segmentWritableSegment$okio.limit;
                int i8 = (i5 + i3) - i7;
                segmentWritableSegment$okio.limit = i7 + i8;
                buffer.setSize$okio(buffer.size() + ((long) i8));
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(2);
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    int i9 = segmentWritableSegment$okio2.limit;
                    bArr2[i9] = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    bArr2[i9 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i9 + 2;
                    buffer.setSize$okio(buffer.size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(3);
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    int i10 = segmentWritableSegment$okio3.limit;
                    bArr3[i10] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i10 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i10 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i10 + 3;
                    buffer.setSize$okio(buffer.size() + 3);
                } else {
                    int i11 = i3 + 1;
                    char cCharAt3 = i11 < i4 ? string.charAt(i11) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.writeByte(63);
                        i3 = i11;
                    } else {
                        int i12 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentWritableSegment$okio4 = buffer.writableSegment$okio(4);
                        byte[] bArr4 = segmentWritableSegment$okio4.data;
                        int i13 = segmentWritableSegment$okio4.limit;
                        bArr4[i13] = (byte) ((i12 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i13 + 1] = (byte) (((i12 >> 12) & 63) | 128);
                        bArr4[i13 + 2] = (byte) (((i12 >> 6) & 63) | 128);
                        bArr4[i13 + 3] = (byte) ((i12 & 63) | 128);
                        segmentWritableSegment$okio4.limit = i13 + 4;
                        buffer.setSize$okio(buffer.size() + 4);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
        return buffer;
    }

    @NotNull
    public static final okio.Buffer commonWriteUtf8CodePoint(@NotNull okio.Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        if (i3 < 128) {
            buffer.writeByte(i3);
        } else if (i3 < 2048) {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(2);
            byte[] bArr = segmentWritableSegment$okio.data;
            int i4 = segmentWritableSegment$okio.limit;
            bArr[i4] = (byte) ((i3 >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i4 + 1] = (byte) ((i3 & 63) | 128);
            segmentWritableSegment$okio.limit = i4 + 2;
            buffer.setSize$okio(buffer.size() + 2);
        } else if (55296 <= i3 && i3 < 57344) {
            buffer.writeByte(63);
        } else if (i3 < 65536) {
            Segment segmentWritableSegment$okio2 = buffer.writableSegment$okio(3);
            byte[] bArr2 = segmentWritableSegment$okio2.data;
            int i5 = segmentWritableSegment$okio2.limit;
            bArr2[i5] = (byte) ((i3 >> 12) | 224);
            bArr2[i5 + 1] = (byte) (((i3 >> 6) & 63) | 128);
            bArr2[i5 + 2] = (byte) ((i3 & 63) | 128);
            segmentWritableSegment$okio2.limit = i5 + 3;
            buffer.setSize$okio(buffer.size() + 3);
        } else {
            if (i3 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + SegmentedByteString.toHexString(i3));
            }
            Segment segmentWritableSegment$okio3 = buffer.writableSegment$okio(4);
            byte[] bArr3 = segmentWritableSegment$okio3.data;
            int i6 = segmentWritableSegment$okio3.limit;
            bArr3[i6] = (byte) ((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr3[i6 + 1] = (byte) (((i3 >> 12) & 63) | 128);
            bArr3[i6 + 2] = (byte) (((i3 >> 6) & 63) | 128);
            bArr3[i6 + 3] = (byte) ((i3 & 63) | 128);
            segmentWritableSegment$okio3.limit = i6 + 4;
            buffer.setSize$okio(buffer.size() + 4);
        }
        return buffer;
    }

    @NotNull
    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static /* synthetic */ void getHEX_DIGIT_BYTES$annotations() {
    }

    public static final boolean rangeEquals(@NotNull Segment segment, int i3, @NotNull byte[] bytes, int i4, int i5) {
        Intrinsics.m151744j(segment, "segment");
        Intrinsics.m151744j(bytes, "bytes");
        int i6 = segment.limit;
        byte[] bArr = segment.data;
        while (i4 < i5) {
            if (i3 == i6) {
                segment = segment.next;
                Intrinsics.m151741g(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i3 = segment.pos;
                i6 = segment.limit;
            }
            if (bArr[i3] != bytes[i4]) {
                return false;
            }
            i3++;
            i4++;
        }
        return true;
    }

    @NotNull
    public static final String readUtf8Line(@NotNull okio.Buffer buffer, long j3) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        if (j3 > 0) {
            long j4 = j3 - 1;
            if (buffer.getByte(j4) == 13) {
                String utf8 = buffer.readUtf8(j4);
                buffer.skip(2L);
                return utf8;
            }
        }
        String utf9 = buffer.readUtf8(j3);
        buffer.skip(1L);
        return utf9;
    }

    public static final <T> T seek(@NotNull okio.Buffer buffer, long j3, @NotNull Function2<? super Segment, ? super Long, ? extends T> lambda) {
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(lambda, "lambda");
        Segment segment = buffer.head;
        if (segment == null) {
            return (T) lambda.invoke(null, -1L);
        }
        if (buffer.size() - j3 < j3) {
            long size = buffer.size();
            while (size > j3) {
                segment = segment.prev;
                Intrinsics.m151741g(segment);
                size -= (long) (segment.limit - segment.pos);
            }
            return (T) lambda.invoke(segment, Long.valueOf(size));
        }
        long j4 = 0;
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + j4;
            if (j5 > j3) {
                return (T) lambda.invoke(segment, Long.valueOf(j4));
            }
            segment = segment.next;
            Intrinsics.m151741g(segment);
            j4 = j5;
        }
    }

    public static final int selectPrefix(@NotNull okio.Buffer buffer, @NotNull Options options, boolean z2) {
        int i3;
        int i4;
        Segment segment;
        int i5;
        int i6;
        Intrinsics.m151744j(buffer, "<this>");
        Intrinsics.m151744j(options, "options");
        Segment segment2 = buffer.head;
        if (segment2 == null) {
            return z2 ? -2 : -1;
        }
        byte[] bArr = segment2.data;
        int i7 = segment2.pos;
        int i8 = segment2.limit;
        int[] trie$okio = options.getTrie();
        Segment segment3 = segment2;
        int i9 = 0;
        int i10 = -1;
        loop0: while (true) {
            int i11 = i9 + 1;
            int i12 = trie$okio[i9];
            int i13 = i9 + 2;
            int i14 = trie$okio[i11];
            if (i14 != -1) {
                i10 = i14;
            }
            if (segment3 == null) {
                break;
            }
            if (i12 >= 0) {
                i3 = i7 + 1;
                int i15 = bArr[i7] & 255;
                int i16 = i13 + i12;
                while (i13 != i16) {
                    if (i15 == trie$okio[i13]) {
                        i4 = trie$okio[i13 + i12];
                        if (i3 == i8) {
                            segment3 = segment3.next;
                            Intrinsics.m151741g(segment3);
                            i3 = segment3.pos;
                            bArr = segment3.data;
                            i8 = segment3.limit;
                            if (segment3 == segment2) {
                                segment3 = null;
                            }
                        }
                    } else {
                        i13++;
                    }
                }
                return i10;
            }
            int i17 = i13 + (i12 * (-1));
            while (true) {
                int i18 = i7 + 1;
                int i19 = i13 + 1;
                if ((bArr[i7] & 255) != trie$okio[i13]) {
                    return i10;
                }
                boolean z3 = i19 == i17;
                if (i18 == i8) {
                    Intrinsics.m151741g(segment3);
                    Segment segment4 = segment3.next;
                    Intrinsics.m151741g(segment4);
                    i6 = segment4.pos;
                    byte[] bArr2 = segment4.data;
                    i5 = segment4.limit;
                    if (segment4 != segment2) {
                        segment = segment4;
                        bArr = bArr2;
                    } else {
                        if (!z3) {
                            break loop0;
                        }
                        bArr = bArr2;
                        segment = null;
                    }
                } else {
                    segment = segment3;
                    i5 = i8;
                    i6 = i18;
                }
                if (z3) {
                    i4 = trie$okio[i19];
                    i3 = i6;
                    i8 = i5;
                    segment3 = segment;
                    break;
                }
                i7 = i6;
                i8 = i5;
                segment3 = segment;
                i13 = i19;
            }
            if (i4 >= 0) {
                return i4;
            }
            i9 = -i4;
            i7 = i3;
        }
        if (z2) {
            return -2;
        }
        return i10;
    }

    public static /* synthetic */ int selectPrefix$default(okio.Buffer buffer, Options options, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return selectPrefix(buffer, options, z2);
    }
}

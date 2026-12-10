package com.mbridge.msdk.thrid.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.internal.connection.RealConnection;
import ru.yoomoney.sdk.auth.utils.CipherChaCha20Poly1305Kt;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    private static final byte[] DIGITS = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    static final int REPLACEMENT_CHARACTER = 65533;

    @Nullable
    Segment head;
    long size;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        private Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            this.segment = null;
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final long expandBuffer(int i3) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: " + i3);
            }
            if (i3 > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: " + i3);
            }
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j3 = buffer.size;
            Segment segmentWritableSegment = buffer.writableSegment(i3);
            int i4 = 8192 - segmentWritableSegment.limit;
            segmentWritableSegment.limit = okio.Segment.SIZE;
            long j4 = i4;
            this.buffer.size = j3 + j4;
            this.segment = segmentWritableSegment;
            this.offset = j3;
            this.data = segmentWritableSegment.data;
            this.start = 8192 - i4;
            this.end = okio.Segment.SIZE;
            return j4;
        }

        public final int next() {
            long j3 = this.offset;
            if (j3 != this.buffer.size) {
                return j3 == -1 ? seek(0L) : seek(j3 + ((long) (this.end - this.start)));
            }
            throw new IllegalStateException();
        }

        public final long resizeBuffer(long j3) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j4 = buffer.size;
            if (j3 <= j4) {
                if (j3 < 0) {
                    throw new IllegalArgumentException("newSize < 0: " + j3);
                }
                long j5 = j4 - j3;
                while (j5 > 0) {
                    Buffer buffer2 = this.buffer;
                    Segment segment = buffer2.head.prev;
                    int i3 = segment.limit;
                    long j6 = i3 - segment.pos;
                    if (j6 > j5) {
                        segment.limit = (int) (((long) i3) - j5);
                        break;
                    }
                    buffer2.head = segment.pop();
                    SegmentPool.recycle(segment);
                    j5 -= j6;
                }
                this.segment = null;
                this.offset = j3;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j3 > j4) {
                long j7 = j3 - j4;
                boolean z2 = true;
                while (j7 > 0) {
                    Segment segmentWritableSegment = this.buffer.writableSegment(1);
                    int iMin = (int) Math.min(j7, 8192 - segmentWritableSegment.limit);
                    int i4 = segmentWritableSegment.limit + iMin;
                    segmentWritableSegment.limit = i4;
                    j7 -= (long) iMin;
                    if (z2) {
                        this.segment = segmentWritableSegment;
                        this.offset = j4;
                        this.data = segmentWritableSegment.data;
                        this.start = i4 - iMin;
                        this.end = i4;
                        z2 = false;
                    }
                }
            }
            this.buffer.size = j3;
            return j4;
        }

        public final int seek(long j3) {
            if (j3 >= -1) {
                Buffer buffer = this.buffer;
                long j4 = buffer.size;
                if (j3 <= j4) {
                    if (j3 == -1 || j3 == j4) {
                        this.segment = null;
                        this.offset = j3;
                        this.data = null;
                        this.start = -1;
                        this.end = -1;
                        return -1;
                    }
                    Segment segment = buffer.head;
                    Segment segmentPush = this.segment;
                    long j5 = 0;
                    if (segmentPush != null) {
                        long j6 = this.offset - ((long) (this.start - segmentPush.pos));
                        if (j6 > j3) {
                            j4 = j6;
                            segmentPush = segment;
                            segment = segmentPush;
                        } else {
                            j5 = j6;
                        }
                    } else {
                        segmentPush = segment;
                    }
                    if (j4 - j3 > j3 - j5) {
                        while (true) {
                            int i3 = segmentPush.limit;
                            int i4 = segmentPush.pos;
                            if (j3 < ((long) (i3 - i4)) + j5) {
                                break;
                            }
                            j5 += (long) (i3 - i4);
                            segmentPush = segmentPush.next;
                        }
                    } else {
                        while (j4 > j3) {
                            segment = segment.prev;
                            j4 -= (long) (segment.limit - segment.pos);
                        }
                        segmentPush = segment;
                        j5 = j4;
                    }
                    if (this.readWrite && segmentPush.shared) {
                        Segment segmentUnsharedCopy = segmentPush.unsharedCopy();
                        Buffer buffer2 = this.buffer;
                        if (buffer2.head == segmentPush) {
                            buffer2.head = segmentUnsharedCopy;
                        }
                        segmentPush = segmentPush.push(segmentUnsharedCopy);
                        segmentPush.prev.pop();
                    }
                    this.segment = segmentPush;
                    this.offset = j3;
                    this.data = segmentPush.data;
                    int i5 = segmentPush.pos + ((int) (j3 - j5));
                    this.start = i5;
                    int i6 = segmentPush.limit;
                    this.end = i6;
                    return i6 - i5;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j3), Long.valueOf(this.buffer.size)));
        }
    }

    private ByteString digest(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            Segment segment = this.head;
            if (segment != null) {
                byte[] bArr = segment.data;
                int i3 = segment.pos;
                messageDigest.update(bArr, i3, segment.limit - i3);
                Segment segment2 = this.head;
                while (true) {
                    segment2 = segment2.next;
                    if (segment2 == this.head) {
                        break;
                    }
                    byte[] bArr2 = segment2.data;
                    int i4 = segment2.pos;
                    messageDigest.update(bArr2, i4, segment2.limit - i4);
                }
            }
            return ByteString.m114550of(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private ByteString hmac(String str, ByteString byteString) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            Segment segment = this.head;
            if (segment != null) {
                byte[] bArr = segment.data;
                int i3 = segment.pos;
                mac.update(bArr, i3, segment.limit - i3);
                Segment segment2 = this.head;
                while (true) {
                    segment2 = segment2.next;
                    if (segment2 == this.head) {
                        break;
                    }
                    byte[] bArr2 = segment2.data;
                    int i4 = segment2.pos;
                    mac.update(bArr2, i4, segment2.limit - i4);
                }
            }
            return ByteString.m114550of(mac.doFinal());
        } catch (InvalidKeyException e3) {
            throw new IllegalArgumentException(e3);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    private boolean rangeEquals(Segment segment, int i3, ByteString byteString, int i4, int i5) {
        int i6 = segment.limit;
        byte[] bArr = segment.data;
        while (i4 < i5) {
            if (i3 == i6) {
                segment = segment.next;
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i3 = segment.pos;
                i6 = segment.limit;
            }
            if (bArr[i3] != byteString.getByte(i4)) {
                return false;
            }
            i3++;
            i4++;
        }
        return true;
    }

    private void readFrom(InputStream inputStream, long j3, boolean z2) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j3 <= 0 && !z2) {
                return;
            }
            Segment segmentWritableSegment = writableSegment(1);
            int i3 = inputStream.read(segmentWritableSegment.data, segmentWritableSegment.limit, (int) Math.min(j3, 8192 - segmentWritableSegment.limit));
            if (i3 == -1) {
                if (!z2) {
                    throw new EOFException();
                }
                return;
            } else {
                segmentWritableSegment.limit += i3;
                long j4 = i3;
                this.size += j4;
                j3 -= j4;
            }
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource, com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer buffer() {
        return this;
    }

    public final void clear() {
        try {
            skip(this.size);
        } catch (EOFException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Buffer m168400clone() {
        Buffer buffer = new Buffer();
        if (this.size == 0) {
            return buffer;
        }
        Segment segmentSharedCopy = this.head.sharedCopy();
        buffer.head = segmentSharedCopy;
        segmentSharedCopy.prev = segmentSharedCopy;
        segmentSharedCopy.next = segmentSharedCopy;
        Segment segment = this.head;
        while (true) {
            segment = segment.next;
            if (segment == this.head) {
                buffer.size = this.size;
                return buffer;
            }
            buffer.head.prev.push(segment.sharedCopy());
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long j3 = this.size;
        if (j3 == 0) {
            return 0L;
        }
        Segment segment = this.head.prev;
        int i3 = segment.limit;
        return (i3 >= 8192 || !segment.owner) ? j3 : j3 - ((long) (i3 - segment.pos));
    }

    public final Buffer copyTo(Buffer buffer, long j3, long j4) {
        if (buffer == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.checkOffsetAndCount(this.size, j3, j4);
        if (j4 == 0) {
            return this;
        }
        buffer.size += j4;
        Segment segment = this.head;
        while (true) {
            int i3 = segment.limit;
            int i4 = segment.pos;
            if (j3 < i3 - i4) {
                break;
            }
            j3 -= (long) (i3 - i4);
            segment = segment.next;
        }
        while (j4 > 0) {
            Segment segmentSharedCopy = segment.sharedCopy();
            int i5 = (int) (((long) segmentSharedCopy.pos) + j3);
            segmentSharedCopy.pos = i5;
            segmentSharedCopy.limit = Math.min(i5 + ((int) j4), segmentSharedCopy.limit);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                buffer.head = segmentSharedCopy;
            } else {
                segment2.prev.push(segmentSharedCopy);
            }
            j4 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j3 = 0;
        }
        return this;
    }

    public final Buffer copyTo(OutputStream outputStream) throws IOException {
        return copyTo(outputStream, 0L, this.size);
    }

    public final Buffer copyTo(OutputStream outputStream, long j3, long j4) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.checkOffsetAndCount(this.size, j3, j4);
        if (j4 == 0) {
            return this;
        }
        Segment segment = this.head;
        while (true) {
            int i3 = segment.limit;
            int i4 = segment.pos;
            if (j3 < i3 - i4) {
                break;
            }
            j3 -= (long) (i3 - i4);
            segment = segment.next;
        }
        while (j4 > 0) {
            int i5 = (int) (((long) segment.pos) + j3);
            int iMin = (int) Math.min(segment.limit - i5, j4);
            outputStream.write(segment.data, i5, iMin);
            j4 -= (long) iMin;
            segment = segment.next;
            j3 = 0;
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public BufferedSink emit() {
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer emitCompleteSegments() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer buffer = (Buffer) obj;
        long j3 = this.size;
        if (j3 != buffer.size) {
            return false;
        }
        long j4 = 0;
        if (j3 == 0) {
            return true;
        }
        Segment segment = this.head;
        Segment segment2 = buffer.head;
        int i3 = segment.pos;
        int i4 = segment2.pos;
        while (j4 < this.size) {
            long jMin = Math.min(segment.limit - i3, segment2.limit - i4);
            int i5 = 0;
            while (i5 < jMin) {
                int i6 = i3 + 1;
                int i7 = i4 + 1;
                if (segment.data[i3] != segment2.data[i4]) {
                    return false;
                }
                i5++;
                i3 = i6;
                i4 = i7;
            }
            if (i3 == segment.limit) {
                segment = segment.next;
                i3 = segment.pos;
            }
            if (i4 == segment2.limit) {
                segment2 = segment2.next;
                i4 = segment2.pos;
            }
            j4 += jMin;
        }
        return true;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public boolean exhausted() {
        return this.size == 0;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink, com.mbridge.msdk.thrid.okio.Sink, java.io.Flushable
    public void flush() {
    }

    public final byte getByte(long j3) {
        int i3;
        Util.checkOffsetAndCount(this.size, j3, 1L);
        long j4 = this.size;
        if (j4 - j3 <= j3) {
            long j5 = j3 - j4;
            Segment segment = this.head;
            do {
                segment = segment.prev;
                int i4 = segment.limit;
                i3 = segment.pos;
                j5 += (long) (i4 - i3);
            } while (j5 < 0);
            return segment.data[i3 + ((int) j5)];
        }
        Segment segment2 = this.head;
        while (true) {
            int i5 = segment2.limit;
            int i6 = segment2.pos;
            long j6 = i5 - i6;
            if (j3 < j6) {
                return segment2.data[i6 + ((int) j3)];
            }
            j3 -= j6;
            segment2 = segment2.next;
        }
    }

    public int hashCode() {
        Segment segment = this.head;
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
        } while (segment != this.head);
        return i3;
    }

    public final ByteString hmacSha1(ByteString byteString) {
        return hmac("HmacSHA1", byteString);
    }

    public final ByteString hmacSha256(ByteString byteString) {
        return hmac(CipherChaCha20Poly1305Kt.HASHING_ALGORITHM_HMAC_SHA_256, byteString);
    }

    public final ByteString hmacSha512(ByteString byteString) {
        return hmac("HmacSHA512", byteString);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOf(byte b3) {
        return indexOf(b3, 0L, Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOf(byte b3, long j3) {
        return indexOf(b3, j3, Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOf(byte b3, long j3, long j4) {
        Segment segment;
        long j5 = 0;
        if (j3 < 0 || j4 < j3) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.size), Long.valueOf(j3), Long.valueOf(j4)));
        }
        long j6 = this.size;
        long j7 = j4 > j6 ? j6 : j4;
        if (j3 == j7 || (segment = this.head) == null) {
            return -1L;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                segment = segment.prev;
                j6 -= (long) (segment.limit - segment.pos);
            }
        } else {
            while (true) {
                long j8 = ((long) (segment.limit - segment.pos)) + j5;
                if (j8 >= j3) {
                    break;
                }
                segment = segment.next;
                j5 = j8;
            }
            j6 = j5;
        }
        long j9 = j3;
        while (j6 < j7) {
            byte[] bArr = segment.data;
            int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j7) - j6);
            for (int i3 = (int) ((((long) segment.pos) + j9) - j6); i3 < iMin; i3++) {
                if (bArr[i3] == b3) {
                    return ((long) (i3 - segment.pos)) + j6;
                }
            }
            j6 += (long) (segment.limit - segment.pos);
            segment = segment.next;
            j9 = j6;
        }
        return -1L;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOf(ByteString byteString) throws IOException {
        return indexOf(byteString, 0L);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOf(ByteString byteString, long j3) throws IOException {
        if (byteString.size() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j4 = 0;
        if (j3 < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        Segment segment = this.head;
        long j5 = -1;
        if (segment == null) {
            return -1L;
        }
        long j6 = this.size;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                segment = segment.prev;
                j6 -= (long) (segment.limit - segment.pos);
            }
        } else {
            while (true) {
                long j7 = ((long) (segment.limit - segment.pos)) + j4;
                if (j7 >= j3) {
                    break;
                }
                segment = segment.next;
                j4 = j7;
            }
            j6 = j4;
        }
        byte b3 = byteString.getByte(0);
        int size = byteString.size();
        long j8 = 1 + (this.size - ((long) size));
        long j9 = j3;
        Segment segment2 = segment;
        long j10 = j6;
        while (j10 < j8) {
            byte[] bArr = segment2.data;
            int iMin = (int) Math.min(segment2.limit, (((long) segment2.pos) + j8) - j10);
            int i3 = (int) ((((long) segment2.pos) + j9) - j10);
            while (i3 < iMin) {
                if (bArr[i3] == b3) {
                    if (rangeEquals(segment2, i3 + 1, byteString, 1, size)) {
                        return ((long) (i3 - segment2.pos)) + j10;
                    }
                }
                i3++;
                bArr = bArr;
            }
            j10 += (long) (segment2.limit - segment2.pos);
            segment2 = segment2.next;
            j9 = j10;
            j5 = -1;
        }
        return j5;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOfElement(ByteString byteString) {
        return indexOfElement(byteString, 0L);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long indexOfElement(ByteString byteString, long j3) {
        int i3;
        int i4;
        long j4 = 0;
        if (j3 < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        Segment segment = this.head;
        if (segment == null) {
            return -1L;
        }
        long j5 = this.size;
        if (j5 - j3 < j3) {
            while (j5 > j3) {
                segment = segment.prev;
                j5 -= (long) (segment.limit - segment.pos);
            }
        } else {
            while (true) {
                long j6 = ((long) (segment.limit - segment.pos)) + j4;
                if (j6 >= j3) {
                    break;
                }
                segment = segment.next;
                j4 = j6;
            }
            j5 = j4;
        }
        if (byteString.size() == 2) {
            byte b3 = byteString.getByte(0);
            byte b4 = byteString.getByte(1);
            while (j5 < this.size) {
                byte[] bArr = segment.data;
                i3 = (int) ((((long) segment.pos) + j3) - j5);
                int i5 = segment.limit;
                while (i3 < i5) {
                    byte b5 = bArr[i3];
                    if (b5 == b3 || b5 == b4) {
                        i4 = segment.pos;
                        return ((long) (i3 - i4)) + j5;
                    }
                    i3++;
                }
                j5 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                j3 = j5;
            }
            return -1L;
        }
        byte[] bArrInternalArray = byteString.internalArray();
        while (j5 < this.size) {
            byte[] bArr2 = segment.data;
            i3 = (int) ((((long) segment.pos) + j3) - j5);
            int i6 = segment.limit;
            while (i3 < i6) {
                byte b6 = bArr2[i3];
                for (byte b7 : bArrInternalArray) {
                    if (b6 == b7) {
                        i4 = segment.pos;
                        return ((long) (i3 - i4)) + j5;
                    }
                }
                i3++;
            }
            j5 += (long) (segment.limit - segment.pos);
            segment = segment.next;
            j3 = j5;
        }
        return -1L;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() { // from class: com.mbridge.msdk.thrid.okio.Buffer.2
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.size, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                Buffer buffer = Buffer.this;
                if (buffer.size > 0) {
                    return buffer.readByte() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i3, int i4) {
                return Buffer.this.read(bArr, i3, i4);
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final ByteString md5() {
        return digest(SameMD5.TAG);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public OutputStream outputStream() {
        return new OutputStream() { // from class: com.mbridge.msdk.thrid.okio.Buffer.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            public String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override // java.io.OutputStream
            public void write(int i3) {
                Buffer.this.writeByte((int) ((byte) i3));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i3, int i4) {
                Buffer.this.write(bArr, i3, i4);
            }
        };
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public boolean rangeEquals(long j3, ByteString byteString) {
        return rangeEquals(j3, byteString, 0, byteString.size());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public boolean rangeEquals(long j3, ByteString byteString, int i3, int i4) {
        if (j3 < 0 || i3 < 0 || i4 < 0 || this.size - j3 < i4 || byteString.size() - i3 < i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (getByte(((long) i5) + j3) != byteString.getByte(i3 + i5)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.limit - segment.pos);
        byteBuffer.put(segment.data, segment.pos, iMin);
        int i3 = segment.pos + iMin;
        segment.pos = i3;
        this.size -= (long) iMin;
        if (i3 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int read(byte[] bArr, int i3, int i4) {
        Util.checkOffsetAndCount(bArr.length, i3, i4);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i4, segment.limit - segment.pos);
        System.arraycopy(segment.data, segment.pos, bArr, i3, iMin);
        int i5 = segment.pos + iMin;
        segment.pos = i5;
        this.size -= (long) iMin;
        if (i5 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // com.mbridge.msdk.thrid.okio.Source
    public long read(Buffer buffer, long j3) {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j3 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j3);
        }
        long j4 = this.size;
        if (j4 == 0) {
            return -1L;
        }
        if (j3 > j4) {
            j3 = j4;
        }
        buffer.write(this, j3);
        return j3;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long readAll(Sink sink) throws IOException {
        long j3 = this.size;
        if (j3 > 0) {
            sink.write(this, j3);
        }
        return j3;
    }

    public final UnsafeCursor readAndWriteUnsafe() {
        return readAndWriteUnsafe(new UnsafeCursor());
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = true;
        return unsafeCursor;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public byte readByte() {
        long j3 = this.size;
        if (j3 == 0) {
            throw new IllegalStateException("size == 0");
        }
        Segment segment = this.head;
        int i3 = segment.pos;
        int i4 = segment.limit;
        int i5 = i3 + 1;
        byte b3 = segment.data[i3];
        this.size = j3 - 1;
        if (i5 == i4) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i5;
        }
        return b3;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public byte[] readByteArray() {
        try {
            return readByteArray(this.size);
        } catch (EOFException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public byte[] readByteArray(long j3) throws EOFException {
        Util.checkOffsetAndCount(this.size, 0L, j3);
        if (j3 <= 2147483647L) {
            byte[] bArr = new byte[(int) j3];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j3);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public ByteString readByteString() {
        return new ByteString(readByteArray());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public ByteString readByteString(long j3) throws EOFException {
        return new ByteString(readByteArray(j3));
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long readDecimalLong() {
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j3 = -7;
        boolean z2 = false;
        long j4 = 0;
        boolean z3 = false;
        do {
            Segment segment = this.head;
            byte[] bArr = segment.data;
            int i4 = segment.pos;
            int i5 = segment.limit;
            while (i4 < i5) {
                byte b3 = bArr[i4];
                if (b3 >= 48 && b3 <= 57) {
                    int i6 = 48 - b3;
                    if (j4 < okio.internal.Buffer.OVERFLOW_ZONE || (j4 == okio.internal.Buffer.OVERFLOW_ZONE && i6 < j3)) {
                        Buffer bufferWriteByte = new Buffer().writeDecimalLong(j4).writeByte((int) b3);
                        if (!z2) {
                            bufferWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + bufferWriteByte.readUtf8());
                    }
                    j4 = (j4 * 10) + ((long) i6);
                } else {
                    if (b3 != 45 || i3 != 0) {
                        if (i3 != 0) {
                            z3 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b3));
                    }
                    j3--;
                    z2 = true;
                }
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i4;
            }
            if (z3) {
                break;
            }
        } while (this.head != null);
        this.size -= (long) i3;
        return z2 ? j4 : -j4;
    }

    public final Buffer readFrom(InputStream inputStream) throws IOException {
        readFrom(inputStream, Long.MAX_VALUE, true);
        return this;
    }

    public final Buffer readFrom(InputStream inputStream, long j3) throws IOException {
        if (j3 >= 0) {
            readFrom(inputStream, j3, false);
            return this;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j3);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public void readFully(Buffer buffer, long j3) throws EOFException {
        long j4 = this.size;
        if (j4 >= j3) {
            buffer.write(this, j3);
        } else {
            buffer.write(this, j4);
            throw new EOFException();
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public void readFully(byte[] bArr) throws EOFException {
        int i3 = 0;
        while (i3 < bArr.length) {
            int i4 = read(bArr, i3, bArr.length - i3);
            if (i4 == -1) {
                throw new EOFException();
            }
            i3 += i4;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long readHexadecimalUnsignedLong() {
        int i3;
        if (this.size == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i4 = 0;
        long j3 = 0;
        boolean z2 = false;
        do {
            Segment segment = this.head;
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
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b3));
                    }
                    i3 = b3 - 55;
                }
                if (((-1152921504606846976L) & j3) != 0) {
                    throw new NumberFormatException("Number too large: " + new Buffer().writeHexadecimalUnsignedLong(j3).writeByte((int) b3).readUtf8());
                }
                j3 = (j3 << 4) | ((long) i3);
                i5++;
                i4++;
            }
            if (i5 == i6) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = i5;
            }
            if (z2) {
                break;
            }
        } while (this.head != null);
        this.size -= (long) i4;
        return j3;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int readInt() {
        long j3 = this.size;
        if (j3 < 4) {
            throw new IllegalStateException("size < 4: " + this.size);
        }
        Segment segment = this.head;
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 3;
        int i6 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 2] & 255) << 8);
        int i7 = i3 + 4;
        int i8 = (bArr[i5] & 255) | i6;
        this.size = j3 - 4;
        if (i7 == i4) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i7;
        }
        return i8;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int readIntLe() {
        return Util.reverseBytesInt(readInt());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long readLong() {
        long j3 = this.size;
        if (j3 < 8) {
            throw new IllegalStateException("size < 8: " + this.size);
        }
        Segment segment = this.head;
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 7;
        long j4 = ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
        int i6 = i3 + 8;
        long j5 = j4 | (((long) bArr[i5]) & 255);
        this.size = j3 - 8;
        if (i6 == i4) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i6;
        }
        return j5;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public long readLongLe() {
        return Util.reverseBytesLong(readLong());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public short readShort() {
        long j3 = this.size;
        if (j3 < 2) {
            throw new IllegalStateException("size < 2: " + this.size);
        }
        Segment segment = this.head;
        int i3 = segment.pos;
        int i4 = segment.limit;
        if (i4 - i3 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = segment.data;
        int i5 = i3 + 1;
        int i6 = (bArr[i3] & 255) << 8;
        int i7 = i3 + 2;
        int i8 = (bArr[i5] & 255) | i6;
        this.size = j3 - 2;
        if (i7 == i4) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i7;
        }
        return (short) i8;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public short readShortLe() {
        return Util.reverseBytesShort(readShort());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readString(long j3, Charset charset) throws EOFException {
        Util.checkOffsetAndCount(this.size, 0L, j3);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j3 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j3);
        }
        if (j3 == 0) {
            return "";
        }
        Segment segment = this.head;
        int i3 = segment.pos;
        if (((long) i3) + j3 > segment.limit) {
            return new String(readByteArray(j3), charset);
        }
        String str = new String(segment.data, i3, (int) j3, charset);
        int i4 = (int) (((long) segment.pos) + j3);
        segment.pos = i4;
        this.size -= j3;
        if (i4 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readString(Charset charset) {
        try {
            return readString(this.size, charset);
        } catch (EOFException e3) {
            throw new AssertionError(e3);
        }
    }

    public final UnsafeCursor readUnsafe() {
        return readUnsafe(new UnsafeCursor());
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor unsafeCursor) {
        if (unsafeCursor.buffer != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = false;
        return unsafeCursor;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readUtf8() {
        try {
            return readString(this.size, Util.UTF_8);
        } catch (EOFException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readUtf8(long j3) throws EOFException {
        return readString(j3, Util.UTF_8);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        int i3;
        int i4;
        int i5;
        if (this.size == 0) {
            throw new EOFException();
        }
        byte b3 = getByte(0L);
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
                skip(1L);
                return 65533;
            }
            i3 = b3 & 7;
            i4 = 4;
            i5 = 65536;
        }
        long j3 = i4;
        if (this.size < j3) {
            throw new EOFException("size < " + i4 + ": " + this.size + " (to read code point prefixed 0x" + Integer.toHexString(b3) + ")");
        }
        for (int i6 = 1; i6 < i4; i6++) {
            long j4 = i6;
            byte b4 = getByte(j4);
            if ((b4 & 192) != 128) {
                skip(j4);
                return 65533;
            }
            i3 = (i3 << 6) | (b4 & okio.Utf8.REPLACEMENT_BYTE);
        }
        skip(j3);
        if (i3 > 1114111) {
            return 65533;
        }
        if ((i3 < 55296 || i3 > 57343) && i3 >= i5) {
            return i3;
        }
        return 65533;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    @Nullable
    public String readUtf8Line() throws EOFException {
        long jIndexOf = indexOf((byte) 10);
        if (jIndexOf != -1) {
            return readUtf8Line(jIndexOf);
        }
        long j3 = this.size;
        if (j3 != 0) {
            return readUtf8(j3);
        }
        return null;
    }

    String readUtf8Line(long j3) throws EOFException {
        if (j3 > 0) {
            long j4 = j3 - 1;
            if (getByte(j4) == 13) {
                String utf8 = readUtf8(j4);
                skip(2L);
                return utf8;
            }
        }
        String utf9 = readUtf8(j3);
        skip(1L);
        return utf9;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readUtf8LineStrict() throws EOFException {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public String readUtf8LineStrict(long j3) throws EOFException {
        if (j3 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j3);
        }
        long j4 = j3 != Long.MAX_VALUE ? j3 + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j4);
        if (jIndexOf != -1) {
            return readUtf8Line(jIndexOf);
        }
        if (j4 < size() && getByte(j4 - 1) == 13 && getByte(j4) == 10) {
            return readUtf8Line(j4);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32L, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j3) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public boolean request(long j3) {
        return this.size >= j3;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public void require(long j3) throws EOFException {
        if (this.size < j3) {
            throw new EOFException();
        }
    }

    List<Integer> segmentSizes() {
        if (this.head == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Segment segment = this.head;
        arrayList.add(Integer.valueOf(segment.limit - segment.pos));
        Segment segment2 = this.head;
        while (true) {
            segment2 = segment2.next;
            if (segment2 == this.head) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(segment2.limit - segment2.pos));
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public int select(Options options) {
        int iSelectPrefix = selectPrefix(options, false);
        if (iSelectPrefix == -1) {
            return -1;
        }
        try {
            skip(options.byteStrings[iSelectPrefix].size());
            return iSelectPrefix;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    int selectPrefix(Options options, boolean z2) {
        int i3;
        int i4;
        Segment segment;
        int i5;
        int i6;
        Segment segment2 = this.head;
        int i7 = -2;
        if (segment2 == null) {
            if (z2) {
                return -2;
            }
            return options.indexOf(ByteString.EMPTY);
        }
        byte[] bArr = segment2.data;
        int i8 = segment2.pos;
        int i9 = segment2.limit;
        int[] iArr = options.trie;
        Segment segment3 = segment2;
        int i10 = 0;
        int i11 = -1;
        loop0: while (true) {
            int i12 = i10 + 1;
            int i13 = iArr[i10];
            int i14 = i10 + 2;
            int i15 = iArr[i12];
            if (i15 != -1) {
                i11 = i15;
            }
            if (segment3 == null) {
                break;
            }
            if (i13 >= 0) {
                int i16 = i8 + 1;
                int i17 = bArr[i8] & 255;
                int i18 = i14 + i13;
                while (i14 != i18) {
                    if (i17 == iArr[i14]) {
                        i3 = iArr[i14 + i13];
                        if (i16 == i9) {
                            segment3 = segment3.next;
                            i4 = segment3.pos;
                            bArr = segment3.data;
                            i9 = segment3.limit;
                            if (segment3 == segment2) {
                                segment3 = null;
                            }
                        } else {
                            i4 = i16;
                        }
                    } else {
                        i14++;
                    }
                }
                return i11;
            }
            int i19 = i14 + (i13 * (-1));
            while (true) {
                int i20 = i8 + 1;
                int i21 = i14 + 1;
                if ((bArr[i8] & 255) != iArr[i14]) {
                    return i11;
                }
                boolean z3 = i21 == i19;
                if (i20 == i9) {
                    Segment segment4 = segment3.next;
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
                    i5 = i9;
                    i6 = i20;
                }
                if (z3) {
                    i3 = iArr[i21];
                    i4 = i6;
                    i9 = i5;
                    segment3 = segment;
                    break;
                }
                i8 = i6;
                i9 = i5;
                segment3 = segment;
                i14 = i21;
            }
            if (i3 >= 0) {
                return i3;
            }
            i10 = -i3;
            i8 = i4;
            i7 = -2;
        }
        return z2 ? i7 : i11;
    }

    public final ByteString sha1() {
        return digest(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public final ByteString sha256() {
        return digest("SHA-256");
    }

    public final ByteString sha512() {
        return digest("SHA-512");
    }

    public final long size() {
        return this.size;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSource
    public void skip(long j3) throws EOFException {
        while (j3 > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            long j4 = iMin;
            this.size -= j4;
            j3 -= j4;
            Segment segment2 = this.head;
            int i3 = segment2.pos + iMin;
            segment2.pos = i3;
            if (i3 == segment2.limit) {
                this.head = segment2.pop();
                SegmentPool.recycle(segment2);
            }
        }
    }

    public final ByteString snapshot() {
        long j3 = this.size;
        if (j3 <= 2147483647L) {
            return snapshot((int) j3);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.size);
    }

    public final ByteString snapshot(int i3) {
        return i3 == 0 ? ByteString.EMPTY : new SegmentedByteString(this, i3);
    }

    @Override // com.mbridge.msdk.thrid.okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    public String toString() {
        return snapshot().toString();
    }

    Segment writableSegment(int i3) {
        if (i3 < 1 || i3 > 8192) {
            throw new IllegalArgumentException();
        }
        Segment segment = this.head;
        if (segment != null) {
            Segment segment2 = segment.prev;
            return (segment2.limit + i3 > 8192 || !segment2.owner) ? segment2.push(SegmentPool.take()) : segment2;
        }
        Segment segmentTake = SegmentPool.take();
        this.head = segmentTake;
        segmentTake.prev = segmentTake;
        segmentTake.next = segmentTake;
        return segmentTake;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            Segment segmentWritableSegment = writableSegment(1);
            int iMin = Math.min(i3, 8192 - segmentWritableSegment.limit);
            byteBuffer.get(segmentWritableSegment.data, segmentWritableSegment.limit, iMin);
            i3 -= iMin;
            segmentWritableSegment.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer write(ByteString byteString) {
        if (byteString == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        byteString.write(this);
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer write(byte[] bArr) {
        if (bArr != null) {
            return write(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer write(byte[] bArr, int i3, int i4) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j3 = i4;
        Util.checkOffsetAndCount(bArr.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            Segment segmentWritableSegment = writableSegment(1);
            int iMin = Math.min(i5 - i3, 8192 - segmentWritableSegment.limit);
            System.arraycopy(bArr, i3, segmentWritableSegment.data, segmentWritableSegment.limit, iMin);
            i3 += iMin;
            segmentWritableSegment.limit += iMin;
        }
        this.size += j3;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public BufferedSink write(Source source, long j3) throws IOException {
        while (j3 > 0) {
            long j4 = source.read(this, j3);
            if (j4 == -1) {
                throw new EOFException();
            }
            j3 -= j4;
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.Sink
    public void write(Buffer buffer, long j3) {
        if (buffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (buffer == this) {
            throw new IllegalArgumentException("source == this");
        }
        Util.checkOffsetAndCount(buffer.size, 0L, j3);
        while (j3 > 0) {
            Segment segment = buffer.head;
            if (j3 < segment.limit - segment.pos) {
                Segment segment2 = this.head;
                Segment segment3 = segment2 != null ? segment2.prev : null;
                if (segment3 != null && segment3.owner) {
                    if ((((long) segment3.limit) + j3) - ((long) (segment3.shared ? 0 : segment3.pos)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        segment.writeTo(segment3, (int) j3);
                        buffer.size -= j3;
                        this.size += j3;
                        return;
                    }
                }
                buffer.head = segment.split((int) j3);
            }
            Segment segment4 = buffer.head;
            long j4 = segment4.limit - segment4.pos;
            buffer.head = segment4.pop();
            Segment segment5 = this.head;
            if (segment5 == null) {
                this.head = segment4;
                segment4.prev = segment4;
                segment4.next = segment4;
            } else {
                segment5.prev.push(segment4).compact();
            }
            buffer.size -= j4;
            this.size += j4;
            j3 -= j4;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public long writeAll(Source source) throws IOException {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j3 = 0;
        while (true) {
            long j4 = source.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j4 == -1) {
                return j3;
            }
            j3 += j4;
        }
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeByte(int i3) {
        Segment segmentWritableSegment = writableSegment(1);
        byte[] bArr = segmentWritableSegment.data;
        int i4 = segmentWritableSegment.limit;
        segmentWritableSegment.limit = i4 + 1;
        bArr[i4] = (byte) i3;
        this.size++;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeDecimalLong(long j3) {
        boolean z2;
        if (j3 == 0) {
            return writeByte(48);
        }
        int i3 = 1;
        if (j3 < 0) {
            j3 = -j3;
            if (j3 < 0) {
                return writeUtf8("-9223372036854775808");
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
        Segment segmentWritableSegment = writableSegment(i3);
        byte[] bArr = segmentWritableSegment.data;
        int i4 = segmentWritableSegment.limit + i3;
        while (j3 != 0) {
            i4--;
            bArr[i4] = DIGITS[(int) (j3 % 10)];
            j3 /= 10;
        }
        if (z2) {
            bArr[i4 - 1] = 45;
        }
        segmentWritableSegment.limit += i3;
        this.size += (long) i3;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeHexadecimalUnsignedLong(long j3) {
        if (j3 == 0) {
            return writeByte(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j3)) / 4) + 1;
        Segment segmentWritableSegment = writableSegment(iNumberOfTrailingZeros);
        byte[] bArr = segmentWritableSegment.data;
        int i3 = segmentWritableSegment.limit;
        for (int i4 = (i3 + iNumberOfTrailingZeros) - 1; i4 >= i3; i4--) {
            bArr[i4] = DIGITS[(int) (15 & j3)];
            j3 >>>= 4;
        }
        segmentWritableSegment.limit += iNumberOfTrailingZeros;
        this.size += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeInt(int i3) {
        Segment segmentWritableSegment = writableSegment(4);
        byte[] bArr = segmentWritableSegment.data;
        int i4 = segmentWritableSegment.limit;
        bArr[i4] = (byte) ((i3 >>> 24) & 255);
        bArr[i4 + 1] = (byte) ((i3 >>> 16) & 255);
        bArr[i4 + 2] = (byte) ((i3 >>> 8) & 255);
        bArr[i4 + 3] = (byte) (i3 & 255);
        segmentWritableSegment.limit = i4 + 4;
        this.size += 4;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeIntLe(int i3) {
        return writeInt(Util.reverseBytesInt(i3));
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeLong(long j3) {
        Segment segmentWritableSegment = writableSegment(8);
        byte[] bArr = segmentWritableSegment.data;
        int i3 = segmentWritableSegment.limit;
        bArr[i3] = (byte) ((j3 >>> 56) & 255);
        bArr[i3 + 1] = (byte) ((j3 >>> 48) & 255);
        bArr[i3 + 2] = (byte) ((j3 >>> 40) & 255);
        bArr[i3 + 3] = (byte) ((j3 >>> 32) & 255);
        bArr[i3 + 4] = (byte) ((j3 >>> 24) & 255);
        bArr[i3 + 5] = (byte) ((j3 >>> 16) & 255);
        bArr[i3 + 6] = (byte) ((j3 >>> 8) & 255);
        bArr[i3 + 7] = (byte) (j3 & 255);
        segmentWritableSegment.limit = i3 + 8;
        this.size += 8;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeLongLe(long j3) {
        return writeLong(Util.reverseBytesLong(j3));
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeShort(int i3) {
        Segment segmentWritableSegment = writableSegment(2);
        byte[] bArr = segmentWritableSegment.data;
        int i4 = segmentWritableSegment.limit;
        bArr[i4] = (byte) ((i3 >>> 8) & 255);
        bArr[i4 + 1] = (byte) (i3 & 255);
        segmentWritableSegment.limit = i4 + 2;
        this.size += 2;
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeShortLe(int i3) {
        return writeShort((int) Util.reverseBytesShort((short) i3));
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeString(String str, int i3, int i4, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i3 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i3);
        }
        if (i4 < i3) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i4 + " < " + i3);
        }
        if (i4 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(Util.UTF_8)) {
                return writeUtf8(str, i3, i4);
            }
            byte[] bytes = str.substring(i3, i4).getBytes(charset);
            return write(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i4 + " > " + str.length());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeString(String str, Charset charset) {
        return writeString(str, 0, str.length(), charset);
    }

    public final Buffer writeTo(OutputStream outputStream) throws IOException {
        return writeTo(outputStream, this.size);
    }

    public final Buffer writeTo(OutputStream outputStream, long j3) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        Util.checkOffsetAndCount(this.size, 0L, j3);
        Segment segment = this.head;
        while (j3 > 0) {
            int iMin = (int) Math.min(j3, segment.limit - segment.pos);
            outputStream.write(segment.data, segment.pos, iMin);
            int i3 = segment.pos + iMin;
            segment.pos = i3;
            long j4 = iMin;
            this.size -= j4;
            j3 -= j4;
            if (i3 == segment.limit) {
                Segment segmentPop = segment.pop();
                this.head = segmentPop;
                SegmentPool.recycle(segment);
                segment = segmentPop;
            }
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeUtf8(String str) {
        return writeUtf8(str, 0, str.length());
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeUtf8(String str, int i3, int i4) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i3);
        }
        if (i4 < i3) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i4 + " < " + i3);
        }
        if (i4 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i4 + " > " + str.length());
        }
        while (i3 < i4) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                Segment segmentWritableSegment = writableSegment(1);
                byte[] bArr = segmentWritableSegment.data;
                int i5 = segmentWritableSegment.limit - i3;
                int iMin = Math.min(i4, 8192 - i5);
                int i6 = i3 + 1;
                bArr[i3 + i5] = (byte) cCharAt;
                while (i6 < iMin) {
                    char cCharAt2 = str.charAt(i6);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i6 + i5] = (byte) cCharAt2;
                    i6++;
                }
                int i7 = segmentWritableSegment.limit;
                int i8 = (i5 + i6) - i7;
                segmentWritableSegment.limit = i7 + i8;
                this.size += (long) i8;
                i3 = i6;
            } else {
                if (cCharAt < 2048) {
                    writeByte((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                    writeByte((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    writeByte((cCharAt >> '\f') | 224);
                    writeByte(((cCharAt >> 6) & 63) | 128);
                    writeByte((cCharAt & '?') | 128);
                } else {
                    int i9 = i3 + 1;
                    char cCharAt3 = i9 < i4 ? str.charAt(i9) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        writeByte(63);
                        i3 = i9;
                    } else {
                        int i10 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        writeByte((i10 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        writeByte(((i10 >> 12) & 63) | 128);
                        writeByte(((i10 >> 6) & 63) | 128);
                        writeByte((i10 & 63) | 128);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
        return this;
    }

    @Override // com.mbridge.msdk.thrid.okio.BufferedSink
    public Buffer writeUtf8CodePoint(int i3) {
        if (i3 < 128) {
            writeByte(i3);
        } else if (i3 < 2048) {
            writeByte((i3 >> 6) | PsExtractor.AUDIO_STREAM);
            writeByte((i3 & 63) | 128);
        } else if (i3 < 65536) {
            if (i3 < 55296 || i3 > 57343) {
                writeByte((i3 >> 12) | 224);
                writeByte(((i3 >> 6) & 63) | 128);
                writeByte((i3 & 63) | 128);
            } else {
                writeByte(63);
            }
        } else {
            if (i3 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i3));
            }
            writeByte((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            writeByte(((i3 >> 12) & 63) | 128);
            writeByte(((i3 >> 6) & 63) | 128);
            writeByte((i3 & 63) | 128);
        }
        return this;
    }
}

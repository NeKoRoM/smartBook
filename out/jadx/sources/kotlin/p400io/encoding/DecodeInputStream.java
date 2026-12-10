package kotlin.p400io.encoding;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalEncodingApi
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010$\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u0010/\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014¨\u00060"}, m150671d2 = {"Lkotlin/io/encoding/DecodeInputStream;", "Ljava/io/InputStream;", "", "dst", "", "dstOffset", "dstEndIndex", "symbolBufferLength", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([BIII)I", "length", "", "a", "([BII)V", "g", "()V", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)I", "e", "()I", "read", "destination", "offset", "([BII)I", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Ljava/io/InputStream;", "input", "Lkotlin/io/encoding/Base64;", "c", "Lkotlin/io/encoding/Base64;", "base64", "", "Z", "isClosed", "f", "isEOF", "[B", "singleByteBuffer", "symbolBuffer", "i", "byteBuffer", "j", "I", "byteBufferStartIndex", CampaignEx.JSON_KEY_AD_K, "byteBufferEndIndex", "byteBufferLength", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class DecodeInputStream extends InputStream {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InputStream input;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Base64 base64;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isEOF;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final byte[] singleByteBuffer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final byte[] symbolBuffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final byte[] byteBuffer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int byteBufferStartIndex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int byteBufferEndIndex;

    /* JADX INFO: renamed from: a */
    private final void m151550a(byte[] dst, int dstOffset, int length) {
        byte[] bArr = this.byteBuffer;
        int i3 = this.byteBufferStartIndex;
        ArraysKt.m150873j(bArr, dst, dstOffset, i3, i3 + length);
        this.byteBufferStartIndex += length;
        m151555g();
    }

    /* JADX INFO: renamed from: b */
    private final int m151551b(byte[] dst, int dstOffset, int dstEndIndex, int symbolBufferLength) {
        int i3 = this.byteBufferEndIndex;
        this.byteBufferEndIndex = i3 + this.base64.m151537k(this.symbolBuffer, this.byteBuffer, i3, 0, symbolBufferLength);
        int iMin = Math.min(m151552c(), dstEndIndex - dstOffset);
        m151550a(dst, dstOffset, iMin);
        m151556h();
        return iMin;
    }

    /* JADX INFO: renamed from: c */
    private final int m151552c() {
        return this.byteBufferEndIndex - this.byteBufferStartIndex;
    }

    /* JADX INFO: renamed from: d */
    private final int m151553d(int symbolBufferLength) throws IOException {
        this.symbolBuffer[symbolBufferLength] = 61;
        if ((symbolBufferLength & 3) != 2) {
            return symbolBufferLength + 1;
        }
        int iM151554e = m151554e();
        if (iM151554e >= 0) {
            this.symbolBuffer[symbolBufferLength + 1] = (byte) iM151554e;
        }
        return symbolBufferLength + 2;
    }

    /* JADX INFO: renamed from: e */
    private final int m151554e() throws IOException {
        int i3;
        if (!this.base64.getIsMimeScheme()) {
            return this.input.read();
        }
        do {
            i3 = this.input.read();
            if (i3 == -1) {
                break;
            }
        } while (!Base64Kt.m151549e(i3));
        return i3;
    }

    /* JADX INFO: renamed from: g */
    private final void m151555g() {
        if (this.byteBufferStartIndex == this.byteBufferEndIndex) {
            this.byteBufferStartIndex = 0;
            this.byteBufferEndIndex = 0;
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m151556h() {
        byte[] bArr = this.byteBuffer;
        int length = bArr.length;
        int i3 = this.byteBufferEndIndex;
        if ((this.symbolBuffer.length / 4) * 3 > length - i3) {
            ArraysKt.m150873j(bArr, bArr, 0, this.byteBufferStartIndex, i3);
            this.byteBufferEndIndex -= this.byteBufferStartIndex;
            this.byteBufferStartIndex = 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.input.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i3 = this.byteBufferStartIndex;
        if (i3 < this.byteBufferEndIndex) {
            int i4 = this.byteBuffer[i3] & 255;
            this.byteBufferStartIndex = i3 + 1;
            m151555g();
            return i4;
        }
        int i5 = read(this.singleByteBuffer, 0, 1);
        if (i5 == -1) {
            return -1;
        }
        if (i5 == 1) {
            return this.singleByteBuffer[0] & 255;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.io.InputStream
    public int read(byte[] destination, int offset, int length) throws IOException {
        int i3;
        boolean z2;
        boolean z3;
        Intrinsics.m151744j(destination, "destination");
        if (offset < 0 || length < 0 || (i3 = offset + length) > destination.length) {
            throw new IndexOutOfBoundsException("offset: " + offset + ", length: " + length + ", buffer size: " + destination.length);
        }
        if (this.isClosed) {
            throw new IOException("The input stream is closed.");
        }
        if (this.isEOF) {
            return -1;
        }
        if (length == 0) {
            return 0;
        }
        if (m151552c() >= length) {
            m151550a(destination, offset, length);
            return length;
        }
        int iM151552c = (((length - m151552c()) + 2) / 3) * 4;
        int iM151551b = offset;
        while (true) {
            z2 = this.isEOF;
            if (z2 || iM151552c <= 0) {
                break;
            }
            int iMin = Math.min(this.symbolBuffer.length, iM151552c);
            int iM151553d = 0;
            while (true) {
                z3 = this.isEOF;
                if (z3 || iM151553d >= iMin) {
                    break;
                }
                int iM151554e = m151554e();
                if (iM151554e == -1) {
                    this.isEOF = true;
                } else if (iM151554e != 61) {
                    this.symbolBuffer[iM151553d] = (byte) iM151554e;
                    iM151553d++;
                } else {
                    iM151553d = m151553d(iM151553d);
                    this.isEOF = true;
                }
            }
            if (!z3 && iM151553d != iMin) {
                throw new IllegalStateException("Check failed.");
            }
            iM151552c -= iM151553d;
            iM151551b += m151551b(destination, iM151551b, i3, iM151553d);
        }
        if (iM151551b == offset && z2) {
            return -1;
        }
        return iM151551b - offset;
    }
}

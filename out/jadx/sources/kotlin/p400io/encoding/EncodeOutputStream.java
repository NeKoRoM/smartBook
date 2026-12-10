package kotlin.p400io.encoding;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@ExperimentalEncodingApi
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001e¨\u0006'"}, m150671d2 = {"Lkotlin/io/encoding/EncodeOutputStream;", "Ljava/io/OutputStream;", "", "source", "", "startIndex", "endIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([BII)I", "", "c", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "write", "(I)V", "offset", "length", "([BII)V", "flush", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Ljava/io/OutputStream;", "output", "Lkotlin/io/encoding/Base64;", "Lkotlin/io/encoding/Base64;", "base64", "", "Z", "isClosed", "f", "I", "lineLength", "g", "[B", "symbolBuffer", "h", "byteBuffer", "i", "byteBufferLength", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class EncodeOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final OutputStream output;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Base64 base64;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int lineLength;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final byte[] symbolBuffer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final byte[] byteBuffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int byteBufferLength;

    /* JADX INFO: renamed from: a */
    private final void m151557a() throws IOException {
        if (this.isClosed) {
            throw new IOException("The output stream is closed.");
        }
    }

    /* JADX INFO: renamed from: b */
    private final int m151558b(byte[] source, int startIndex, int endIndex) {
        int iMin = Math.min(3 - this.byteBufferLength, endIndex - startIndex);
        ArraysKt.m150873j(source, this.byteBuffer, this.byteBufferLength, startIndex, startIndex + iMin);
        int i3 = this.byteBufferLength + iMin;
        this.byteBufferLength = i3;
        if (i3 == 3) {
            m151559c();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: c */
    private final void m151559c() {
        if (m151560d(this.byteBuffer, 0, this.byteBufferLength) != 4) {
            throw new IllegalStateException("Check failed.");
        }
        this.byteBufferLength = 0;
    }

    /* JADX INFO: renamed from: d */
    private final int m151560d(byte[] source, int startIndex, int endIndex) throws IOException {
        int iM151539m = this.base64.m151539m(source, this.symbolBuffer, 0, startIndex, endIndex);
        if (this.lineLength == 0) {
            this.output.write(Base64.INSTANCE.m151543t());
            this.lineLength = 76;
            if (iM151539m > 76) {
                throw new IllegalStateException("Check failed.");
            }
        }
        this.output.write(this.symbolBuffer, 0, iM151539m);
        this.lineLength -= iM151539m;
        return iM151539m;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        if (this.byteBufferLength != 0) {
            m151559c();
        }
        this.output.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m151557a();
        this.output.flush();
    }

    @Override // java.io.OutputStream
    public void write(int b3) throws IOException {
        m151557a();
        byte[] bArr = this.byteBuffer;
        int i3 = this.byteBufferLength;
        int i4 = i3 + 1;
        this.byteBufferLength = i4;
        bArr[i3] = (byte) b3;
        if (i4 == 3) {
            m151559c();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] source, int offset, int length) throws IOException {
        int i3;
        Intrinsics.m151744j(source, "source");
        m151557a();
        if (offset < 0 || length < 0 || (i3 = offset + length) > source.length) {
            throw new IndexOutOfBoundsException("offset: " + offset + ", length: " + length + ", source size: " + source.length);
        }
        if (length == 0) {
            return;
        }
        int i4 = this.byteBufferLength;
        if (i4 >= 3) {
            throw new IllegalStateException("Check failed.");
        }
        if (i4 != 0) {
            offset += m151558b(source, offset, i3);
            if (this.byteBufferLength != 0) {
                return;
            }
        }
        while (offset + 3 <= i3) {
            int iMin = Math.min((this.base64.getIsMimeScheme() ? this.lineLength : this.symbolBuffer.length) / 4, (i3 - offset) / 3);
            int i5 = (iMin * 3) + offset;
            if (m151560d(source, offset, i5) != iMin * 4) {
                throw new IllegalStateException("Check failed.");
            }
            offset = i5;
        }
        ArraysKt.m150873j(source, this.byteBuffer, 0, offset, i3);
        this.byteBufferLength = i3 - offset;
    }
}

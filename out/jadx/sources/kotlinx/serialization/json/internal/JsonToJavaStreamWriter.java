package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)R\u0016\u0010,\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010-¨\u0006/"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonToJavaStreamWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "Ljava/io/OutputStream;", "stream", "<init>", "(Ljava/io/OutputStream;)V", "", "currentSize", "", "string", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILjava/lang/String;)V", "oldSize", "additional", "e", "(II)I", "f", "()V", "", "count", "h", "([CI)V", "codePoint", "i", "(I)V", "", "value", "writeLong", "(J)V", "", "char", "a", "(C)V", "text", "c", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "Ljava/io/OutputStream;", "", "[B", "buffer", "[C", "charArray", "I", "indexInBuffer", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class JsonToJavaStreamWriter implements InternalJsonWriter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OutputStream stream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final byte[] buffer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private char[] charArray;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int indexInBuffer;

    public JsonToJavaStreamWriter(OutputStream stream) {
        Intrinsics.m151744j(stream, "stream");
        this.stream = stream;
        this.buffer = ByteArrayPool.f182909c.m160576d();
        this.charArray = CharArrayPool.f182913c.m160582d();
    }

    /* JADX INFO: renamed from: d */
    private final void m160672d(int currentSize, String string) throws IOException {
        byte b3;
        int length = string.length();
        for (int i3 = currentSize - 1; i3 < length; i3++) {
            int iM160673e = m160673e(currentSize, 2);
            char cCharAt = string.charAt(i3);
            if (cCharAt >= StringOpsKt.m160732a().length || (b3 = StringOpsKt.m160732a()[cCharAt]) == 0) {
                int i4 = iM160673e + 1;
                this.charArray[iM160673e] = cCharAt;
                currentSize = i4;
            } else if (b3 == 1) {
                String str = StringOpsKt.m160733b()[cCharAt];
                Intrinsics.m151741g(str);
                int iM160673e2 = m160673e(iM160673e, str.length());
                str.getChars(0, str.length(), this.charArray, iM160673e2);
                currentSize = iM160673e2 + str.length();
            } else {
                char[] cArr = this.charArray;
                cArr[iM160673e] = '\\';
                cArr[iM160673e + 1] = (char) b3;
                currentSize = iM160673e + 2;
            }
        }
        m160673e(currentSize, 1);
        char[] cArr2 = this.charArray;
        cArr2[currentSize] = '\"';
        m160675h(cArr2, currentSize + 1);
        m160674f();
    }

    /* JADX INFO: renamed from: e */
    private final int m160673e(int oldSize, int additional) {
        int i3 = additional + oldSize;
        char[] cArr = this.charArray;
        if (cArr.length <= i3) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, RangesKt.m151903d(i3, oldSize * 2));
            Intrinsics.m151743i(cArrCopyOf, "copyOf(...)");
            this.charArray = cArrCopyOf;
        }
        return oldSize;
    }

    /* JADX INFO: renamed from: f */
    private final void m160674f() throws IOException {
        this.stream.write(this.buffer, 0, this.indexInBuffer);
        this.indexInBuffer = 0;
    }

    /* JADX INFO: renamed from: h */
    private final void m160675h(char[] string, int count) throws IOException {
        if (count < 0) {
            throw new IllegalArgumentException("count < 0");
        }
        if (count > string.length) {
            throw new IllegalArgumentException(("count > string.length: " + count + " > " + string.length).toString());
        }
        int i3 = 0;
        while (i3 < count) {
            char c3 = string[i3];
            if (c3 < 128) {
                if (this.buffer.length - this.indexInBuffer < 1) {
                    m160674f();
                }
                byte[] bArr = this.buffer;
                int i4 = this.indexInBuffer;
                int i5 = i4 + 1;
                this.indexInBuffer = i5;
                bArr[i4] = (byte) c3;
                i3++;
                int iMin = Math.min(count, (bArr.length - i5) + i3);
                while (i3 < iMin) {
                    char c4 = string[i3];
                    if (c4 >= 128) {
                        break;
                    }
                    byte[] bArr2 = this.buffer;
                    int i6 = this.indexInBuffer;
                    this.indexInBuffer = i6 + 1;
                    bArr2[i6] = (byte) c4;
                    i3++;
                }
            } else {
                if (c3 < 2048) {
                    if (this.buffer.length - this.indexInBuffer < 2) {
                        m160674f();
                    }
                    int i7 = (c3 >> 6) | PsExtractor.AUDIO_STREAM;
                    byte[] bArr3 = this.buffer;
                    int i8 = this.indexInBuffer;
                    int i9 = i8 + 1;
                    this.indexInBuffer = i9;
                    bArr3[i8] = (byte) i7;
                    this.indexInBuffer = i8 + 2;
                    bArr3[i9] = (byte) ((c3 & '?') | 128);
                } else if (c3 < 55296 || c3 > 57343) {
                    if (this.buffer.length - this.indexInBuffer < 3) {
                        m160674f();
                    }
                    byte[] bArr4 = this.buffer;
                    int i10 = this.indexInBuffer;
                    int i11 = i10 + 1;
                    this.indexInBuffer = i11;
                    bArr4[i10] = (byte) ((c3 >> '\f') | 224);
                    int i12 = i10 + 2;
                    this.indexInBuffer = i12;
                    bArr4[i11] = (byte) (((c3 >> 6) & 63) | 128);
                    this.indexInBuffer = i10 + 3;
                    bArr4[i12] = (byte) ((c3 & '?') | 128);
                } else {
                    int i13 = i3 + 1;
                    char c5 = i13 < count ? string[i13] : (char) 0;
                    if (c3 > 56319 || 56320 > c5 || c5 >= 57344) {
                        if (this.buffer.length - this.indexInBuffer < 1) {
                            m160674f();
                        }
                        byte[] bArr5 = this.buffer;
                        int i14 = this.indexInBuffer;
                        this.indexInBuffer = i14 + 1;
                        bArr5[i14] = (byte) 63;
                        i3 = i13;
                    } else {
                        int i15 = (((c3 & 1023) << 10) | (c5 & 1023)) + 65536;
                        if (this.buffer.length - this.indexInBuffer < 4) {
                            m160674f();
                        }
                        int i16 = (i15 >> 18) | PsExtractor.VIDEO_STREAM_MASK;
                        byte[] bArr6 = this.buffer;
                        int i17 = this.indexInBuffer;
                        int i18 = i17 + 1;
                        this.indexInBuffer = i18;
                        bArr6[i17] = (byte) i16;
                        int i19 = i17 + 2;
                        this.indexInBuffer = i19;
                        bArr6[i18] = (byte) (((i15 >> 12) & 63) | 128);
                        int i20 = i17 + 3;
                        this.indexInBuffer = i20;
                        bArr6[i19] = (byte) (((i15 >> 6) & 63) | 128);
                        this.indexInBuffer = i17 + 4;
                        bArr6[i20] = (byte) ((i15 & 63) | 128);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m160676i(int codePoint) throws IOException {
        if (codePoint < 128) {
            if (this.buffer.length - this.indexInBuffer < 1) {
                m160674f();
            }
            byte[] bArr = this.buffer;
            int i3 = this.indexInBuffer;
            this.indexInBuffer = i3 + 1;
            bArr[i3] = (byte) codePoint;
            return;
        }
        if (codePoint < 2048) {
            if (this.buffer.length - this.indexInBuffer < 2) {
                m160674f();
            }
            int i4 = (codePoint >> 6) | PsExtractor.AUDIO_STREAM;
            byte[] bArr2 = this.buffer;
            int i5 = this.indexInBuffer;
            int i6 = i5 + 1;
            this.indexInBuffer = i6;
            bArr2[i5] = (byte) i4;
            this.indexInBuffer = i5 + 2;
            bArr2[i6] = (byte) ((codePoint & 63) | 128);
            return;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            if (this.buffer.length - this.indexInBuffer < 1) {
                m160674f();
            }
            byte[] bArr3 = this.buffer;
            int i7 = this.indexInBuffer;
            this.indexInBuffer = i7 + 1;
            bArr3[i7] = (byte) 63;
            return;
        }
        if (codePoint < 65536) {
            if (this.buffer.length - this.indexInBuffer < 3) {
                m160674f();
            }
            byte[] bArr4 = this.buffer;
            int i8 = this.indexInBuffer;
            int i9 = i8 + 1;
            this.indexInBuffer = i9;
            bArr4[i8] = (byte) ((codePoint >> 12) | 224);
            int i10 = i8 + 2;
            this.indexInBuffer = i10;
            bArr4[i9] = (byte) (((codePoint >> 6) & 63) | 128);
            this.indexInBuffer = i8 + 3;
            bArr4[i10] = (byte) ((codePoint & 63) | 128);
            return;
        }
        if (codePoint > 1114111) {
            throw new JsonEncodingException("Unexpected code point: " + codePoint);
        }
        if (this.buffer.length - this.indexInBuffer < 4) {
            m160674f();
        }
        int i11 = (codePoint >> 18) | PsExtractor.VIDEO_STREAM_MASK;
        byte[] bArr5 = this.buffer;
        int i12 = this.indexInBuffer;
        int i13 = i12 + 1;
        this.indexInBuffer = i13;
        bArr5[i12] = (byte) i11;
        int i14 = i12 + 2;
        this.indexInBuffer = i14;
        bArr5[i13] = (byte) (((codePoint >> 12) & 63) | 128);
        int i15 = i12 + 3;
        this.indexInBuffer = i15;
        bArr5[i14] = (byte) (((codePoint >> 6) & 63) | 128);
        this.indexInBuffer = i12 + 4;
        bArr5[i15] = (byte) ((codePoint & 63) | 128);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: a */
    public void mo160623a(char c3) throws IOException {
        m160676i(c3);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: b */
    public void mo160624b(String text) throws IOException {
        Intrinsics.m151744j(text, "text");
        m160673e(0, text.length() + 2);
        char[] cArr = this.charArray;
        cArr[0] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, 1);
        int i3 = length + 1;
        for (int i4 = 1; i4 < i3; i4++) {
            char c3 = cArr[i4];
            if (c3 < StringOpsKt.m160732a().length && StringOpsKt.m160732a()[c3] != 0) {
                m160672d(i4, text);
                return;
            }
        }
        cArr[i3] = '\"';
        m160675h(cArr, length + 2);
        m160674f();
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    /* JADX INFO: renamed from: c */
    public void mo160625c(String text) throws IOException {
        Intrinsics.m151744j(text, "text");
        int length = text.length();
        m160673e(0, length);
        text.getChars(0, length, this.charArray, 0);
        m160675h(this.charArray, length);
    }

    /* JADX INFO: renamed from: g */
    public void m160677g() throws IOException {
        m160674f();
        CharArrayPool.f182913c.m160581c(this.charArray);
        ByteArrayPool.f182909c.m160575c(this.buffer);
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonWriter
    public void writeLong(long value) throws IOException {
        mo160625c(String.valueOf(value));
    }
}

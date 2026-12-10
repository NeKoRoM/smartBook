package kotlinx.p402io;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\f¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u0001*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lkotlinx/io/Sink;", "", "codePoint", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/io/Sink;I)V", "", "string", "startIndex", "endIndex", "e", "(Lkotlinx/io/Sink;Ljava/lang/String;II)V", "Lkotlinx/io/Source;", "c", "(Lkotlinx/io/Source;)I", "Lkotlinx/io/Buffer;", "a", "(Lkotlinx/io/Buffer;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/io/Buffer;I)V", "kotlinx-io-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Utf8Kt {
    /* JADX INFO: renamed from: a */
    private static final int m159802a(Buffer buffer) throws EOFException {
        int i3;
        int i4;
        int i5;
        buffer.require(1L);
        byte bM159780d = buffer.m159780d(0L);
        if ((bM159780d & 128) == 0) {
            i3 = bM159780d & Ascii.DEL;
            i4 = 1;
            i5 = 0;
        } else if ((bM159780d & 224) == 192) {
            i3 = bM159780d & Ascii.f52492US;
            i4 = 2;
            i5 = 128;
        } else if ((bM159780d & 240) == 224) {
            i3 = bM159780d & Ascii.f52489SI;
            i4 = 3;
            i5 = C13781a.f101803n;
        } else {
            if ((bM159780d & 248) != 240) {
                buffer.skip(1L);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i3 = bM159780d & 7;
            i4 = 4;
            i5 = 65536;
        }
        long j3 = i4;
        if (buffer.getSize() < j3) {
            throw new EOFException("size < " + i4 + ": " + buffer.getSize() + " (to read code point prefixed 0x" + _UtilKt.m159811d(bM159780d) + ')');
        }
        for (int i6 = 1; i6 < i4; i6++) {
            long j4 = i6;
            byte bM159780d2 = buffer.m159780d(j4);
            if ((bM159780d2 & 192) != 128) {
                buffer.skip(j4);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            i3 = (i3 << 6) | (bM159780d2 & Utf8.REPLACEMENT_BYTE);
        }
        buffer.skip(j3);
        if (i3 > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        return ((55296 > i3 || i3 >= 57344) && i3 >= i5) ? i3 : Utf8.REPLACEMENT_CODE_POINT;
    }

    /* JADX INFO: renamed from: b */
    private static final void m159803b(Buffer buffer, int i3) {
        if (i3 < 0 || i3 > 1114111) {
            throw new IllegalArgumentException("Code point value is out of Unicode codespace 0..0x10ffff: 0x" + _UtilKt.m159812e(i3) + " (" + i3 + ')');
        }
        if (i3 < 128) {
            buffer.m159786j((byte) i3);
            return;
        }
        if (i3 < 2048) {
            Segment segmentM159784h = buffer.m159784h(2);
            byte[] bArr = segmentM159784h.data;
            int i4 = segmentM159784h.limit;
            bArr[i4] = (byte) ((i3 >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i4 + 1] = (byte) ((i3 & 63) | 128);
            segmentM159784h.limit = i4 + 2;
            buffer.m159783g(buffer.getSize() + 2);
            return;
        }
        if (55296 <= i3 && i3 < 57344) {
            buffer.m159786j(Utf8.REPLACEMENT_BYTE);
            return;
        }
        if (i3 < 65536) {
            Segment segmentM159784h2 = buffer.m159784h(3);
            byte[] bArr2 = segmentM159784h2.data;
            int i5 = segmentM159784h2.limit;
            bArr2[i5] = (byte) ((i3 >> 12) | 224);
            bArr2[i5 + 1] = (byte) (((i3 >> 6) & 63) | 128);
            bArr2[i5 + 2] = (byte) ((i3 & 63) | 128);
            segmentM159784h2.limit = i5 + 3;
            buffer.m159783g(buffer.getSize() + 3);
            return;
        }
        Segment segmentM159784h3 = buffer.m159784h(4);
        byte[] bArr3 = segmentM159784h3.data;
        int i6 = segmentM159784h3.limit;
        bArr3[i6] = (byte) ((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        bArr3[i6 + 1] = (byte) (((i3 >> 12) & 63) | 128);
        bArr3[i6 + 2] = (byte) (((i3 >> 6) & 63) | 128);
        bArr3[i6 + 3] = (byte) ((i3 & 63) | 128);
        segmentM159784h3.limit = i6 + 4;
        buffer.m159783g(buffer.getSize() + 4);
    }

    /* JADX INFO: renamed from: c */
    public static final int m159804c(Source source) {
        Intrinsics.m151744j(source, "<this>");
        source.require(1L);
        byte bM159780d = source.getBuffer().m159780d(0L);
        if ((bM159780d & 224) == 192) {
            source.require(2L);
        } else if ((bM159780d & 240) == 224) {
            source.require(3L);
        } else if ((bM159780d & 248) == 240) {
            source.require(4L);
        }
        return m159802a(source.getBuffer());
    }

    /* JADX INFO: renamed from: d */
    public static final void m159805d(Sink sink, int i3) {
        Intrinsics.m151744j(sink, "<this>");
        m159803b(sink.getBuffer(), i3);
        sink.mo159782f0();
    }

    /* JADX INFO: renamed from: e */
    public static final void m159806e(Sink sink, String string, int i3, int i4) {
        char cCharAt;
        Intrinsics.m151744j(sink, "<this>");
        Intrinsics.m151744j(string, "string");
        _UtilKt.m159808a(string.length(), i3, i4);
        Buffer buffer = sink.getBuffer();
        while (i3 < i4) {
            char cCharAt2 = string.charAt(i3);
            if (cCharAt2 < 128) {
                Segment segmentM159784h = buffer.m159784h(1);
                byte[] bArr = segmentM159784h.data;
                int i5 = segmentM159784h.limit - i3;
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
                int i7 = segmentM159784h.limit;
                int i8 = (i5 + i3) - i7;
                segmentM159784h.limit = i7 + i8;
                buffer.m159783g(buffer.getSize() + ((long) i8));
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentM159784h2 = buffer.m159784h(2);
                    byte[] bArr2 = segmentM159784h2.data;
                    int i9 = segmentM159784h2.limit;
                    bArr2[i9] = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    bArr2[i9 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentM159784h2.limit = i9 + 2;
                    buffer.m159783g(buffer.getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentM159784h3 = buffer.m159784h(3);
                    byte[] bArr3 = segmentM159784h3.data;
                    int i10 = segmentM159784h3.limit;
                    bArr3[i10] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i10 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i10 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentM159784h3.limit = i10 + 3;
                    buffer.m159783g(buffer.getSize() + 3);
                } else {
                    int i11 = i3 + 1;
                    char cCharAt3 = i11 < i4 ? string.charAt(i11) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        buffer.m159786j(Utf8.REPLACEMENT_BYTE);
                        i3 = i11;
                    } else {
                        int i12 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        Segment segmentM159784h4 = buffer.m159784h(4);
                        byte[] bArr4 = segmentM159784h4.data;
                        int i13 = segmentM159784h4.limit;
                        bArr4[i13] = (byte) ((i12 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i13 + 1] = (byte) (((i12 >> 12) & 63) | 128);
                        bArr4[i13 + 2] = (byte) (((i12 >> 6) & 63) | 128);
                        bArr4[i13 + 3] = (byte) ((i12 & 63) | 128);
                        segmentM159784h4.limit = i13 + 4;
                        buffer.m159783g(buffer.getSize() + 4);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
        sink.mo159782f0();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m159807f(Sink sink, String str, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = str.length();
        }
        m159806e(sink, str, i3, i4);
    }
}

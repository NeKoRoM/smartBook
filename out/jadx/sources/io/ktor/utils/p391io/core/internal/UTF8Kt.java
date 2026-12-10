package io.ktor.utils.p391io.core.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Settings;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\f\n\u0002\b\u0005\u001aa\u0010\u000e\u001a\u00020\r2\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u00032$\u0010\t\u001a \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u001c\u001a\u00020\u001b*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001aQ\u0010\"\u001a\u00020\u001b*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001aQ\u0010$\u001a\u00020\u001b*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010#\u001a\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0003H\u0001¢\u0006\u0004\b&\u0010\u0013\u001a\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0003H\u0001¢\u0006\u0004\b(\u0010\u0013\u001a\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u0003H\u0001¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0003H\u0001¢\u0006\u0004\b-\u0010+\u001a\u0017\u0010.\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003H\u0001¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003H\u0001¢\u0006\u0004\b0\u0010/\u001a\u001f\u00104\u001a\u00020\u00032\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0000¢\u0006\u0004\b4\u00105\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00066"}, m150671d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "", "limit", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/Input;", "", "nextChunk", "Lkotlin/Function1;", "", "afterRead", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Appendable;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "size", "", "l", "(I)Ljava/lang/Void;", "Lio/ktor/utils/io/bits/Memory;", "", "text", "from", "to", "dstOffset", "dstLimit", "Lio/ktor/utils/io/core/internal/EncodeResult;", "c", "(Ljava/nio/ByteBuffer;Ljava/lang/CharSequence;IIII)I", "index1", "lastCharIndex", "resultPosition1", "resultLimit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/ByteBuffer;Ljava/lang/CharSequence;IIIIII)I", "e", "byteCount", "j", "value", CampaignEx.JSON_KEY_AD_K, "cp", "g", "(I)Z", "codePoint", "h", "i", "(I)I", "f", "", "high", "low", "a", "(CC)I", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UTF8Kt {
    /* JADX INFO: renamed from: a */
    public static final int m149017a(char c3, char c4) {
        return ((c3 - Utf8.HIGH_SURROGATE_HEADER) << 10) | (c4 - Utf8.LOG_SURROGATE_HEADER);
    }

    /* JADX WARN: Code duplicated, block: B:269:0x01c6 A[EDGE_INSN: B:269:0x01c6->B:86:0x01c6 BREAK  A[LOOP:2: B:79:0x01ab->B:83:0x01b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ae A[Catch: all -> 0x01c3, TryCatch #3 {all -> 0x01c3, blocks: (B:168:0x0342, B:170:0x0348, B:171:0x034b, B:175:0x0358, B:174:0x0351, B:164:0x031b, B:76:0x01a2, B:78:0x01a6, B:81:0x01ae, B:83:0x01b4, B:86:0x01c6, B:88:0x01d6, B:90:0x01e4, B:92:0x01f5, B:94:0x01fd, B:100:0x0209, B:110:0x0228, B:101:0x020c, B:157:0x02dd, B:106:0x021d, B:107:0x0222, B:109:0x0226, B:111:0x0233, B:113:0x0237, B:115:0x0242, B:116:0x0259, B:117:0x025a, B:119:0x0264, B:125:0x0274, B:153:0x02c4, B:126:0x0277, B:139:0x029d, B:145:0x02ad, B:146:0x02b0, B:149:0x02b9, B:150:0x02be, B:152:0x02c2, B:154:0x02cf, B:156:0x02d3, B:158:0x02e0, B:159:0x02f7, B:131:0x0284, B:132:0x0289, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:160:0x02f8, B:161:0x030f, B:162:0x0310, B:163:0x031a, B:167:0x0331), top: B:229:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4 A[Catch: all -> 0x01c3, LOOP:2: B:79:0x01ab->B:83:0x01b4, LOOP_END, TryCatch #3 {all -> 0x01c3, blocks: (B:168:0x0342, B:170:0x0348, B:171:0x034b, B:175:0x0358, B:174:0x0351, B:164:0x031b, B:76:0x01a2, B:78:0x01a6, B:81:0x01ae, B:83:0x01b4, B:86:0x01c6, B:88:0x01d6, B:90:0x01e4, B:92:0x01f5, B:94:0x01fd, B:100:0x0209, B:110:0x0228, B:101:0x020c, B:157:0x02dd, B:106:0x021d, B:107:0x0222, B:109:0x0226, B:111:0x0233, B:113:0x0237, B:115:0x0242, B:116:0x0259, B:117:0x025a, B:119:0x0264, B:125:0x0274, B:153:0x02c4, B:126:0x0277, B:139:0x029d, B:145:0x02ad, B:146:0x02b0, B:149:0x02b9, B:150:0x02be, B:152:0x02c2, B:154:0x02cf, B:156:0x02d3, B:158:0x02e0, B:159:0x02f7, B:131:0x0284, B:132:0x0289, B:134:0x028d, B:136:0x0291, B:138:0x0295, B:160:0x02f8, B:161:0x030f, B:162:0x0310, B:163:0x031a, B:167:0x0331), top: B:229:0x0342 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00aa -> B:23:0x00af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m149018b(java.lang.Appendable r28, int r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function1 r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instruction units count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.p391io.core.internal.UTF8Kt.m149018b(java.lang.Appendable, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final int m149019c(ByteBuffer encodeUTF8, CharSequence text, int i3, int i4, int i5, int i6) {
        Intrinsics.m151744j(encodeUTF8, "$this$encodeUTF8");
        Intrinsics.m151744j(text, "text");
        int iMin = Math.min(i4, i3 + Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        int iH = RangesKt.m151907h(i6, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        int i7 = i3;
        int i8 = i5;
        while (i8 < iH && i7 < iMin) {
            int i9 = i7 + 1;
            char cCharAt = text.charAt(i7);
            int i10 = cCharAt & 65535;
            if ((cCharAt & 65408) != 0) {
                return m149020d(encodeUTF8, text, i7, iMin, i3, i8, iH, i5);
            }
            encodeUTF8.put(i8, (byte) i10);
            i7 = i9;
            i8++;
        }
        return EncodeResult.m149009d(UShort.m150776b((short) (i7 - i3)), UShort.m150776b((short) (i8 - i5)));
    }

    /* JADX INFO: renamed from: d */
    private static final int m149020d(ByteBuffer byteBuffer, CharSequence charSequence, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iM149017a;
        int i9;
        int i10 = i7 - 3;
        int i11 = i3;
        int i12 = i6;
        while (i10 - i12 > 0 && i11 < i4) {
            int i13 = i11 + 1;
            char cCharAt = charSequence.charAt(i11);
            if (!Character.isHighSurrogate(cCharAt)) {
                i11 = i13;
                iM149017a = cCharAt;
            } else if (i13 == i4 || !Character.isLowSurrogate(charSequence.charAt(i13))) {
                i11 = i13;
                iM149017a = 63;
            } else {
                i11 += 2;
                iM149017a = m149017a(cCharAt, charSequence.charAt(i13));
            }
            if (iM149017a >= 0 && iM149017a < 128) {
                byteBuffer.put(i12, (byte) iM149017a);
                i9 = 1;
            } else if (128 <= iM149017a && iM149017a < 2048) {
                byteBuffer.put(i12, (byte) (((iM149017a >> 6) & 31) | PsExtractor.AUDIO_STREAM));
                byteBuffer.put(i12 + 1, (byte) (128 | (iM149017a & 63)));
                i9 = 2;
            } else if (2048 <= iM149017a && iM149017a < 65536) {
                byteBuffer.put(i12, (byte) (((iM149017a >> 12) & 15) | 224));
                byteBuffer.put(i12 + 1, (byte) ((63 & (iM149017a >> 6)) | 128));
                byteBuffer.put(i12 + 2, (byte) (128 | (iM149017a & 63)));
                i9 = 3;
            } else {
                if (65536 > iM149017a || iM149017a >= 1114112) {
                    m149027k(iM149017a);
                    throw new KotlinNothingValueException();
                }
                byteBuffer.put(i12, (byte) (((iM149017a >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                byteBuffer.put(i12 + 1, (byte) (((iM149017a >> 12) & 63) | 128));
                byteBuffer.put(i12 + 2, (byte) ((63 & (iM149017a >> 6)) | 128));
                byteBuffer.put(i12 + 3, (byte) (128 | (iM149017a & 63)));
                i9 = 4;
            }
            i12 += i9;
        }
        return i12 == i10 ? m149021e(byteBuffer, charSequence, i11, i4, i5, i12, i7, i8) : EncodeResult.m149009d(UShort.m150776b((short) (i11 - i5)), UShort.m150776b((short) (i12 - i8)));
    }

    /* JADX INFO: renamed from: e */
    private static final int m149021e(ByteBuffer byteBuffer, CharSequence charSequence, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iM149017a;
        int i9;
        int i10;
        int i11 = i3;
        int i12 = i6;
        while (true) {
            int i13 = i7 - i12;
            if (i13 <= 0 || i11 >= i4) {
                break;
            }
            int i14 = i11 + 1;
            char cCharAt = charSequence.charAt(i11);
            if (!Character.isHighSurrogate(cCharAt)) {
                i11 = i14;
                iM149017a = cCharAt;
            } else if (i14 == i4 || !Character.isLowSurrogate(charSequence.charAt(i14))) {
                i11 = i14;
                iM149017a = 63;
            } else {
                i11 += 2;
                iM149017a = m149017a(cCharAt, charSequence.charAt(i14));
            }
            if (1 <= iM149017a && iM149017a < 128) {
                i9 = 1;
            } else if (128 <= iM149017a && iM149017a < 2048) {
                i9 = 2;
            } else if (2048 <= iM149017a && iM149017a < 65536) {
                i9 = 3;
            } else {
                if (65536 > iM149017a || iM149017a >= 1114112) {
                    m149027k(iM149017a);
                    throw new KotlinNothingValueException();
                }
                i9 = 4;
            }
            if (i9 > i13) {
                i11--;
                break;
            }
            if (iM149017a >= 0 && iM149017a < 128) {
                byteBuffer.put(i12, (byte) iM149017a);
                i10 = 1;
            } else if (128 <= iM149017a && iM149017a < 2048) {
                byteBuffer.put(i12, (byte) (((iM149017a >> 6) & 31) | PsExtractor.AUDIO_STREAM));
                byteBuffer.put(i12 + 1, (byte) ((iM149017a & 63) | 128));
                i10 = 2;
            } else if (2048 <= iM149017a && iM149017a < 65536) {
                byteBuffer.put(i12, (byte) (((iM149017a >> 12) & 15) | 224));
                byteBuffer.put(i12 + 1, (byte) (((iM149017a >> 6) & 63) | 128));
                byteBuffer.put(i12 + 2, (byte) ((iM149017a & 63) | 128));
                i10 = 3;
            } else {
                if (65536 > iM149017a || iM149017a >= 1114112) {
                    m149027k(iM149017a);
                    throw new KotlinNothingValueException();
                }
                byteBuffer.put(i12, (byte) (((iM149017a >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                byteBuffer.put(i12 + 1, (byte) (((iM149017a >> 12) & 63) | 128));
                byteBuffer.put(i12 + 2, (byte) (((iM149017a >> 6) & 63) | 128));
                byteBuffer.put(i12 + 3, (byte) ((iM149017a & 63) | 128));
                i10 = 4;
            }
            i12 += i10;
        }
        return EncodeResult.m149009d(UShort.m150776b((short) (i11 - i5)), UShort.m150776b((short) (i12 - i8)));
    }

    /* JADX INFO: renamed from: f */
    public static final int m149022f(int i3) {
        return (i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m149023g(int i3) {
        return (i3 >>> 16) == 0;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m149024h(int i3) {
        return i3 <= 1114111;
    }

    /* JADX INFO: renamed from: i */
    public static final int m149025i(int i3) {
        return (i3 & 1023) + Utf8.LOG_SURROGATE_HEADER;
    }

    /* JADX INFO: renamed from: j */
    public static final Void m149026j(int i3) throws MalformedUTF8InputException {
        throw new MalformedUTF8InputException("Expected " + i3 + " more character bytes");
    }

    /* JADX INFO: renamed from: k */
    public static final Void m149027k(int i3) {
        throw new IllegalArgumentException("Malformed code-point " + i3 + " found");
    }

    /* JADX INFO: renamed from: l */
    private static final Void m149028l(int i3) throws EOFException {
        throw new EOFException("Premature end of stream: expected " + i3 + " bytes to decode UTF-8 char");
    }
}

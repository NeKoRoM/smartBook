package io.ktor.utils.p391io.core;

import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.p391io.charsets.CharsetJVMKt;
import io.ktor.utils.p391io.charsets.EncodingKt;
import io.ktor.utils.p391io.core.internal.CharArraySequence;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.EncodeResult;
import io.ktor.utils.p391io.core.internal.UTF8Kt;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\f\b\u0002\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0014\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00012\f\b\u0002\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001c\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u00012\f\b\u0002\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010\u001f\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u001e2\b\b\u0002\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u00012\f\b\u0002\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010\u0002\u001a\u00020\u001b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0002\u0010!\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "", C13832nb.f102296q, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/utils/io/core/ByteReadPacket;I)[B", "Lio/ktor/utils/io/core/Input;", "c", "(Lio/ktor/utils/io/core/Input;)[B", "min", AppLovinMediationProvider.MAX, "e", "(Lio/ktor/utils/io/core/Input;II)[B", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", C13832nb.f102271M, "", "g", "(Lio/ktor/utils/io/core/Input;Ljava/nio/charset/Charset;I)Ljava/lang/String;", "bytesCount", "i", "(Lio/ktor/utils/io/core/Input;ILjava/nio/charset/Charset;)Ljava/lang/String;", "Lio/ktor/utils/io/core/Output;", "", "text", "fromIndex", "toIndex", "", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;IILjava/nio/charset/Charset;)V", "", "l", "(Lio/ktor/utils/io/core/Output;[CIILjava/nio/charset/Charset;)V", "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;II)V", "size", "", "a", "(I)Ljava/lang/Void;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StringsKt {
    /* JADX INFO: renamed from: a */
    public static final Void m148962a(int i3) throws EOFException {
        throw new EOFException("Premature end of stream: expected " + i3 + " bytes");
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m148963b(ByteReadPacket byteReadPacket, int i3) {
        Intrinsics.m151744j(byteReadPacket, "<this>");
        if (i3 == 0) {
            return UnsafeKt.f170168a;
        }
        byte[] bArr = new byte[i3];
        InputArraysKt.m148900e(byteReadPacket, bArr, 0, i3);
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m148964c(Input input) {
        Intrinsics.m151744j(input, "<this>");
        return m148967f(input, 0, 0, 3, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ byte[] m148965d(ByteReadPacket byteReadPacket, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            long jM148879Y = byteReadPacket.m148879Y();
            if (jM148879Y > 2147483647L) {
                throw new IllegalArgumentException("Unable to convert to a ByteArray: packet is too big");
            }
            i3 = (int) jM148879Y;
        }
        return m148963b(byteReadPacket, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final byte[] m148966e(Input input, int i3, int i4) throws EOFException {
        int iM148896a;
        Intrinsics.m151744j(input, "<this>");
        if (i3 == i4 && i3 == 0) {
            return UnsafeKt.f170168a;
        }
        int i5 = 0;
        if (i3 == i4) {
            byte[] bArr = new byte[i3];
            InputArraysKt.m148900e(input, bArr, 0, i3);
            return bArr;
        }
        byte[] bArrCopyOf = new byte[(int) RangesKt.m151904e(RangesKt.m151908i(i4, EncodingKt.m148743i(input)), i3)];
        while (i5 < i4 && (iM148896a = InputArraysKt.m148896a(input, bArrCopyOf, i5, Math.min(i4, bArrCopyOf.length) - i5)) > 0) {
            i5 += iM148896a;
            if (bArrCopyOf.length == i5) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5 * 2);
                Intrinsics.m151743i(bArrCopyOf, "copyOf(this, newSize)");
            }
        }
        if (i5 >= i3) {
            if (i5 == bArrCopyOf.length) {
                return bArrCopyOf;
            }
            byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i5);
            Intrinsics.m151743i(bArrCopyOf2, "copyOf(this, newSize)");
            return bArrCopyOf2;
        }
        throw new EOFException("Not enough bytes available to read " + i3 + " bytes: " + (i3 - i5) + " more required");
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ byte[] m148967f(Input input, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return m148966e(input, i3, i4);
    }

    /* JADX INFO: renamed from: g */
    public static final String m148968g(Input input, Charset charset, int i3) {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.m151743i(charsetDecoderNewDecoder, "charset.newDecoder()");
        return EncodingKt.m148735a(charsetDecoderNewDecoder, input, i3);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ String m148969h(Input input, Charset charset, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i4 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return m148968g(input, charset, i3);
    }

    /* JADX INFO: renamed from: i */
    public static final String m148970i(Input input, int i3, Charset charset) {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(charset, "charset");
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.m151743i(charsetDecoderNewDecoder, "charset.newDecoder()");
        return CharsetJVMKt.m148726b(charsetDecoderNewDecoder, input, i3);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m148971j(Input input, int i3, Charset charset, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        return m148970i(input, i3, charset);
    }

    /* JADX INFO: renamed from: k */
    public static final void m148972k(Output output, CharSequence text, int i3, int i4, Charset charset) {
        Intrinsics.m151744j(output, "<this>");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(charset, "charset");
        if (charset == Charsets.UTF_8) {
            m148975n(output, text, i3, i4);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
        EncodingKt.m148742h(charsetEncoderNewEncoder, output, text, i3, i4);
    }

    /* JADX INFO: renamed from: l */
    public static final void m148973l(Output output, char[] text, int i3, int i4, Charset charset) {
        Intrinsics.m151744j(output, "<this>");
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(charset, "charset");
        if (charset == Charsets.UTF_8) {
            m148975n(output, new CharArraySequence(text, 0, text.length), i3, i4);
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
        EncodingKt.m148738d(charsetEncoderNewEncoder, text, i3, i4, output);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m148974m(Output output, CharSequence charSequence, int i3, int i4, Charset charset, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = charSequence.length();
        }
        if ((i5 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        m148972k(output, charSequence, i3, i4, charset);
    }

    /* JADX INFO: renamed from: n */
    private static final void m148975n(Output output, CharSequence charSequence, int i3, int i4) {
        int i5;
        ChunkBuffer chunkBufferM149032d = UnsafeKt.m149032d(output, 1, null);
        while (true) {
            try {
                int iM149019c = UTF8Kt.m149019c(chunkBufferM149032d.getMemory(), charSequence, i3, i4, chunkBufferM149032d.getWritePosition(), chunkBufferM149032d.getLimit());
                int iM149006a = EncodeResult.m149006a(iM149019c) & 65535;
                i3 += iM149006a;
                chunkBufferM149032d.m148755a(EncodeResult.m149007b(iM149019c) & 65535);
                if (iM149006a != 0 || i3 >= i4) {
                    i5 = i3 < i4 ? 1 : 0;
                } else {
                    i5 = 8;
                }
                if (i5 <= 0) {
                    output.m148927b();
                    return;
                }
                chunkBufferM149032d = UnsafeKt.m149032d(output, i5, chunkBufferM149032d);
            } catch (Throwable th) {
                output.m148927b();
                throw th;
            }
        }
    }
}

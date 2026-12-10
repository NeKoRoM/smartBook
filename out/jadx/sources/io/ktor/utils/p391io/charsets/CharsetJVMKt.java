package io.ktor.utils.p391io.charsets;

import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.Buffer;
import io.ktor.utils.p391io.core.Input;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.MalformedInputException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\b\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\u001a7\u0010\r\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u00020\u000f*\u00060\u0000j\u0002`\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0018\u001a\u00020\u0004*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0003\u001a\u00020\u00142\n\u0010\f\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001c\u001a\u00020\u001b*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\u00020\u001b*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001d\u001a'\u0010\u001f\u001a\u00020\u001b*\u00060\u0012j\u0002`\u00132\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\"\u001c\u0010'\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&\"\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010)\"\u0019\u0010/\u001a\u00020\u001b*\u00060+j\u0002`,8F¢\u0006\u0006\u001a\u0004\b-\u0010.*\n\u00100\"\u00020+2\u00020+*\n\u00101\"\u00020\u00122\u00020\u0012*\n\u00102\"\u00020\u00002\u00020\u0000*\n\u00104\"\u0002032\u000203¨\u00065"}, m150671d2 = {"Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/CharsetEncoder;", "", "input", "", "fromIndex", "toIndex", "", "g", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)[B", "h", "Lio/ktor/utils/io/core/Buffer;", "dst", "f", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;IILio/ktor/utils/io/core/Buffer;)I", "", "e", "(Ljava/nio/charset/CharsetEncoder;Lio/ktor/utils/io/core/Buffer;)Z", "Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/CharsetDecoder;", "Lio/ktor/utils/io/core/Input;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", AppLovinMediationProvider.MAX, "a", "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;Ljava/lang/Appendable;I)I", "inputLength", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/charset/CharsetDecoder;Lio/ktor/utils/io/core/Input;I)Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/nio/charset/CoderResult;", "", "j", "(Ljava/nio/charset/CoderResult;)V", "Ljava/nio/CharBuffer;", "kotlin.jvm.PlatformType", "Ljava/nio/CharBuffer;", "EmptyCharBuffer", "Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;", "EmptyByteBuffer", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "i", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "name", "Charset", "CharsetDecoder", "CharsetEncoder", "Lkotlin/text/Charsets;", "Charsets", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CharsetJVMKt {

    /* JADX INFO: renamed from: a */
    private static final CharBuffer f170095a = CharBuffer.allocate(0);

    /* JADX INFO: renamed from: b */
    private static final ByteBuffer f170096b;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        Intrinsics.m151741g(byteBufferAllocate);
        f170096b = byteBufferAllocate;
    }

    /* JADX INFO: renamed from: a */
    public static final int m148725a(CharsetDecoder charsetDecoder, Input input, Appendable dst, int i3) {
        CoderResult cr;
        ChunkBuffer chunkBufferM149031c;
        Intrinsics.m151744j(charsetDecoder, "<this>");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(dst, "dst");
        CharBuffer charBufferAllocate = CharBuffer.allocate(Segment.SIZE);
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 1);
        int iRemaining = 0;
        if (chunkBufferM149030b != null) {
            int i4 = 1;
            int iRemaining2 = 0;
            int i5 = 1;
            while (true) {
                try {
                    int writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                    if (writePosition >= i4) {
                        int i6 = i3 - iRemaining2;
                        if (i6 == 0) {
                            i4 = 0;
                        } else {
                            try {
                                ByteBuffer memory = chunkBufferM149030b.getMemory();
                                int readPosition = chunkBufferM149030b.getReadPosition();
                                int writePosition2 = chunkBufferM149030b.getWritePosition() - readPosition;
                                ByteBuffer byteBufferM148716h = Memory.m148716h(memory, readPosition, writePosition2);
                                charBufferAllocate.clear();
                                if (i6 < 8192) {
                                    charBufferAllocate.limit(i6);
                                }
                                CoderResult rc = charsetDecoder.decode(byteBufferM148716h, charBufferAllocate, false);
                                charBufferAllocate.flip();
                                iRemaining2 += charBufferAllocate.remaining();
                                dst.append(charBufferAllocate);
                                if (rc.isMalformed() || rc.isUnmappable()) {
                                    Intrinsics.m151743i(rc, "rc");
                                    m148734j(rc);
                                }
                                i5 = (rc.isUnderflow() && byteBufferM148716h.hasRemaining()) ? i5 + 1 : 1;
                                if (byteBufferM148716h.limit() != writePosition2) {
                                    throw new IllegalStateException("Buffer's limit change is not allowed");
                                }
                                chunkBufferM149030b.m148757c(byteBufferM148716h.position());
                                i4 = i5;
                            } catch (Throwable th) {
                                chunkBufferM149030b.getWritePosition();
                                chunkBufferM149030b.getReadPosition();
                                throw th;
                            }
                        }
                        writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferM149031c = UnsafeKt.m149031c(input, chunkBufferM149030b);
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = false;
                            if (z2) {
                                UnsafeKt.m149029a(input, chunkBufferM149030b);
                            }
                            throw th;
                        }
                    } else if (writePosition < i4 || chunkBufferM149030b.getCapacity() - chunkBufferM149030b.getLimit() < 8) {
                        UnsafeKt.m149029a(input, chunkBufferM149030b);
                        chunkBufferM149031c = UnsafeKt.m149030b(input, i4);
                    } else {
                        chunkBufferM149031c = chunkBufferM149030b;
                    }
                    if (chunkBufferM149031c == null) {
                        break;
                    }
                    chunkBufferM149030b = chunkBufferM149031c;
                    if (i4 <= 0) {
                        iRemaining = 1;
                        break;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (iRemaining != 0) {
                UnsafeKt.m149029a(input, chunkBufferM149030b);
            }
            iRemaining = iRemaining2;
        }
        do {
            charBufferAllocate.clear();
            int i7 = i3 - iRemaining;
            if (i7 == 0) {
                break;
            }
            if (i7 < 8192) {
                charBufferAllocate.limit(i7);
            }
            cr = charsetDecoder.decode(f170096b, charBufferAllocate, true);
            charBufferAllocate.flip();
            iRemaining += charBufferAllocate.remaining();
            dst.append(charBufferAllocate);
            if (cr.isUnmappable() || cr.isMalformed()) {
                Intrinsics.m151743i(cr, "cr");
                m148734j(cr);
            }
        } while (cr.isOverflow());
        return iRemaining;
    }

    /* JADX INFO: renamed from: b */
    public static final String m148726b(CharsetDecoder charsetDecoder, Input input, int i3) throws EOFException {
        Intrinsics.m151744j(charsetDecoder, "<this>");
        Intrinsics.m151744j(input, "input");
        if (i3 == 0) {
            return "";
        }
        if (input.getHeadEndExclusive() - input.getHeadPosition() < i3) {
            return m148728d(charsetDecoder, input, i3);
        }
        if (!input.getHeadMemory().hasArray()) {
            return m148727c(charsetDecoder, input, i3);
        }
        ByteBuffer headMemory = input.getHeadMemory();
        byte[] bArrArray = headMemory.array();
        Intrinsics.m151743i(bArrArray, "bb.array()");
        int iArrayOffset = headMemory.arrayOffset() + headMemory.position() + input.m148894x().getReadPosition();
        Charset charset = charsetDecoder.charset();
        Intrinsics.m151743i(charset, "charset()");
        String str = new String(bArrArray, iArrayOffset, i3, charset);
        input.m148887l(i3);
        return str;
    }

    /* JADX INFO: renamed from: c */
    private static final String m148727c(CharsetDecoder charsetDecoder, Input input, int i3) throws CharacterCodingException, EOFException {
        CharBuffer charBufferAllocate = CharBuffer.allocate(i3);
        ByteBuffer byteBufferM148716h = Memory.m148716h(input.getHeadMemory(), input.m148894x().getReadPosition(), i3);
        CoderResult rc = charsetDecoder.decode(byteBufferM148716h, charBufferAllocate, true);
        if (rc.isMalformed() || rc.isUnmappable()) {
            Intrinsics.m151743i(rc, "rc");
            m148734j(rc);
        }
        charBufferAllocate.flip();
        input.m148887l(byteBufferM148716h.position());
        String string = charBufferAllocate.toString();
        Intrinsics.m151743i(string, "cb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: d */
    private static final String m148728d(CharsetDecoder charsetDecoder, Input input, int i3) throws Throwable {
        int iPosition;
        ChunkBuffer chunkBufferM149031c;
        CharBuffer charBufferAllocate = CharBuffer.allocate(i3);
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 1);
        boolean z3 = false;
        if (chunkBufferM149030b == null) {
            iPosition = i3;
        } else {
            iPosition = i3;
            int i4 = 1;
            boolean z4 = false;
            int i5 = 1;
            while (true) {
                try {
                    int writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                    if (writePosition >= i4) {
                        try {
                            if (charBufferAllocate.hasRemaining() && iPosition != 0) {
                                ByteBuffer memory = chunkBufferM149030b.getMemory();
                                int readPosition = chunkBufferM149030b.getReadPosition();
                                int writePosition2 = chunkBufferM149030b.getWritePosition() - readPosition;
                                ByteBuffer byteBufferM148716h = Memory.m148716h(memory, readPosition, writePosition2);
                                int iLimit = byteBufferM148716h.limit();
                                int iPosition2 = byteBufferM148716h.position();
                                boolean z5 = iLimit - iPosition2 >= iPosition;
                                if (z5) {
                                    byteBufferM148716h.limit(iPosition2 + iPosition);
                                }
                                CoderResult rc = charsetDecoder.decode(byteBufferM148716h, charBufferAllocate, z5);
                                if (rc.isMalformed() || rc.isUnmappable()) {
                                    Intrinsics.m151743i(rc, "rc");
                                    m148734j(rc);
                                }
                                i5 = (rc.isUnderflow() && byteBufferM148716h.hasRemaining()) ? i5 + 1 : 1;
                                byteBufferM148716h.limit(iLimit);
                                iPosition -= byteBufferM148716h.position() - iPosition2;
                                if (byteBufferM148716h.limit() != writePosition2) {
                                    throw new IllegalStateException("Buffer's limit change is not allowed");
                                }
                                chunkBufferM149030b.m148757c(byteBufferM148716h.position());
                                i4 = i5;
                                z4 = z5;
                                th = th;
                                if (z2) {
                                    UnsafeKt.m149029a(input, chunkBufferM149030b);
                                }
                                throw th;
                            }
                            i4 = 0;
                            writePosition = chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition();
                        } catch (Throwable th) {
                            chunkBufferM149030b.getWritePosition();
                            chunkBufferM149030b.getReadPosition();
                            throw th;
                        }
                    }
                    if (writePosition == 0) {
                        try {
                            chunkBufferM149031c = UnsafeKt.m149031c(input, chunkBufferM149030b);
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = false;
                        }
                    } else if (writePosition < i4 || chunkBufferM149030b.getCapacity() - chunkBufferM149030b.getLimit() < 8) {
                        UnsafeKt.m149029a(input, chunkBufferM149030b);
                        chunkBufferM149031c = UnsafeKt.m149030b(input, i4);
                    } else {
                        chunkBufferM149031c = chunkBufferM149030b;
                    }
                    if (chunkBufferM149031c == null) {
                        break;
                    }
                    chunkBufferM149030b = chunkBufferM149031c;
                    if (i4 <= 0) {
                        z3 = true;
                        break;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (z3) {
                UnsafeKt.m149029a(input, chunkBufferM149030b);
            }
            z3 = z4;
        }
        if (charBufferAllocate.hasRemaining() && !z3) {
            CoderResult rc2 = charsetDecoder.decode(f170096b, charBufferAllocate, true);
            if (rc2.isMalformed() || rc2.isUnmappable()) {
                Intrinsics.m151743i(rc2, "rc");
                m148734j(rc2);
            }
        }
        if (iPosition <= 0) {
            if (iPosition < 0) {
                throw new AssertionError("remainingInputBytes < 0");
            }
            charBufferAllocate.flip();
            String string = charBufferAllocate.toString();
            Intrinsics.m151743i(string, "cb.toString()");
            return string;
        }
        throw new EOFException("Not enough bytes available: had only " + (i3 - iPosition) + " instead of " + i3);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m148729e(CharsetEncoder charsetEncoder, Buffer dst) throws CharacterCodingException {
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(dst, "dst");
        ByteBuffer memory = dst.getMemory();
        int writePosition = dst.getWritePosition();
        int limit = dst.getLimit() - writePosition;
        ByteBuffer byteBufferM148716h = Memory.m148716h(memory, writePosition, limit);
        CoderResult result = charsetEncoder.encode(f170095a, byteBufferM148716h, true);
        if (result.isMalformed() || result.isUnmappable()) {
            Intrinsics.m151743i(result, "result");
            m148734j(result);
        }
        boolean zIsUnderflow = result.isUnderflow();
        if (byteBufferM148716h.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed");
        }
        dst.m148755a(byteBufferM148716h.position());
        return zIsUnderflow;
    }

    /* JADX INFO: renamed from: f */
    public static final int m148730f(CharsetEncoder charsetEncoder, CharSequence input, int i3, int i4, Buffer dst) throws CharacterCodingException {
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(dst, "dst");
        CharBuffer charBufferWrap = CharBuffer.wrap(input, i3, i4);
        int iRemaining = charBufferWrap.remaining();
        ByteBuffer memory = dst.getMemory();
        int writePosition = dst.getWritePosition();
        int limit = dst.getLimit() - writePosition;
        ByteBuffer byteBufferM148716h = Memory.m148716h(memory, writePosition, limit);
        CoderResult result = charsetEncoder.encode(charBufferWrap, byteBufferM148716h, false);
        if (result.isMalformed() || result.isUnmappable()) {
            Intrinsics.m151743i(result, "result");
            m148734j(result);
        }
        if (byteBufferM148716h.limit() != limit) {
            throw new IllegalStateException("Buffer's limit change is not allowed");
        }
        dst.m148755a(byteBufferM148716h.position());
        return iRemaining - charBufferWrap.remaining();
    }

    /* JADX INFO: renamed from: g */
    public static final byte[] m148731g(CharsetEncoder charsetEncoder, CharSequence input, int i3, int i4) {
        Intrinsics.m151744j(charsetEncoder, "<this>");
        Intrinsics.m151744j(input, "input");
        if (!(input instanceof String)) {
            return m148732h(charsetEncoder, input, i3, i4);
        }
        if (i3 == 0 && i4 == input.length()) {
            byte[] bytes = ((String) input).getBytes(charsetEncoder.charset());
            Intrinsics.m151743i(bytes, "input as java.lang.String).getBytes(charset())");
            return bytes;
        }
        String strSubstring = ((String) input).substring(i3, i4);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
        byte[] bytes2 = strSubstring.getBytes(charsetEncoder.charset());
        Intrinsics.m151743i(bytes2, "input.substring(fromInde…ring).getBytes(charset())");
        return bytes2;
    }

    /* JADX INFO: renamed from: h */
    private static final byte[] m148732h(CharsetEncoder charsetEncoder, CharSequence charSequence, int i3, int i4) throws CharacterCodingException {
        ByteBuffer byteBufferEncode = charsetEncoder.encode(CharBuffer.wrap(charSequence, i3, i4));
        byte[] bArr = null;
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            byte[] bArrArray = byteBufferEncode.array();
            if (bArrArray.length == byteBufferEncode.remaining()) {
                bArr = bArrArray;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: i */
    public static final String m148733i(Charset charset) {
        Intrinsics.m151744j(charset, "<this>");
        String strName = charset.name();
        Intrinsics.m151743i(strName, "name()");
        return strName;
    }

    /* JADX INFO: renamed from: j */
    private static final void m148734j(CoderResult coderResult) throws CharacterCodingException {
        try {
            coderResult.throwException();
        } catch (MalformedInputException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "Failed to decode bytes";
            }
            throw new MalformedInputException(message);
        }
    }
}

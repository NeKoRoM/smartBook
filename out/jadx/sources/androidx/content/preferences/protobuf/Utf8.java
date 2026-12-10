package androidx.content.preferences.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
final class Utf8 {

    /* JADX INFO: renamed from: a */
    private static final Processor f37127a;

    /* JADX INFO: loaded from: classes4.dex */
    private static class DecodeUtil {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static void m30224h(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (m30229m(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || m30229m(b5) || m30229m(b6)) {
                throw InvalidProtocolBufferException.m29764c();
            }
            int iM30234r = ((b3 & 7) << 18) | (m30234r(b4) << 12) | (m30234r(b5) << 6) | m30234r(b6);
            cArr[i3] = m30228l(iM30234r);
            cArr[i3 + 1] = m30233q(iM30234r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static void m30225i(byte b3, char[] cArr, int i3) {
            cArr[i3] = (char) b3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static void m30226j(byte b3, byte b4, byte b5, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (m30229m(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || m30229m(b5)))) {
                throw InvalidProtocolBufferException.m29764c();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | (m30234r(b4) << 6) | m30234r(b5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static void m30227k(byte b3, byte b4, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (b3 < -62 || m30229m(b4)) {
                throw InvalidProtocolBufferException.m29764c();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | m30234r(b4));
        }

        /* JADX INFO: renamed from: l */
        private static char m30228l(int i3) {
            return (char) ((i3 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: m */
        private static boolean m30229m(byte b3) {
            return b3 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static boolean m30230n(byte b3) {
            return b3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static boolean m30231o(byte b3) {
            return b3 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static boolean m30232p(byte b3) {
            return b3 < -32;
        }

        /* JADX INFO: renamed from: q */
        private static char m30233q(int i3) {
            return (char) ((i3 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: r */
        private static int m30234r(byte b3) {
            return b3 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class Processor {
        Processor() {
        }

        /* JADX INFO: renamed from: m */
        private static int m30235m(ByteBuffer byteBuffer, int i3, int i4) {
            int iM30206m = i3 + Utf8.m30206m(byteBuffer, i3, i4);
            while (iM30206m < i4) {
                int i5 = iM30206m + 1;
                byte b3 = byteBuffer.get(iM30206m);
                if (b3 >= 0) {
                    iM30206m = i5;
                } else if (b3 < -32) {
                    if (i5 >= i4) {
                        return b3;
                    }
                    if (b3 < -62 || byteBuffer.get(i5) > -65) {
                        return -1;
                    }
                    iM30206m += 2;
                } else {
                    if (b3 >= -16) {
                        if (i5 >= i4 - 2) {
                            return Utf8.m30210q(byteBuffer, b3, i5, i4 - i5);
                        }
                        int i6 = iM30206m + 2;
                        byte b4 = byteBuffer.get(i5);
                        if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                            int i7 = iM30206m + 3;
                            if (byteBuffer.get(i6) <= -65) {
                                iM30206m += 4;
                                if (byteBuffer.get(i7) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i5 >= i4 - 1) {
                        return Utf8.m30210q(byteBuffer, b3, i5, i4 - i5);
                    }
                    int i8 = iM30206m + 2;
                    byte b5 = byteBuffer.get(i5);
                    if (b5 > -65 || ((b3 == -32 && b5 < -96) || ((b3 == -19 && b5 >= -96) || byteBuffer.get(i8) > -65))) {
                        return -1;
                    }
                    iM30206m += 3;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        final String m30236a(ByteBuffer byteBuffer, int i3, int i4) {
            if (byteBuffer.hasArray()) {
                return mo30237b(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i4);
            }
            return byteBuffer.isDirect() ? mo30239d(byteBuffer, i3, i4) : m30238c(byteBuffer, i3, i4);
        }

        /* JADX INFO: renamed from: b */
        abstract String mo30237b(byte[] bArr, int i3, int i4);

        /* JADX INFO: renamed from: c */
        final String m30238c(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = byteBuffer.get(i3);
                if (!DecodeUtil.m30230n(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.m30225i(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = byteBuffer.get(i3);
                if (DecodeUtil.m30230n(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.m30225i(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = byteBuffer.get(i8);
                        if (!DecodeUtil.m30230n(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.m30225i(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.m30232p(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    i3 += 2;
                    DecodeUtil.m30227k(b4, byteBuffer.get(i8), cArr, i7);
                    i7++;
                } else if (DecodeUtil.m30231o(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.m30226j(b4, byteBuffer.get(i8), byteBuffer.get(i10), cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    byte b6 = byteBuffer.get(i8);
                    int i11 = i3 + 3;
                    byte b7 = byteBuffer.get(i3 + 2);
                    i3 += 4;
                    DecodeUtil.m30224h(b4, b6, b7, byteBuffer.get(i11), cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        /* JADX INFO: renamed from: d */
        abstract String mo30239d(ByteBuffer byteBuffer, int i3, int i4);

        /* JADX INFO: renamed from: e */
        abstract int mo30240e(CharSequence charSequence, byte[] bArr, int i3, int i4);

        /* JADX INFO: renamed from: f */
        final void m30241f(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(Utf8.m30202i(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                mo30243h(charSequence, byteBuffer);
            } else {
                m30242g(charSequence, byteBuffer);
            }
        }

        /* JADX INFO: renamed from: g */
        final void m30242g(CharSequence charSequence, ByteBuffer byteBuffer) {
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i3 = 0;
            while (i3 < length) {
                try {
                    char cCharAt = charSequence.charAt(i3);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i3, (byte) cCharAt);
                    i3++;
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (i3 == length) {
                byteBuffer.position(iPosition + i3);
                return;
            }
            iPosition += i3;
            while (i3 < length) {
                char cCharAt2 = charSequence.charAt(i3);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i4 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | PsExtractor.AUDIO_STREAM));
                        byteBuffer.put(i4, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i4;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i4;
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i5 = i3 + 1;
                        if (i5 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i5);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i6 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                        int i7 = iPosition + 2;
                                        try {
                                            byteBuffer.put(i6, (byte) (((codePoint >>> 12) & 63) | 128));
                                            iPosition += 3;
                                            byteBuffer.put(i7, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                            i3 = i5;
                                        } catch (IndexOutOfBoundsException unused3) {
                                            i3 = i5;
                                            iPosition = i7;
                                        }
                                    } catch (IndexOutOfBoundsException unused4) {
                                        iPosition = i6;
                                        i3 = i5;
                                    }
                                } else {
                                    i3 = i5;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                            i3 = i5;
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i3) + " at index " + (byteBuffer.position() + Math.max(i3, (iPosition - byteBuffer.position()) + 1)));
                        }
                        throw new UnpairedSurrogateException(i3, length);
                    }
                    int i8 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    byteBuffer.put(i8, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i3++;
                iPosition++;
            }
            byteBuffer.position(iPosition);
        }

        /* JADX INFO: renamed from: h */
        abstract void mo30243h(CharSequence charSequence, ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: i */
        final boolean m30244i(ByteBuffer byteBuffer, int i3, int i4) {
            return m30246k(0, byteBuffer, i3, i4) == 0;
        }

        /* JADX INFO: renamed from: j */
        final boolean m30245j(byte[] bArr, int i3, int i4) {
            return mo30247l(0, bArr, i3, i4) == 0;
        }

        /* JADX INFO: renamed from: k */
        final int m30246k(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? mo30249o(i3, byteBuffer, i4, i5) : m30248n(i3, byteBuffer, i4, i5);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return mo30247l(i3, byteBuffer.array(), i4 + iArrayOffset, iArrayOffset + i5);
        }

        /* JADX INFO: renamed from: l */
        abstract int mo30247l(int i3, byte[] bArr, int i4, int i5);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /* JADX INFO: renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        final int m30248n(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            byte b3;
            int i6;
            int i7;
            if (i3 != 0) {
                if (i4 >= i5) {
                    return i3;
                }
                byte b4 = (byte) i3;
                if (b4 < -32) {
                    if (b4 >= -62) {
                        i7 = i4 + 1;
                    }
                    return -1;
                }
                if (b4 < -16) {
                    byte b5 = (byte) (~(i3 >> 8));
                    if (b5 == 0) {
                        int i8 = i4 + 1;
                        byte b6 = byteBuffer.get(i4);
                        if (i8 >= i5) {
                            return Utf8.m30208o(b4, b6);
                        }
                        i4 = i8;
                        b5 = b6;
                    }
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        i7 = i4 + 1;
                    }
                    return -1;
                }
                byte b7 = (byte) (~(i3 >> 8));
                if (b7 == 0) {
                    i6 = i4 + 1;
                    b7 = byteBuffer.get(i4);
                    if (i6 >= i5) {
                        return Utf8.m30208o(b4, b7);
                    }
                    b3 = 0;
                } else {
                    b3 = (byte) (i3 >> 16);
                    i6 = i4;
                }
                if (b3 == 0) {
                    int i9 = i6 + 1;
                    byte b8 = byteBuffer.get(i6);
                    if (i9 >= i5) {
                        return Utf8.m30209p(b4, b7, b8);
                    }
                    b3 = b8;
                    i6 = i9;
                }
                if (b7 <= -65 && (((b4 << Ascii.f52483FS) + (b7 + 112)) >> 30) == 0 && b3 <= -65) {
                    i4 = i6 + 1;
                }
                return -1;
                i4 = i7;
            }
            return m30235m(byteBuffer, i4, i5);
        }

        /* JADX INFO: renamed from: o */
        abstract int mo30249o(int i3, ByteBuffer byteBuffer, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        /* JADX INFO: renamed from: p */
        private static int m30250p(byte[] bArr, int i3, int i4) {
            while (i3 < i4 && bArr[i3] >= 0) {
                i3++;
            }
            if (i3 >= i4) {
                return 0;
            }
            return m30251q(bArr, i3, i4);
        }

        /* JADX INFO: renamed from: q */
        private static int m30251q(byte[] bArr, int i3, int i4) {
            while (i3 < i4) {
                int i5 = i3 + 1;
                byte b3 = bArr[i3];
                if (b3 < 0) {
                    if (b3 < -32) {
                        if (i5 >= i4) {
                            return b3;
                        }
                        if (b3 >= -62) {
                            i3 += 2;
                            if (bArr[i5] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b3 >= -16) {
                        if (i5 >= i4 - 2) {
                            return Utf8.m30211r(bArr, i5, i4);
                        }
                        int i6 = i3 + 2;
                        byte b4 = bArr[i5];
                        if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                            int i7 = i3 + 3;
                            if (bArr[i6] <= -65) {
                                i3 += 4;
                                if (bArr[i7] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i5 >= i4 - 1) {
                        return Utf8.m30211r(bArr, i5, i4);
                    }
                    int i8 = i3 + 2;
                    byte b5 = bArr[i5];
                    if (b5 <= -65 && ((b3 != -32 || b5 >= -96) && (b3 != -19 || b5 < -96))) {
                        i3 += 3;
                        if (bArr[i8] > -65) {
                        }
                    }
                    return -1;
                }
                i3 = i5;
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: b */
        String mo30237b(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = bArr[i3];
                if (!DecodeUtil.m30230n(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.m30225i(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = bArr[i3];
                if (DecodeUtil.m30230n(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.m30225i(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = bArr[i8];
                        if (!DecodeUtil.m30230n(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.m30225i(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.m30232p(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    i3 += 2;
                    DecodeUtil.m30227k(b4, bArr[i8], cArr, i7);
                    i7++;
                } else if (DecodeUtil.m30231o(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.m30226j(b4, bArr[i8], bArr[i10], cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    byte b6 = bArr[i8];
                    int i11 = i3 + 3;
                    byte b7 = bArr[i3 + 2];
                    i3 += 4;
                    DecodeUtil.m30224h(b4, b6, b7, bArr[i11], cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: d */
        String mo30239d(ByteBuffer byteBuffer, int i3, int i4) {
            return m30238c(byteBuffer, i3, i4);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: e */
        int mo30240e(CharSequence charSequence, byte[] bArr, int i3, int i4) {
            int i5;
            int i6;
            char cCharAt;
            int length = charSequence.length();
            int i7 = i4 + i3;
            int i8 = 0;
            while (i8 < length && (i6 = i8 + i3) < i7 && (cCharAt = charSequence.charAt(i8)) < 128) {
                bArr[i6] = (byte) cCharAt;
                i8++;
            }
            if (i8 == length) {
                return i3 + length;
            }
            int i9 = i3 + i8;
            while (i8 < length) {
                char cCharAt2 = charSequence.charAt(i8);
                if (cCharAt2 < 128 && i9 < i7) {
                    bArr[i9] = (byte) cCharAt2;
                    i9++;
                } else if (cCharAt2 < 2048 && i9 <= i7 - 2) {
                    int i10 = i9 + 1;
                    bArr[i9] = (byte) ((cCharAt2 >>> 6) | 960);
                    i9 += 2;
                    bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i9 > i7 - 3) {
                        if (i9 > i7 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i5 = i8 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i5)))) {
                                throw new UnpairedSurrogateException(i8, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i9);
                        }
                        int i11 = i8 + 1;
                        if (i11 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i11);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i9] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i12 = i9 + 3;
                                bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i9 += 4;
                                bArr[i12] = (byte) ((codePoint & 63) | 128);
                                i8 = i11;
                            } else {
                                i8 = i11;
                            }
                        }
                        throw new UnpairedSurrogateException(i8 - 1, length);
                    }
                    bArr[i9] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i13 = i9 + 2;
                    bArr[i9 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i9 += 3;
                    bArr[i13] = (byte) ((cCharAt2 & '?') | 128);
                }
                i8++;
            }
            return i9;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: h */
        void mo30243h(CharSequence charSequence, ByteBuffer byteBuffer) {
            m30242g(charSequence, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo30247l(int i3, byte[] bArr, int i4, int i5) {
            byte b3;
            int i6;
            int i7;
            if (i3 != 0) {
                if (i4 >= i5) {
                    return i3;
                }
                byte b4 = (byte) i3;
                if (b4 < -32) {
                    if (b4 >= -62) {
                        i7 = i4 + 1;
                    }
                    return -1;
                }
                if (b4 < -16) {
                    byte b5 = (byte) (~(i3 >> 8));
                    if (b5 == 0) {
                        int i8 = i4 + 1;
                        byte b6 = bArr[i4];
                        if (i8 >= i5) {
                            return Utf8.m30208o(b4, b6);
                        }
                        i4 = i8;
                        b5 = b6;
                    }
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        i7 = i4 + 1;
                    }
                    return -1;
                }
                byte b7 = (byte) (~(i3 >> 8));
                if (b7 == 0) {
                    i6 = i4 + 1;
                    b7 = bArr[i4];
                    if (i6 >= i5) {
                        return Utf8.m30208o(b4, b7);
                    }
                    b3 = 0;
                } else {
                    b3 = (byte) (i3 >> 16);
                    i6 = i4;
                }
                if (b3 == 0) {
                    int i9 = i6 + 1;
                    byte b8 = bArr[i6];
                    if (i9 >= i5) {
                        return Utf8.m30209p(b4, b7, b8);
                    }
                    b3 = b8;
                    i6 = i9;
                }
                if (b7 <= -65 && (((b4 << Ascii.f52483FS) + (b7 + 112)) >> 30) == 0 && b3 <= -65) {
                    i4 = i6 + 1;
                }
                return -1;
                i4 = i7;
            }
            return m30250p(bArr, i4, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: o */
        int mo30249o(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            return m30248n(i3, byteBuffer, i4, i5);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i3, int i4) {
            super("Unpaired surrogate at index " + i3 + " of " + i4);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        /* JADX INFO: renamed from: p */
        static boolean m30252p() {
            return UnsafeUtil.m30128H() && UnsafeUtil.m30129I();
        }

        /* JADX INFO: renamed from: q */
        private static int m30253q(long j3, int i3) {
            int iM30255s = m30255s(j3, i3);
            long j4 = j3 + ((long) iM30255s);
            int i4 = i3 - iM30255s;
            while (true) {
                byte bM30166v = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    bM30166v = UnsafeUtil.m30166v(j4);
                    if (bM30166v < 0) {
                        j4 = j5;
                        break;
                    }
                    i4--;
                    j4 = j5;
                }
                if (i4 == 0) {
                    return 0;
                }
                int i5 = i4 - 1;
                if (bM30166v < -32) {
                    if (i5 == 0) {
                        return bM30166v;
                    }
                    i4 -= 2;
                    if (bM30166v >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.m30166v(j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (bM30166v >= -16) {
                    if (i5 < 3) {
                        return m30257u(j4, bM30166v, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte bM30166v2 = UnsafeUtil.m30166v(j4);
                    if (bM30166v2 <= -65 && (((bM30166v << Ascii.f52483FS) + (bM30166v2 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.m30166v(j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.m30166v(j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return m30257u(j4, bM30166v, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte bM30166v3 = UnsafeUtil.m30166v(j4);
                if (bM30166v3 <= -65 && ((bM30166v != -32 || bM30166v3 >= -96) && (bM30166v != -19 || bM30166v3 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.m30166v(j9) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: r */
        private static int m30254r(byte[] bArr, long j3, int i3) {
            int iM30256t = m30256t(bArr, j3, i3);
            int i4 = i3 - iM30256t;
            long j4 = j3 + ((long) iM30256t);
            while (true) {
                byte bM30167w = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    bM30167w = UnsafeUtil.m30167w(bArr, j4);
                    if (bM30167w < 0) {
                        j4 = j5;
                        break;
                    }
                    i4--;
                    j4 = j5;
                }
                if (i4 == 0) {
                    return 0;
                }
                int i5 = i4 - 1;
                if (bM30167w < -32) {
                    if (i5 == 0) {
                        return bM30167w;
                    }
                    i4 -= 2;
                    if (bM30167w >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.m30167w(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (bM30167w >= -16) {
                    if (i5 < 3) {
                        return m30258v(bArr, bM30167w, j4, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte bM30167w2 = UnsafeUtil.m30167w(bArr, j4);
                    if (bM30167w2 <= -65 && (((bM30167w << Ascii.f52483FS) + (bM30167w2 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.m30167w(bArr, j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.m30167w(bArr, j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return m30258v(bArr, bM30167w, j4, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte bM30167w3 = UnsafeUtil.m30167w(bArr, j4);
                if (bM30167w3 <= -65 && ((bM30167w != -32 || bM30167w3 >= -96) && (bM30167w != -19 || bM30167w3 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.m30167w(bArr, j9) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: s */
        private static int m30255s(long j3, int i3) {
            if (i3 < 16) {
                return 0;
            }
            int i4 = 8 - (((int) j3) & 7);
            int i5 = i4;
            while (i5 > 0) {
                long j4 = 1 + j3;
                if (UnsafeUtil.m30166v(j3) < 0) {
                    return i4 - i5;
                }
                i5--;
                j3 = j4;
            }
            int i6 = i3 - i4;
            while (i6 >= 8 && (UnsafeUtil.m30123C(j3) & (-9187201950435737472L)) == 0) {
                j3 += 8;
                i6 -= 8;
            }
            return i3 - i6;
        }

        /* JADX INFO: renamed from: t */
        private static int m30256t(byte[] bArr, long j3, int i3) {
            int i4 = 0;
            if (i3 < 16) {
                return 0;
            }
            while (i4 < i3) {
                long j4 = 1 + j3;
                if (UnsafeUtil.m30167w(bArr, j3) < 0) {
                    return i4;
                }
                i4++;
                j3 = j4;
            }
            return i3;
        }

        /* JADX INFO: renamed from: u */
        private static int m30257u(long j3, int i3, int i4) {
            if (i4 == 0) {
                return Utf8.m30207n(i3);
            }
            if (i4 == 1) {
                return Utf8.m30208o(i3, UnsafeUtil.m30166v(j3));
            }
            if (i4 == 2) {
                return Utf8.m30209p(i3, UnsafeUtil.m30166v(j3), UnsafeUtil.m30166v(j3 + 1));
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: v */
        private static int m30258v(byte[] bArr, int i3, long j3, int i4) {
            if (i4 == 0) {
                return Utf8.m30207n(i3);
            }
            if (i4 == 1) {
                return Utf8.m30208o(i3, UnsafeUtil.m30167w(bArr, j3));
            }
            if (i4 == 2) {
                return Utf8.m30209p(i3, UnsafeUtil.m30167w(bArr, j3), UnsafeUtil.m30167w(bArr, j3 + 1));
            }
            throw new AssertionError();
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: b */
        String mo30237b(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte bM30167w = UnsafeUtil.m30167w(bArr, i3);
                if (!DecodeUtil.m30230n(bM30167w)) {
                    break;
                }
                i3++;
                DecodeUtil.m30225i(bM30167w, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte bM30167w2 = UnsafeUtil.m30167w(bArr, i3);
                if (DecodeUtil.m30230n(bM30167w2)) {
                    int i9 = i7 + 1;
                    DecodeUtil.m30225i(bM30167w2, cArr, i7);
                    while (i8 < i5) {
                        byte bM30167w3 = UnsafeUtil.m30167w(bArr, i8);
                        if (!DecodeUtil.m30230n(bM30167w3)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.m30225i(bM30167w3, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.m30232p(bM30167w2)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    i3 += 2;
                    DecodeUtil.m30227k(bM30167w2, UnsafeUtil.m30167w(bArr, i8), cArr, i7);
                    i7++;
                } else if (DecodeUtil.m30231o(bM30167w2)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.m30226j(bM30167w2, UnsafeUtil.m30167w(bArr, i8), UnsafeUtil.m30167w(bArr, i10), cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    byte bM30167w4 = UnsafeUtil.m30167w(bArr, i8);
                    int i11 = i3 + 3;
                    byte bM30167w5 = UnsafeUtil.m30167w(bArr, i3 + 2);
                    i3 += 4;
                    DecodeUtil.m30224h(bM30167w2, bM30167w4, bM30167w5, UnsafeUtil.m30167w(bArr, i11), cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: d */
        String mo30239d(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            long jM30153i = UnsafeUtil.m30153i(byteBuffer) + ((long) i3);
            long j3 = ((long) i4) + jM30153i;
            char[] cArr = new char[i4];
            int i5 = 0;
            while (jM30153i < j3) {
                byte bM30166v = UnsafeUtil.m30166v(jM30153i);
                if (!DecodeUtil.m30230n(bM30166v)) {
                    break;
                }
                jM30153i++;
                DecodeUtil.m30225i(bM30166v, cArr, i5);
                i5++;
            }
            while (jM30153i < j3) {
                long j4 = jM30153i + 1;
                byte bM30166v2 = UnsafeUtil.m30166v(jM30153i);
                if (DecodeUtil.m30230n(bM30166v2)) {
                    int i6 = i5 + 1;
                    DecodeUtil.m30225i(bM30166v2, cArr, i5);
                    while (j4 < j3) {
                        byte bM30166v3 = UnsafeUtil.m30166v(j4);
                        if (!DecodeUtil.m30230n(bM30166v3)) {
                            break;
                        }
                        j4++;
                        DecodeUtil.m30225i(bM30166v3, cArr, i6);
                        i6++;
                    }
                    i5 = i6;
                    jM30153i = j4;
                } else if (DecodeUtil.m30232p(bM30166v2)) {
                    if (j4 >= j3) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    jM30153i += 2;
                    DecodeUtil.m30227k(bM30166v2, UnsafeUtil.m30166v(j4), cArr, i5);
                    i5++;
                } else if (DecodeUtil.m30231o(bM30166v2)) {
                    if (j4 >= j3 - 1) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    long j5 = 2 + jM30153i;
                    jM30153i += 3;
                    DecodeUtil.m30226j(bM30166v2, UnsafeUtil.m30166v(j4), UnsafeUtil.m30166v(j5), cArr, i5);
                    i5++;
                } else {
                    if (j4 >= j3 - 2) {
                        throw InvalidProtocolBufferException.m29764c();
                    }
                    byte bM30166v4 = UnsafeUtil.m30166v(j4);
                    long j6 = jM30153i + 3;
                    byte bM30166v5 = UnsafeUtil.m30166v(2 + jM30153i);
                    jM30153i += 4;
                    DecodeUtil.m30224h(bM30166v2, bM30166v4, bM30166v5, UnsafeUtil.m30166v(j6), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: e */
        int mo30240e(CharSequence charSequence, byte[] bArr, int i3, int i4) {
            long j3;
            String str;
            String str2;
            int i5;
            long j4;
            char cCharAt;
            long j5 = i3;
            long j6 = ((long) i4) + j5;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i4 || bArr.length - i4 < i3) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i3 + i4));
            }
            int i6 = 0;
            while (true) {
                j3 = 1;
                if (i6 >= length || (cCharAt = charSequence.charAt(i6)) >= 128) {
                    break;
                }
                UnsafeUtil.m30135O(bArr, j5, (byte) cCharAt);
                i6++;
                j5 = 1 + j5;
            }
            if (i6 == length) {
                return (int) j5;
            }
            while (i6 < length) {
                char cCharAt2 = charSequence.charAt(i6);
                if (cCharAt2 >= 128 || j5 >= j6) {
                    if (cCharAt2 >= 2048 || j5 > j6 - 2) {
                        str = str3;
                        str2 = str4;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j5 > j6 - 3) {
                            if (j5 > j6 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i5 = i6 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i5)))) {
                                    throw new UnpairedSurrogateException(i6, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j5);
                            }
                            int i7 = i6 + 1;
                            if (i7 != length) {
                                char cCharAt3 = charSequence.charAt(i7);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j4 = 1;
                                    UnsafeUtil.m30135O(bArr, j5, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    UnsafeUtil.m30135O(bArr, j5 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j7 = j5 + 3;
                                    UnsafeUtil.m30135O(bArr, j5 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j5 += 4;
                                    UnsafeUtil.m30135O(bArr, j7, (byte) ((codePoint & 63) | 128));
                                    i6 = i7;
                                } else {
                                    i6 = i7;
                                }
                            }
                            throw new UnpairedSurrogateException(i6 - 1, length);
                        }
                        UnsafeUtil.m30135O(bArr, j5, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j8 = j5 + 2;
                        UnsafeUtil.m30135O(bArr, j5 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j5 += 3;
                        UnsafeUtil.m30135O(bArr, j8, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j9 = j5 + j3;
                        UnsafeUtil.m30135O(bArr, j5, (byte) ((cCharAt2 >>> 6) | 960));
                        j5 += 2;
                        UnsafeUtil.m30135O(bArr, j9, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j4 = 1;
                } else {
                    UnsafeUtil.m30135O(bArr, j5, (byte) cCharAt2);
                    str2 = str4;
                    j4 = j3;
                    j5 += j3;
                    str = str3;
                }
                i6++;
                str3 = str;
                str4 = str2;
                j3 = j4;
                j6 = j6;
            }
            return (int) j5;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: h */
        void mo30243h(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j3;
            char c3;
            int i3;
            char cCharAt;
            long jM30153i = UnsafeUtil.m30153i(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jM30153i;
            long jLimit = ((long) byteBuffer.limit()) + jM30153i;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i4 = 0;
            while (true) {
                j3 = 1;
                c3 = 128;
                if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                    break;
                }
                UnsafeUtil.m30134N(jPosition, (byte) cCharAt);
                i4++;
                jPosition = 1 + jPosition;
            }
            if (i4 == length) {
                byteBuffer.position((int) (jPosition - jM30153i));
                return;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 >= c3 || jPosition >= jLimit) {
                    if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                        jM30153i = jM30153i;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            if (jPosition > jLimit - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i3)))) {
                                    throw new UnpairedSurrogateException(i4, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                            }
                            i4++;
                            if (i4 != length) {
                                char cCharAt3 = charSequence.charAt(i4);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j3 = 1;
                                    UnsafeUtil.m30134N(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    jLimit = jLimit;
                                    UnsafeUtil.m30134N(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j4 = jPosition + 3;
                                    UnsafeUtil.m30134N(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    UnsafeUtil.m30134N(j4, (byte) ((codePoint & 63) | 128));
                                } else {
                                    i4 = i4;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        long j5 = jPosition + j3;
                        UnsafeUtil.m30134N(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j6 = jPosition + 2;
                        UnsafeUtil.m30134N(j5, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        UnsafeUtil.m30134N(j6, (byte) ((cCharAt2 & '?') | 128));
                        jLimit = jLimit;
                        i4 = i4;
                        j3 = 1;
                    } else {
                        long j7 = jPosition + j3;
                        UnsafeUtil.m30134N(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        UnsafeUtil.m30134N(j7, (byte) ((cCharAt2 & '?') | 128));
                    }
                    i4++;
                    jM30153i = jM30153i;
                    j3 = j3;
                    jLimit = jLimit;
                    c3 = 128;
                } else {
                    UnsafeUtil.m30134N(jPosition, (byte) cCharAt2);
                    jPosition += j3;
                }
                i4++;
                jM30153i = jM30153i;
                j3 = j3;
                jLimit = jLimit;
                c3 = 128;
            }
            byteBuffer.position((int) (jPosition - jM30153i));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30167w(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30167w(r13, r1) > (-65)) goto L59;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo30247l(int i3, byte[] bArr, int i4, int i5) {
            long j3;
            byte bM30167w = 0;
            if ((i4 | i5 | (bArr.length - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            long j4 = i4;
            long j5 = i5;
            if (i3 != 0) {
                if (j4 >= j5) {
                    return i3;
                }
                byte b3 = (byte) i3;
                if (b3 < -32) {
                    if (b3 >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.m30167w(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte bM30167w2 = (byte) (~(i3 >> 8));
                    if (bM30167w2 == 0) {
                        long j7 = j4 + 1;
                        bM30167w2 = UnsafeUtil.m30167w(bArr, j4);
                        if (j7 >= j5) {
                            return Utf8.m30208o(b3, bM30167w2);
                        }
                        j4 = j7;
                    }
                    if (bM30167w2 <= -65 && ((b3 != -32 || bM30167w2 >= -96) && (b3 != -19 || bM30167w2 < -96))) {
                        j3 = j4 + 1;
                    }
                    return -1;
                }
                byte bM30167w3 = (byte) (~(i3 >> 8));
                if (bM30167w3 == 0) {
                    long j8 = j4 + 1;
                    bM30167w3 = UnsafeUtil.m30167w(bArr, j4);
                    if (j8 >= j5) {
                        return Utf8.m30208o(b3, bM30167w3);
                    }
                    j4 = j8;
                } else {
                    bM30167w = (byte) (i3 >> 16);
                }
                if (bM30167w == 0) {
                    long j9 = j4 + 1;
                    bM30167w = UnsafeUtil.m30167w(bArr, j4);
                    if (j9 >= j5) {
                        return Utf8.m30209p(b3, bM30167w3, bM30167w);
                    }
                    j4 = j9;
                }
                if (bM30167w3 <= -65 && (((b3 << Ascii.f52483FS) + (bM30167w3 + 112)) >> 30) == 0 && bM30167w <= -65) {
                    j3 = j4 + 1;
                }
                return -1;
                j4 = j3;
            }
            return m30254r(bArr, j4, (int) (j5 - j4));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30166v(r1) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30166v(r1) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30166v(r1) > (-65)) goto L57;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: o */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo30249o(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            long j3;
            byte bM30166v = 0;
            if ((i4 | i5 | (byteBuffer.limit() - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            long jM30153i = UnsafeUtil.m30153i(byteBuffer) + ((long) i4);
            long j4 = ((long) (i5 - i4)) + jM30153i;
            if (i3 != 0) {
                if (jM30153i >= j4) {
                    return i3;
                }
                byte b3 = (byte) i3;
                if (b3 < -32) {
                    if (b3 >= -62) {
                        j3 = 1 + jM30153i;
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte bM30166v2 = (byte) (~(i3 >> 8));
                    if (bM30166v2 == 0) {
                        long j5 = jM30153i + 1;
                        bM30166v2 = UnsafeUtil.m30166v(jM30153i);
                        if (j5 >= j4) {
                            return Utf8.m30208o(b3, bM30166v2);
                        }
                        jM30153i = j5;
                    }
                    if (bM30166v2 <= -65 && ((b3 != -32 || bM30166v2 >= -96) && (b3 != -19 || bM30166v2 < -96))) {
                        j3 = 1 + jM30153i;
                    }
                    return -1;
                }
                byte bM30166v3 = (byte) (~(i3 >> 8));
                if (bM30166v3 == 0) {
                    long j6 = jM30153i + 1;
                    bM30166v3 = UnsafeUtil.m30166v(jM30153i);
                    if (j6 >= j4) {
                        return Utf8.m30208o(b3, bM30166v3);
                    }
                    jM30153i = j6;
                } else {
                    bM30166v = (byte) (i3 >> 16);
                }
                if (bM30166v == 0) {
                    long j7 = jM30153i + 1;
                    bM30166v = UnsafeUtil.m30166v(jM30153i);
                    if (j7 >= j4) {
                        return Utf8.m30209p(b3, bM30166v3, bM30166v);
                    }
                    jM30153i = j7;
                }
                if (bM30166v3 <= -65 && (((b3 << Ascii.f52483FS) + (bM30166v3 + 112)) >> 30) == 0 && bM30166v <= -65) {
                    j3 = 1 + jM30153i;
                }
                return -1;
                jM30153i = j3;
            }
            return m30253q(jM30153i, (int) (j4 - jM30153i));
        }
    }

    static {
        f37127a = (!UnsafeProcessor.m30252p() || Android.m29147c()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    /* JADX INFO: renamed from: g */
    static String m30200g(ByteBuffer byteBuffer, int i3, int i4) {
        return f37127a.m30236a(byteBuffer, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    static String m30201h(byte[] bArr, int i3, int i4) {
        return f37127a.mo30237b(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: i */
    static int m30202i(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        return f37127a.mo30240e(charSequence, bArr, i3, i4);
    }

    /* JADX INFO: renamed from: j */
    static void m30203j(CharSequence charSequence, ByteBuffer byteBuffer) {
        f37127a.m30241f(charSequence, byteBuffer);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX INFO: renamed from: k */
    static int m30204k(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        int iM30205l = length;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 2048) {
                iM30205l += m30205l(charSequence, i3);
                break;
            }
            iM30205l += (127 - cCharAt) >>> 31;
            i3++;
        }
        if (iM30205l >= length) {
            return iM30205l;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM30205l) + 4294967296L));
    }

    /* JADX INFO: renamed from: l */
    private static int m30205l(CharSequence charSequence, int i3) {
        int length = charSequence.length();
        int i4 = 0;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt < 2048) {
                i4 += (127 - cCharAt) >>> 31;
            } else {
                i4 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i3) < 65536) {
                        throw new UnpairedSurrogateException(i3, length);
                    }
                    i3++;
                }
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static int m30206m(ByteBuffer byteBuffer, int i3, int i4) {
        int i5 = i4 - 7;
        int i6 = i3;
        while (i6 < i5 && (byteBuffer.getLong(i6) & (-9187201950435737472L)) == 0) {
            i6 += 8;
        }
        return i6 - i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static int m30207n(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static int m30208o(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static int m30209p(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static int m30210q(ByteBuffer byteBuffer, int i3, int i4, int i5) {
        if (i5 == 0) {
            return m30207n(i3);
        }
        if (i5 == 1) {
            return m30208o(i3, byteBuffer.get(i4));
        }
        if (i5 == 2) {
            return m30209p(i3, byteBuffer.get(i4), byteBuffer.get(i4 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static int m30211r(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            return m30207n(b3);
        }
        if (i5 == 1) {
            return m30208o(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return m30209p(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: s */
    static boolean m30212s(ByteBuffer byteBuffer) {
        return f37127a.m30244i(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: t */
    public static boolean m30213t(byte[] bArr) {
        return f37127a.m30245j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m30214u(byte[] bArr, int i3, int i4) {
        return f37127a.m30245j(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: v */
    static int m30215v(int i3, ByteBuffer byteBuffer, int i4, int i5) {
        return f37127a.m30246k(i3, byteBuffer, i4, i5);
    }

    /* JADX INFO: renamed from: w */
    public static int m30216w(int i3, byte[] bArr, int i4, int i5) {
        return f37127a.mo30247l(i3, bArr, i4, i5);
    }
}

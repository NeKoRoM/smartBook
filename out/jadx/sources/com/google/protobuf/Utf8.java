package com.google.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class Utf8 {

    /* JADX INFO: renamed from: a */
    private static final Processor f94025a;

    /* JADX INFO: loaded from: classes8.dex */
    private static class DecodeUtil {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static void m88827h(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (m88832m(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || m88832m(b5) || m88832m(b6)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iM88837r = ((b3 & 7) << 18) | (m88837r(b4) << 12) | (m88837r(b5) << 6) | m88837r(b6);
            cArr[i3] = m88831l(iM88837r);
            cArr[i3 + 1] = m88836q(iM88837r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static void m88828i(byte b3, char[] cArr, int i3) {
            cArr[i3] = (char) b3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static void m88829j(byte b3, byte b4, byte b5, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (m88832m(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || m88832m(b5)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | (m88837r(b4) << 6) | m88837r(b5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static void m88830k(byte b3, byte b4, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (b3 < -62 || m88832m(b4)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | m88837r(b4));
        }

        /* JADX INFO: renamed from: l */
        private static char m88831l(int i3) {
            return (char) ((i3 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: m */
        private static boolean m88832m(byte b3) {
            return b3 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static boolean m88833n(byte b3) {
            return b3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static boolean m88834o(byte b3) {
            return b3 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static boolean m88835p(byte b3) {
            return b3 < -32;
        }

        /* JADX INFO: renamed from: q */
        private static char m88836q(int i3) {
            return (char) ((i3 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: r */
        private static int m88837r(byte b3) {
            return b3 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class Processor {
        Processor() {
        }

        /* JADX INFO: renamed from: m */
        private static int m88838m(ByteBuffer byteBuffer, int i3, int i4) {
            int iM88809m = i3 + Utf8.m88809m(byteBuffer, i3, i4);
            while (iM88809m < i4) {
                int i5 = iM88809m + 1;
                byte b3 = byteBuffer.get(iM88809m);
                if (b3 >= 0) {
                    iM88809m = i5;
                } else if (b3 < -32) {
                    if (i5 >= i4) {
                        return b3;
                    }
                    if (b3 < -62 || byteBuffer.get(i5) > -65) {
                        return -1;
                    }
                    iM88809m += 2;
                } else {
                    if (b3 >= -16) {
                        if (i5 >= i4 - 2) {
                            return Utf8.m88813q(byteBuffer, b3, i5, i4 - i5);
                        }
                        int i6 = iM88809m + 2;
                        byte b4 = byteBuffer.get(i5);
                        if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                            int i7 = iM88809m + 3;
                            if (byteBuffer.get(i6) <= -65) {
                                iM88809m += 4;
                                if (byteBuffer.get(i7) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i5 >= i4 - 1) {
                        return Utf8.m88813q(byteBuffer, b3, i5, i4 - i5);
                    }
                    int i8 = iM88809m + 2;
                    byte b5 = byteBuffer.get(i5);
                    if (b5 > -65 || ((b3 == -32 && b5 < -96) || ((b3 == -19 && b5 >= -96) || byteBuffer.get(i8) > -65))) {
                        return -1;
                    }
                    iM88809m += 3;
                }
            }
            return 0;
        }

        /* JADX INFO: renamed from: a */
        final String m88839a(ByteBuffer byteBuffer, int i3, int i4) {
            if (byteBuffer.hasArray()) {
                return mo88840b(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i4);
            }
            return byteBuffer.isDirect() ? mo88842d(byteBuffer, i3, i4) : m88841c(byteBuffer, i3, i4);
        }

        /* JADX INFO: renamed from: b */
        abstract String mo88840b(byte[] bArr, int i3, int i4);

        /* JADX INFO: renamed from: c */
        final String m88841c(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = byteBuffer.get(i3);
                if (!DecodeUtil.m88833n(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.m88828i(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = byteBuffer.get(i3);
                if (DecodeUtil.m88833n(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.m88828i(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = byteBuffer.get(i8);
                        if (!DecodeUtil.m88833n(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.m88828i(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.m88835p(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.m88830k(b4, byteBuffer.get(i8), cArr, i7);
                    i7++;
                } else if (DecodeUtil.m88834o(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.m88829j(b4, byteBuffer.get(i8), byteBuffer.get(i10), cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = byteBuffer.get(i8);
                    int i11 = i3 + 3;
                    byte b7 = byteBuffer.get(i3 + 2);
                    i3 += 4;
                    DecodeUtil.m88827h(b4, b6, b7, byteBuffer.get(i11), cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        /* JADX INFO: renamed from: d */
        abstract String mo88842d(ByteBuffer byteBuffer, int i3, int i4);

        /* JADX INFO: renamed from: e */
        abstract int mo88843e(CharSequence charSequence, byte[] bArr, int i3, int i4);

        /* JADX INFO: renamed from: f */
        final void m88844f(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                Java8Compatibility.m88423d(byteBuffer, Utf8.m88805i(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                mo88846h(charSequence, byteBuffer);
            } else {
                m88845g(charSequence, byteBuffer);
            }
        }

        /* JADX INFO: renamed from: g */
        final void m88845g(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                Java8Compatibility.m88423d(byteBuffer, iPosition + i3);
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
            Java8Compatibility.m88423d(byteBuffer, iPosition);
        }

        /* JADX INFO: renamed from: h */
        abstract void mo88846h(CharSequence charSequence, ByteBuffer byteBuffer);

        /* JADX INFO: renamed from: i */
        final boolean m88847i(ByteBuffer byteBuffer, int i3, int i4) {
            return m88849k(0, byteBuffer, i3, i4) == 0;
        }

        /* JADX INFO: renamed from: j */
        final boolean m88848j(byte[] bArr, int i3, int i4) {
            return mo88850l(0, bArr, i3, i4) == 0;
        }

        /* JADX INFO: renamed from: k */
        final int m88849k(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? mo88852o(i3, byteBuffer, i4, i5) : m88851n(i3, byteBuffer, i4, i5);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return mo88850l(i3, byteBuffer.array(), i4 + iArrayOffset, iArrayOffset + i5);
        }

        /* JADX INFO: renamed from: l */
        abstract int mo88850l(int i3, byte[] bArr, int i4, int i5);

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
        final int m88851n(int i3, ByteBuffer byteBuffer, int i4, int i5) {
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
                            return Utf8.m88811o(b4, b6);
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
                        return Utf8.m88811o(b4, b7);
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
                        return Utf8.m88812p(b4, b7, b8);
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
            return m88838m(byteBuffer, i4, i5);
        }

        /* JADX INFO: renamed from: o */
        abstract int mo88852o(int i3, ByteBuffer byteBuffer, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        /* JADX INFO: renamed from: p */
        private static int m88853p(byte[] bArr, int i3, int i4) {
            while (i3 < i4 && bArr[i3] >= 0) {
                i3++;
            }
            if (i3 >= i4) {
                return 0;
            }
            return m88854q(bArr, i3, i4);
        }

        /* JADX INFO: renamed from: q */
        private static int m88854q(byte[] bArr, int i3, int i4) {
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
                            return Utf8.m88814r(bArr, i5, i4);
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
                        return Utf8.m88814r(bArr, i5, i4);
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

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: b */
        String mo88840b(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = bArr[i3];
                if (!DecodeUtil.m88833n(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.m88828i(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = bArr[i3];
                if (DecodeUtil.m88833n(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.m88828i(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = bArr[i8];
                        if (!DecodeUtil.m88833n(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.m88828i(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.m88835p(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.m88830k(b4, bArr[i8], cArr, i7);
                    i7++;
                } else if (DecodeUtil.m88834o(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.m88829j(b4, bArr[i8], bArr[i10], cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = bArr[i8];
                    int i11 = i3 + 3;
                    byte b7 = bArr[i3 + 2];
                    i3 += 4;
                    DecodeUtil.m88827h(b4, b6, b7, bArr[i11], cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: d */
        String mo88842d(ByteBuffer byteBuffer, int i3, int i4) {
            return m88841c(byteBuffer, i3, i4);
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: e */
        int mo88843e(CharSequence charSequence, byte[] bArr, int i3, int i4) {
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

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: h */
        void mo88846h(CharSequence charSequence, ByteBuffer byteBuffer) {
            m88845g(charSequence, byteBuffer);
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
        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo88850l(int i3, byte[] bArr, int i4, int i5) {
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
                            return Utf8.m88811o(b4, b6);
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
                        return Utf8.m88811o(b4, b7);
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
                        return Utf8.m88812p(b4, b7, b8);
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
            return m88853p(bArr, i4, i5);
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: o */
        int mo88852o(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            return m88851n(i3, byteBuffer, i4, i5);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i3, int i4) {
            super("Unpaired surrogate at index " + i3 + " of " + i4);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        /* JADX INFO: renamed from: p */
        static boolean m88855p() {
            return UnsafeUtil.m88728J() && UnsafeUtil.m88729K();
        }

        /* JADX INFO: renamed from: q */
        private static int m88856q(long j3, int i3) {
            int iM88858s = m88858s(j3, i3);
            long j4 = j3 + ((long) iM88858s);
            int i4 = i3 - iM88858s;
            while (true) {
                byte bM88769x = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    bM88769x = UnsafeUtil.m88769x(j4);
                    if (bM88769x < 0) {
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
                if (bM88769x < -32) {
                    if (i5 == 0) {
                        return bM88769x;
                    }
                    i4 -= 2;
                    if (bM88769x >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.m88769x(j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (bM88769x >= -16) {
                    if (i5 < 3) {
                        return m88860u(j4, bM88769x, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte bM88769x2 = UnsafeUtil.m88769x(j4);
                    if (bM88769x2 <= -65 && (((bM88769x << Ascii.f52483FS) + (bM88769x2 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.m88769x(j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.m88769x(j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return m88860u(j4, bM88769x, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte bM88769x3 = UnsafeUtil.m88769x(j4);
                if (bM88769x3 <= -65 && ((bM88769x != -32 || bM88769x3 >= -96) && (bM88769x != -19 || bM88769x3 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.m88769x(j9) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: r */
        private static int m88857r(byte[] bArr, long j3, int i3) {
            int iM88859t = m88859t(bArr, j3, i3);
            int i4 = i3 - iM88859t;
            long j4 = j3 + ((long) iM88859t);
            while (true) {
                byte bM88770y = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    bM88770y = UnsafeUtil.m88770y(bArr, j4);
                    if (bM88770y < 0) {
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
                if (bM88770y < -32) {
                    if (i5 == 0) {
                        return bM88770y;
                    }
                    i4 -= 2;
                    if (bM88770y >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.m88770y(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (bM88770y >= -16) {
                    if (i5 < 3) {
                        return m88861v(bArr, bM88770y, j4, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte bM88770y2 = UnsafeUtil.m88770y(bArr, j4);
                    if (bM88770y2 <= -65 && (((bM88770y << Ascii.f52483FS) + (bM88770y2 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.m88770y(bArr, j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.m88770y(bArr, j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return m88861v(bArr, bM88770y, j4, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte bM88770y3 = UnsafeUtil.m88770y(bArr, j4);
                if (bM88770y3 <= -65 && ((bM88770y != -32 || bM88770y3 >= -96) && (bM88770y != -19 || bM88770y3 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.m88770y(bArr, j9) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: s */
        private static int m88858s(long j3, int i3) {
            if (i3 < 16) {
                return 0;
            }
            int i4 = (int) ((-j3) & 7);
            int i5 = i4;
            while (i5 > 0) {
                long j4 = 1 + j3;
                if (UnsafeUtil.m88769x(j3) < 0) {
                    return i4 - i5;
                }
                i5--;
                j3 = j4;
            }
            int i6 = i3 - i4;
            while (i6 >= 8 && (UnsafeUtil.m88723E(j3) & (-9187201950435737472L)) == 0) {
                j3 += 8;
                i6 -= 8;
            }
            return i3 - i6;
        }

        /* JADX INFO: renamed from: t */
        private static int m88859t(byte[] bArr, long j3, int i3) {
            int i4 = 0;
            if (i3 < 16) {
                return 0;
            }
            int i5 = 8 - (((int) j3) & 7);
            while (i4 < i5) {
                long j4 = 1 + j3;
                if (UnsafeUtil.m88770y(bArr, j3) < 0) {
                    return i4;
                }
                i4++;
                j3 = j4;
            }
            while (true) {
                int i6 = i4 + 8;
                if (i6 > i3 || (UnsafeUtil.m88724F(bArr, UnsafeUtil.f94008h + j3) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j3 += 8;
                i4 = i6;
            }
            while (i4 < i3) {
                long j5 = j3 + 1;
                if (UnsafeUtil.m88770y(bArr, j3) < 0) {
                    return i4;
                }
                i4++;
                j3 = j5;
            }
            return i3;
        }

        /* JADX INFO: renamed from: u */
        private static int m88860u(long j3, int i3, int i4) {
            if (i4 == 0) {
                return Utf8.m88810n(i3);
            }
            if (i4 == 1) {
                return Utf8.m88811o(i3, UnsafeUtil.m88769x(j3));
            }
            if (i4 == 2) {
                return Utf8.m88812p(i3, UnsafeUtil.m88769x(j3), UnsafeUtil.m88769x(j3 + 1));
            }
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: v */
        private static int m88861v(byte[] bArr, int i3, long j3, int i4) {
            if (i4 == 0) {
                return Utf8.m88810n(i3);
            }
            if (i4 == 1) {
                return Utf8.m88811o(i3, UnsafeUtil.m88770y(bArr, j3));
            }
            if (i4 == 2) {
                return Utf8.m88812p(i3, UnsafeUtil.m88770y(bArr, j3), UnsafeUtil.m88770y(bArr, j3 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: b */
        String mo88840b(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            Charset charset = Internal.UTF_8;
            String str = new String(bArr, i3, i4, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i3, i4 + i3))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            return str;
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: d */
        String mo88842d(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            long jM88756k = UnsafeUtil.m88756k(byteBuffer) + ((long) i3);
            long j3 = ((long) i4) + jM88756k;
            char[] cArr = new char[i4];
            int i5 = 0;
            while (jM88756k < j3) {
                byte bM88769x = UnsafeUtil.m88769x(jM88756k);
                if (!DecodeUtil.m88833n(bM88769x)) {
                    break;
                }
                jM88756k++;
                DecodeUtil.m88828i(bM88769x, cArr, i5);
                i5++;
            }
            while (jM88756k < j3) {
                long j4 = jM88756k + 1;
                byte bM88769x2 = UnsafeUtil.m88769x(jM88756k);
                if (DecodeUtil.m88833n(bM88769x2)) {
                    int i6 = i5 + 1;
                    DecodeUtil.m88828i(bM88769x2, cArr, i5);
                    while (j4 < j3) {
                        byte bM88769x3 = UnsafeUtil.m88769x(j4);
                        if (!DecodeUtil.m88833n(bM88769x3)) {
                            break;
                        }
                        j4++;
                        DecodeUtil.m88828i(bM88769x3, cArr, i6);
                        i6++;
                    }
                    i5 = i6;
                    jM88756k = j4;
                } else if (DecodeUtil.m88835p(bM88769x2)) {
                    if (j4 >= j3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jM88756k += 2;
                    DecodeUtil.m88830k(bM88769x2, UnsafeUtil.m88769x(j4), cArr, i5);
                    i5++;
                } else if (DecodeUtil.m88834o(bM88769x2)) {
                    if (j4 >= j3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j5 = 2 + jM88756k;
                    jM88756k += 3;
                    DecodeUtil.m88829j(bM88769x2, UnsafeUtil.m88769x(j4), UnsafeUtil.m88769x(j5), cArr, i5);
                    i5++;
                } else {
                    if (j4 >= j3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte bM88769x4 = UnsafeUtil.m88769x(j4);
                    long j6 = jM88756k + 3;
                    byte bM88769x5 = UnsafeUtil.m88769x(2 + jM88756k);
                    jM88756k += 4;
                    DecodeUtil.m88827h(bM88769x2, bM88769x4, bM88769x5, UnsafeUtil.m88769x(j6), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: e */
        int mo88843e(CharSequence charSequence, byte[] bArr, int i3, int i4) {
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
                UnsafeUtil.m88736R(bArr, j5, (byte) cCharAt);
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
                                    UnsafeUtil.m88736R(bArr, j5, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    UnsafeUtil.m88736R(bArr, j5 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j7 = j5 + 3;
                                    UnsafeUtil.m88736R(bArr, j5 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j5 += 4;
                                    UnsafeUtil.m88736R(bArr, j7, (byte) ((codePoint & 63) | 128));
                                    i6 = i7;
                                } else {
                                    i6 = i7;
                                }
                            }
                            throw new UnpairedSurrogateException(i6 - 1, length);
                        }
                        UnsafeUtil.m88736R(bArr, j5, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j8 = j5 + 2;
                        UnsafeUtil.m88736R(bArr, j5 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j5 += 3;
                        UnsafeUtil.m88736R(bArr, j8, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j9 = j5 + j3;
                        UnsafeUtil.m88736R(bArr, j5, (byte) ((cCharAt2 >>> 6) | 960));
                        j5 += 2;
                        UnsafeUtil.m88736R(bArr, j9, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j4 = 1;
                } else {
                    UnsafeUtil.m88736R(bArr, j5, (byte) cCharAt2);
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

        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: h */
        void mo88846h(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j3;
            char c3;
            int i3;
            char cCharAt;
            long jM88756k = UnsafeUtil.m88756k(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jM88756k;
            long jLimit = ((long) byteBuffer.limit()) + jM88756k;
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
                UnsafeUtil.m88735Q(jPosition, (byte) cCharAt);
                i4++;
                jPosition = 1 + jPosition;
            }
            if (i4 == length) {
                Java8Compatibility.m88423d(byteBuffer, (int) (jPosition - jM88756k));
                return;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 >= c3 || jPosition >= jLimit) {
                    if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                        jM88756k = jM88756k;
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
                                    UnsafeUtil.m88735Q(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    jLimit = jLimit;
                                    UnsafeUtil.m88735Q(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j4 = jPosition + 3;
                                    UnsafeUtil.m88735Q(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    UnsafeUtil.m88735Q(j4, (byte) ((codePoint & 63) | 128));
                                } else {
                                    i4 = i4;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        long j5 = jPosition + j3;
                        UnsafeUtil.m88735Q(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j6 = jPosition + 2;
                        UnsafeUtil.m88735Q(j5, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        UnsafeUtil.m88735Q(j6, (byte) ((cCharAt2 & '?') | 128));
                        jLimit = jLimit;
                        i4 = i4;
                        j3 = 1;
                    } else {
                        long j7 = jPosition + j3;
                        UnsafeUtil.m88735Q(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        UnsafeUtil.m88735Q(j7, (byte) ((cCharAt2 & '?') | 128));
                    }
                    i4++;
                    jM88756k = jM88756k;
                    j3 = j3;
                    jLimit = jLimit;
                    c3 = 128;
                } else {
                    UnsafeUtil.m88735Q(jPosition, (byte) cCharAt2);
                    jPosition += j3;
                }
                i4++;
                jM88756k = jM88756k;
                j3 = j3;
                jLimit = jLimit;
                c3 = 128;
            }
            Java8Compatibility.m88423d(byteBuffer, (int) (jPosition - jM88756k));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88770y(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88770y(r13, r1) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo88850l(int i3, byte[] bArr, int i4, int i5) {
            long j3;
            byte bM88770y = 0;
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
                        if (UnsafeUtil.m88770y(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte bM88770y2 = (byte) (~(i3 >> 8));
                    if (bM88770y2 == 0) {
                        long j7 = j4 + 1;
                        bM88770y2 = UnsafeUtil.m88770y(bArr, j4);
                        if (j7 >= j5) {
                            return Utf8.m88811o(b3, bM88770y2);
                        }
                        j4 = j7;
                    }
                    if (bM88770y2 <= -65 && ((b3 != -32 || bM88770y2 >= -96) && (b3 != -19 || bM88770y2 < -96))) {
                        j3 = j4 + 1;
                    }
                    return -1;
                }
                byte bM88770y3 = (byte) (~(i3 >> 8));
                if (bM88770y3 == 0) {
                    long j8 = j4 + 1;
                    bM88770y3 = UnsafeUtil.m88770y(bArr, j4);
                    if (j8 >= j5) {
                        return Utf8.m88811o(b3, bM88770y3);
                    }
                    j4 = j8;
                } else {
                    bM88770y = (byte) (i3 >> 16);
                }
                if (bM88770y == 0) {
                    long j9 = j4 + 1;
                    bM88770y = UnsafeUtil.m88770y(bArr, j4);
                    if (j9 >= j5) {
                        return Utf8.m88812p(b3, bM88770y3, bM88770y);
                    }
                    j4 = j9;
                }
                if (bM88770y3 <= -65 && (((b3 << Ascii.f52483FS) + (bM88770y3 + 112)) >> 30) == 0 && bM88770y <= -65) {
                    j3 = j4 + 1;
                }
                return -1;
                j4 = j3;
            }
            return m88857r(bArr, j4, (int) (j5 - j4));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88769x(r1) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88769x(r1) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (com.google.protobuf.UnsafeUtil.m88769x(r1) > (-65)) goto L57;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /* JADX INFO: renamed from: o */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int mo88852o(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            long j3;
            byte bM88769x = 0;
            if ((i4 | i5 | (byteBuffer.limit() - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            long jM88756k = UnsafeUtil.m88756k(byteBuffer) + ((long) i4);
            long j4 = ((long) (i5 - i4)) + jM88756k;
            if (i3 != 0) {
                if (jM88756k >= j4) {
                    return i3;
                }
                byte b3 = (byte) i3;
                if (b3 < -32) {
                    if (b3 >= -62) {
                        j3 = 1 + jM88756k;
                    }
                    return -1;
                }
                if (b3 < -16) {
                    byte bM88769x2 = (byte) (~(i3 >> 8));
                    if (bM88769x2 == 0) {
                        long j5 = jM88756k + 1;
                        bM88769x2 = UnsafeUtil.m88769x(jM88756k);
                        if (j5 >= j4) {
                            return Utf8.m88811o(b3, bM88769x2);
                        }
                        jM88756k = j5;
                    }
                    if (bM88769x2 <= -65 && ((b3 != -32 || bM88769x2 >= -96) && (b3 != -19 || bM88769x2 < -96))) {
                        j3 = 1 + jM88756k;
                    }
                    return -1;
                }
                byte bM88769x3 = (byte) (~(i3 >> 8));
                if (bM88769x3 == 0) {
                    long j6 = jM88756k + 1;
                    bM88769x3 = UnsafeUtil.m88769x(jM88756k);
                    if (j6 >= j4) {
                        return Utf8.m88811o(b3, bM88769x3);
                    }
                    jM88756k = j6;
                } else {
                    bM88769x = (byte) (i3 >> 16);
                }
                if (bM88769x == 0) {
                    long j7 = jM88756k + 1;
                    bM88769x = UnsafeUtil.m88769x(jM88756k);
                    if (j7 >= j4) {
                        return Utf8.m88812p(b3, bM88769x3, bM88769x);
                    }
                    jM88756k = j7;
                }
                if (bM88769x3 <= -65 && (((b3 << Ascii.f52483FS) + (bM88769x3 + 112)) >> 30) == 0 && bM88769x <= -65) {
                    j3 = 1 + jM88756k;
                }
                return -1;
                jM88756k = j3;
            }
            return m88856q(jM88756k, (int) (j4 - jM88756k));
        }
    }

    static {
        f94025a = (!UnsafeProcessor.m88855p() || Android.m87995c()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    /* JADX INFO: renamed from: g */
    static String m88803g(ByteBuffer byteBuffer, int i3, int i4) {
        return f94025a.m88839a(byteBuffer, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    static String m88804h(byte[] bArr, int i3, int i4) {
        return f94025a.mo88840b(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: i */
    static int m88805i(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        return f94025a.mo88843e(charSequence, bArr, i3, i4);
    }

    /* JADX INFO: renamed from: j */
    static void m88806j(CharSequence charSequence, ByteBuffer byteBuffer) {
        f94025a.m88844f(charSequence, byteBuffer);
    }

    /* JADX INFO: renamed from: k */
    static int m88807k(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        int iM88808l = length;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 2048) {
                iM88808l += m88808l(charSequence, i3);
                break;
            }
            iM88808l += (127 - cCharAt) >>> 31;
            i3++;
        }
        if (iM88808l >= length) {
            return iM88808l;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM88808l) + 4294967296L));
    }

    /* JADX INFO: renamed from: l */
    private static int m88808l(CharSequence charSequence, int i3) {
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
    public static int m88809m(ByteBuffer byteBuffer, int i3, int i4) {
        int i5 = i4 - 7;
        int i6 = i3;
        while (i6 < i5 && (byteBuffer.getLong(i6) & (-9187201950435737472L)) == 0) {
            i6 += 8;
        }
        return i6 - i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static int m88810n(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static int m88811o(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static int m88812p(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static int m88813q(ByteBuffer byteBuffer, int i3, int i4, int i5) {
        if (i5 == 0) {
            return m88810n(i3);
        }
        if (i5 == 1) {
            return m88811o(i3, byteBuffer.get(i4));
        }
        if (i5 == 2) {
            return m88812p(i3, byteBuffer.get(i4), byteBuffer.get(i4 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static int m88814r(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            return m88810n(b3);
        }
        if (i5 == 1) {
            return m88811o(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return m88812p(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: s */
    static boolean m88815s(ByteBuffer byteBuffer) {
        return f94025a.m88847i(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: t */
    static boolean m88816t(byte[] bArr) {
        return f94025a.m88848j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: u */
    static boolean m88817u(byte[] bArr, int i3, int i4) {
        return f94025a.m88848j(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: v */
    static int m88818v(int i3, ByteBuffer byteBuffer, int i4, int i5) {
        return f94025a.m88849k(i3, byteBuffer, i4, i5);
    }

    /* JADX INFO: renamed from: w */
    static int m88819w(int i3, byte[] bArr, int i4, int i5) {
        return f94025a.mo88850l(i3, bArr, i4, i5);
    }
}

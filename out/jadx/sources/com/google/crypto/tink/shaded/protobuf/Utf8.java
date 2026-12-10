package com.google.crypto.tink.shaded.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    public static final int COMPLETE = 0;
    public static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final Processor processor;

    /* JADX INFO: loaded from: classes7.dex */
    private static class DecodeUtil {
        private DecodeUtil() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleFourBytes(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || isNotTrailingByte(b5) || isNotTrailingByte(b6)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int iTrailingByteValue = ((b3 & 7) << 18) | (trailingByteValue(b4) << 12) | (trailingByteValue(b5) << 6) | trailingByteValue(b6);
            cArr[i3] = highSurrogate(iTrailingByteValue);
            cArr[i3 + 1] = lowSurrogate(iTrailingByteValue);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleOneByte(byte b3, char[] cArr, int i3) {
            cArr[i3] = (char) b3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleThreeBytes(byte b3, byte b4, byte b5, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || isNotTrailingByte(b5)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | (trailingByteValue(b4) << 6) | trailingByteValue(b5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleTwoBytes(byte b3, byte b4, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (b3 < -62 || isNotTrailingByte(b4)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | trailingByteValue(b4));
        }

        private static char highSurrogate(int i3) {
            return (char) ((i3 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        private static boolean isNotTrailingByte(byte b3) {
            return b3 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isOneByte(byte b3) {
            return b3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isThreeBytes(byte b3) {
            return b3 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isTwoBytes(byte b3) {
            return b3 < -32;
        }

        private static char lowSurrogate(int i3) {
            return (char) ((i3 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        private static int trailingByteValue(byte b3) {
            return b3 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static abstract class Processor {
        Processor() {
        }

        private static int partialIsValidUtf8(ByteBuffer byteBuffer, int i3, int i4) {
            int iEstimateConsecutiveAscii = i3 + Utf8.estimateConsecutiveAscii(byteBuffer, i3, i4);
            while (iEstimateConsecutiveAscii < i4) {
                int i5 = iEstimateConsecutiveAscii + 1;
                byte b3 = byteBuffer.get(iEstimateConsecutiveAscii);
                if (b3 >= 0) {
                    iEstimateConsecutiveAscii = i5;
                } else if (b3 < -32) {
                    if (i5 >= i4) {
                        return b3;
                    }
                    if (b3 < -62 || byteBuffer.get(i5) > -65) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 2;
                } else {
                    if (b3 >= -16) {
                        if (i5 >= i4 - 2) {
                            return Utf8.incompleteStateFor(byteBuffer, b3, i5, i4 - i5);
                        }
                        int i6 = iEstimateConsecutiveAscii + 2;
                        byte b4 = byteBuffer.get(i5);
                        if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                            int i7 = iEstimateConsecutiveAscii + 3;
                            if (byteBuffer.get(i6) <= -65) {
                                iEstimateConsecutiveAscii += 4;
                                if (byteBuffer.get(i7) > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i5 >= i4 - 1) {
                        return Utf8.incompleteStateFor(byteBuffer, b3, i5, i4 - i5);
                    }
                    int i8 = iEstimateConsecutiveAscii + 2;
                    byte b5 = byteBuffer.get(i5);
                    if (b5 > -65 || ((b3 == -32 && b5 < -96) || ((b3 == -19 && b5 >= -96) || byteBuffer.get(i8) > -65))) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 3;
                }
            }
            return 0;
        }

        final String decodeUtf8(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i4);
            }
            return byteBuffer.isDirect() ? decodeUtf8Direct(byteBuffer, i3, i4) : decodeUtf8Default(byteBuffer, i3, i4);
        }

        abstract String decodeUtf8(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = byteBuffer.get(i3);
                if (!DecodeUtil.isOneByte(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.handleOneByte(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = byteBuffer.get(i3);
                if (DecodeUtil.isOneByte(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.handleOneByte(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = byteBuffer.get(i8);
                        if (!DecodeUtil.isOneByte(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.handleOneByte(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.isTwoBytes(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.handleTwoBytes(b4, byteBuffer.get(i8), cArr, i7);
                    i7++;
                } else if (DecodeUtil.isThreeBytes(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.handleThreeBytes(b4, byteBuffer.get(i8), byteBuffer.get(i10), cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = byteBuffer.get(i8);
                    int i11 = i3 + 3;
                    byte b7 = byteBuffer.get(i3 + 2);
                    i3 += 4;
                    DecodeUtil.handleFourBytes(b4, b6, b7, byteBuffer.get(i11), cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        abstract String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(CharSequence charSequence, byte[] bArr, int i3, int i4);

        final void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(Utf8.encode(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                encodeUtf8Direct(charSequence, byteBuffer);
            } else {
                encodeUtf8Default(charSequence, byteBuffer);
            }
        }

        final void encodeUtf8Default(CharSequence charSequence, ByteBuffer byteBuffer) {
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

        abstract void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer);

        final boolean isValidUtf8(ByteBuffer byteBuffer, int i3, int i4) {
            return partialIsValidUtf8(0, byteBuffer, i3, i4) == 0;
        }

        final boolean isValidUtf8(byte[] bArr, int i3, int i4) {
            return partialIsValidUtf8(0, bArr, i3, i4) == 0;
        }

        final int partialIsValidUtf8(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? partialIsValidUtf8Direct(i3, byteBuffer, i4, i5) : partialIsValidUtf8Default(i3, byteBuffer, i4, i5);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return partialIsValidUtf8(i3, byteBuffer.array(), i4 + iArrayOffset, iArrayOffset + i5);
        }

        abstract int partialIsValidUtf8(int i3, byte[] bArr, int i4, int i5);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        final int partialIsValidUtf8Default(int i3, ByteBuffer byteBuffer, int i4, int i5) {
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
                            return Utf8.incompleteStateFor(b4, b6);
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
                        return Utf8.incompleteStateFor(b4, b7);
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
                        return Utf8.incompleteStateFor(b4, b7, b8);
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
            return partialIsValidUtf8(byteBuffer, i4, i5);
        }

        abstract int partialIsValidUtf8Direct(int i3, ByteBuffer byteBuffer, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        private static int partialIsValidUtf8(byte[] bArr, int i3, int i4) {
            while (i3 < i4 && bArr[i3] >= 0) {
                i3++;
            }
            if (i3 >= i4) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bArr, i3, i4);
        }

        private static int partialIsValidUtf8NonAscii(byte[] bArr, int i3, int i4) {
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
                            return Utf8.incompleteStateFor(bArr, i5, i4);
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
                        return Utf8.incompleteStateFor(bArr, i5, i4);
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

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = bArr[i3];
                if (!DecodeUtil.isOneByte(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.handleOneByte(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = bArr[i3];
                if (DecodeUtil.isOneByte(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.handleOneByte(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = bArr[i8];
                        if (!DecodeUtil.isOneByte(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.handleOneByte(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.isTwoBytes(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.handleTwoBytes(b4, bArr[i8], cArr, i7);
                    i7++;
                } else if (DecodeUtil.isThreeBytes(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.handleThreeBytes(b4, bArr[i8], bArr[i10], cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = bArr[i8];
                    int i11 = i3 + 3;
                    byte b7 = bArr[i3 + 2];
                    i3 += 4;
                    DecodeUtil.handleFourBytes(b4, b6, b7, bArr[i11], cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            return decodeUtf8Default(byteBuffer, i3, i4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int encodeUtf8(CharSequence charSequence, byte[] bArr, int i3, int i4) {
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

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
            encodeUtf8Default(charSequence, byteBuffer);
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
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int partialIsValidUtf8(int i3, byte[] bArr, int i4, int i5) {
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
                            return Utf8.incompleteStateFor(b4, b6);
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
                        return Utf8.incompleteStateFor(b4, b7);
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
                        return Utf8.incompleteStateFor(b4, b7, b8);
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
            return partialIsValidUtf8(bArr, i4, i5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int partialIsValidUtf8Direct(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            return partialIsValidUtf8Default(i3, byteBuffer, i4, i5);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i3, int i4) {
            super("Unpaired surrogate at index " + i3 + " of " + i4);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        static boolean isAvailable() {
            return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private static int partialIsValidUtf8(long j3, int i3) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(j3, i3);
            long j4 = j3 + ((long) iUnsafeEstimateConsecutiveAscii);
            int i4 = i3 - iUnsafeEstimateConsecutiveAscii;
            while (true) {
                byte b3 = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    b3 = UnsafeUtil.getByte(j4);
                    if (b3 < 0) {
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
                if (b3 < -32) {
                    if (i5 == 0) {
                        return b3;
                    }
                    i4 -= 2;
                    if (b3 >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.getByte(j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (b3 >= -16) {
                    if (i5 < 3) {
                        return unsafeIncompleteStateFor(j4, b3, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte b4 = UnsafeUtil.getByte(j4);
                    if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.getByte(j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.getByte(j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return unsafeIncompleteStateFor(j4, b3, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte b5 = UnsafeUtil.getByte(j4);
                if (b5 <= -65 && ((b3 != -32 || b5 >= -96) && (b3 != -19 || b5 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.getByte(j9) > -65) {
                    }
                }
                return -1;
            }
        }

        private static int partialIsValidUtf8(byte[] bArr, long j3, int i3) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(bArr, j3, i3);
            int i4 = i3 - iUnsafeEstimateConsecutiveAscii;
            long j4 = j3 + ((long) iUnsafeEstimateConsecutiveAscii);
            while (true) {
                byte b3 = 0;
                while (i4 > 0) {
                    long j5 = j4 + 1;
                    b3 = UnsafeUtil.getByte(bArr, j4);
                    if (b3 < 0) {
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
                if (b3 < -32) {
                    if (i5 == 0) {
                        return b3;
                    }
                    i4 -= 2;
                    if (b3 >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.getByte(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (b3 >= -16) {
                    if (i5 < 3) {
                        return unsafeIncompleteStateFor(bArr, b3, j4, i5);
                    }
                    i4 -= 4;
                    long j7 = 1 + j4;
                    byte b4 = UnsafeUtil.getByte(bArr, j4);
                    if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                        long j8 = 2 + j4;
                        if (UnsafeUtil.getByte(bArr, j7) <= -65) {
                            j4 += 3;
                            if (UnsafeUtil.getByte(bArr, j8) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i5 < 2) {
                    return unsafeIncompleteStateFor(bArr, b3, j4, i5);
                }
                i4 -= 3;
                long j9 = 1 + j4;
                byte b5 = UnsafeUtil.getByte(bArr, j4);
                if (b5 <= -65 && ((b3 != -32 || b5 >= -96) && (b3 != -19 || b5 < -96))) {
                    j4 += 2;
                    if (UnsafeUtil.getByte(bArr, j9) > -65) {
                    }
                }
                return -1;
            }
        }

        private static int unsafeEstimateConsecutiveAscii(long j3, int i3) {
            if (i3 < 16) {
                return 0;
            }
            int i4 = 8 - (((int) j3) & 7);
            int i5 = i4;
            while (i5 > 0) {
                long j4 = 1 + j3;
                if (UnsafeUtil.getByte(j3) < 0) {
                    return i4 - i5;
                }
                i5--;
                j3 = j4;
            }
            int i6 = i3 - i4;
            while (i6 >= 8 && (UnsafeUtil.getLong(j3) & Utf8.ASCII_MASK_LONG) == 0) {
                j3 += 8;
                i6 -= 8;
            }
            return i3 - i6;
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j3, int i3) {
            int i4 = 0;
            if (i3 < 16) {
                return 0;
            }
            while (i4 < i3) {
                long j4 = 1 + j3;
                if (UnsafeUtil.getByte(bArr, j3) < 0) {
                    return i4;
                }
                i4++;
                j3 = j4;
            }
            return i3;
        }

        private static int unsafeIncompleteStateFor(long j3, int i3, int i4) {
            if (i4 == 0) {
                return Utf8.incompleteStateFor(i3);
            }
            if (i4 == 1) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(j3));
            }
            if (i4 == 2) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(j3), UnsafeUtil.getByte(j3 + 1));
            }
            throw new AssertionError();
        }

        private static int unsafeIncompleteStateFor(byte[] bArr, int i3, long j3, int i4) {
            if (i4 == 0) {
                return Utf8.incompleteStateFor(i3);
            }
            if (i4 == 1) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(bArr, j3));
            }
            if (i4 == 2) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(bArr, j3), UnsafeUtil.getByte(bArr, j3 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = UnsafeUtil.getByte(bArr, i3);
                if (!DecodeUtil.isOneByte(b3)) {
                    break;
                }
                i3++;
                DecodeUtil.handleOneByte(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = UnsafeUtil.getByte(bArr, i3);
                if (DecodeUtil.isOneByte(b4)) {
                    int i9 = i7 + 1;
                    DecodeUtil.handleOneByte(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = UnsafeUtil.getByte(bArr, i8);
                        if (!DecodeUtil.isOneByte(b5)) {
                            break;
                        }
                        i8++;
                        DecodeUtil.handleOneByte(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (DecodeUtil.isTwoBytes(b4)) {
                    if (i8 >= i5) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.handleTwoBytes(b4, UnsafeUtil.getByte(bArr, i8), cArr, i7);
                    i7++;
                } else if (DecodeUtil.isThreeBytes(b4)) {
                    if (i8 >= i5 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i10 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.handleThreeBytes(b4, UnsafeUtil.getByte(bArr, i8), UnsafeUtil.getByte(bArr, i10), cArr, i7);
                    i7++;
                } else {
                    if (i8 >= i5 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = UnsafeUtil.getByte(bArr, i8);
                    int i11 = i3 + 3;
                    byte b7 = UnsafeUtil.getByte(bArr, i3 + 2);
                    i3 += 4;
                    DecodeUtil.handleFourBytes(b4, b6, b7, UnsafeUtil.getByte(bArr, i11), cArr, i7);
                    i7 += 2;
                }
            }
            return new String(cArr, 0, i7);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
            if ((i3 | i4 | ((byteBuffer.limit() - i3) - i4)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i4)));
            }
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer) + ((long) i3);
            long j3 = ((long) i4) + jAddressOffset;
            char[] cArr = new char[i4];
            int i5 = 0;
            while (jAddressOffset < j3) {
                byte b3 = UnsafeUtil.getByte(jAddressOffset);
                if (!DecodeUtil.isOneByte(b3)) {
                    break;
                }
                jAddressOffset++;
                DecodeUtil.handleOneByte(b3, cArr, i5);
                i5++;
            }
            while (jAddressOffset < j3) {
                long j4 = jAddressOffset + 1;
                byte b4 = UnsafeUtil.getByte(jAddressOffset);
                if (DecodeUtil.isOneByte(b4)) {
                    int i6 = i5 + 1;
                    DecodeUtil.handleOneByte(b4, cArr, i5);
                    while (j4 < j3) {
                        byte b5 = UnsafeUtil.getByte(j4);
                        if (!DecodeUtil.isOneByte(b5)) {
                            break;
                        }
                        j4++;
                        DecodeUtil.handleOneByte(b5, cArr, i6);
                        i6++;
                    }
                    i5 = i6;
                    jAddressOffset = j4;
                } else if (DecodeUtil.isTwoBytes(b4)) {
                    if (j4 >= j3) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jAddressOffset += 2;
                    DecodeUtil.handleTwoBytes(b4, UnsafeUtil.getByte(j4), cArr, i5);
                    i5++;
                } else if (DecodeUtil.isThreeBytes(b4)) {
                    if (j4 >= j3 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j5 = 2 + jAddressOffset;
                    jAddressOffset += 3;
                    DecodeUtil.handleThreeBytes(b4, UnsafeUtil.getByte(j4), UnsafeUtil.getByte(j5), cArr, i5);
                    i5++;
                } else {
                    if (j4 >= j3 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b6 = UnsafeUtil.getByte(j4);
                    long j6 = jAddressOffset + 3;
                    byte b7 = UnsafeUtil.getByte(2 + jAddressOffset);
                    jAddressOffset += 4;
                    DecodeUtil.handleFourBytes(b4, b6, b7, UnsafeUtil.getByte(j6), cArr, i5);
                    i5 += 2;
                }
            }
            return new String(cArr, 0, i5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        int encodeUtf8(CharSequence charSequence, byte[] bArr, int i3, int i4) {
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
                UnsafeUtil.putByte(bArr, j5, (byte) cCharAt);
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
                                    UnsafeUtil.putByte(bArr, j5, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    UnsafeUtil.putByte(bArr, j5 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j7 = j5 + 3;
                                    UnsafeUtil.putByte(bArr, j5 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j5 += 4;
                                    UnsafeUtil.putByte(bArr, j7, (byte) ((codePoint & 63) | 128));
                                    i6 = i7;
                                } else {
                                    i6 = i7;
                                }
                            }
                            throw new UnpairedSurrogateException(i6 - 1, length);
                        }
                        UnsafeUtil.putByte(bArr, j5, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j8 = j5 + 2;
                        UnsafeUtil.putByte(bArr, j5 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j5 += 3;
                        UnsafeUtil.putByte(bArr, j8, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j9 = j5 + j3;
                        UnsafeUtil.putByte(bArr, j5, (byte) ((cCharAt2 >>> 6) | 960));
                        j5 += 2;
                        UnsafeUtil.putByte(bArr, j9, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j4 = 1;
                } else {
                    UnsafeUtil.putByte(bArr, j5, (byte) cCharAt2);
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

        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j3;
            char c3;
            int i3;
            char cCharAt;
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
            long jLimit = ((long) byteBuffer.limit()) + jAddressOffset;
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
                UnsafeUtil.putByte(jPosition, (byte) cCharAt);
                i4++;
                jPosition = 1 + jPosition;
            }
            if (i4 == length) {
                byteBuffer.position((int) (jPosition - jAddressOffset));
                return;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 >= c3 || jPosition >= jLimit) {
                    if (cCharAt2 >= 2048 || jPosition > jLimit - 2) {
                        jAddressOffset = jAddressOffset;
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
                                    UnsafeUtil.putByte(jPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    jLimit = jLimit;
                                    UnsafeUtil.putByte(jPosition + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j4 = jPosition + 3;
                                    UnsafeUtil.putByte(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    UnsafeUtil.putByte(j4, (byte) ((codePoint & 63) | 128));
                                } else {
                                    i4 = i4;
                                }
                            }
                            throw new UnpairedSurrogateException(i4 - 1, length);
                        }
                        long j5 = jPosition + j3;
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j6 = jPosition + 2;
                        UnsafeUtil.putByte(j5, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        UnsafeUtil.putByte(j6, (byte) ((cCharAt2 & '?') | 128));
                        jLimit = jLimit;
                        i4 = i4;
                        j3 = 1;
                    } else {
                        long j7 = jPosition + j3;
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        UnsafeUtil.putByte(j7, (byte) ((cCharAt2 & '?') | 128));
                    }
                    i4++;
                    jAddressOffset = jAddressOffset;
                    j3 = j3;
                    jLimit = jLimit;
                    c3 = 128;
                } else {
                    UnsafeUtil.putByte(jPosition, (byte) cCharAt2);
                    jPosition += j3;
                }
                i4++;
                jAddressOffset = jAddressOffset;
                j3 = j3;
                jLimit = jLimit;
                c3 = 128;
            }
            byteBuffer.position((int) (jPosition - jAddressOffset));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0059, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(r13, r1) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(r13, r1) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int partialIsValidUtf8(int i3, byte[] bArr, int i4, int i5) {
            long j3;
            byte b3 = 0;
            if ((i4 | i5 | (bArr.length - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            long j4 = i4;
            long j5 = i5;
            if (i3 != 0) {
                if (j4 >= j5) {
                    return i3;
                }
                byte b4 = (byte) i3;
                if (b4 < -32) {
                    if (b4 >= -62) {
                        long j6 = 1 + j4;
                        if (UnsafeUtil.getByte(bArr, j4) <= -65) {
                            j4 = j6;
                        }
                    }
                    return -1;
                }
                if (b4 < -16) {
                    byte b5 = (byte) (~(i3 >> 8));
                    if (b5 == 0) {
                        long j7 = j4 + 1;
                        b5 = UnsafeUtil.getByte(bArr, j4);
                        if (j7 >= j5) {
                            return Utf8.incompleteStateFor(b4, b5);
                        }
                        j4 = j7;
                    }
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        j3 = j4 + 1;
                    }
                    return -1;
                }
                byte b6 = (byte) (~(i3 >> 8));
                if (b6 == 0) {
                    long j8 = j4 + 1;
                    b6 = UnsafeUtil.getByte(bArr, j4);
                    if (j8 >= j5) {
                        return Utf8.incompleteStateFor(b4, b6);
                    }
                    j4 = j8;
                } else {
                    b3 = (byte) (i3 >> 16);
                }
                if (b3 == 0) {
                    long j9 = j4 + 1;
                    b3 = UnsafeUtil.getByte(bArr, j4);
                    if (j9 >= j5) {
                        return Utf8.incompleteStateFor(b4, b6, b3);
                    }
                    j4 = j9;
                }
                if (b6 <= -65 && (((b4 << Ascii.f52483FS) + (b6 + 112)) >> 30) == 0 && b3 <= -65) {
                    j3 = j4 + 1;
                }
                return -1;
                j4 = j3;
            }
            return partialIsValidUtf8(bArr, j4, (int) (j5 - j4));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0062, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(r1) > (-65)) goto L57;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int partialIsValidUtf8Direct(int i3, ByteBuffer byteBuffer, int i4, int i5) {
            long j3;
            byte b3 = 0;
            if ((i4 | i5 | (byteBuffer.limit() - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer) + ((long) i4);
            long j4 = ((long) (i5 - i4)) + jAddressOffset;
            if (i3 != 0) {
                if (jAddressOffset >= j4) {
                    return i3;
                }
                byte b4 = (byte) i3;
                if (b4 < -32) {
                    if (b4 >= -62) {
                        j3 = 1 + jAddressOffset;
                    }
                    return -1;
                }
                if (b4 < -16) {
                    byte b5 = (byte) (~(i3 >> 8));
                    if (b5 == 0) {
                        long j5 = jAddressOffset + 1;
                        b5 = UnsafeUtil.getByte(jAddressOffset);
                        if (j5 >= j4) {
                            return Utf8.incompleteStateFor(b4, b5);
                        }
                        jAddressOffset = j5;
                    }
                    if (b5 <= -65 && ((b4 != -32 || b5 >= -96) && (b4 != -19 || b5 < -96))) {
                        j3 = 1 + jAddressOffset;
                    }
                    return -1;
                }
                byte b6 = (byte) (~(i3 >> 8));
                if (b6 == 0) {
                    long j6 = jAddressOffset + 1;
                    b6 = UnsafeUtil.getByte(jAddressOffset);
                    if (j6 >= j4) {
                        return Utf8.incompleteStateFor(b4, b6);
                    }
                    jAddressOffset = j6;
                } else {
                    b3 = (byte) (i3 >> 16);
                }
                if (b3 == 0) {
                    long j7 = jAddressOffset + 1;
                    b3 = UnsafeUtil.getByte(jAddressOffset);
                    if (j7 >= j4) {
                        return Utf8.incompleteStateFor(b4, b6, b3);
                    }
                    jAddressOffset = j7;
                }
                if (b6 <= -65 && (((b4 << Ascii.f52483FS) + (b6 + 112)) >> 30) == 0 && b3 <= -65) {
                    j3 = 1 + jAddressOffset;
                }
                return -1;
                jAddressOffset = j3;
            }
            return partialIsValidUtf8(jAddressOffset, (int) (j4 - jAddressOffset));
        }
    }

    static {
        processor = (!UnsafeProcessor.isAvailable() || Android.isOnAndroidDevice()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    private Utf8() {
    }

    static String decodeUtf8(ByteBuffer byteBuffer, int i3, int i4) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(byteBuffer, i3, i4);
    }

    static String decodeUtf8(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(bArr, i3, i4);
    }

    static int encode(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        return processor.encodeUtf8(charSequence, bArr, i3, i4);
    }

    static void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        processor.encodeUtf8(charSequence, byteBuffer);
    }

    static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        int iEncodedLengthGeneral = length;
        while (i3 < length) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt >= 2048) {
                iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i3);
                break;
            }
            iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
            i3++;
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iEncodedLengthGeneral) + 4294967296L));
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i3) {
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
    public static int estimateConsecutiveAscii(ByteBuffer byteBuffer, int i3, int i4) {
        int i5 = i4 - 7;
        int i6 = i3;
        while (i6 < i5 && (byteBuffer.getLong(i6) & ASCII_MASK_LONG) == 0) {
            i6 += 8;
        }
        return i6 - i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(ByteBuffer byteBuffer, int i3, int i4, int i5) {
        if (i5 == 0) {
            return incompleteStateFor(i3);
        }
        if (i5 == 1) {
            return incompleteStateFor(i3, byteBuffer.get(i4));
        }
        if (i5 == 2) {
            return incompleteStateFor(i3, byteBuffer.get(i4), byteBuffer.get(i4 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            return incompleteStateFor(b3);
        }
        if (i5 == 1) {
            return incompleteStateFor(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return incompleteStateFor(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    static boolean isValidUtf8(ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    public static boolean isValidUtf8(byte[] bArr, int i3, int i4) {
        return processor.isValidUtf8(bArr, i3, i4);
    }

    static int partialIsValidUtf8(int i3, ByteBuffer byteBuffer, int i4, int i5) {
        return processor.partialIsValidUtf8(i3, byteBuffer, i4, i5);
    }

    public static int partialIsValidUtf8(int i3, byte[] bArr, int i4, int i5) {
        return processor.partialIsValidUtf8(i3, bArr, i4, i5);
    }
}

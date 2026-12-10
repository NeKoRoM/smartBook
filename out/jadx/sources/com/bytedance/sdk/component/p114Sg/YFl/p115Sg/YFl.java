package com.bytedance.sdk.component.p114Sg.YFl.p115Sg;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class YFl implements InterfaceC5943Sg, InterfaceC5944tN, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: tN */
    private static final byte[] f63980tN = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: Sg */
    long f63981Sg;
    C5946wN YFl;

    public final AlY AlY(int i3) {
        return i3 == 0 ? AlY.f63977tN : new DSW(this, i3);
    }

    /* JADX INFO: renamed from: AlY, reason: merged with bridge method [inline-methods] */
    public YFl clone() {
        YFl yFl = new YFl();
        if (this.f63981Sg == 0) {
            return yFl;
        }
        C5946wN c5946wNYFl = this.YFl.YFl();
        yFl.YFl = c5946wNYFl;
        c5946wNYFl.DSW = c5946wNYFl;
        c5946wNYFl.f63985vc = c5946wNYFl;
        C5946wN c5946wN = this.YFl;
        while (true) {
            c5946wN = c5946wN.f63985vc;
            if (c5946wN == this.YFl) {
                yFl.f63981Sg = this.f63981Sg;
                return yFl;
            }
            yFl.YFl.DSW.YFl(c5946wN.YFl());
        }
    }

    /* JADX INFO: renamed from: Sg */
    public byte m56841Sg() {
        long j3 = this.f63981Sg;
        if (j3 == 0) {
            throw new IllegalStateException("size == 0");
        }
        C5946wN c5946wN = this.YFl;
        int i3 = c5946wN.f63983Sg;
        int i4 = c5946wN.f63984tN;
        int i5 = i3 + 1;
        byte b3 = c5946wN.YFl[i3];
        this.f63981Sg = j3 - 1;
        if (i5 == i4) {
            this.YFl = c5946wN.m56848Sg();
            C5945vc.YFl(c5946wN);
        } else {
            c5946wN.f63983Sg = i5;
        }
        return b3;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56842Sg(int i3) {
        C5946wN c5946wNM56845tN = m56845tN(1);
        byte[] bArr = c5946wNM56845tN.YFl;
        int i4 = c5946wNM56845tN.f63984tN;
        c5946wNM56845tN.f63984tN = i4 + 1;
        bArr[i4] = (byte) i3;
        this.f63981Sg++;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56843Sg(long j3) {
        if (j3 == 0) {
            return m56842Sg(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j3)) / 4) + 1;
        C5946wN c5946wNM56845tN = m56845tN(iNumberOfTrailingZeros);
        byte[] bArr = c5946wNM56845tN.YFl;
        int i3 = c5946wNM56845tN.f63984tN;
        for (int i4 = (i3 + iNumberOfTrailingZeros) - 1; i4 >= i3; i4--) {
            bArr[i4] = f63980tN[(int) (15 & j3)];
            j3 >>>= 4;
        }
        c5946wNM56845tN.f63984tN += iNumberOfTrailingZeros;
        this.f63981Sg += (long) iNumberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56844Sg(byte[] bArr, int i3, int i4) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j3 = i4;
        NjR.YFl(bArr.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            C5946wN c5946wNM56845tN = m56845tN(1);
            int iMin = Math.min(i5 - i3, 8192 - c5946wNM56845tN.f63984tN);
            System.arraycopy(bArr, i3, c5946wNM56845tN.YFl, c5946wNM56845tN.f63984tN, iMin);
            i3 += iMin;
            c5946wNM56845tN.f63984tN += iMin;
        }
        this.f63981Sg += j3;
        return this;
    }

    public int YFl(byte[] bArr, int i3, int i4) {
        NjR.YFl(bArr.length, i3, i4);
        C5946wN c5946wN = this.YFl;
        if (c5946wN == null) {
            return -1;
        }
        int iMin = Math.min(i4, c5946wN.f63984tN - c5946wN.f63983Sg);
        System.arraycopy(c5946wN.YFl, c5946wN.f63983Sg, bArr, i3, iMin);
        int i5 = c5946wN.f63983Sg + iMin;
        c5946wN.f63983Sg = i5;
        this.f63981Sg -= (long) iMin;
        if (i5 == c5946wN.f63984tN) {
            this.YFl = c5946wN.m56848Sg();
            C5945vc.YFl(c5946wN);
        }
        return iMin;
    }

    public YFl YFl(int i3) {
        if (i3 < 128) {
            m56842Sg(i3);
        } else if (i3 < 2048) {
            m56842Sg((i3 >> 6) | PsExtractor.AUDIO_STREAM);
            m56842Sg((i3 & 63) | 128);
        } else if (i3 < 65536) {
            if (i3 < 55296 || i3 > 57343) {
                m56842Sg((i3 >> 12) | 224);
                m56842Sg(((i3 >> 6) & 63) | 128);
                m56842Sg((i3 & 63) | 128);
            } else {
                m56842Sg(63);
            }
        } else {
            if (i3 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i3));
            }
            m56842Sg((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            m56842Sg(((i3 >> 12) & 63) | 128);
            m56842Sg(((i3 >> 6) & 63) | 128);
            m56842Sg((i3 & 63) | 128);
        }
        return this;
    }

    public YFl YFl(String str) {
        return YFl(str, 0, str.length());
    }

    public YFl YFl(String str, int i3, int i4) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i3)));
        }
        if (i4 < i3) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i4 + " < " + i3);
        }
        if (i4 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i4 + " > " + str.length());
        }
        while (i3 < i4) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 128) {
                C5946wN c5946wNM56845tN = m56845tN(1);
                byte[] bArr = c5946wNM56845tN.YFl;
                int i5 = c5946wNM56845tN.f63984tN - i3;
                int iMin = Math.min(i4, 8192 - i5);
                int i6 = i3 + 1;
                bArr[i3 + i5] = (byte) cCharAt2;
                while (true) {
                    i3 = i6;
                    if (i3 >= iMin || (cCharAt = str.charAt(i3)) >= 128) {
                        break;
                    }
                    i6 = i3 + 1;
                    bArr[i3 + i5] = (byte) cCharAt;
                }
                int i7 = c5946wNM56845tN.f63984tN;
                int i8 = (i5 + i3) - i7;
                c5946wNM56845tN.f63984tN = i7 + i8;
                this.f63981Sg += (long) i8;
            } else {
                if (cCharAt2 < 2048) {
                    m56842Sg((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    m56842Sg((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    m56842Sg((cCharAt2 >> '\f') | 224);
                    m56842Sg(((cCharAt2 >> 6) & 63) | 128);
                    m56842Sg((cCharAt2 & '?') | 128);
                } else {
                    int i9 = i3 + 1;
                    char cCharAt3 = i9 < i4 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        m56842Sg(63);
                        i3 = i9;
                    } else {
                        int i10 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        m56842Sg((i10 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        m56842Sg(((i10 >> 12) & 63) | 128);
                        m56842Sg(((i10 >> 6) & 63) | 128);
                        m56842Sg((i10 & 63) | 128);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
        return this;
    }

    public YFl YFl(String str, int i3, int i4, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i3 < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i3)));
        }
        if (i4 < i3) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i4 + " < " + i3);
        }
        if (i4 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i4 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(NjR.YFl)) {
            return YFl(str, i3, i4);
        }
        byte[] bytes = str.substring(i3, i4).getBytes(charset);
        return m56844Sg(bytes, 0, bytes.length);
    }

    public String YFl(long j3, Charset charset) throws EOFException {
        NjR.YFl(this.f63981Sg, 0L, j3);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j3 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j3)));
        }
        if (j3 == 0) {
            return "";
        }
        C5946wN c5946wN = this.YFl;
        int i3 = c5946wN.f63983Sg;
        if (((long) i3) + j3 > c5946wN.f63984tN) {
            return new String(YFl(j3), charset);
        }
        String str = new String(c5946wN.YFl, i3, (int) j3, charset);
        int i4 = (int) (((long) c5946wN.f63983Sg) + j3);
        c5946wN.f63983Sg = i4;
        this.f63981Sg -= j3;
        if (i4 == c5946wN.f63984tN) {
            this.YFl = c5946wN.m56848Sg();
            C5945vc.YFl(c5946wN);
        }
        return str;
    }

    public void YFl(byte[] bArr) throws EOFException {
        int i3 = 0;
        while (i3 < bArr.length) {
            int iYFl = YFl(bArr, i3, bArr.length - i3);
            if (iYFl == -1) {
                throw new EOFException();
            }
            i3 += iYFl;
        }
    }

    public boolean YFl() {
        return this.f63981Sg == 0;
    }

    public byte[] YFl(long j3) throws EOFException {
        NjR.YFl(this.f63981Sg, 0L, j3);
        if (j3 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j3)));
        }
        byte[] bArr = new byte[(int) j3];
        YFl(bArr);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YFl)) {
            return false;
        }
        YFl yFl = (YFl) obj;
        long j3 = this.f63981Sg;
        if (j3 != yFl.f63981Sg) {
            return false;
        }
        long j4 = 0;
        if (j3 == 0) {
            return true;
        }
        C5946wN c5946wN = this.YFl;
        C5946wN c5946wN2 = yFl.YFl;
        int i3 = c5946wN.f63983Sg;
        int i4 = c5946wN2.f63983Sg;
        while (j4 < this.f63981Sg) {
            long jMin = Math.min(c5946wN.f63984tN - i3, c5946wN2.f63984tN - i4);
            int i5 = 0;
            while (i5 < jMin) {
                int i6 = i3 + 1;
                int i7 = i4 + 1;
                if (c5946wN.YFl[i3] != c5946wN2.YFl[i4]) {
                    return false;
                }
                i5++;
                i3 = i6;
                i4 = i7;
            }
            if (i3 == c5946wN.f63984tN) {
                c5946wN = c5946wN.f63985vc;
                i3 = c5946wN.f63983Sg;
            }
            if (i4 == c5946wN2.f63984tN) {
                c5946wN2 = c5946wN2.f63985vc;
                i4 = c5946wN2.f63983Sg;
            }
            j4 += jMin;
        }
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        C5946wN c5946wN = this.YFl;
        if (c5946wN == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i4 = c5946wN.f63984tN;
            for (int i5 = c5946wN.f63983Sg; i5 < i4; i5++) {
                i3 = (i3 * 31) + c5946wN.YFl[i5];
            }
            c5946wN = c5946wN.f63985vc;
        } while (c5946wN != this.YFl);
        return i3;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C5946wN c5946wN = this.YFl;
        if (c5946wN == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c5946wN.f63984tN - c5946wN.f63983Sg);
        byteBuffer.put(c5946wN.YFl, c5946wN.f63983Sg, iMin);
        int i3 = c5946wN.f63983Sg + iMin;
        c5946wN.f63983Sg = i3;
        this.f63981Sg -= (long) iMin;
        if (i3 == c5946wN.f63984tN) {
            this.YFl = c5946wN.m56848Sg();
            C5945vc.YFl(c5946wN);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: tN */
    C5946wN m56845tN(int i3) {
        if (i3 <= 0 || i3 > 8192) {
            throw new IllegalArgumentException();
        }
        C5946wN c5946wN = this.YFl;
        if (c5946wN != null) {
            C5946wN c5946wN2 = c5946wN.DSW;
            return (c5946wN2.f63984tN + i3 > 8192 || !c5946wN2.f63986wN) ? c5946wN2.YFl(C5945vc.YFl()) : c5946wN2;
        }
        C5946wN c5946wNYFl = C5945vc.YFl();
        this.YFl = c5946wNYFl;
        c5946wNYFl.DSW = c5946wNYFl;
        c5946wNYFl.f63985vc = c5946wNYFl;
        return c5946wNYFl;
    }

    /* JADX INFO: renamed from: tN */
    public String m56846tN() {
        try {
            return YFl(this.f63981Sg, NjR.YFl);
        } catch (EOFException e3) {
            throw new AssertionError(e3);
        }
    }

    public String toString() {
        return m56847wN().toString();
    }

    /* JADX INFO: renamed from: wN */
    public final AlY m56847wN() {
        long j3 = this.f63981Sg;
        if (j3 <= 2147483647L) {
            return AlY((int) j3);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f63981Sg);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            C5946wN c5946wNM56845tN = m56845tN(1);
            int iMin = Math.min(i3, 8192 - c5946wNM56845tN.f63984tN);
            byteBuffer.get(c5946wNM56845tN.YFl, c5946wNM56845tN.f63984tN, iMin);
            i3 -= iMin;
            c5946wNM56845tN.f63984tN += iMin;
        }
        this.f63981Sg += (long) iRemaining;
        return iRemaining;
    }
}

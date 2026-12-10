package com.mbridge.msdk.foundation.tools;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.nio.charset.StandardCharsets;
import okio.Utf8;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.q */
/* JADX INFO: loaded from: classes14.dex */
public final class C16519q {

    /* JADX INFO: renamed from: a */
    public byte[] f123637a;

    /* JADX INFO: renamed from: b */
    public int f123638b;

    /* JADX INFO: renamed from: c */
    private char[] f123639c;

    public C16519q(int i3) {
        this(new byte[i3], 0);
    }

    public C16519q(byte[] bArr) {
        this(bArr, 0);
    }

    public C16519q(byte[] bArr, int i3) {
        this.f123639c = null;
        this.f123637a = bArr;
        this.f123638b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static int m113152a(String str) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                i4++;
            } else if (cCharAt < 2048) {
                i4 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i4 += 3;
            } else {
                i3 += 2;
                i4 += 4;
            }
            i3 = i5;
        }
        return i4;
    }

    /* JADX INFO: renamed from: c */
    private long m113153c(int i3) {
        byte[] bArr = this.f123637a;
        int i4 = i3 + 6;
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i4]) & 255) << 48) | (((long) bArr[i3 + 7]) << 56);
    }

    /* JADX INFO: renamed from: a */
    public final byte m113154a() {
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        this.f123638b = i3 + 1;
        return bArr[i3];
    }

    /* JADX INFO: renamed from: a */
    final long m113155a(int i3, int i4) {
        long jM113153c = 0;
        if (i4 <= 0) {
            return 0L;
        }
        int i5 = i4 >> 3;
        int i6 = i4 & 7;
        int i7 = 0;
        int i8 = i3;
        for (int i9 = 0; i9 < i5; i9++) {
            jM113153c ^= m113153c(i8);
            i8 += 8;
        }
        int i10 = i6 << 3;
        while (i7 < i10) {
            jM113153c ^= (((long) this.f123637a[i8]) & 255) << i7;
            i7 += 8;
            i8++;
        }
        int i11 = (i3 & 7) << 3;
        return (jM113153c >>> (64 - i11)) | (jM113153c << i11);
    }

    /* JADX INFO: renamed from: a */
    public final String m113156a(int i3) {
        String str;
        if (i3 < 0) {
            return null;
        }
        if (i3 == 0) {
            return "";
        }
        if (i3 > 2048) {
            str = new String(this.f123637a, this.f123638b, i3, StandardCharsets.UTF_8);
        } else {
            char[] cArr = this.f123639c;
            if (cArr == null) {
                if (i3 <= 256) {
                    this.f123639c = new char[256];
                } else {
                    this.f123639c = new char[C13781a.f101803n];
                }
            } else if (cArr.length < i3) {
                this.f123639c = new char[C13781a.f101803n];
            }
            char[] cArr2 = this.f123639c;
            byte[] bArr = this.f123637a;
            int i4 = this.f123638b;
            int i5 = i4 + i3;
            int i6 = 0;
            while (i4 < i5) {
                int i7 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 > 0) {
                    cArr2[i6] = (char) b3;
                    i6++;
                    i4 = i7;
                } else if (b3 < -32) {
                    i4 += 2;
                    cArr2[i6] = (char) ((bArr[i7] & Utf8.REPLACEMENT_BYTE) | ((b3 & Ascii.f52492US) << 6));
                    i6++;
                } else if (b3 < -16) {
                    int i8 = i4 + 2;
                    i4 += 3;
                    cArr2[i6] = (char) (((bArr[i7] & Utf8.REPLACEMENT_BYTE) << 6) | ((b3 & Ascii.f52489SI) << 12) | (bArr[i8] & Utf8.REPLACEMENT_BYTE));
                    i6++;
                } else {
                    byte b4 = bArr[i7];
                    int i9 = i4 + 3;
                    byte b5 = bArr[i4 + 2];
                    i4 += 4;
                    int i10 = ((b4 & Utf8.REPLACEMENT_BYTE) << 12) | ((b3 & 7) << 18) | ((b5 & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i9] & Utf8.REPLACEMENT_BYTE);
                    int i11 = i6 + 1;
                    cArr2[i6] = (char) ((i10 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                    i6 += 2;
                    cArr2[i11] = (char) ((i10 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                }
            }
            if (i4 > i5) {
                throw new IllegalArgumentException("Invalid String");
            }
            str = new String(cArr2, 0, i6);
        }
        this.f123638b += i3;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m113157a(byte b3) {
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        this.f123638b = i3 + 1;
        bArr[i3] = b3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113158a(int i3, long j3) {
        byte[] bArr = this.f123637a;
        bArr[i3] = (byte) j3;
        bArr[i3 + 1] = (byte) (j3 >> 8);
        bArr[i3 + 2] = (byte) (j3 >> 16);
        bArr[i3 + 3] = (byte) (j3 >> 24);
        bArr[i3 + 4] = (byte) (j3 >> 32);
        bArr[i3 + 5] = (byte) (j3 >> 40);
        bArr[i3 + 6] = (byte) (j3 >> 48);
        bArr[i3 + 7] = (byte) (j3 >> 56);
    }

    /* JADX INFO: renamed from: a */
    public final void m113159a(long j3) {
        m113158a(this.f123638b, j3);
        this.f123638b += 8;
    }

    /* JADX INFO: renamed from: a */
    public final void m113160a(short s2) {
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        int i4 = i3 + 1;
        this.f123638b = i4;
        bArr[i3] = (byte) s2;
        this.f123638b = i3 + 2;
        bArr[i4] = (byte) (s2 >> 8);
    }

    /* JADX INFO: renamed from: a */
    public final void m113161a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.f123637a, this.f123638b, length);
            this.f123638b += length;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m113162b() {
        long jM113153c = m113153c(this.f123638b);
        this.f123638b += 8;
        return jM113153c;
    }

    /* JADX INFO: renamed from: b */
    public final void m113163b(int i3) {
        byte[] bArr = this.f123637a;
        int i4 = this.f123638b;
        int i5 = i4 + 1;
        this.f123638b = i5;
        bArr[i4] = (byte) i3;
        int i6 = i4 + 2;
        this.f123638b = i6;
        bArr[i5] = (byte) (i3 >> 8);
        int i7 = i4 + 3;
        this.f123638b = i7;
        bArr[i6] = (byte) (i3 >> 16);
        this.f123638b = i4 + 4;
        bArr[i7] = (byte) (i3 >> 24);
    }

    /* JADX INFO: renamed from: b */
    public final void m113164b(int i3, int i4) {
        byte[] bArr = this.f123637a;
        bArr[i3] = (byte) i4;
        bArr[i3 + 1] = (byte) (i4 >> 8);
        bArr[i3 + 2] = (byte) (i4 >> 16);
        bArr[i3 + 3] = (byte) (i4 >> 24);
    }

    /* JADX INFO: renamed from: b */
    public final void m113165b(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            char cCharAt = str.charAt(i4);
            if (cCharAt < 128) {
                bArr[i3] = (byte) cCharAt;
                i3++;
            } else if (cCharAt < 2048) {
                int i6 = i3 + 1;
                bArr[i3] = (byte) ((cCharAt >>> 6) | PsExtractor.AUDIO_STREAM);
                i3 += 2;
                bArr[i6] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                bArr[i3] = (byte) ((cCharAt >>> '\f') | 224);
                int i7 = i3 + 2;
                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i3 += 3;
                bArr[i7] = (byte) ((cCharAt & '?') | 128);
            } else {
                i4 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i5)) - 56613888;
                bArr[i3] = (byte) ((iCharAt >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i3 + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i8 = i3 + 3;
                bArr[i3 + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i3 += 4;
                bArr[i8] = (byte) ((iCharAt & 63) | 128);
            }
            i4 = i5;
        }
        this.f123638b = i3;
    }

    /* JADX INFO: renamed from: c */
    public final int m113166c() {
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        int i4 = i3 + 1;
        this.f123638b = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.f123638b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        int i8 = i3 + 3;
        this.f123638b = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 16);
        this.f123638b = i3 + 4;
        return (bArr[i8] << Ascii.CAN) | i9;
    }

    /* JADX INFO: renamed from: d */
    public final short m113167d() {
        byte[] bArr = this.f123637a;
        int i3 = this.f123638b;
        int i4 = i3 + 1;
        this.f123638b = i4;
        int i5 = bArr[i3] & 255;
        this.f123638b = i3 + 2;
        return (short) ((bArr[i4] << 8) | i5);
    }
}

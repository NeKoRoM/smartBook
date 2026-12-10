package kotlin.reflect.jvm.internal.impl.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes9.dex */
final class Utf8 {
    /* JADX INFO: renamed from: a */
    private static int m156025a(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    private static int m156026b(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    /* JADX INFO: renamed from: c */
    private static int m156027c(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    /* JADX INFO: renamed from: d */
    private static int m156028d(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            return m156025a(b3);
        }
        if (i5 == 1) {
            return m156026b(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return m156027c(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m156029e(byte[] bArr) {
        return m156030f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m156030f(byte[] bArr, int i3, int i4) {
        return m156032h(bArr, i3, i4) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r7[r8] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r7[r8] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r7[r6] > (-65)) goto L53;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m156031g(int i3, byte[] bArr, int i4, int i5) {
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
                        return m156026b(b4, b6);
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
                    return m156026b(b4, b7);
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
                    return m156027c(b4, b7, b8);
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
        return m156032h(bArr, i4, i5);
    }

    /* JADX INFO: renamed from: h */
    public static int m156032h(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] >= 0) {
            i3++;
        }
        if (i3 >= i4) {
            return 0;
        }
        return m156033i(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: i */
    private static int m156033i(byte[] bArr, int i3, int i4) {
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
                        return m156028d(bArr, i5, i4);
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
                    return m156028d(bArr, i5, i4);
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
}

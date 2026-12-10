package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.I0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8141I0 {
    public static byte[] A00;
    public static int[] A01;
    public static String[] A02 = {"7qWbIEvBgxUK", "iTlfKShG9zO5ZRqYxtbaM4RphnykoUGv", "Uq11wv6IUSK", "YCM8sGoUaU1jmh1j15M2qS0LMIJaOlkx", "GR15E", "i8TDSij3C3k", "QUMaHxNL7n7lIQoV2xHOKk", "NAQqKhMrOserh0jW3K8lxYdSIBMoHwEI"};
    public static final byte[] A03;
    public static final float[] A04;
    public static final Object A05;

    /* JADX WARN: Code duplicated, block: B:101:0x0228 A[LOOP:0: B:99:0x0223->B:101:0x0228, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:55:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f A[PHI: r0 r1 r7
      0x013f: PHI (r0v56 int) = (r0v53 int), (r0v58 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r1v29 int) = (r1v24 int), (r1v31 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r7v10 int) = (r7v7 int), (r7v12 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:80:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0192  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e0 A[DONT_INVERT, PHI: r0 r1 r7
      0x01e0: PHI (r0v54 int) = (r0v53 int), (r0v58 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r1v25 int) = (r1v24 int), (r1v31 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r7v8 int) = (r7v7 int), (r7v12 int) binds: [B:85:0x01dc, B:61:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x0215  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C8140Hz A06(byte[] bArr, int i3, int i4) {
        boolean zA0A;
        int i5;
        int i6;
        int i7;
        int iA04;
        int iA05;
        boolean zA0A2;
        int iA06;
        String[] strArr;
        long j3;
        int i8;
        boolean zA0A3;
        int i9;
        int i10;
        float f3;
        int iA07;
        float[] fArr;
        int iA08;
        int iA09;
        String[] strArr2;
        int iA010;
        int iA011;
        int iA012;
        int i11;
        int i12;
        C8146I5 c8146i5 = new C8146I5(bArr, i3, i4);
        c8146i5.A07(8);
        int iA013 = c8146i5.A05(8);
        c8146i5.A07(16);
        int iA014 = c8146i5.A04();
        int iA015 = 1;
        boolean zA0A4 = false;
        if (iA013 == 100 || iA013 == 110 || iA013 == 122) {
            iA015 = c8146i5.A04();
            zA0A4 = iA015 == 3 ? c8146i5.A0A() : false;
            c8146i5.A04();
            c8146i5.A04();
            c8146i5.A06();
            zA0A = c8146i5.A0A();
            if (A02[6].length() == 28) {
                throw new RuntimeException();
            }
            String[] strArr3 = A02;
            strArr3[5] = "wfbo4WdyqV5";
            strArr3[2] = "94OP3v8F5p8";
            if (zA0A) {
                if (iA015 != 3) {
                    i5 = 8;
                } else {
                    i5 = 12;
                }
                for (i6 = 0; i6 < i5; i6++) {
                    if (c8146i5.A0A()) {
                        if (i6 < 6) {
                            i7 = 16;
                        } else {
                            i7 = 64;
                        }
                        A09(c8146i5, i7);
                    }
                }
            }
            int iA016 = c8146i5.A04() + 4;
            iA04 = c8146i5.A04();
            iA05 = 0;
            zA0A2 = false;
            if (iA04 == 0) {
                iA05 = c8146i5.A04() + 4;
            } else if (iA04 == 1) {
                zA0A2 = c8146i5.A0A();
                c8146i5.A03();
                c8146i5.A03();
                iA06 = c8146i5.A04();
                strArr = A02;
                if (strArr[5].length() == strArr[2].length()) {
                    String[] strArr4 = A02;
                    strArr4[1] = "wXxLvGkTaCXFIuF2CrmfIX51pK85OuFI";
                    strArr4[3] = "vGcqn5WXR3k5d8dbJ9P1g3SXUfD3IftI";
                    j3 = iA06;
                    for (i8 = 0; i8 < j3; i8++) {
                        c8146i5.A04();
                    }
                }
            }
            c8146i5.A04();
            c8146i5.A06();
            int iA017 = c8146i5.A04() + 1;
            int iA018 = c8146i5.A04() + 1;
            zA0A3 = c8146i5.A0A();
            int i13 = (2 - (zA0A3 ? 1 : 0)) * iA018;
            if (!zA0A3) {
                c8146i5.A06();
            }
            c8146i5.A06();
            i9 = iA017 * 16;
            i10 = i13 * 16;
            if (c8146i5.A0A()) {
                int iA019 = c8146i5.A04();
                strArr2 = A02;
                if (strArr2[5].length() != strArr2[2].length()) {
                    A02[7] = "NccaKDAKXBeYwA3h3PGCDTzIaCVlHOwy";
                    iA010 = c8146i5.A04();
                    iA011 = c8146i5.A04();
                    iA012 = c8146i5.A04();
                    if (iA015 == 0) {
                        i11 = 1;
                        i12 = 2 - (zA0A3 ? 1 : 0);
                    } else {
                        if (iA015 == 3) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        i12 = (2 - (zA0A3 ? 1 : 0)) * (iA015 == 1 ? 2 : 1);
                    }
                } else {
                    A02[7] = "NJXAze39VMcPW1rS6Hs2IFfOp1R86yPU";
                    iA010 = c8146i5.A04();
                    iA011 = c8146i5.A04();
                    iA012 = c8146i5.A04();
                    if (iA015 == 0) {
                        i11 = 1;
                        i12 = 2 - (zA0A3 ? 1 : 0);
                    } else {
                        if (iA015 == 3) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        i12 = (2 - (zA0A3 ? 1 : 0)) * (iA015 == 1 ? 2 : 1);
                    }
                }
                i9 -= (iA019 + iA010) * i11;
                i10 -= (iA011 + iA012) * i12;
            }
            f3 = 1.0f;
            if (c8146i5.A0A() && c8146i5.A0A()) {
                iA07 = c8146i5.A05(8);
                if (iA07 == 255) {
                    iA08 = c8146i5.A05(16);
                    iA09 = c8146i5.A05(16);
                    if (iA08 != 0 && iA09 != 0) {
                        f3 = iA08 / iA09;
                    }
                } else if (iA07 < A04.length) {
                    fArr = A04;
                    if (A02[7].charAt(0) != 'N') {
                        throw new RuntimeException();
                    }
                    String[] strArr5 = A02;
                    strArr5[5] = "tinaA5yACMB";
                    strArr5[2] = "lFjaBxYjVfc";
                    f3 = fArr[iA07];
                } else {
                    Log.w(A07(0, 11, 52), A07(11, 35, 117) + iA07);
                }
            }
            return new C8140Hz(iA014, i9, i10, f3, zA0A4, zA0A3, iA016, iA04, iA05, zA0A2);
        }
        if (A02[6].length() != 28) {
            A02[7] = "NtNAdXJh6t2g7Pbo04GbjidImmETcndF";
            if (iA013 == 244 || iA013 == 44 || iA013 == 83 || iA013 == 86 || iA013 == 118 || iA013 == 128) {
                iA015 = c8146i5.A04();
                if (iA015 == 3) {
                }
                c8146i5.A04();
                c8146i5.A04();
                c8146i5.A06();
                zA0A = c8146i5.A0A();
                if (A02[6].length() == 28) {
                    throw new RuntimeException();
                }
                String[] strArr6 = A02;
                strArr6[5] = "wfbo4WdyqV5";
                strArr6[2] = "94OP3v8F5p8";
                if (zA0A) {
                    if (iA015 != 3) {
                        i5 = 8;
                    } else {
                        i5 = 12;
                    }
                    while (i6 < i5) {
                        if (c8146i5.A0A()) {
                            if (i6 < 6) {
                                i7 = 16;
                            } else {
                                i7 = 64;
                            }
                            A09(c8146i5, i7);
                        }
                    }
                }
            } else {
                String[] strArr7 = A02;
                if (strArr7[5].length() != strArr7[2].length()) {
                    throw new RuntimeException();
                }
                A02[7] = "NxWvGXn0hRg48TcTWmDqOrJrkhvriMf4";
                if (iA013 == 138) {
                    iA015 = c8146i5.A04();
                    if (iA015 == 3) {
                    }
                    c8146i5.A04();
                    c8146i5.A04();
                    c8146i5.A06();
                    zA0A = c8146i5.A0A();
                    if (A02[6].length() == 28) {
                        throw new RuntimeException();
                    }
                    String[] strArr8 = A02;
                    strArr8[5] = "wfbo4WdyqV5";
                    strArr8[2] = "94OP3v8F5p8";
                    if (zA0A) {
                        if (iA015 != 3) {
                            i5 = 8;
                        } else {
                            i5 = 12;
                        }
                        while (i6 < i5) {
                            if (c8146i5.A0A()) {
                                if (i6 < 6) {
                                    i7 = 16;
                                } else {
                                    i7 = 64;
                                }
                                A09(c8146i5, i7);
                            }
                        }
                    }
                }
            }
            int iA0110 = c8146i5.A04() + 4;
            iA04 = c8146i5.A04();
            iA05 = 0;
            zA0A2 = false;
            if (iA04 == 0) {
                iA05 = c8146i5.A04() + 4;
            } else if (iA04 == 1) {
                zA0A2 = c8146i5.A0A();
                c8146i5.A03();
                c8146i5.A03();
                iA06 = c8146i5.A04();
                strArr = A02;
                if (strArr[5].length() == strArr[2].length()) {
                    String[] strArr9 = A02;
                    strArr9[1] = "wXxLvGkTaCXFIuF2CrmfIX51pK85OuFI";
                    strArr9[3] = "vGcqn5WXR3k5d8dbJ9P1g3SXUfD3IftI";
                    j3 = iA06;
                    while (i8 < j3) {
                        c8146i5.A04();
                    }
                }
            }
            c8146i5.A04();
            c8146i5.A06();
            int iA0111 = c8146i5.A04() + 1;
            int iA0112 = c8146i5.A04() + 1;
            zA0A3 = c8146i5.A0A();
            int i14 = (2 - (zA0A3 ? 1 : 0)) * iA0112;
            if (!zA0A3) {
                c8146i5.A06();
            }
            c8146i5.A06();
            i9 = iA0111 * 16;
            i10 = i14 * 16;
            if (c8146i5.A0A()) {
                int iA0113 = c8146i5.A04();
                strArr2 = A02;
                if (strArr2[5].length() != strArr2[2].length()) {
                    A02[7] = "NccaKDAKXBeYwA3h3PGCDTzIaCVlHOwy";
                    iA010 = c8146i5.A04();
                    iA011 = c8146i5.A04();
                    iA012 = c8146i5.A04();
                    if (iA015 == 0) {
                        i11 = 1;
                        i12 = 2 - (zA0A3 ? 1 : 0);
                    } else {
                        if (iA015 == 3) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        i12 = (2 - (zA0A3 ? 1 : 0)) * (iA015 == 1 ? 2 : 1);
                    }
                } else {
                    A02[7] = "NJXAze39VMcPW1rS6Hs2IFfOp1R86yPU";
                    iA010 = c8146i5.A04();
                    iA011 = c8146i5.A04();
                    iA012 = c8146i5.A04();
                    if (iA015 == 0) {
                        i11 = 1;
                        i12 = 2 - (zA0A3 ? 1 : 0);
                    } else {
                        if (iA015 == 3) {
                            i11 = 1;
                        } else {
                            i11 = 2;
                        }
                        i12 = (2 - (zA0A3 ? 1 : 0)) * (iA015 == 1 ? 2 : 1);
                    }
                }
                i9 -= (iA0113 + iA010) * i11;
                i10 -= (iA011 + iA012) * i12;
            }
            f3 = 1.0f;
            if (c8146i5.A0A()) {
                iA07 = c8146i5.A05(8);
                if (iA07 == 255) {
                    iA08 = c8146i5.A05(16);
                    iA09 = c8146i5.A05(16);
                    if (iA08 != 0) {
                        f3 = iA08 / iA09;
                    }
                } else if (iA07 < A04.length) {
                    fArr = A04;
                    if (A02[7].charAt(0) != 'N') {
                        throw new RuntimeException();
                    }
                    String[] strArr10 = A02;
                    strArr10[5] = "tinaA5yACMB";
                    strArr10[2] = "lFjaBxYjVfc";
                    f3 = fArr[iA07];
                } else {
                    Log.w(A07(0, 11, 52), A07(11, 35, 117) + iA07);
                }
            }
            return new C8140Hz(iA014, i9, i10, f3, zA0A4, zA0A3, iA0110, iA04, iA05, zA0A2);
        }
        throw new RuntimeException();
    }

    public static String A07(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A00 = new byte[]{-35, -16, -5, -28, -3, -8, 3, -28, 3, -8, -5, 37, 62, 53, 72, 64, 53, 51, 68, 53, 52, -16, 49, 67, 64, 53, 51, 68, 47, 66, 49, 68, 57, Utf8.REPLACEMENT_BYTE, 47, 57, 52, 51, -16, 70, 49, 60, 69, 53, 10, -16, 78, 65, 60, 61, 71, 7, 57, 78, 59, -19, -32, -37, -36, -26, -90, -33, -36, -19, -38};
    }

    static {
        A08();
        A03 = new byte[]{0, 0, 0, 1};
        A04 = new float[]{1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
        A05 = new Object();
        A01 = new int[10];
    }

    public static int A00(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 126) >> 1;
    }

    public static int A01(byte[] bArr, int i3) {
        return bArr[i3 + 3] & Ascii.f52492US;
    }

    public static int A02(byte[] bArr, int i3) {
        int i4;
        synchronized (A05) {
            int scratchEscapeCount = 0;
            int i5 = 0;
            while (scratchEscapeCount < i3) {
                scratchEscapeCount = A03(bArr, scratchEscapeCount, i3);
                if (scratchEscapeCount < i3) {
                    if (A01.length <= i5) {
                        A01 = Arrays.copyOf(A01, A01.length * 2);
                    }
                    A01[i5] = scratchEscapeCount;
                    scratchEscapeCount += 3;
                    i5++;
                }
            }
            i4 = i3 - i5;
            int unescapedPosition = 0;
            int escapedPosition = 0;
            for (int unescapedLength = 0; unescapedLength < i5; unescapedLength++) {
                int scratchEscapeCount2 = A01[unescapedLength];
                int scratchEscapeCount3 = scratchEscapeCount2 - unescapedPosition;
                System.arraycopy(bArr, unescapedPosition, bArr, escapedPosition, scratchEscapeCount3);
                int escapedPosition2 = escapedPosition + scratchEscapeCount3;
                int position = escapedPosition2 + 1;
                bArr[escapedPosition2] = 0;
                escapedPosition = position + 1;
                bArr[position] = 0;
                unescapedPosition += scratchEscapeCount3 + 3;
            }
            System.arraycopy(bArr, unescapedPosition, bArr, escapedPosition, i4 - escapedPosition);
        }
        return i4;
    }

    public static int A03(byte[] bArr, int i3, int i4) {
        while (i3 < i) {
            int i5 = bArr[i3];
            if (i5 == 0) {
                int i6 = i3 + 1;
                if (bArr[i6] == 0) {
                    int i7 = i3 + 2;
                    if (bArr[i7] == 3) {
                        return i3;
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x003b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX WARN: Code duplicated, block: B:24:0x0037  */
    /* JADX WARN: Code duplicated, block: B:27:0x003d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x0107  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x012b  */
    public static int A04(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5;
        int i6;
        boolean z2;
        int length;
        int length2;
        int length3;
        boolean z3;
        int length4;
        byte b3;
        int iCharAt;
        int length5;
        int length6;
        int length7;
        byte b4;
        int length8;
        int length9;
        int i7;
        int length10;
        int length11;
        int length12;
        int length13;
        int length14;
        int length15;
        int length16;
        int i8;
        int length17;
        int length18;
        int i9 = i4 - i3;
        AbstractC8120Hf.A04(i9 >= 0);
        if (i9 == 0) {
            return i4;
        }
        if (zArr != null) {
            if (zArr[0]) {
                A0B(zArr);
                int length19 = i3 - 3;
                return length19;
            }
            if (i9 > 1) {
                boolean z4 = zArr[1];
                String[] strArr = A02;
                String str = strArr[5];
                String str2 = strArr[2];
                int length20 = str.length();
                int length21 = str2.length();
                if (length20 == length21) {
                    A02[7] = "Ni0kxaOxqNIZgR2GcCdcpUbwVlUuywv5";
                    if (z4) {
                        int length22 = bArr[i3];
                        if (length22 == 1) {
                            A0B(zArr);
                            int length23 = i3 - 2;
                            return length23;
                        }
                    }
                }
            }
            if (i9 > 2 && zArr[2]) {
                int length24 = bArr[i3];
                if (length24 == 0) {
                    int length25 = i3 + 1;
                    byte b5 = bArr[length25];
                    if (A02[6].length() == 28) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A02;
                    strArr2[5] = "67jIVVO4YK7";
                    strArr2[2] = "OZB6s3xcjoq";
                    if (b5 == 1) {
                        A0B(zArr);
                        int length26 = i3 - 1;
                        return length26;
                    }
                }
            }
            i5 = i4 - 1;
            i6 = i3 + 2;
            while (i6 < i5) {
                length13 = bArr[i6];
                if ((length13 & 254) != 0) {
                    length14 = i6 - 2;
                    if (bArr[length14] == 0) {
                        length15 = i6 - 1;
                        if (bArr[length15] == 0) {
                            length16 = bArr[i6];
                            if (length16 == 1) {
                                if (zArr != null) {
                                    A0B(zArr);
                                }
                                i8 = i6 - 2;
                                String[] strArr3 = A02;
                                String str3 = strArr3[4];
                                String str4 = strArr3[0];
                                length17 = str3.length();
                                length18 = str4.length();
                                if (length17 != length18) {
                                    String[] strArr4 = A02;
                                    strArr4[5] = "3v60xg4MHyu";
                                    strArr4[2] = "0KiA7L7iZsr";
                                    return i8;
                                }
                            }
                        }
                    }
                    i6 -= 2;
                }
                i6 += 3;
            }
            if (zArr != null) {
                if (i9 > 2) {
                    length7 = i4 - 3;
                    if (bArr[length7] == 0) {
                        int length27 = i4 - 2;
                        b4 = bArr[length27];
                        String[] strArr5 = A02;
                        String str5 = strArr5[4];
                        String str6 = strArr5[0];
                        length8 = str5.length();
                        length9 = str6.length();
                        if (length8 != length9) {
                            String[] strArr6 = A02;
                            strArr6[1] = "2Roe1hGFNDXPkBNo2nRrjekGMelM9tbE";
                            strArr6[3] = "8CaJcXxFCBt98SljWoeRspku2MSdKFfE";
                            if (b4 == 0) {
                                i7 = i4 - 1;
                                String[] strArr7 = A02;
                                String str7 = strArr7[4];
                                String str8 = strArr7[0];
                                length10 = str7.length();
                                length11 = str8.length();
                                if (length10 != length11) {
                                    String[] strArr8 = A02;
                                    strArr8[1] = "ntSwI9JMHlRTICCMPvPKnGLbevaUr6o1";
                                    strArr8[3] = "9344Xm2gGOHNnY6Nf2nqo2FHTS4YtQJp";
                                    length12 = bArr[i7];
                                    if (length12 == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                } else if (i9 == 2) {
                    if (zArr[2]) {
                        length2 = i4 - 2;
                        if (bArr[length2] == 0) {
                            length3 = i4 - 1;
                            if (bArr[length3] == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                } else if (zArr[1]) {
                    length = i4 - 1;
                    if (bArr[length] == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                zArr[0] = z2;
                if (i9 > 1) {
                    int length28 = i4 - 2;
                    b3 = bArr[length28];
                    String[] strArr9 = A02;
                    String str9 = strArr9[1];
                    String str10 = strArr9[3];
                    iCharAt = str9.charAt(15);
                    length5 = str10.charAt(15);
                    if (iCharAt != length5) {
                        String[] strArr10 = A02;
                        strArr10[4] = "G3C82";
                        strArr10[0] = "q8IcU42cX4wQ";
                        if (b3 == 0) {
                            length6 = i4 - 1;
                            if (bArr[length6] == 0) {
                                z3 = true;
                            }
                        }
                    } else if (b3 == 0) {
                        length6 = i4 - 1;
                        if (bArr[length6] == 0) {
                            z3 = true;
                        }
                    }
                    z3 = false;
                } else if (zArr[2]) {
                    length4 = i4 - 1;
                    if (bArr[length4] == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                zArr[1] = z3;
                int length29 = i4 - 1;
                zArr[2] = bArr[length29] == 0;
            }
            return i4;
        }
        i5 = i4 - 1;
        i6 = i3 + 2;
        while (i6 < i5) {
            length13 = bArr[i6];
            if ((length13 & 254) != 0) {
                length14 = i6 - 2;
                if (bArr[length14] == 0) {
                    length15 = i6 - 1;
                    if (bArr[length15] == 0) {
                        length16 = bArr[i6];
                        if (length16 == 1) {
                            if (zArr != null) {
                                A0B(zArr);
                            }
                            i8 = i6 - 2;
                            String[] strArr11 = A02;
                            String str11 = strArr11[4];
                            String str12 = strArr11[0];
                            length17 = str11.length();
                            length18 = str12.length();
                            if (length17 != length18) {
                                String[] strArr12 = A02;
                                strArr12[5] = "3v60xg4MHyu";
                                strArr12[2] = "0KiA7L7iZsr";
                                return i8;
                            }
                        }
                    }
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        if (zArr != null) {
            if (i9 > 2) {
                length7 = i4 - 3;
                if (bArr[length7] == 0) {
                    int length210 = i4 - 2;
                    b4 = bArr[length210];
                    String[] strArr13 = A02;
                    String str13 = strArr13[4];
                    String str14 = strArr13[0];
                    length8 = str13.length();
                    length9 = str14.length();
                    if (length8 != length9) {
                        String[] strArr14 = A02;
                        strArr14[1] = "2Roe1hGFNDXPkBNo2nRrjekGMelM9tbE";
                        strArr14[3] = "8CaJcXxFCBt98SljWoeRspku2MSdKFfE";
                        if (b4 == 0) {
                            i7 = i4 - 1;
                            String[] strArr15 = A02;
                            String str15 = strArr15[4];
                            String str16 = strArr15[0];
                            length10 = str15.length();
                            length11 = str16.length();
                            if (length10 != length11) {
                                String[] strArr16 = A02;
                                strArr16[1] = "ntSwI9JMHlRTICCMPvPKnGLbevaUr6o1";
                                strArr16[3] = "9344Xm2gGOHNnY6Nf2nqo2FHTS4YtQJp";
                                length12 = bArr[i7];
                                if (length12 == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                    }
                } else {
                    z2 = false;
                }
            } else if (i9 == 2) {
                if (zArr[2]) {
                    length2 = i4 - 2;
                    if (bArr[length2] == 0) {
                        length3 = i4 - 1;
                        if (bArr[length3] == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } else if (zArr[1]) {
                length = i4 - 1;
                if (bArr[length] == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            zArr[0] = z2;
            if (i9 > 1) {
                int length211 = i4 - 2;
                b3 = bArr[length211];
                String[] strArr17 = A02;
                String str17 = strArr17[1];
                String str18 = strArr17[3];
                iCharAt = str17.charAt(15);
                length5 = str18.charAt(15);
                if (iCharAt != length5) {
                    String[] strArr18 = A02;
                    strArr18[4] = "G3C82";
                    strArr18[0] = "q8IcU42cX4wQ";
                    if (b3 == 0) {
                        length6 = i4 - 1;
                        if (bArr[length6] == 0) {
                            z3 = true;
                        }
                    }
                } else if (b3 == 0) {
                    length6 = i4 - 1;
                    if (bArr[length6] == 0) {
                        z3 = true;
                    }
                }
                z3 = false;
            } else if (zArr[2]) {
                length4 = i4 - 1;
                if (bArr[length4] == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            zArr[1] = z3;
            int length212 = i4 - 1;
            zArr[2] = bArr[length212] == 0;
        }
        return i4;
        throw new RuntimeException();
    }

    public static C8139Hy A05(byte[] bArr, int i3, int i4) {
        C8146I5 c8146i5 = new C8146I5(bArr, i3, i4);
        c8146i5.A07(8);
        int iA04 = c8146i5.A04();
        int seqParameterSetId = c8146i5.A04();
        c8146i5.A06();
        return new C8139Hy(iA04, seqParameterSetId, c8146i5.A0A());
    }

    public static void A09(C8146I5 c8146i5, int i3) {
        int i4 = 8;
        int lastScale = 8;
        for (int nextScale = 0; nextScale < i3; nextScale++) {
            if (lastScale != 0) {
                int lastScale2 = c8146i5.A03();
                lastScale = ((lastScale2 + i4) + 256) % 256;
            }
            if (lastScale != 0) {
                i4 = lastScale;
            }
        }
    }

    public static void A0A(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int value = 0;
        int i3 = 0;
        while (length < iPosition) {
            int length = byteBuffer.get(i3);
            int offset = length & 255;
            if (value == 3) {
                if (offset == 1) {
                    int length2 = i3 + 1;
                    int consecutiveZeros = byteBuffer.get(length2) & 31;
                    if (consecutiveZeros == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        int length3 = i3 - 3;
                        byteBufferDuplicate.position(length3);
                        int consecutiveZeros2 = A02[6].length();
                        if (consecutiveZeros2 == 28) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A02;
                        strArr[4] = "ycqwe";
                        strArr[0] = "e2lzNAumsHWi";
                        byteBufferDuplicate.limit(iPosition);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        return;
                    }
                }
            } else if (offset == 0) {
                value++;
            }
            if (offset != 0) {
                value = 0;
            }
            i3++;
        }
        byteBuffer.clear();
    }

    public static void A0B(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static boolean A0C(String str, byte b3) {
        if (A07(46, 9, 125).equals(str) && (b3 & Ascii.f52492US) == 6) {
            return true;
        }
        if (A07(55, 10, 28).equals(str)) {
            int i3 = (b3 & 126) >> 1;
            if (A02[6].length() == 28) {
                throw new RuntimeException();
            }
            A02[7] = "NDpu8ZsNnJ3nKvpBRV2bMrs1lMTCdsvD";
            if (i3 == 39) {
                return true;
            }
        }
        return false;
    }
}

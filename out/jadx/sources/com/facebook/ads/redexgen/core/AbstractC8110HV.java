package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8110HV {
    public static String[] A00 = {"TbLLw7hS58Wjr59cfeSexk5oWyKF6s7C", "GpOyqB919hS11bb46l", "ubq0AnOQuLQbFAJR29OPJZIs2ZjnF7si", "RjLfiN5mdRoF0cuzHSo7oXSwBpNHH9g7", "VMhO8g9Caz8fI2muTjS3ZOWh9TiJbhjH", "4FvPrXeCmkf57cb8zYzpqv9yeWs0meic", "v7BrBjClyufuhZ3ukRXOOT1kcEOoG0uW", "kgJm8XvDyg2uL2T461lzWo2B48b2iSyN"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 24
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0088: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gz) STATIC call: com.facebook.ads.redexgen.X.IK.A0W(com.facebook.ads.redexgen.X.Gz):void A[MD:(com.facebook.ads.redexgen.X.Gz):void (m)], block:B:32:0x0088 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0092: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gz) STATIC call: com.facebook.ads.redexgen.X.IK.A0W(com.facebook.ads.redexgen.X.Gz):void A[MD:(com.facebook.ads.redexgen.X.Gz):void (m)], block:B:36:0x0092 */
    public static long A00(C8082H3 c8082h3, long j3, long j4, InterfaceC8078Gz interfaceC8078Gz, byte[] bArr, C8149I8 c8149i8, int i3, C8109HU c8109hu) throws InterruptedException, IOException {
        InterfaceC8078Gz interfaceC8078GzA0W;
        InterfaceC8078Gz interfaceC8078GzA0W2;
        while (true) {
            if (c8149i8 != null) {
                c8149i8.A01(i3);
            }
            try {
                break;
            } catch (C8148I7 unused) {
                AbstractC8161IK.A0W(interfaceC8078GzA0W2);
            } catch (Throwable th) {
                AbstractC8161IK.A0W(interfaceC8078GzA0W);
                throw th;
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        C8082H3 c8082h4 = new C8082H3(c8082h3.A04, c8082h3.A06, j3, (c8082h3.A03 + j3) - c8082h3.A01, -1L, c8082h3.A05, c8082h3.A00 | 2);
        long jAEE = interfaceC8078Gz.AEE(c8082h4);
        if (c8109hu.A01 == -1 && jAEE != -1) {
            c8109hu.A01 = c8082h4.A01 + jAEE;
        }
        long j5 = 0;
        while (j5 != j4) {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int i4 = interfaceC8078Gz.read(bArr, 0, j4 != -1 ? (int) Math.min(bArr.length, j4 - j5) : bArr.length);
            if (i4 == -1) {
                if (c8109hu.A01 != -1) {
                    break;
                }
                c8109hu.A01 = c8082h4.A01 + j5;
                break;
            }
            j5 += (long) i4;
            c8109hu.A02 += (long) i4;
        }
        AbstractC8161IK.A0W(interfaceC8078Gz);
        return j5;
    }

    public static String A01(Uri uri) {
        return uri.toString();
    }

    public static String A02(C8082H3 c8082h3) {
        return c8082h3.A05 != null ? c8082h3.A05 : A01(c8082h3.A04);
    }

    public static void A03(C8082H3 c8082h3, InterfaceC8104HP interfaceC8104HP, C9051Wp c9051Wp, byte[] bArr, C8149I8 c8149i8, int i3, C8109HU c8109hu, AtomicBoolean atomicBoolean, boolean z2) throws InterruptedException, IOException {
        C8109HU c8109hu2 = c8109hu;
        AbstractC8120Hf.A01(c9051Wp);
        AbstractC8120Hf.A01(bArr);
        if (c8109hu2 != null) {
            A04(c8082h3, interfaceC8104HP, c8109hu2);
        } else {
            c8109hu2 = new C8109HU();
        }
        String strA02 = A02(c8082h3);
        long j3 = c8082h3.A01;
        long start = c8082h3.A02;
        long start2 = start != -1 ? c8082h3.A02 : interfaceC8104HP.A6u(strA02);
        while (true) {
            long j4 = 0;
            if (start2 != 0) {
                if (atomicBoolean == null || !atomicBoolean.get()) {
                    long jA6e = interfaceC8104HP.A6e(strA02, j3, start2 != -1 ? start2 : Long.MAX_VALUE);
                    if (jA6e <= 0) {
                        long j5 = -jA6e;
                        String[] strArr = A00;
                        if (strArr[0].charAt(10) == strArr[6].charAt(10)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A00;
                        strArr2[0] = "77qYVnkdLN0tfKXQgo4rJmGlA7ZctylX";
                        strArr2[6] = "CkGRSfLM0RLyHx4Ni7P5pgRctjE9bwcv";
                        jA6e = j5;
                        if (A00(c8082h3, j3, j5, c9051Wp, bArr, c8149i8, i3, c8109hu2) < jA6e) {
                            if (!z2 || start2 == -1) {
                                return;
                            } else {
                                throw new EOFException();
                            }
                        }
                    }
                    j3 += jA6e;
                    if (start2 != -1) {
                        j4 = jA6e;
                    }
                    start2 -= j4;
                } else {
                    throw new InterruptedException();
                }
            } else {
                return;
            }
        }
    }

    public static void A04(C8082H3 c8082h3, InterfaceC8104HP interfaceC8104HP, C8109HU c8109hu) {
        long left;
        String strA02 = A02(c8082h3);
        long j3 = c8082h3.A01;
        if (c8082h3.A02 != -1) {
            left = c8082h3.A02;
        } else {
            left = interfaceC8104HP.A6u(strA02);
        }
        c8109hu.A01 = left;
        c8109hu.A00 = 0L;
        c8109hu.A02 = 0L;
        while (left != 0) {
            long jA6e = interfaceC8104HP.A6e(strA02, j3, left != -1 ? left : Long.MAX_VALUE);
            if (jA6e > 0) {
                c8109hu.A00 += jA6e;
            } else {
                jA6e = -jA6e;
                if (jA6e == Long.MAX_VALUE) {
                    return;
                }
            }
            j3 += jA6e;
            if (left == -1) {
                jA6e = 0;
            }
            left -= jA6e;
        }
    }

    public static void A05(InterfaceC8104HP interfaceC8104HP, String str) {
        Iterator<C8108HT> it = interfaceC8104HP.A6f(str).iterator();
        while (it.hasNext()) {
            try {
                interfaceC8104HP.AFc(it.next());
            } catch (C8102HN unused) {
            }
        }
    }
}

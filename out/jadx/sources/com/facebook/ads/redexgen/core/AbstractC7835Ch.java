package com.facebook.ads.redexgen.core;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ch */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7835Ch {
    public static byte[] A00;
    public static String[] A01 = {"LDHS3H9YnUh7C7BCkh", "wC9e9nnwReFs9ZTI4bgFhMBKq7UfutKa", "dOVlFJvoAdJbJQKRw8v4NRbH1WbgG8Lt", "DZWYNPZ", "BS0YbHQAO0VU4qHMbgdjqGwsVP1Lt8hI", "pFDu33085QdGuzrGUL", "zTHWwR6874BSc50B06ceZtd8OhPobwtD", "iUZAADc"};
    public static final int[] A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{118, 34, 119, 36, 1, 85, 0, 80, Ascii.f52492US, 75, 73, Ascii.SUB, 33, 117, 117, 36, 115, 39, 48, Ascii.DLE, 68, 81, Ascii.NAK, Ascii.f52492US, 75, 95, Ascii.SUB, Ascii.NAK, 108, Ascii.f52481EM, 120, 69, 60, 94, 40, 123, 2, 96, 102, 122, 100, 121, 97, 49, 38, 51, 97, 17, 67, 1, 87, 108, 97, 114, 53, 58, 36, 49, 99, 102, 124, 96, 61, 75, 81, 77, 17, 66, 88, 68, Ascii.f52492US, 73, 83, 79, Ascii.NAK, 100, 126, 98, 59, Ascii.f52492US, 5, Ascii.f52481EM, Ascii.ESC, Ascii.DC4, Ascii.ESC, Ascii.ESC, Ascii.SYN, 91, 70, 2, 7, Ascii.SYN, Ascii.f52493VT, 79, 73, 88, 93, 9, 9};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A05(InterfaceC7790By interfaceC7790By, boolean z2) throws InterruptedException, IOException {
        boolean z3;
        long jA7g = interfaceC7790By.A7g();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        if (jA7g != -1 && jA7g <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jA7g;
        }
        int i3 = (int) j3;
        C8145I4 c8145i4 = new C8145I4(64);
        int i4 = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (i4 >= i3) {
                z3 = false;
                break;
            }
            int i5 = 8;
            c8145i4.A0W(8);
            interfaceC7790By.AEO(c8145i4.A00, 0, 8);
            long jA0M = c8145i4.A0M();
            int iA08 = c8145i4.A08();
            if (jA0M == 1) {
                i5 = 16;
                interfaceC7790By.AEO(c8145i4.A00, 8, 8);
                c8145i4.A0X(16);
                jA0M = c8145i4.A0N();
            } else if (jA0M == 0) {
                long jA7g2 = interfaceC7790By.A7g();
                if (jA7g2 != j4) {
                    jA0M = (jA7g2 - interfaceC7790By.A86()) + ((long) 8);
                }
            }
            if (jA0M < i5) {
                return false;
            }
            i4 += i5;
            if (iA08 != AbstractC7816CO.A0j) {
                if (iA08 == AbstractC7816CO.A0i) {
                    z3 = false;
                } else if (iA08 == AbstractC7816CO.A0m) {
                    z3 = false;
                } else {
                    if ((((long) i4) + jA0M) - ((long) i5) >= i3) {
                        z3 = false;
                        break;
                    }
                    int i6 = (int) (jA0M - ((long) i5));
                    i4 += i6;
                    if (iA08 == AbstractC7816CO.A0U) {
                        if (i6 < 8) {
                            return false;
                        }
                        c8145i4.A0W(i6);
                        interfaceC7790By.AEO(c8145i4.A00, 0, i6);
                        if (A01[4].charAt(8) == 'R') {
                            throw new RuntimeException();
                        }
                        A01[4] = "vTpU17iWMYsrTUgkFMYDQI1PnnxMgubG";
                        int i7 = i6 / 4;
                        for (int i8 = 0; i8 < i7; i8++) {
                            if (i8 != 1) {
                                if (A02(c8145i4.A08())) {
                                    z4 = true;
                                    break;
                                }
                            } else {
                                c8145i4.A0Z(4);
                            }
                        }
                        if (!z4) {
                            return false;
                        }
                    } else if (i6 != 0) {
                        interfaceC7790By.A3s(i6);
                    }
                    j4 = -1;
                }
                z5 = true;
                break;
            }
            j4 = -1;
        }
        if (z4 && z2 == z5) {
            return true;
        }
        return z3;
    }

    static {
        A01();
        A02 = new int[]{AbstractC8161IK.A08(A00(79, 4, 41)), AbstractC8161IK.A08(A00(59, 4, 80)), AbstractC8161IK.A08(A00(63, 4, 125)), AbstractC8161IK.A08(A00(67, 4, 116)), AbstractC8161IK.A08(A00(71, 4, 127)), AbstractC8161IK.A08(A00(75, 4, 82)), AbstractC8161IK.A08(A00(43, 4, 15)), AbstractC8161IK.A08(A00(55, 4, 13)), AbstractC8161IK.A08(A00(51, 4, 91)), AbstractC8161IK.A08(A00(87, 4, 105)), AbstractC8161IK.A08(A00(91, 4, 36)), AbstractC8161IK.A08(A00(0, 4, 26)), AbstractC8161IK.A08(A00(4, 4, InterfaceC13347c3.d.b.f99516g)), AbstractC8161IK.A08(A00(19, 4, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES)), AbstractC8161IK.A08(A00(23, 4, BuildConfig.API_LEVEL)), AbstractC8161IK.A08(A00(8, 4, BuildConfig.API_LEVEL)), AbstractC8161IK.A08(A00(12, 4, 77)), AbstractC8161IK.A08(A00(31, 4, 87)), AbstractC8161IK.A08(A00(27, 4, 7)), AbstractC8161IK.A08(A00(47, 4, 40)), AbstractC8161IK.A08(A00(83, 4, 32)), AbstractC8161IK.A08(A00(35, 4, 105)), AbstractC8161IK.A08(A00(95, 4, 118)), AbstractC8161IK.A08(A00(39, 4, 104))};
    }

    public static boolean A02(int i3) {
        if ((i3 >>> 8) == AbstractC8161IK.A08(A00(16, 3, 31))) {
            return true;
        }
        for (int i4 : A02) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    public static boolean A03(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return A05(interfaceC7790By, true);
    }

    public static boolean A04(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return A05(interfaceC7790By, false);
    }
}

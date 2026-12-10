package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.G3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8022G3 {
    public static byte[] A00;
    public static final int A01;
    public static final int A02;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{9, 43, 39, Ascii.ESC, 58, 47, 50, -8, 8, -5, -27, -5, -11, -19, -24, -29, -5, -7, 0, 0, -7, -2, -9, -80, 2, -11, -3, -15, -7, -2, -12, -11, 2, -80, -1, -10, -80, -3, -15, -4, -10, -1, 2, -3, -11, -12, -80, -29, -43, -39, -80, -34, -47, -36, -80, 5, -2, -7, 4, -66};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(long j3, C8145I4 c8145i4, InterfaceC7801C9[] interfaceC7801C9Arr) {
        while (c8145i4.A04() > 1) {
            int iA00 = A00(c8145i4);
            int iA01 = A00(c8145i4);
            int iA06 = c8145i4.A06() + iA01;
            if (iA01 == -1 || iA01 > c8145i4.A04()) {
                Log.w(A01(0, 7, WebSocketProtocol.PAYLOAD_SHORT), A01(15, 45, 72));
                iA06 = c8145i4.A07();
            } else if (iA00 == 4 && iA01 >= 8) {
                int iA0E = c8145i4.A0E();
                int iA0I = c8145i4.A0I();
                int iA08 = iA0I == 49 ? c8145i4.A08() : 0;
                int iA0E2 = c8145i4.A0E();
                if (iA0I == 47) {
                    c8145i4.A0Z(1);
                }
                boolean z2 = iA0E == 181 && (iA0I == 49 || iA0I == 47) && iA0E2 == 3;
                if (iA0I == 49) {
                    z2 &= iA08 == A02 || iA08 == A01;
                }
                if (z2) {
                    int iA0E3 = c8145i4.A0E() & 31;
                    c8145i4.A0Z(1);
                    int i3 = iA0E3 * 3;
                    int iA07 = c8145i4.A06();
                    for (InterfaceC7801C9 interfaceC7801C9 : interfaceC7801C9Arr) {
                        c8145i4.A0Y(iA07);
                        interfaceC7801C9.AFv(c8145i4, i3);
                        interfaceC7801C9.AFw(j3, 1, i3, 0, null);
                    }
                }
            }
            c8145i4.A0Y(iA06);
        }
    }

    static {
        A02();
        A02 = AbstractC8161IK.A08(A01(11, 4, 108));
        A01 = AbstractC8161IK.A08(A01(7, 4, 108));
    }

    public static int A00(C8145I4 c8145i4) {
        int i3 = 0;
        while (value != 0) {
            int b3 = c8145i4.A0E();
            i3 += b3;
            if (b3 != 255) {
                return i3;
            }
        }
        return -1;
    }
}

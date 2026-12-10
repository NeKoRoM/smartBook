package com.facebook.ads.internal.exoplayer2.thirdparty.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.redexgen.core.AbstractC8120Hf;
import com.facebook.ads.redexgen.core.AbstractC8161IK;
import com.facebook.ads.redexgen.core.HandlerThreadC8166IQ;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class DummySurface extends Surface {
    public static int A03;
    public static boolean A04;
    public static byte[] A05;
    public static String[] A06 = {"BIp7vzupCQc69wolM1qrlBnEL5MetbDW", "24tJ79UOmEXBcyykx", "xCvv5gABaBgUMcrcs4LVlgCS7", "iwWXLugCxXUhH2", "11hzhE0Xkbsnly22MyoIB7rR66v", "gCs3LWFTmjjaP32jtswNknURctpSvZ", "4q1ECNbz", "paI3IYAtvVDbkAKPOxbipTd"};
    public boolean A00;
    public final boolean A01;
    public final HandlerThreadC8166IQ A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ IronSourceConstants.FIRST_INSTANCE_RESULT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{83, 81, 90, 73, 83, 78, 66, 73, 102, 100, 121, 98, 115, 117, 98, 115, 114, 73, 117, 121, 120, 98, 115, 120, 98, 101, 103, 108, Ascii.DEL, 107, 104, 114, Ascii.DEL, 83, 85, 82, 70, 65, 67, 69, 76, 69, 83, 83, Ascii.DEL, 67, 79, 78, 84, 69, 88, 84, 69, 126, 99, 101, 96, 96, Ascii.DEL, 98, 100, 117, 116, 48, 96, 98, 121, Ascii.DEL, 98, 48, 100, Ascii.DEL, 48, 81, 64, 89, 48, 124, 117, 102, 117, 124, 48, 33, 39, 66, 78, 43, 44, 47, 42, 86, 89, 83, 69, 88, 94, 83, Ascii.f52481EM, 95, 86, 69, 83, 64, 86, 69, 82, Ascii.f52481EM, 65, 69, Ascii.f52481EM, 95, 94, 80, 95, 104, 71, 82, 69, 81, 88, 69, 90, 86, 89, 84, 82, 124, 110, 98, 124, 122, 97, 104};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static synchronized boolean A05(Context context) {
        boolean z2;
        z2 = true;
        if (!A04) {
            A03 = AbstractC8161IK.A02 < 24 ? 0 : A00(context);
            A04 = true;
        }
        if (A03 == 0) {
            z2 = false;
        }
        return z2;
    }

    static {
        A04();
    }

    public DummySurface(HandlerThreadC8166IQ handlerThreadC8166IQ, SurfaceTexture surfaceTexture, boolean z2) {
        super(surfaceTexture);
        this.A02 = handlerThreadC8166IQ;
        this.A01 = z2;
    }

    public static int A00(Context context) {
        String strEglQueryString;
        if (AbstractC8161IK.A02 < 26) {
            String strA02 = A02(127, 7, 125);
            String[] strArr = A06;
            if (strArr[6].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[6] = "9NBzrv4O";
            strArr2[2] = "dOh1vNCRJLmwoUK8kN24J42WE";
            if (strA02.equals(AbstractC8161IK.A05) || A02(85, 6, 104).equals(AbstractC8161IK.A06)) {
                return 0;
            }
        }
        if ((AbstractC8161IK.A02 < 26 && !context.getPackageManager().hasSystemFeature(A02(91, 36, 69))) || (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) == null || !strEglQueryString.contains(A02(0, 25, 100))) {
            return 0;
        }
        String strA03 = A02(25, 27, 82);
        String[] strArr3 = A06;
        if (strArr3[6].length() == strArr3[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr4 = A06;
        strArr4[4] = "MMzWoZaG5rKncs6KGkf7KtQ7FMr";
        strArr4[5] = "AmTtu2xzwZpmljoFnnZCY6SmnReBn7";
        if (strEglQueryString.contains(strA03)) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    public static DummySurface A01(Context context, boolean z2) {
        boolean z3;
        A03();
        if (z2) {
            boolean zA05 = A05(context);
            String[] strArr = A06;
            if (strArr[6].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[4] = "duZpseMwc0gGjqrDW9WsXWuTAvu";
            strArr2[5] = "L8PQQ0Rvj3M4DBbwizvKN4JEZ06Jax";
            if (zA05) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = true;
        }
        AbstractC8120Hf.A04(z3);
        return new HandlerThreadC8166IQ().A04(z2 ? A03 : 0);
    }

    public static void A03() {
        if (AbstractC8161IK.A02 >= 17) {
        } else {
            throw new UnsupportedOperationException(A02(52, 33, 98));
        }
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.A02) {
            if (!this.A00) {
                this.A02.A05();
                this.A00 = true;
            }
        }
    }
}

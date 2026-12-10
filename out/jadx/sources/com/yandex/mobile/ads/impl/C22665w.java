package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C22665w {

    /* JADX INFO: renamed from: a */
    private static final int[] f160368a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, C13781a.f101803n};

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f160369a;

        /* JADX INFO: renamed from: b */
        public final int f160370b;

        /* JADX INFO: renamed from: c */
        public final int f160371c;

        private a(int i3, int i4, int i5) {
            this.f160369a = i3;
            this.f160370b = i4;
            this.f160371c = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX INFO: renamed from: a */
    public static a m142270a(ba1 ba1Var) {
        int i3;
        int i4;
        int iM134269b = ba1Var.m134269b(16);
        int iM134269b2 = ba1Var.m134269b(16);
        if (iM134269b2 == 65535) {
            iM134269b2 = ba1Var.m134269b(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i5 = iM134269b2 + i3;
        if (iM134269b == 44097) {
            i5 += 2;
        }
        if (ba1Var.m134269b(2) == 3) {
            do {
                ba1Var.m134269b(2);
            } while (ba1Var.m134277f());
        }
        int iM134269b3 = ba1Var.m134269b(10);
        if (ba1Var.m134277f() && ba1Var.m134269b(3) > 0) {
            ba1Var.m134274d(2);
        }
        int i6 = ba1Var.m134277f() ? 48000 : 44100;
        int iM134269b4 = ba1Var.m134269b(4);
        if (i6 == 44100 && iM134269b4 == 13) {
            i4 = f160368a[iM134269b4];
        } else if (i6 == 48000) {
            int[] iArr = f160368a;
            if (iM134269b4 < 14) {
                int i7 = iArr[iM134269b4];
                int i8 = iM134269b3 % 5;
                if (i8 == 1) {
                    if (iM134269b4 != 3 || iM134269b4 == 8) {
                        i4 = i7 + 1;
                    } else {
                        i4 = i7;
                    }
                } else if (i8 != 2) {
                    if (i8 == 3) {
                        if (iM134269b4 != 3) {
                        }
                        i4 = i7 + 1;
                    } else if (i8 == 4 && (iM134269b4 == 3 || iM134269b4 == 8 || iM134269b4 == 11)) {
                        i4 = i7 + 1;
                    } else {
                        i4 = i7;
                    }
                } else if (iM134269b4 == 8 || iM134269b4 == 11) {
                    i4 = i7 + 1;
                } else {
                    i4 = i7;
                }
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        return new a(i6, i5, i4);
    }

    /* JADX INFO: renamed from: a */
    public static void m142271a(int i3, ca1 ca1Var) {
        ca1Var.m134761c(7);
        byte[] bArrM134762c = ca1Var.m134762c();
        bArrM134762c[0] = -84;
        bArrM134762c[1] = 64;
        bArrM134762c[2] = -1;
        bArrM134762c[3] = -1;
        bArrM134762c[4] = (byte) ((i3 >> 16) & 255);
        bArrM134762c[5] = (byte) ((i3 >> 8) & 255);
        bArrM134762c[6] = (byte) (i3 & 255);
    }
}

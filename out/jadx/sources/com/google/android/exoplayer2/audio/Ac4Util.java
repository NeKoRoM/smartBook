package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class Ac4Util {

    /* JADX INFO: renamed from: a */
    private static final int[] f74595a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, C13781a.f101803n};

    /* JADX INFO: loaded from: classes11.dex */
    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: a */
        public final int f74596a;

        /* JADX INFO: renamed from: b */
        public final int f74597b;

        /* JADX INFO: renamed from: c */
        public final int f74598c;

        /* JADX INFO: renamed from: d */
        public final int f74599d;

        /* JADX INFO: renamed from: e */
        public final int f74600e;

        private SyncFrameInfo(int i3, int i4, int i5, int i6, int i7) {
            this.f74596a = i3;
            this.f74598c = i4;
            this.f74597b = i5;
            this.f74599d = i6;
            this.f74600e = i7;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m68659a(int i3, ParsableByteArray parsableByteArray) {
        parsableByteArray.m73849Q(7);
        byte[] bArrM73858e = parsableByteArray.m73858e();
        bArrM73858e[0] = -84;
        bArrM73858e[1] = 64;
        bArrM73858e[2] = -1;
        bArrM73858e[3] = -1;
        bArrM73858e[4] = (byte) ((i3 >> 16) & 255);
        bArrM73858e[5] = (byte) ((i3 >> 8) & 255);
        bArrM73858e[6] = (byte) (i3 & 255);
    }

    /* JADX INFO: renamed from: b */
    public static Format m68660b(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        parsableByteArray.m73854V(1);
        return new Format.Builder().m67622U(str).m67634g0("audio/ac4").m67611J(2).m67635h0(((parsableByteArray.m73840H() & 32) >> 5) == 1 ? 48000 : 44100).m67616O(drmInitData).m67625X(str2).m67608G();
    }

    /* JADX INFO: renamed from: c */
    public static int m68661c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m68662d(new ParsableBitArray(bArr)).f74600e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX INFO: renamed from: d */
    public static SyncFrameInfo m68662d(ParsableBitArray parsableBitArray) {
        int i3;
        int i4;
        int iM73817h = parsableBitArray.m73817h(16);
        int iM73817h2 = parsableBitArray.m73817h(16);
        if (iM73817h2 == 65535) {
            iM73817h2 = parsableBitArray.m73817h(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i5 = iM73817h2 + i3;
        if (iM73817h == 44097) {
            i5 += 2;
        }
        int i6 = i5;
        int iM73817h3 = parsableBitArray.m73817h(2);
        if (iM73817h3 == 3) {
            iM73817h3 += m68664f(parsableBitArray, 2);
        }
        int i7 = iM73817h3;
        int iM73817h4 = parsableBitArray.m73817h(10);
        if (parsableBitArray.m73816g() && parsableBitArray.m73817h(3) > 0) {
            parsableBitArray.m73827r(2);
        }
        int i8 = parsableBitArray.m73816g() ? 48000 : 44100;
        int iM73817h5 = parsableBitArray.m73817h(4);
        if (i8 == 44100 && iM73817h5 == 13) {
            i4 = f74595a[iM73817h5];
        } else if (i8 == 48000) {
            int[] iArr = f74595a;
            if (iM73817h5 < iArr.length) {
                int i9 = iArr[iM73817h5];
                int i10 = iM73817h4 % 5;
                if (i10 == 1) {
                    if (iM73817h5 != 3 || iM73817h5 == 8) {
                        i9++;
                    }
                } else if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4 && (iM73817h5 == 3 || iM73817h5 == 8 || iM73817h5 == 11)) {
                            i9++;
                        }
                    } else if (iM73817h5 != 3) {
                        i9++;
                    } else {
                        i9++;
                    }
                } else if (iM73817h5 == 8 || iM73817h5 == 11) {
                    i9++;
                }
                i4 = i9;
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        return new SyncFrameInfo(i7, 2, i8, i6, i4);
    }

    /* JADX INFO: renamed from: e */
    public static int m68663e(byte[] bArr, int i3) {
        int i4 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i5 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i5 == 65535) {
            i5 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i4 = 4;
        }
        if (i3 == 44097) {
            i4 += 2;
        }
        return i5 + i4;
    }

    /* JADX INFO: renamed from: f */
    private static int m68664f(ParsableBitArray parsableBitArray, int i3) {
        int i4 = 0;
        while (true) {
            int iM73817h = i4 + parsableBitArray.m73817h(i3);
            if (!parsableBitArray.m73816g()) {
                return iM73817h;
            }
            i4 = (iM73817h + 1) << i3;
        }
    }
}

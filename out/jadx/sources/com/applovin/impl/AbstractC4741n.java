package com.applovin.impl;

import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.n */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4741n {

    /* JADX INFO: renamed from: a */
    private static final int[] f56830a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, C13781a.f101803n};

    /* JADX INFO: renamed from: com.applovin.impl.n$b */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f56831a;

        /* JADX INFO: renamed from: b */
        public final int f56832b;

        /* JADX INFO: renamed from: c */
        public final int f56833c;

        /* JADX INFO: renamed from: d */
        public final int f56834d;

        /* JADX INFO: renamed from: e */
        public final int f56835e;

        private b(int i3, int i4, int i5, int i6, int i7) {
            this.f56831a = i3;
            this.f56833c = i4;
            this.f56832b = i5;
            this.f56834d = i6;
            this.f56835e = i7;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m50184a(C5353zg c5353zg, int i3) {
        int i4 = 0;
        while (true) {
            int iM54469a = i4 + c5353zg.m54469a(i3);
            if (!c5353zg.m54485f()) {
                return iM54469a;
            }
            i4 = (iM54469a + 1) << i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m50185a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m50188a(new C5353zg(bArr)).f56835e;
    }

    /* JADX INFO: renamed from: a */
    public static int m50186a(byte[] bArr, int i3) {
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

    /* JADX INFO: renamed from: a */
    public static C4318e9 m50187a(C4177ah c4177ah, String str, String str2, C5269x6 c5269x6) {
        c4177ah.m46095g(1);
        return new C4318e9.b().m47554c(str).m47560f("audio/ac4").m47553c(2).m47568n(((c4177ah.m46111w() & 32) >> 5) == 1 ? 48000 : 44100).m47545a(c5269x6).m47558e(str2).m47549a();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX INFO: renamed from: a */
    public static b m50188a(C5353zg c5353zg) {
        int i3;
        int i4;
        int iM54469a = c5353zg.m54469a(16);
        int iM54469a2 = c5353zg.m54469a(16);
        if (iM54469a2 == 65535) {
            iM54469a2 = c5353zg.m54469a(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i5 = iM54469a2 + i3;
        if (iM54469a == 44097) {
            i5 += 2;
        }
        int i6 = i5;
        int iM54469a3 = c5353zg.m54469a(2);
        if (iM54469a3 == 3) {
            iM54469a3 += m50184a(c5353zg, 2);
        }
        int i7 = iM54469a3;
        int iM54469a4 = c5353zg.m54469a(10);
        if (c5353zg.m54485f() && c5353zg.m54469a(3) > 0) {
            c5353zg.m54482d(2);
        }
        int i8 = c5353zg.m54485f() ? 48000 : 44100;
        int iM54469a5 = c5353zg.m54469a(4);
        if (i8 == 44100 && iM54469a5 == 13) {
            i4 = f56830a[iM54469a5];
        } else if (i8 == 48000) {
            int[] iArr = f56830a;
            if (iM54469a5 < iArr.length) {
                int i9 = iArr[iM54469a5];
                int i10 = iM54469a4 % 5;
                if (i10 == 1) {
                    if (iM54469a5 != 3 || iM54469a5 == 8) {
                        i9++;
                    }
                } else if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4 && (iM54469a5 == 3 || iM54469a5 == 8 || iM54469a5 == 11)) {
                            i9++;
                        }
                    } else if (iM54469a5 != 3) {
                        i9++;
                    } else {
                        i9++;
                    }
                } else if (iM54469a5 == 8 || iM54469a5 == 11) {
                    i9++;
                }
                i4 = i9;
            } else {
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        return new b(i7, 2, i8, i6, i4);
    }

    /* JADX INFO: renamed from: a */
    public static void m50189a(int i3, C4177ah c4177ah) {
        c4177ah.m46089d(7);
        byte[] bArrM46087c = c4177ah.m46087c();
        bArrM46087c[0] = -84;
        bArrM46087c[1] = 64;
        bArrM46087c[2] = -1;
        bArrM46087c[3] = -1;
        bArrM46087c[4] = (byte) ((i3 >> 16) & 255);
        bArrM46087c[5] = (byte) ((i3 >> 8) & 255);
        bArrM46087c[6] = (byte) (i3 & 255);
    }
}

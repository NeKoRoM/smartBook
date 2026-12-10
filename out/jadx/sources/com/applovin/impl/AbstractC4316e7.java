package com.applovin.impl;

import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.e7 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4316e7 {

    /* JADX INFO: renamed from: a */
    private static final int[] f54118a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    private static final int[] f54119b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    private static final int[] f54120c = {64, InterfaceC13347c3.d.b.f99519j, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, C13781a.f101803n, IronSourceConstants.IS_AD_UNIT_CAPPED, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: a */
    public static int m47492a(ByteBuffer byteBuffer) {
        int i3;
        byte b3;
        int i4;
        byte b4;
        int iPosition = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b4 = byteBuffer.get(iPosition + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b3 = byteBuffer.get(iPosition + 5);
            } else {
                i3 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b4 = byteBuffer.get(iPosition + 6);
            }
            i4 = b4 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b3 = byteBuffer.get(iPosition + 4);
        i4 = b3 & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static int m47493a(byte[] bArr) {
        int i3;
        byte b3;
        int i4;
        int i5;
        byte b4;
        boolean z2 = false;
        byte b5 = bArr[0];
        if (b5 != -2) {
            if (b5 == -1) {
                i5 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b4 = bArr[9];
            } else if (b5 != 31) {
                i3 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[7];
            } else {
                i5 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b4 = bArr[8];
            }
            i4 = (((b4 & 60) >> 2) | i5) + 1;
            z2 = true;
            if (z2) {
                return (i4 * 16) / 14;
            }
            return i4;
        }
        i3 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b3 = bArr[6];
        i4 = (((b3 & 240) >> 4) | i3) + 1;
        if (z2) {
            return (i4 * 16) / 14;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static C4318e9 m47494a(byte[] bArr, String str, String str2, C5269x6 c5269x6) {
        C5353zg c5353zgM47496b = m47496b(bArr);
        c5353zgM47496b.m54482d(60);
        int i3 = f54118a[c5353zgM47496b.m54469a(6)];
        int i4 = f54119b[c5353zgM47496b.m54469a(4)];
        int iM54469a = c5353zgM47496b.m54469a(5);
        int[] iArr = f54120c;
        int i5 = iM54469a >= iArr.length ? -1 : (iArr[iM54469a] * 1000) / 2;
        c5353zgM47496b.m54482d(10);
        return new C4318e9.b().m47554c(str).m47560f(MimeTypes.AUDIO_DTS).m47551b(i5).m47553c(i3 + (c5353zgM47496b.m54469a(2) > 0 ? 1 : 0)).m47568n(i4).m47545a(c5269x6).m47558e(str2).m47549a();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47495a(int i3) {
        return i3 == 2147385345 || i3 == -25230976 || i3 == 536864768 || i3 == -14745368;
    }

    /* JADX INFO: renamed from: b */
    private static C5353zg m47496b(byte[] bArr) {
        if (bArr[0] == 127) {
            return new C5353zg(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m47497c(bArrCopyOf)) {
            for (int i3 = 0; i3 < bArrCopyOf.length - 1; i3 += 2) {
                byte b3 = bArrCopyOf[i3];
                int i4 = i3 + 1;
                bArrCopyOf[i3] = bArrCopyOf[i4];
                bArrCopyOf[i4] = b3;
            }
        }
        C5353zg c5353zg = new C5353zg(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C5353zg c5353zg2 = new C5353zg(bArrCopyOf);
            while (c5353zg2.m54476b() >= 16) {
                c5353zg2.m54482d(2);
                c5353zg.m54471a(c5353zg2.m54469a(14), 14);
            }
        }
        c5353zg.m54473a(bArrCopyOf);
        return c5353zg;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m47497c(byte[] bArr) {
        byte b3 = bArr[0];
        return b3 == -2 || b3 == -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m47498d(byte[] bArr) {
        int i3;
        byte b3;
        int i4;
        byte b4;
        byte b5 = bArr[0];
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (bArr[4] & 7) << 4;
                b4 = bArr[7];
            } else if (b5 != 31) {
                i3 = (bArr[4] & 1) << 6;
                b3 = bArr[5];
            } else {
                i3 = (bArr[5] & 7) << 4;
                b4 = bArr[6];
            }
            i4 = b4 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (bArr[5] & 1) << 6;
        b3 = bArr[4];
        i4 = b3 & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }
}

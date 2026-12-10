package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: renamed from: com.applovin.impl.v8 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC5197v8 {

    /* JADX INFO: renamed from: com.applovin.impl.v8$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f59819a;
    }

    /* JADX INFO: renamed from: a */
    public static long m53123a(InterfaceC4538k8 interfaceC4538k8, C5345z8 c5345z8) throws C4250ch {
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c(1);
        byte[] bArr = new byte[1];
        interfaceC4538k8.mo45811c(bArr, 0, 1);
        boolean z2 = (bArr[0] & 1) == 1;
        interfaceC4538k8.mo45810c(2);
        int i3 = z2 ? 7 : 6;
        C4177ah c4177ah = new C4177ah(i3);
        c4177ah.m46091e(AbstractC4612m8.m49676a(interfaceC4538k8, c4177ah.m46087c(), 0, i3));
        interfaceC4538k8.mo45807b();
        a aVar = new a();
        if (m53128a(c4177ah, c5345z8, z2, aVar)) {
            return aVar.f59819a;
        }
        throw C4250ch.m46849a(null, null);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53124a(int i3, C5345z8 c5345z8) {
        return i3 == 0 || i3 == c5345z8.f60864i;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53125a(C4177ah c4177ah, int i3) {
        return c4177ah.m46111w() == AbstractC5288xp.m53960b(c4177ah.m46087c(), i3, c4177ah.m46088d() - 1, 0);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53126a(C4177ah c4177ah, C5345z8 c5345z8, int i3) {
        int iM53130b = m53130b(c4177ah, i3);
        return iM53130b != -1 && iM53130b <= c5345z8.f60857b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53127a(C4177ah c4177ah, C5345z8 c5345z8, int i3, a aVar) {
        int iM46088d = c4177ah.m46088d();
        long jM46113y = c4177ah.m46113y();
        long j3 = jM46113y >>> 16;
        if (j3 != i3) {
            return false;
        }
        return m53131b((int) (15 & (jM46113y >> 4)), c5345z8) && m53124a((int) ((jM46113y >> 1) & 7), c5345z8) && !(((jM46113y & 1) > 1L ? 1 : ((jM46113y & 1) == 1L ? 0 : -1)) == 0) && m53128a(c4177ah, c5345z8, ((j3 & 1) > 1L ? 1 : ((j3 & 1) == 1L ? 0 : -1)) == 0, aVar) && m53126a(c4177ah, c5345z8, (int) ((jM46113y >> 12) & 15)) && m53132b(c4177ah, c5345z8, (int) ((jM46113y >> 8) & 15)) && m53125a(c4177ah, iM46088d);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m53128a(C4177ah c4177ah, C5345z8 c5345z8, boolean z2, a aVar) {
        try {
            long jM46075D = c4177ah.m46075D();
            if (!z2) {
                jM46075D *= (long) c5345z8.f60857b;
            }
            aVar.f59819a = jM46075D;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53129a(InterfaceC4538k8 interfaceC4538k8, C5345z8 c5345z8, int i3, a aVar) {
        long jMo45812d = interfaceC4538k8.mo45812d();
        byte[] bArr = new byte[2];
        interfaceC4538k8.mo45811c(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i3) {
            interfaceC4538k8.mo45807b();
            interfaceC4538k8.mo45810c((int) (jMo45812d - interfaceC4538k8.mo45814f()));
            return false;
        }
        C4177ah c4177ah = new C4177ah(16);
        System.arraycopy(bArr, 0, c4177ah.m46087c(), 0, 2);
        c4177ah.m46091e(AbstractC4612m8.m49676a(interfaceC4538k8, c4177ah.m46087c(), 2, 14));
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c((int) (jMo45812d - interfaceC4538k8.mo45814f()));
        return m53127a(c4177ah, c5345z8, i3, aVar);
    }

    /* JADX INFO: renamed from: b */
    public static int m53130b(C4177ah c4177ah, int i3) {
        switch (i3) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i3 - 2);
            case 6:
                return c4177ah.m46111w() + 1;
            case 7:
                return c4177ah.m46074C() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i3 - 8);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m53131b(int i3, C5345z8 c5345z8) {
        if (i3 <= 7) {
            return i3 == c5345z8.f60862g - 1;
        }
        return i3 <= 10 && c5345z8.f60862g == 2;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m53132b(C4177ah c4177ah, C5345z8 c5345z8, int i3) {
        int i4 = c5345z8.f60860e;
        if (i3 == 0) {
            return true;
        }
        if (i3 <= 11) {
            return i3 == c5345z8.f60861f;
        }
        if (i3 == 12) {
            return c4177ah.m46111w() * 1000 == i4;
        }
        if (i3 > 14) {
            return false;
        }
        int iM46074C = c4177ah.m46074C();
        if (i3 == 14) {
            iM46074C *= 10;
        }
        return iM46074C == i4;
    }
}

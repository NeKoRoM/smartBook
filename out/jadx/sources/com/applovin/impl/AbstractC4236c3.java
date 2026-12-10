package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.c3 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4236c3 {
    /* JADX INFO: renamed from: a */
    private static int m46757a(C4177ah c4177ah) {
        int i3 = 0;
        while (c4177ah.m46076a() != 0) {
            int iM46111w = c4177ah.m46111w();
            i3 += iM46111w;
            if (iM46111w != 255) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m46758a(long j3, C4177ah c4177ah, InterfaceC4883qo[] interfaceC4883qoArr) {
        while (true) {
            if (c4177ah.m46076a() <= 1) {
                return;
            }
            int iM46757a = m46757a(c4177ah);
            int iM46757a2 = m46757a(c4177ah);
            int iM46088d = c4177ah.m46088d() + iM46757a2;
            if (iM46757a2 == -1 || iM46757a2 > c4177ah.m46076a()) {
                AbstractC4791oc.m50452d("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM46088d = c4177ah.m46090e();
            } else if (iM46757a == 4 && iM46757a2 >= 8) {
                int iM46111w = c4177ah.m46111w();
                int iM46074C = c4177ah.m46074C();
                int iM46098j = iM46074C == 49 ? c4177ah.m46098j() : 0;
                int iM46111w2 = c4177ah.m46111w();
                if (iM46074C == 47) {
                    c4177ah.m46095g(1);
                }
                boolean z2 = iM46111w == 181 && (iM46074C == 49 || iM46074C == 47) && iM46111w2 == 3;
                if (iM46074C == 49) {
                    z2 &= iM46098j == 1195456820;
                }
                if (z2) {
                    m46759b(j3, c4177ah, interfaceC4883qoArr);
                }
            }
            c4177ah.m46093f(iM46088d);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m46759b(long j3, C4177ah c4177ah, InterfaceC4883qo[] interfaceC4883qoArr) {
        int iM46111w = c4177ah.m46111w();
        if ((iM46111w & 64) != 0) {
            c4177ah.m46095g(1);
            int i3 = (iM46111w & 31) * 3;
            int iM46088d = c4177ah.m46088d();
            for (InterfaceC4883qo interfaceC4883qo : interfaceC4883qoArr) {
                c4177ah.m46093f(iM46088d);
                interfaceC4883qo.mo46618a(c4177ah, i3);
                if (j3 != C16907C.TIME_UNSET) {
                    interfaceC4883qo.mo46617a(j3, 1, i3, 0, null);
                }
            }
        }
    }
}

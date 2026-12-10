package com.applovin.impl;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: renamed from: com.applovin.impl.lk */
/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractC4587lk {

    /* JADX INFO: renamed from: a */
    private static final int[] f56113a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    private static boolean m49571a(int i3, boolean z2) {
        if ((i3 >>> 8) == 3368816) {
            return true;
        }
        if (i3 == 1751476579 && z2) {
            return true;
        }
        for (int i4 : f56113a) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49572a(InterfaceC4538k8 interfaceC4538k8) {
        return m49574a(interfaceC4538k8, true, false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49573a(InterfaceC4538k8 interfaceC4538k8, boolean z2) {
        return m49574a(interfaceC4538k8, false, z2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49574a(InterfaceC4538k8 interfaceC4538k8, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        int i3;
        long jMo45801a = interfaceC4538k8.mo45801a();
        long j3 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j4 = -1;
        int i4 = (jMo45801a > (-1L) ? 1 : (jMo45801a == (-1L) ? 0 : -1));
        if (i4 != 0 && jMo45801a <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j3 = jMo45801a;
        }
        int i5 = (int) j3;
        C4177ah c4177ah = new C4177ah(64);
        boolean z6 = false;
        int i6 = 0;
        boolean z7 = false;
        while (true) {
            if (i6 < i5) {
                c4177ah.m46089d(8);
                if (interfaceC4538k8.mo45809b(c4177ah.m46087c(), z6 ? 1 : 0, 8, true)) {
                    long jM46113y = c4177ah.m46113y();
                    int iM46098j = c4177ah.m46098j();
                    if (jM46113y == 1) {
                        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 8, 8);
                        c4177ah.m46091e(16);
                        jM46113y = c4177ah.m46107s();
                        i3 = 16;
                    } else {
                        if (jM46113y == 0) {
                            long jMo45801a2 = interfaceC4538k8.mo45801a();
                            if (jMo45801a2 != j4) {
                                jM46113y = (jMo45801a2 - interfaceC4538k8.mo45812d()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j5 = i3;
                    if (jM46113y < j5) {
                        return z6;
                    }
                    i6 += i3;
                    if (iM46098j == 1836019574) {
                        i5 += (int) jM46113y;
                        if (i4 != 0 && i5 > jMo45801a) {
                            i5 = (int) jMo45801a;
                        }
                        j4 = -1;
                    } else {
                        if (iM46098j == 1836019558 || iM46098j == 1836475768) {
                            z4 = true;
                            z5 = true;
                            if (z7 || z2 != z5) {
                                return false;
                            }
                            return z4;
                        }
                        int i7 = i4;
                        if ((((long) i6) + jM46113y) - j5 < i5) {
                            int i8 = (int) (jM46113y - j5);
                            i6 += i8;
                            if (iM46098j == 1718909296) {
                                if (i8 < 8) {
                                    return false;
                                }
                                c4177ah.m46089d(i8);
                                interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, i8);
                                int i9 = i8 / 4;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    if (i10 != 1) {
                                        if (m49571a(c4177ah.m46098j(), z3)) {
                                            z7 = true;
                                            break;
                                        }
                                    } else {
                                        c4177ah.m46095g(4);
                                    }
                                }
                                if (!z7) {
                                    return false;
                                }
                            } else if (i8 != 0) {
                                interfaceC4538k8.mo45810c(i8);
                            }
                            i4 = i7;
                            j4 = -1;
                            z6 = false;
                        }
                    }
                }
            }
            z4 = true;
            z5 = false;
            if (z7) {
            }
            return false;
        }
    }
}

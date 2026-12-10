package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.w8 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC5234w8 {

    /* JADX INFO: renamed from: com.applovin.impl.w8$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C5345z8 f60017a;

        public a(C5345z8 c5345z8) {
            this.f60017a = c5345z8;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4175af m53375a(InterfaceC4538k8 interfaceC4538k8, boolean z2) {
        C4175af c4175afM54130a = new C5310ya().m54130a(interfaceC4538k8, z2 ? null : C5236wa.f60035b);
        if (c4175afM54130a == null || c4175afM54130a.m46061c() == 0) {
            return null;
        }
        return c4175afM54130a;
    }

    /* JADX INFO: renamed from: a */
    private static C4584lh m53376a(InterfaceC4538k8 interfaceC4538k8, int i3) {
        C4177ah c4177ah = new C4177ah(i3);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, i3);
        c4177ah.m46095g(4);
        int iM46098j = c4177ah.m46098j();
        String strM46078a = c4177ah.m46078a(c4177ah.m46098j(), Charsets.US_ASCII);
        String strM46086c = c4177ah.m46086c(c4177ah.m46098j());
        int iM46098j2 = c4177ah.m46098j();
        int iM46098j3 = c4177ah.m46098j();
        int iM46098j4 = c4177ah.m46098j();
        int iM46098j5 = c4177ah.m46098j();
        int iM46098j6 = c4177ah.m46098j();
        byte[] bArr = new byte[iM46098j6];
        c4177ah.m46083a(bArr, 0, iM46098j6);
        return new C4584lh(iM46098j, strM46078a, strM46086c, iM46098j2, iM46098j3, iM46098j4, iM46098j5, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C5345z8.a m53377a(C4177ah c4177ah) {
        c4177ah.m46095g(1);
        int iM46114z = c4177ah.m46114z();
        long jM46088d = ((long) c4177ah.m46088d()) + ((long) iM46114z);
        int i3 = iM46114z / 18;
        long[] jArrCopyOf = new long[i3];
        long[] jArrCopyOf2 = new long[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            long jM46107s = c4177ah.m46107s();
            if (jM46107s == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i4);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i4);
                break;
            }
            jArrCopyOf[i4] = jM46107s;
            jArrCopyOf2[i4] = c4177ah.m46107s();
            c4177ah.m46095g(2);
        }
        c4177ah.m46095g((int) (jM46088d - ((long) c4177ah.m46088d())));
        return new C5345z8.a(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53378a(InterfaceC4538k8 interfaceC4538k8) {
        C4177ah c4177ah = new C4177ah(4);
        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 4);
        return c4177ah.m46113y() == 1716281667;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53379a(InterfaceC4538k8 interfaceC4538k8, a aVar) {
        interfaceC4538k8.mo45807b();
        C5353zg c5353zg = new C5353zg(new byte[4]);
        interfaceC4538k8.mo45811c(c5353zg.f60903a, 0, 4);
        boolean zM54485f = c5353zg.m54485f();
        int iM54469a = c5353zg.m54469a(7);
        int iM54469a2 = c5353zg.m54469a(24) + 4;
        if (iM54469a == 0) {
            aVar.f60017a = m53383c(interfaceC4538k8);
        } else {
            C5345z8 c5345z8 = aVar.f60017a;
            if (c5345z8 == null) {
                throw new IllegalArgumentException();
            }
            if (iM54469a == 3) {
                aVar.f60017a = c5345z8.m54416a(m53382b(interfaceC4538k8, iM54469a2));
            } else if (iM54469a == 4) {
                aVar.f60017a = c5345z8.m54419b(m53384c(interfaceC4538k8, iM54469a2));
            } else if (iM54469a == 6) {
                aVar.f60017a = c5345z8.m54417a(Collections.singletonList(m53376a(interfaceC4538k8, iM54469a2)));
            } else {
                interfaceC4538k8.mo45802a(iM54469a2);
            }
        }
        return zM54485f;
    }

    /* JADX INFO: renamed from: b */
    public static int m53380b(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        interfaceC4538k8.mo45807b();
        C4177ah c4177ah = new C4177ah(2);
        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 2);
        int iM46074C = c4177ah.m46074C();
        if ((iM46074C >> 2) == 16382) {
            interfaceC4538k8.mo45807b();
            return iM46074C;
        }
        interfaceC4538k8.mo45807b();
        throw C4250ch.m46849a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: b */
    public static C4175af m53381b(InterfaceC4538k8 interfaceC4538k8, boolean z2) {
        interfaceC4538k8.mo45807b();
        long jMo45812d = interfaceC4538k8.mo45812d();
        C4175af c4175afM53375a = m53375a(interfaceC4538k8, z2);
        interfaceC4538k8.mo45802a((int) (interfaceC4538k8.mo45812d() - jMo45812d));
        return c4175afM53375a;
    }

    /* JADX INFO: renamed from: b */
    private static C5345z8.a m53382b(InterfaceC4538k8 interfaceC4538k8, int i3) {
        C4177ah c4177ah = new C4177ah(i3);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, i3);
        return m53377a(c4177ah);
    }

    /* JADX INFO: renamed from: c */
    private static C5345z8 m53383c(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArr = new byte[38];
        interfaceC4538k8.mo45813d(bArr, 0, 38);
        return new C5345z8(bArr, 4);
    }

    /* JADX INFO: renamed from: c */
    private static List m53384c(InterfaceC4538k8 interfaceC4538k8, int i3) {
        C4177ah c4177ah = new C4177ah(i3);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, i3);
        c4177ah.m46095g(4);
        return Arrays.asList(AbstractC4373fr.m48127a(c4177ah, false, false).f54557b);
    }

    /* JADX INFO: renamed from: d */
    public static void m53385d(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        C4177ah c4177ah = new C4177ah(4);
        interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, 4);
        if (c4177ah.m46113y() != 1716281667) {
            throw C4250ch.m46849a("Failed to read FLAC stream marker.", null);
        }
    }
}

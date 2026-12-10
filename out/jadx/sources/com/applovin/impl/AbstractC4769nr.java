package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: renamed from: com.applovin.impl.nr */
/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractC4769nr {

    /* JADX INFO: renamed from: com.applovin.impl.nr$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f57026a;

        /* JADX INFO: renamed from: b */
        public final long f57027b;

        private a(int i3, long j3) {
            this.f57026a = i3;
            this.f57027b = j3;
        }

        /* JADX INFO: renamed from: a */
        public static a m50333a(InterfaceC4538k8 interfaceC4538k8, C4177ah c4177ah) {
            interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 8);
            c4177ah.m46093f(0);
            return new a(c4177ah.m46098j(), c4177ah.m46104p());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4732mr m50331a(InterfaceC4538k8 interfaceC4538k8) {
        byte[] bArr;
        AbstractC4198b1.m46363a(interfaceC4538k8);
        C4177ah c4177ah = new C4177ah(16);
        if (a.m50333a(interfaceC4538k8, c4177ah).f57026a != 1380533830) {
            return null;
        }
        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 4);
        c4177ah.m46093f(0);
        int iM46098j = c4177ah.m46098j();
        if (iM46098j != 1463899717) {
            AbstractC4791oc.m50447b("WavHeaderReader", "Unsupported RIFF format: " + iM46098j);
            return null;
        }
        a aVarM50333a = a.m50333a(interfaceC4538k8, c4177ah);
        while (aVarM50333a.f57026a != 1718449184) {
            interfaceC4538k8.mo45810c((int) aVarM50333a.f57027b);
            aVarM50333a = a.m50333a(interfaceC4538k8, c4177ah);
        }
        AbstractC4198b1.m46369b(aVarM50333a.f57027b >= 16);
        interfaceC4538k8.mo45811c(c4177ah.m46087c(), 0, 16);
        c4177ah.m46093f(0);
        int iM46106r = c4177ah.m46106r();
        int iM46106r2 = c4177ah.m46106r();
        int iM46105q = c4177ah.m46105q();
        int iM46105q2 = c4177ah.m46105q();
        int iM46106r3 = c4177ah.m46106r();
        int iM46106r4 = c4177ah.m46106r();
        int i3 = ((int) aVarM50333a.f57027b) - 16;
        if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            interfaceC4538k8.mo45811c(bArr2, 0, i3);
            bArr = bArr2;
        } else {
            bArr = AbstractC5288xp.f60492f;
        }
        return new C4732mr(iM46106r, iM46106r2, iM46105q, iM46105q2, iM46106r3, iM46106r4, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static Pair m50332b(InterfaceC4538k8 interfaceC4538k8) throws C4250ch {
        AbstractC4198b1.m46363a(interfaceC4538k8);
        interfaceC4538k8.mo45807b();
        C4177ah c4177ah = new C4177ah(8);
        a aVarM50333a = a.m50333a(interfaceC4538k8, c4177ah);
        while (true) {
            int i3 = aVarM50333a.f57026a;
            if (i3 == 1684108385) {
                interfaceC4538k8.mo45802a(8);
                long jMo45814f = interfaceC4538k8.mo45814f();
                long j3 = aVarM50333a.f57027b + jMo45814f;
                long jMo45801a = interfaceC4538k8.mo45801a();
                if (jMo45801a != -1 && j3 > jMo45801a) {
                    AbstractC4791oc.m50452d("WavHeaderReader", "Data exceeds input length: " + j3 + ", " + jMo45801a);
                    j3 = jMo45801a;
                }
                return Pair.create(Long.valueOf(jMo45814f), Long.valueOf(j3));
            }
            if (i3 != 1380533830 && i3 != 1718449184) {
                AbstractC4791oc.m50452d("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarM50333a.f57026a);
            }
            long j4 = aVarM50333a.f57027b + 8;
            if (aVarM50333a.f57026a == 1380533830) {
                j4 = 12;
            }
            if (j4 > 2147483647L) {
                throw C4250ch.m46848a("Chunk is too large (~2GB+) to skip; id: " + aVarM50333a.f57026a);
            }
            interfaceC4538k8.mo45802a((int) j4);
            aVarM50333a = a.m50333a(interfaceC4538k8, c4177ah);
        }
    }
}

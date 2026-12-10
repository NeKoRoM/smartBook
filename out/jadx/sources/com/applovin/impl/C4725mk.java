package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.mk */
/* JADX INFO: loaded from: classes.dex */
final class C4725mk {

    /* JADX INFO: renamed from: a */
    private final C4177ah f56795a = new C4177ah(8);

    /* JADX INFO: renamed from: b */
    private int f56796b;

    /* JADX INFO: renamed from: a */
    private long m50147a(InterfaceC4538k8 interfaceC4538k8) {
        int i3 = 0;
        interfaceC4538k8.mo45811c(this.f56795a.m46087c(), 0, 1);
        int i4 = this.f56795a.m46087c()[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while ((i4 & i5) == 0) {
            i5 >>= 1;
            i6++;
        }
        int i7 = i4 & (~i5);
        interfaceC4538k8.mo45811c(this.f56795a.m46087c(), 1, i6);
        while (i3 < i6) {
            i3++;
            i7 = (this.f56795a.m46087c()[i3] & 255) + (i7 << 8);
        }
        this.f56796b += i6 + 1;
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public boolean m50148b(InterfaceC4538k8 interfaceC4538k8) {
        long jMo45801a = interfaceC4538k8.mo45801a();
        long j3 = 1024;
        if (jMo45801a != -1 && jMo45801a <= 1024) {
            j3 = jMo45801a;
        }
        int i3 = (int) j3;
        interfaceC4538k8.mo45811c(this.f56795a.m46087c(), 0, 4);
        long jM46113y = this.f56795a.m46113y();
        this.f56796b = 4;
        while (jM46113y != 440786851) {
            int i4 = this.f56796b + 1;
            this.f56796b = i4;
            if (i4 == i3) {
                return false;
            }
            interfaceC4538k8.mo45811c(this.f56795a.m46087c(), 0, 1);
            jM46113y = ((jM46113y << 8) & (-256)) | ((long) (this.f56795a.m46087c()[0] & 255));
        }
        long jM50147a = m50147a(interfaceC4538k8);
        long j4 = this.f56796b;
        if (jM50147a == Long.MIN_VALUE) {
            return false;
        }
        if (jMo45801a != -1 && j4 + jM50147a >= jMo45801a) {
            return false;
        }
        while (true) {
            long j5 = this.f56796b;
            long j6 = j4 + jM50147a;
            if (j5 >= j6) {
                return j5 == j6;
            }
            if (m50147a(interfaceC4538k8) == Long.MIN_VALUE) {
                return false;
            }
            long jM50147a2 = m50147a(interfaceC4538k8);
            if (jM50147a2 < 0 || jM50147a2 > 2147483647L) {
                return false;
            }
            if (jM50147a2 != 0) {
                int i5 = (int) jM50147a2;
                interfaceC4538k8.mo45810c(i5);
                this.f56796b += i5;
            }
        }
    }
}

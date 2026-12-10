package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: renamed from: com.applovin.impl.ya */
/* JADX INFO: loaded from: classes6.dex */
public final class C5310ya {

    /* JADX INFO: renamed from: a */
    private final C4177ah f60641a = new C4177ah(10);

    /* JADX INFO: renamed from: a */
    public C4175af m54130a(InterfaceC4538k8 interfaceC4538k8, C5236wa.a aVar) {
        C4175af c4175afM53432a = null;
        int i3 = 0;
        while (true) {
            try {
                interfaceC4538k8.mo45811c(this.f60641a.m46087c(), 0, 10);
                this.f60641a.m46093f(0);
                if (this.f60641a.m46114z() != 4801587) {
                    break;
                }
                this.f60641a.m46095g(3);
                int iM46110v = this.f60641a.m46110v();
                int i4 = iM46110v + 10;
                if (c4175afM53432a == null) {
                    byte[] bArr = new byte[i4];
                    System.arraycopy(this.f60641a.m46087c(), 0, bArr, 0, 10);
                    interfaceC4538k8.mo45811c(bArr, 10, iM46110v);
                    c4175afM53432a = new C5236wa(aVar).m53432a(bArr, i4);
                } else {
                    interfaceC4538k8.mo45810c(iM46110v);
                }
                i3 += i4;
            } catch (EOFException unused) {
            }
        }
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45810c(i3);
        return c4175afM53432a;
    }
}

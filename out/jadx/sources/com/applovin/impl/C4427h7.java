package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: renamed from: com.applovin.impl.h7 */
/* JADX INFO: loaded from: classes13.dex */
public final class C4427h7 implements InterfaceC4883qo {

    /* JADX INFO: renamed from: a */
    private final byte[] f54885a = new byte[4096];

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public /* synthetic */ int mo46614a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2) {
        return y10.m54061a(this, interfaceC4351f5, i3, z2);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public int mo46615a(InterfaceC4351f5 interfaceC4351f5, int i3, boolean z2, int i4) throws EOFException {
        int iMo45800a = interfaceC4351f5.mo45800a(this.f54885a, 0, Math.min(this.f54885a.length, i3));
        if (iMo45800a != -1) {
            return iMo45800a;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public void mo46617a(long j3, int i3, int i4, int i5, InterfaceC4883qo.a aVar) {
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46618a(C4177ah c4177ah, int i3) {
        y10.m54062b(this, c4177ah, i3);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public void mo46619a(C4177ah c4177ah, int i3, int i4) {
        c4177ah.m46095g(i3);
    }

    @Override // com.applovin.impl.InterfaceC4883qo
    /* JADX INFO: renamed from: a */
    public void mo46621a(C4318e9 c4318e9) {
    }
}

package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.sa */
/* JADX INFO: loaded from: classes11.dex */
final class C4943sa implements InterfaceC4425h5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4425h5 f57972a;

    /* JADX INFO: renamed from: b */
    private final int f57973b;

    /* JADX INFO: renamed from: c */
    private final a f57974c;

    /* JADX INFO: renamed from: d */
    private final byte[] f57975d;

    /* JADX INFO: renamed from: e */
    private int f57976e;

    /* JADX INFO: renamed from: com.applovin.impl.sa$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo46184a(C4177ah c4177ah);
    }

    public C4943sa(InterfaceC4425h5 interfaceC4425h5, int i3, a aVar) {
        AbstractC4198b1.m46366a(i3 > 0);
        this.f57972a = interfaceC4425h5;
        this.f57973b = i3;
        this.f57974c = aVar;
        this.f57975d = new byte[1];
        this.f57976e = i3;
    }

    /* JADX INFO: renamed from: g */
    private boolean m51454g() {
        if (this.f57972a.mo45800a(this.f57975d, 0, 1) == -1) {
            return false;
        }
        int i3 = (this.f57975d[0] & 255) << 4;
        if (i3 == 0) {
            return true;
        }
        byte[] bArr = new byte[i3];
        int i4 = i3;
        int i5 = 0;
        while (i4 > 0) {
            int iMo45800a = this.f57972a.mo45800a(bArr, i5, i4);
            if (iMo45800a == -1) {
                return false;
            }
            i5 += iMo45800a;
            i4 -= iMo45800a;
        }
        while (i3 > 0 && bArr[i3 - 1] == 0) {
            i3--;
        }
        if (i3 > 0) {
            this.f57974c.mo46184a(new C4177ah(bArr, i3));
        }
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) {
        if (this.f57976e == 0) {
            if (!m51454g()) {
                return -1;
            }
            this.f57976e = this.f57973b;
        }
        int iMo45800a = this.f57972a.mo45800a(bArr, i3, Math.min(this.f57976e, i4));
        if (iMo45800a != -1) {
            this.f57976e -= iMo45800a;
        }
        return iMo45800a;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public void mo45733a(InterfaceC5287xo interfaceC5287xo) {
        AbstractC4198b1.m46363a(interfaceC5287xo);
        this.f57972a.mo45733a(interfaceC5287xo);
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f57972a.mo46750c();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: e */
    public Map mo45737e() {
        return this.f57972a.mo45737e();
    }
}

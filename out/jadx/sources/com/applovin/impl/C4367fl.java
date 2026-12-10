package com.applovin.impl;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.fl */
/* JADX INFO: loaded from: classes9.dex */
public final class C4367fl implements InterfaceC4425h5 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4425h5 f54461a;

    /* JADX INFO: renamed from: b */
    private long f54462b;

    /* JADX INFO: renamed from: c */
    private Uri f54463c = Uri.EMPTY;

    /* JADX INFO: renamed from: d */
    private Map f54464d = Collections.emptyMap();

    public C4367fl(InterfaceC4425h5 interfaceC4425h5) {
        this.f54461a = (InterfaceC4425h5) AbstractC4198b1.m46363a(interfaceC4425h5);
    }

    @Override // com.applovin.impl.InterfaceC4351f5
    /* JADX INFO: renamed from: a */
    public int mo45800a(byte[] bArr, int i3, int i4) {
        int iMo45800a = this.f54461a.mo45800a(bArr, i3, i4);
        if (iMo45800a != -1) {
            this.f54462b += (long) iMo45800a;
        }
        return iMo45800a;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public long mo46749a(C4535k5 c4535k5) {
        this.f54463c = c4535k5.f55699a;
        this.f54464d = Collections.emptyMap();
        long jMo46749a = this.f54461a.mo46749a(c4535k5);
        this.f54463c = (Uri) AbstractC4198b1.m46363a(mo46750c());
        this.f54464d = mo45737e();
        return jMo46749a;
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: a */
    public void mo45733a(InterfaceC5287xo interfaceC5287xo) {
        AbstractC4198b1.m46363a(interfaceC5287xo);
        this.f54461a.mo45733a(interfaceC5287xo);
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: c */
    public Uri mo46750c() {
        return this.f54461a.mo46750c();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    public void close() {
        this.f54461a.close();
    }

    @Override // com.applovin.impl.InterfaceC4425h5
    /* JADX INFO: renamed from: e */
    public Map mo45737e() {
        return this.f54461a.mo45737e();
    }

    /* JADX INFO: renamed from: g */
    public long m48045g() {
        return this.f54462b;
    }

    /* JADX INFO: renamed from: h */
    public Uri m48046h() {
        return this.f54463c;
    }

    /* JADX INFO: renamed from: i */
    public Map m48047i() {
        return this.f54464d;
    }
}

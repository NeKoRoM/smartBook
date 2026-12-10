package com.applovin.impl;

import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.sl */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC5099sl extends AbstractC5316yg implements InterfaceC4763nl {

    /* JADX INFO: renamed from: d */
    private InterfaceC4763nl f59112d;

    /* JADX INFO: renamed from: f */
    private long f59113f;

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return ((InterfaceC4763nl) AbstractC4198b1.m46363a(this.f59112d)).mo46228a();
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        return ((InterfaceC4763nl) AbstractC4198b1.m46363a(this.f59112d)).mo46229a(j3 - this.f59113f);
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        return ((InterfaceC4763nl) AbstractC4198b1.m46363a(this.f59112d)).mo46230a(i3) + this.f59113f;
    }

    /* JADX INFO: renamed from: a */
    public void m52520a(long j3, InterfaceC4763nl interfaceC4763nl, long j4) {
        this.f60677b = j3;
        this.f59112d = interfaceC4763nl;
        if (j4 != Long.MAX_VALUE) {
            j3 = j4;
        }
        this.f59113f = j3;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        return ((InterfaceC4763nl) AbstractC4198b1.m46363a(this.f59112d)).mo46231b(j3 - this.f59113f);
    }

    @Override // com.applovin.impl.AbstractC4569l2
    /* JADX INFO: renamed from: b */
    public void mo48190b() {
        super.mo48190b();
        this.f59112d = null;
    }
}

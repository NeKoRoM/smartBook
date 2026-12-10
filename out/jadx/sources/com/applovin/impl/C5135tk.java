package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.tk */
/* JADX INFO: loaded from: classes12.dex */
public final class C5135tk extends AbstractC4292dk {

    /* JADX INFO: renamed from: a */
    private final C4177ah f59263a = new C4177ah();

    /* JADX INFO: renamed from: b */
    private final C5353zg f59264b = new C5353zg();

    /* JADX INFO: renamed from: c */
    private C4444ho f59265c;

    @Override // com.applovin.impl.AbstractC4292dk
    /* JADX INFO: renamed from: a */
    protected C4175af mo45732a(C4287df c4287df, ByteBuffer byteBuffer) {
        C4175af.b c5209vk;
        C4444ho c4444ho = this.f59265c;
        if (c4444ho == null || c4287df.f53957j != c4444ho.m48598c()) {
            C4444ho c4444ho2 = new C4444ho(c4287df.f57080f);
            this.f59265c = c4444ho2;
            c4444ho2.m48595a(c4287df.f57080f - c4287df.f53957j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f59263a.m46082a(bArrArray, iLimit);
        this.f59264b.m54474a(bArrArray, iLimit);
        this.f59264b.m54482d(39);
        long jM54469a = (((long) this.f59264b.m54469a(1)) << 32) | ((long) this.f59264b.m54469a(32));
        this.f59264b.m54482d(20);
        int iM54469a = this.f59264b.m54469a(12);
        int iM54469a2 = this.f59264b.m54469a(8);
        this.f59263a.m46095g(14);
        if (iM54469a2 == 0) {
            c5209vk = new C5209vk();
        } else if (iM54469a2 == 255) {
            c5209vk = C5317yh.m54166a(this.f59263a, iM54469a, jM54469a);
        } else if (iM54469a2 == 4) {
            c5209vk = C5246wk.m53516a(this.f59263a);
        } else if (iM54469a2 != 5) {
            c5209vk = iM54469a2 != 6 ? null : C4296do.m47374a(this.f59263a, jM54469a, this.f59265c);
        } else {
            c5209vk = C5172uk.m53007a(this.f59263a, jM54469a, this.f59265c);
        }
        return c5209vk == null ? new C4175af(new C4175af.b[0]) : new C4175af(c5209vk);
    }
}

package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.g2 */
/* JADX INFO: loaded from: classes11.dex */
final class C4385g2 extends C4784o5 {

    /* JADX INFO: renamed from: j */
    private long f54599j;

    /* JADX INFO: renamed from: k */
    private int f54600k;

    /* JADX INFO: renamed from: l */
    private int f54601l;

    public C4385g2() {
        super(2);
        this.f54601l = 32;
    }

    /* JADX INFO: renamed from: b */
    private boolean m48188b(C4784o5 c4784o5) {
        ByteBuffer byteBuffer;
        if (!m48195m()) {
            return true;
        }
        if (this.f54600k >= this.f54601l || c4784o5.m49368d() != m49368d()) {
            return false;
        }
        ByteBuffer byteBuffer2 = c4784o5.f57078c;
        return byteBuffer2 == null || (byteBuffer = this.f57078c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    /* JADX INFO: renamed from: a */
    public boolean m48189a(C4784o5 c4784o5) {
        AbstractC4198b1.m46366a(!c4784o5.m50372h());
        AbstractC4198b1.m46366a(!c4784o5.m49367c());
        AbstractC4198b1.m46366a(!c4784o5.m49371e());
        if (!m48188b(c4784o5)) {
            return false;
        }
        int i3 = this.f54600k;
        this.f54600k = i3 + 1;
        if (i3 == 0) {
            this.f57080f = c4784o5.f57080f;
            if (c4784o5.m49372f()) {
                m49370e(1);
            }
        }
        if (c4784o5.m49368d()) {
            m49370e(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = c4784o5.f57078c;
        if (byteBuffer != null) {
            m50370g(byteBuffer.remaining());
            this.f57078c.put(byteBuffer);
        }
        this.f54599j = c4784o5.f57080f;
        return true;
    }

    @Override // com.applovin.impl.C4784o5, com.applovin.impl.AbstractC4569l2
    /* JADX INFO: renamed from: b */
    public void mo48190b() {
        super.mo48190b();
        this.f54600k = 0;
    }

    /* JADX INFO: renamed from: i */
    public void m48191i(int i3) {
        AbstractC4198b1.m46366a(i3 > 0);
        this.f54601l = i3;
    }

    /* JADX INFO: renamed from: j */
    public long m48192j() {
        return this.f57080f;
    }

    /* JADX INFO: renamed from: k */
    public long m48193k() {
        return this.f54599j;
    }

    /* JADX INFO: renamed from: l */
    public int m48194l() {
        return this.f54600k;
    }

    /* JADX INFO: renamed from: m */
    public boolean m48195m() {
        return this.f54600k > 0;
    }
}

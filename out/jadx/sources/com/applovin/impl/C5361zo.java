package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.zo */
/* JADX INFO: loaded from: classes8.dex */
final class C5361zo extends AbstractC5338z1 {

    /* JADX INFO: renamed from: i */
    private int f60940i;

    /* JADX INFO: renamed from: j */
    private int f60941j;

    /* JADX INFO: renamed from: k */
    private boolean f60942k;

    /* JADX INFO: renamed from: l */
    private int f60943l;

    /* JADX INFO: renamed from: m */
    private byte[] f60944m = AbstractC5288xp.f60492f;

    /* JADX INFO: renamed from: n */
    private int f60945n;

    /* JADX INFO: renamed from: o */
    private long f60946o;

    /* JADX INFO: renamed from: a */
    public void m54525a(int i3, int i4) {
        this.f60940i = i3;
        this.f60941j = i4;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        if (i3 == 0) {
            return;
        }
        int iMin = Math.min(i3, this.f60943l);
        this.f60946o += (long) (iMin / this.f60746b.f57335d);
        this.f60943l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f60943l > 0) {
            return;
        }
        int i4 = i3 - iMin;
        int length = (this.f60945n + i4) - this.f60944m.length;
        ByteBuffer byteBufferM54302a = m54302a(length);
        int iM53913a = AbstractC5288xp.m53913a(length, 0, this.f60945n);
        byteBufferM54302a.put(this.f60944m, 0, iM53913a);
        int iM53913a2 = AbstractC5288xp.m53913a(length - iM53913a, 0, i4);
        byteBuffer.limit(byteBuffer.position() + iM53913a2);
        byteBufferM54302a.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i5 = i4 - iM53913a2;
        int i6 = this.f60945n - iM53913a;
        this.f60945n = i6;
        byte[] bArr = this.f60944m;
        System.arraycopy(bArr, iM53913a, bArr, 0, i6);
        byteBuffer.get(this.f60944m, this.f60945n, i5);
        this.f60945n += i5;
        byteBufferM54302a.flip();
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: b */
    public InterfaceC4817p1.a mo46222b(InterfaceC4817p1.a aVar) throws InterfaceC4817p1.b {
        if (aVar.f57334c != 2) {
            throw new InterfaceC4817p1.b(aVar);
        }
        this.f60942k = true;
        return (this.f60940i == 0 && this.f60941j == 0) ? InterfaceC4817p1.a.f57331e : aVar;
    }

    @Override // com.applovin.impl.AbstractC5338z1, com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: c */
    public boolean mo50583c() {
        return super.mo50583c() && this.f60945n == 0;
    }

    @Override // com.applovin.impl.AbstractC5338z1, com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: d */
    public ByteBuffer mo50584d() {
        int i3;
        if (super.mo50583c() && (i3 = this.f60945n) > 0) {
            m54302a(i3).put(this.f60944m, 0, this.f60945n).flip();
            this.f60945n = 0;
        }
        return super.mo50584d();
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: g */
    protected void mo46224g() {
        if (this.f60942k) {
            this.f60942k = false;
            int i3 = this.f60941j;
            int i4 = this.f60746b.f57335d;
            this.f60944m = new byte[i3 * i4];
            this.f60943l = this.f60940i * i4;
        }
        this.f60945n = 0;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: h */
    protected void mo46225h() {
        if (this.f60942k) {
            int i3 = this.f60945n;
            if (i3 > 0) {
                this.f60946o += (long) (i3 / this.f60746b.f57335d);
            }
            this.f60945n = 0;
        }
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: i */
    protected void mo46226i() {
        this.f60944m = AbstractC5288xp.f60492f;
    }

    /* JADX INFO: renamed from: j */
    public long m54526j() {
        return this.f60946o;
    }

    /* JADX INFO: renamed from: k */
    public void m54527k() {
        this.f60946o = 0L;
    }
}

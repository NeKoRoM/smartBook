package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.ak */
/* JADX INFO: loaded from: classes8.dex */
public final class C4180ak extends AbstractC5338z1 {

    /* JADX INFO: renamed from: i */
    private final long f53132i;

    /* JADX INFO: renamed from: j */
    private final long f53133j;

    /* JADX INFO: renamed from: k */
    private final short f53134k;

    /* JADX INFO: renamed from: l */
    private int f53135l;

    /* JADX INFO: renamed from: m */
    private boolean f53136m;

    /* JADX INFO: renamed from: n */
    private byte[] f53137n;

    /* JADX INFO: renamed from: o */
    private byte[] f53138o;

    /* JADX INFO: renamed from: p */
    private int f53139p;

    /* JADX INFO: renamed from: q */
    private int f53140q;

    /* JADX INFO: renamed from: r */
    private int f53141r;

    /* JADX INFO: renamed from: s */
    private boolean f53142s;

    /* JADX INFO: renamed from: t */
    private long f53143t;

    public C4180ak() {
        this(150000L, 20000L, (short) 1024);
    }

    public C4180ak(long j3, long j4, short s2) {
        AbstractC4198b1.m46366a(j4 <= j3);
        this.f53132i = j3;
        this.f53133j = j4;
        this.f53134k = s2;
        byte[] bArr = AbstractC5288xp.f60492f;
        this.f53137n = bArr;
        this.f53138o = bArr;
    }

    /* JADX INFO: renamed from: a */
    private int m46211a(long j3) {
        return (int) ((j3 * ((long) this.f60746b.f57332a)) / 1000000);
    }

    /* JADX INFO: renamed from: a */
    private void m46212a(ByteBuffer byteBuffer, byte[] bArr, int i3) {
        int iMin = Math.min(byteBuffer.remaining(), this.f53141r);
        int i4 = this.f53141r - iMin;
        System.arraycopy(bArr, i3 - i4, this.f53138o, 0, i4);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f53138o, i4, iMin);
    }

    /* JADX INFO: renamed from: a */
    private void m46213a(byte[] bArr, int i3) {
        m54302a(i3).put(bArr, 0, i3).flip();
        if (i3 > 0) {
            this.f53142s = true;
        }
    }

    /* JADX INFO: renamed from: b */
    private int m46214b(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f53134k);
        int i3 = this.f53135l;
        return ((iLimit / i3) * i3) + i3;
    }

    /* JADX INFO: renamed from: c */
    private int m46215c(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f53134k) {
                int i3 = this.f53135l;
                return i3 * (iPosition / i3);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: d */
    private void m46216d(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m54302a(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f53142s = true;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m46217e(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM46215c = m46215c(byteBuffer);
        int iPosition = iM46215c - byteBuffer.position();
        byte[] bArr = this.f53137n;
        int length = bArr.length;
        int i3 = this.f53140q;
        int i4 = length - i3;
        if (iM46215c < iLimit && iPosition < i4) {
            m46213a(bArr, i3);
            this.f53140q = 0;
            this.f53139p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i4);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f53137n, this.f53140q, iMin);
        int i5 = this.f53140q + iMin;
        this.f53140q = i5;
        byte[] bArr2 = this.f53137n;
        if (i5 == bArr2.length) {
            if (this.f53142s) {
                m46213a(bArr2, this.f53141r);
                this.f53143t += (long) ((this.f53140q - (this.f53141r * 2)) / this.f53135l);
            } else {
                this.f53143t += (long) ((i5 - this.f53141r) / this.f53135l);
            }
            m46212a(byteBuffer, this.f53137n, this.f53140q);
            this.f53140q = 0;
            this.f53139p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: f */
    private void m46218f(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f53137n.length));
        int iM46214b = m46214b(byteBuffer);
        if (iM46214b == byteBuffer.position()) {
            this.f53139p = 1;
        } else {
            byteBuffer.limit(iM46214b);
            m46216d(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: g */
    private void m46219g(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iM46215c = m46215c(byteBuffer);
        byteBuffer.limit(iM46215c);
        this.f53143t += (long) (byteBuffer.remaining() / this.f53135l);
        m46212a(byteBuffer, this.f53138o, this.f53141r);
        if (iM46215c < iLimit) {
            m46213a(this.f53138o, this.f53141r);
            this.f53139p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m54303a()) {
            int i3 = this.f53139p;
            if (i3 == 0) {
                m46218f(byteBuffer);
            } else if (i3 == 1) {
                m46217e(byteBuffer);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m46219g(byteBuffer);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46221a(boolean z2) {
        this.f53136m = z2;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: b */
    public InterfaceC4817p1.a mo46222b(InterfaceC4817p1.a aVar) throws InterfaceC4817p1.b {
        if (aVar.f57334c == 2) {
            return this.f53136m ? aVar : InterfaceC4817p1.a.f57331e;
        }
        throw new InterfaceC4817p1.b(aVar);
    }

    @Override // com.applovin.impl.AbstractC5338z1, com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: f */
    public boolean mo46223f() {
        return this.f53136m;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: g */
    protected void mo46224g() {
        if (this.f53136m) {
            this.f53135l = this.f60746b.f57335d;
            int iM46211a = m46211a(this.f53132i) * this.f53135l;
            if (this.f53137n.length != iM46211a) {
                this.f53137n = new byte[iM46211a];
            }
            int iM46211a2 = m46211a(this.f53133j) * this.f53135l;
            this.f53141r = iM46211a2;
            if (this.f53138o.length != iM46211a2) {
                this.f53138o = new byte[iM46211a2];
            }
        }
        this.f53139p = 0;
        this.f53143t = 0L;
        this.f53140q = 0;
        this.f53142s = false;
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: h */
    protected void mo46225h() {
        int i3 = this.f53140q;
        if (i3 > 0) {
            m46213a(this.f53137n, i3);
        }
        if (this.f53142s) {
            return;
        }
        this.f53143t += (long) (this.f53141r / this.f53135l);
    }

    @Override // com.applovin.impl.AbstractC5338z1
    /* JADX INFO: renamed from: i */
    protected void mo46226i() {
        this.f53136m = false;
        this.f53141r = 0;
        byte[] bArr = AbstractC5288xp.f60492f;
        this.f53137n = bArr;
        this.f53138o = bArr;
    }

    /* JADX INFO: renamed from: j */
    public long m46227j() {
        return this.f53143t;
    }
}

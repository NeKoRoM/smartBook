package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: renamed from: com.applovin.impl.ok */
/* JADX INFO: loaded from: classes9.dex */
public final class C4799ok implements InterfaceC4817p1 {

    /* JADX INFO: renamed from: b */
    private int f57262b;

    /* JADX INFO: renamed from: c */
    private float f57263c = 1.0f;

    /* JADX INFO: renamed from: d */
    private float f57264d = 1.0f;

    /* JADX INFO: renamed from: e */
    private InterfaceC4817p1.a f57265e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4817p1.a f57266f;

    /* JADX INFO: renamed from: g */
    private InterfaceC4817p1.a f57267g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4817p1.a f57268h;

    /* JADX INFO: renamed from: i */
    private boolean f57269i;

    /* JADX INFO: renamed from: j */
    private C4762nk f57270j;

    /* JADX INFO: renamed from: k */
    private ByteBuffer f57271k;

    /* JADX INFO: renamed from: l */
    private ShortBuffer f57272l;

    /* JADX INFO: renamed from: m */
    private ByteBuffer f57273m;

    /* JADX INFO: renamed from: n */
    private long f57274n;

    /* JADX INFO: renamed from: o */
    private long f57275o;

    /* JADX INFO: renamed from: p */
    private boolean f57276p;

    public C4799ok() {
        InterfaceC4817p1.a aVar = InterfaceC4817p1.a.f57331e;
        this.f57265e = aVar;
        this.f57266f = aVar;
        this.f57267g = aVar;
        this.f57268h = aVar;
        ByteBuffer byteBuffer = InterfaceC4817p1.f57330a;
        this.f57271k = byteBuffer;
        this.f57272l = byteBuffer.asShortBuffer();
        this.f57273m = byteBuffer;
        this.f57262b = -1;
    }

    /* JADX INFO: renamed from: a */
    public long m50578a(long j3) {
        if (this.f57275o < 1024) {
            return (long) (((double) this.f57263c) * j3);
        }
        long jM50307c = this.f57274n - ((long) ((C4762nk) AbstractC4198b1.m46363a(this.f57270j)).m50307c());
        int i3 = this.f57268h.f57332a;
        int i4 = this.f57267g.f57332a;
        return i3 == i4 ? AbstractC5288xp.m53977c(j3, jM50307c, this.f57275o) : AbstractC5288xp.m53977c(j3, jM50307c * ((long) i3), this.f57275o * ((long) i4));
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public InterfaceC4817p1.a mo50579a(InterfaceC4817p1.a aVar) throws InterfaceC4817p1.b {
        if (aVar.f57334c != 2) {
            throw new InterfaceC4817p1.b(aVar);
        }
        int i3 = this.f57262b;
        if (i3 == -1) {
            i3 = aVar.f57332a;
        }
        this.f57265e = aVar;
        InterfaceC4817p1.a aVar2 = new InterfaceC4817p1.a(i3, aVar.f57333b, 2);
        this.f57266f = aVar2;
        this.f57269i = true;
        return aVar2;
    }

    /* JADX INFO: renamed from: a */
    public void m50580a(float f3) {
        if (this.f57264d != f3) {
            this.f57264d = f3;
            this.f57269i = true;
        }
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public void mo46220a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C4762nk c4762nk = (C4762nk) AbstractC4198b1.m46363a(this.f57270j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f57274n += (long) iRemaining;
            c4762nk.m50306b(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: b */
    public void mo50581b() {
        if (mo46223f()) {
            InterfaceC4817p1.a aVar = this.f57265e;
            this.f57267g = aVar;
            InterfaceC4817p1.a aVar2 = this.f57266f;
            this.f57268h = aVar2;
            if (this.f57269i) {
                this.f57270j = new C4762nk(aVar.f57332a, aVar.f57333b, this.f57263c, this.f57264d, aVar2.f57332a);
            } else {
                C4762nk c4762nk = this.f57270j;
                if (c4762nk != null) {
                    c4762nk.m50303a();
                }
            }
        }
        this.f57273m = InterfaceC4817p1.f57330a;
        this.f57274n = 0L;
        this.f57275o = 0L;
        this.f57276p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m50582b(float f3) {
        if (this.f57263c != f3) {
            this.f57263c = f3;
            this.f57269i = true;
        }
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: c */
    public boolean mo50583c() {
        C4762nk c4762nk;
        return this.f57276p && ((c4762nk = this.f57270j) == null || c4762nk.m50305b() == 0);
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: d */
    public ByteBuffer mo50584d() {
        int iM50305b;
        C4762nk c4762nk = this.f57270j;
        if (c4762nk != null && (iM50305b = c4762nk.m50305b()) > 0) {
            if (this.f57271k.capacity() < iM50305b) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM50305b).order(ByteOrder.nativeOrder());
                this.f57271k = byteBufferOrder;
                this.f57272l = byteBufferOrder.asShortBuffer();
            } else {
                this.f57271k.clear();
                this.f57272l.clear();
            }
            c4762nk.m50304a(this.f57272l);
            this.f57275o += (long) iM50305b;
            this.f57271k.limit(iM50305b);
            this.f57273m = this.f57271k;
        }
        ByteBuffer byteBuffer = this.f57273m;
        this.f57273m = InterfaceC4817p1.f57330a;
        return byteBuffer;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: e */
    public void mo50585e() {
        C4762nk c4762nk = this.f57270j;
        if (c4762nk != null) {
            c4762nk.m50308e();
        }
        this.f57276p = true;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: f */
    public boolean mo46223f() {
        return this.f57266f.f57332a != -1 && (Math.abs(this.f57263c - 1.0f) >= 1.0E-4f || Math.abs(this.f57264d - 1.0f) >= 1.0E-4f || this.f57266f.f57332a != this.f57265e.f57332a);
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    public void reset() {
        this.f57263c = 1.0f;
        this.f57264d = 1.0f;
        InterfaceC4817p1.a aVar = InterfaceC4817p1.a.f57331e;
        this.f57265e = aVar;
        this.f57266f = aVar;
        this.f57267g = aVar;
        this.f57268h = aVar;
        ByteBuffer byteBuffer = InterfaceC4817p1.f57330a;
        this.f57271k = byteBuffer;
        this.f57272l = byteBuffer.asShortBuffer();
        this.f57273m = byteBuffer;
        this.f57262b = -1;
        this.f57269i = false;
        this.f57270j = null;
        this.f57274n = 0L;
        this.f57275o = 0L;
        this.f57276p = false;
    }
}

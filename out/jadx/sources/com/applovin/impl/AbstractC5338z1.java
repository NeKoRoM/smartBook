package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.applovin.impl.z1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5338z1 implements InterfaceC4817p1 {

    /* JADX INFO: renamed from: b */
    protected InterfaceC4817p1.a f60746b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC4817p1.a f60747c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4817p1.a f60748d;

    /* JADX INFO: renamed from: e */
    private InterfaceC4817p1.a f60749e;

    /* JADX INFO: renamed from: f */
    private ByteBuffer f60750f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f60751g;

    /* JADX INFO: renamed from: h */
    private boolean f60752h;

    public AbstractC5338z1() {
        ByteBuffer byteBuffer = InterfaceC4817p1.f57330a;
        this.f60750f = byteBuffer;
        this.f60751g = byteBuffer;
        InterfaceC4817p1.a aVar = InterfaceC4817p1.a.f57331e;
        this.f60748d = aVar;
        this.f60749e = aVar;
        this.f60746b = aVar;
        this.f60747c = aVar;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: a */
    public final InterfaceC4817p1.a mo50579a(InterfaceC4817p1.a aVar) {
        this.f60748d = aVar;
        this.f60749e = mo46222b(aVar);
        return mo46223f() ? this.f60749e : InterfaceC4817p1.a.f57331e;
    }

    /* JADX INFO: renamed from: a */
    protected final ByteBuffer m54302a(int i3) {
        if (this.f60750f.capacity() < i3) {
            this.f60750f = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.f60750f.clear();
        }
        ByteBuffer byteBuffer = this.f60750f;
        this.f60751g = byteBuffer;
        return byteBuffer;
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m54303a() {
        return this.f60751g.hasRemaining();
    }

    /* JADX INFO: renamed from: b */
    protected abstract InterfaceC4817p1.a mo46222b(InterfaceC4817p1.a aVar);

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: b */
    public final void mo50581b() {
        this.f60751g = InterfaceC4817p1.f57330a;
        this.f60752h = false;
        this.f60746b = this.f60748d;
        this.f60747c = this.f60749e;
        mo46224g();
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: c */
    public boolean mo50583c() {
        return this.f60752h && this.f60751g == InterfaceC4817p1.f57330a;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: d */
    public ByteBuffer mo50584d() {
        ByteBuffer byteBuffer = this.f60751g;
        this.f60751g = InterfaceC4817p1.f57330a;
        return byteBuffer;
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: e */
    public final void mo50585e() {
        this.f60752h = true;
        mo46225h();
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    /* JADX INFO: renamed from: f */
    public boolean mo46223f() {
        return this.f60749e != InterfaceC4817p1.a.f57331e;
    }

    /* JADX INFO: renamed from: g */
    protected void mo46224g() {
    }

    /* JADX INFO: renamed from: h */
    protected void mo46225h() {
    }

    /* JADX INFO: renamed from: i */
    protected void mo46226i() {
    }

    @Override // com.applovin.impl.InterfaceC4817p1
    public final void reset() {
        mo50581b();
        this.f60750f = InterfaceC4817p1.f57330a;
        InterfaceC4817p1.a aVar = InterfaceC4817p1.a.f57331e;
        this.f60748d = aVar;
        this.f60749e = aVar;
        this.f60746b = aVar;
        this.f60747c = aVar;
        mo46226i();
    }
}

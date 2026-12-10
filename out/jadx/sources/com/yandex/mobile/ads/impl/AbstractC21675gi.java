package com.yandex.mobile.ads.impl;

import androidx.annotation.CallSuper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gi */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC21675gi implements InterfaceC22755xf {

    /* JADX INFO: renamed from: b */
    protected InterfaceC22755xf.a f152797b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC22755xf.a f152798c;

    /* JADX INFO: renamed from: d */
    private InterfaceC22755xf.a f152799d;

    /* JADX INFO: renamed from: e */
    private InterfaceC22755xf.a f152800e;

    /* JADX INFO: renamed from: f */
    private ByteBuffer f152801f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f152802g;

    /* JADX INFO: renamed from: h */
    private boolean f152803h;

    public AbstractC21675gi() {
        ByteBuffer byteBuffer = InterfaceC22755xf.f160874a;
        this.f152801f = byteBuffer;
        this.f152802g = byteBuffer;
        InterfaceC22755xf.a aVar = InterfaceC22755xf.a.f160875e;
        this.f152799d = aVar;
        this.f152800e = aVar;
        this.f152797b = aVar;
        this.f152798c = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final InterfaceC22755xf.a mo136703a(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        this.f152799d = aVar;
        this.f152800e = mo134968b(aVar);
        return isActive() ? this.f152800e : InterfaceC22755xf.a.f160875e;
    }

    /* JADX INFO: renamed from: a */
    protected final ByteBuffer m136704a(int i3) {
        if (this.f152801f.capacity() < i3) {
            this.f152801f = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
        } else {
            this.f152801f.clear();
        }
        ByteBuffer byteBuffer = this.f152801f;
        this.f152802g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    @CallSuper
    /* JADX INFO: renamed from: a */
    public boolean mo136705a() {
        return this.f152803h && this.f152802g == InterfaceC22755xf.f160874a;
    }

    /* JADX INFO: renamed from: b */
    protected abstract InterfaceC22755xf.a mo134968b(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b;

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: b */
    public final void mo136706b() {
        flush();
        this.f152801f = InterfaceC22755xf.f160874a;
        InterfaceC22755xf.a aVar = InterfaceC22755xf.a.f160875e;
        this.f152799d = aVar;
        this.f152800e = aVar;
        this.f152797b = aVar;
        this.f152798c = aVar;
        mo134970h();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    @CallSuper
    /* JADX INFO: renamed from: c */
    public ByteBuffer mo136707c() {
        ByteBuffer byteBuffer = this.f152802g;
        this.f152802g = InterfaceC22755xf.f160874a;
        return byteBuffer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: d */
    public final void mo136708d() {
        this.f152803h = true;
        mo136710g();
    }

    /* JADX INFO: renamed from: e */
    protected final boolean m136709e() {
        return this.f152802g.hasRemaining();
    }

    /* JADX INFO: renamed from: f */
    protected void mo134969f() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    public final void flush() {
        this.f152802g = InterfaceC22755xf.f160874a;
        this.f152803h = false;
        this.f152797b = this.f152799d;
        this.f152798c = this.f152800e;
        mo134969f();
    }

    /* JADX INFO: renamed from: g */
    protected void mo136710g() {
    }

    /* JADX INFO: renamed from: h */
    protected void mo134970h() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    public boolean isActive() {
        return this.f152800e != InterfaceC22755xf.a.f160875e;
    }
}

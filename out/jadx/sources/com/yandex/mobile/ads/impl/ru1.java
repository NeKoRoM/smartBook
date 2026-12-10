package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class ru1 implements InterfaceC22755xf {

    /* JADX INFO: renamed from: b */
    private int f157993b;

    /* JADX INFO: renamed from: c */
    private float f157994c = 1.0f;

    /* JADX INFO: renamed from: d */
    private float f157995d = 1.0f;

    /* JADX INFO: renamed from: e */
    private InterfaceC22755xf.a f157996e;

    /* JADX INFO: renamed from: f */
    private InterfaceC22755xf.a f157997f;

    /* JADX INFO: renamed from: g */
    private InterfaceC22755xf.a f157998g;

    /* JADX INFO: renamed from: h */
    private InterfaceC22755xf.a f157999h;

    /* JADX INFO: renamed from: i */
    private boolean f158000i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private qu1 f158001j;

    /* JADX INFO: renamed from: k */
    private ByteBuffer f158002k;

    /* JADX INFO: renamed from: l */
    private ShortBuffer f158003l;

    /* JADX INFO: renamed from: m */
    private ByteBuffer f158004m;

    /* JADX INFO: renamed from: n */
    private long f158005n;

    /* JADX INFO: renamed from: o */
    private long f158006o;

    /* JADX INFO: renamed from: p */
    private boolean f158007p;

    public ru1() {
        InterfaceC22755xf.a aVar = InterfaceC22755xf.a.f160875e;
        this.f157996e = aVar;
        this.f157997f = aVar;
        this.f157998g = aVar;
        this.f157999h = aVar;
        ByteBuffer byteBuffer = InterfaceC22755xf.f160874a;
        this.f158002k = byteBuffer;
        this.f158003l = byteBuffer.asShortBuffer();
        this.f158004m = byteBuffer;
        this.f157993b = -1;
    }

    /* JADX INFO: renamed from: a */
    public final long m140502a(long j3) {
        if (this.f158006o < 1024) {
            return (long) (((double) this.f157994c) * j3);
        }
        long j4 = this.f158005n;
        qu1 qu1Var = this.f158001j;
        qu1Var.getClass();
        long jM140152c = j4 - ((long) qu1Var.m140152c());
        int i3 = this.f157999h.f160876a;
        int i4 = this.f157998g.f160876a;
        return i3 == i4 ? u12.m141287a(j3, jM140152c, this.f158006o) : u12.m141287a(j3, jM140152c * ((long) i3), this.f158006o * ((long) i4));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final InterfaceC22755xf.a mo136703a(InterfaceC22755xf.a aVar) throws InterfaceC22755xf.b {
        if (aVar.f160878c != 2) {
            throw new InterfaceC22755xf.b(aVar);
        }
        int i3 = this.f157993b;
        if (i3 == -1) {
            i3 = aVar.f160876a;
        }
        this.f157996e = aVar;
        InterfaceC22755xf.a aVar2 = new InterfaceC22755xf.a(i3, aVar.f160877b, 2);
        this.f157997f = aVar2;
        this.f158000i = true;
        return aVar2;
    }

    /* JADX INFO: renamed from: a */
    public final void m140503a(float f3) {
        if (this.f157995d != f3) {
            this.f157995d = f3;
            this.f158000i = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final void mo134966a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            qu1 qu1Var = this.f158001j;
            qu1Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f158005n += (long) iRemaining;
            qu1Var.m140151b(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: a */
    public final boolean mo136705a() {
        qu1 qu1Var;
        return this.f158007p && ((qu1Var = this.f158001j) == null || qu1Var.m140150b() == 0);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: b */
    public final void mo136706b() {
        this.f157994c = 1.0f;
        this.f157995d = 1.0f;
        InterfaceC22755xf.a aVar = InterfaceC22755xf.a.f160875e;
        this.f157996e = aVar;
        this.f157997f = aVar;
        this.f157998g = aVar;
        this.f157999h = aVar;
        ByteBuffer byteBuffer = InterfaceC22755xf.f160874a;
        this.f158002k = byteBuffer;
        this.f158003l = byteBuffer.asShortBuffer();
        this.f158004m = byteBuffer;
        this.f157993b = -1;
        this.f158000i = false;
        this.f158001j = null;
        this.f158005n = 0L;
        this.f158006o = 0L;
        this.f158007p = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m140504b(float f3) {
        if (this.f157994c != f3) {
            this.f157994c = f3;
            this.f158000i = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: c */
    public final ByteBuffer mo136707c() {
        int iM140150b;
        qu1 qu1Var = this.f158001j;
        if (qu1Var != null && (iM140150b = qu1Var.m140150b()) > 0) {
            if (this.f158002k.capacity() < iM140150b) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM140150b).order(ByteOrder.nativeOrder());
                this.f158002k = byteBufferOrder;
                this.f158003l = byteBufferOrder.asShortBuffer();
            } else {
                this.f158002k.clear();
                this.f158003l.clear();
            }
            qu1Var.m140149a(this.f158003l);
            this.f158006o += (long) iM140150b;
            this.f158002k.limit(iM140150b);
            this.f158004m = this.f158002k;
        }
        ByteBuffer byteBuffer = this.f158004m;
        this.f158004m = InterfaceC22755xf.f160874a;
        return byteBuffer;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    /* JADX INFO: renamed from: d */
    public final void mo136708d() {
        qu1 qu1Var = this.f158001j;
        if (qu1Var != null) {
            qu1Var.m140153e();
        }
        this.f158007p = true;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    public final void flush() {
        if (isActive()) {
            InterfaceC22755xf.a aVar = this.f157996e;
            this.f157998g = aVar;
            InterfaceC22755xf.a aVar2 = this.f157997f;
            this.f157999h = aVar2;
            if (this.f158000i) {
                this.f158001j = new qu1(aVar.f160876a, aVar.f160877b, this.f157994c, this.f157995d, aVar2.f160876a);
            } else {
                qu1 qu1Var = this.f158001j;
                if (qu1Var != null) {
                    qu1Var.m140148a();
                }
            }
        }
        this.f158004m = InterfaceC22755xf.f160874a;
        this.f158005n = 0L;
        this.f158006o = 0L;
        this.f158007p = false;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22755xf
    public final boolean isActive() {
        return this.f157997f.f160876a != -1 && (Math.abs(this.f157994c - 1.0f) >= 1.0E-4f || Math.abs(this.f157995d - 1.0f) >= 1.0E-4f || this.f157997f.f160876a != this.f157996e.f160876a);
    }
}

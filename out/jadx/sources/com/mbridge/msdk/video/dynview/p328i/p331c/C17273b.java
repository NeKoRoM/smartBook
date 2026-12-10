package com.mbridge.msdk.video.dynview.p328i.p331c;

import android.os.CountDownTimer;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.i.c.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C17273b {

    /* JADX INFO: renamed from: a */
    private long f126135a = 0;

    /* JADX INFO: renamed from: b */
    private long f126136b;

    /* JADX INFO: renamed from: c */
    private InterfaceC17272a f126137c;

    /* JADX INFO: renamed from: d */
    private a f126138d;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.i.c.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        private InterfaceC17272a f126139a;

        public a(long j3, long j4) {
            super(j3, j4);
        }

        /* JADX INFO: renamed from: a */
        final void m115236a(InterfaceC17272a interfaceC17272a) {
            this.f126139a = interfaceC17272a;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            InterfaceC17272a interfaceC17272a = this.f126139a;
            if (interfaceC17272a != null) {
                interfaceC17272a.mo115227a();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j3) {
            InterfaceC17272a interfaceC17272a = this.f126139a;
            if (interfaceC17272a != null) {
                interfaceC17272a.mo115228a(j3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m115229c() {
        a aVar = this.f126138d;
        if (aVar != null) {
            aVar.cancel();
            this.f126138d = null;
        }
        if (this.f126136b <= 0) {
            this.f126136b = this.f126135a + 1000;
        }
        a aVar2 = new a(this.f126135a, this.f126136b);
        this.f126138d = aVar2;
        aVar2.m115236a(this.f126137c);
    }

    /* JADX INFO: renamed from: a */
    public final C17273b m115230a(long j3) {
        if (j3 < 0) {
            j3 = 1000;
        }
        this.f126136b = j3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C17273b m115231a(InterfaceC17272a interfaceC17272a) {
        this.f126137c = interfaceC17272a;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m115232a() {
        if (this.f126138d == null) {
            m115229c();
        }
        this.f126138d.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m115233a(long j3, InterfaceC17272a interfaceC17272a) {
        this.f126135a = j3;
        this.f126137c = interfaceC17272a;
        m115229c();
        a aVar = this.f126138d;
        if (aVar != null) {
            aVar.start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17273b m115234b(long j3) {
        this.f126135a = j3;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m115235b() {
        a aVar = this.f126138d;
        if (aVar != null) {
            aVar.cancel();
            this.f126138d = null;
        }
    }
}

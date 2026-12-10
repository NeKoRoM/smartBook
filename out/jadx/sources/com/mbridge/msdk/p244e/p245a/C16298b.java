package com.mbridge.msdk.p244e.p245a;

import android.os.CountDownTimer;

/* JADX INFO: renamed from: com.mbridge.msdk.e.a.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C16298b {

    /* JADX INFO: renamed from: a */
    private InterfaceC16297a f122646a;

    /* JADX INFO: renamed from: b */
    private long f122647b;

    /* JADX INFO: renamed from: c */
    private a f122648c;

    /* JADX INFO: renamed from: d */
    private long f122649d = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.e.a.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static class a extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        private InterfaceC16297a f122650a;

        public a(long j3, long j4) {
            super(j3, j4);
        }

        /* JADX INFO: renamed from: a */
        final void m111871a(InterfaceC16297a interfaceC16297a) {
            this.f122650a = interfaceC16297a;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            InterfaceC16297a interfaceC16297a = this.f122650a;
            if (interfaceC16297a != null) {
                interfaceC16297a.onFinish();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j3) {
            InterfaceC16297a interfaceC16297a = this.f122650a;
            if (interfaceC16297a != null) {
                interfaceC16297a.onTick(j3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16298b m111866a(long j3) {
        if (j3 < 0) {
            j3 = 1000;
        }
        this.f122647b = j3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C16298b m111867a(InterfaceC16297a interfaceC16297a) {
        this.f122646a = interfaceC16297a;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m111868a() {
        a aVar = this.f122648c;
        if (aVar != null) {
            aVar.cancel();
            this.f122648c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16298b m111869b(long j3) {
        this.f122649d = j3;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m111870b() {
        a aVar = this.f122648c;
        if (aVar == null) {
            if (aVar != null) {
                aVar.cancel();
                this.f122648c = null;
            }
            if (this.f122647b <= 0) {
                this.f122647b = this.f122649d + 1000;
            }
            a aVar2 = new a(this.f122649d, this.f122647b);
            this.f122648c = aVar2;
            aVar2.m111871a(this.f122646a);
        }
        this.f122648c.start();
    }
}

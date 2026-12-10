package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wh */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9043Wh implements InterfaceC8133Hs {
    public final Handler A00;

    public C9043Wh(Handler handler) {
        this.A00 = handler;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final Looper A7j() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final Message AAz(int i3, int i4, int i5) {
        return this.A00.obtainMessage(i3, i4, i5);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final Message AB0(int i3, int i4, int i5, Object obj) {
        return this.A00.obtainMessage(i3, i4, i5, obj);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final Message AB1(int i3, Object obj) {
        return this.A00.obtainMessage(i3, obj);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final void AFb(int i3) {
        this.A00.removeMessages(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final boolean AGD(int i3) {
        return this.A00.sendEmptyMessage(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8133Hs
    public final boolean AGE(int i3, long j3) {
        return this.A00.sendEmptyMessageAtTime(i3, j3);
    }
}

package com.facebook.ads.redexgen.core;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8683Qr extends ContentObserver {
    public final C8804So A00;

    public C8683Qr(Handler handler, C8804So c8804So) {
        super(handler);
        this.A00 = c8804So;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        this.A00.A0e();
    }
}

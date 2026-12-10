package com.facebook.ads.redexgen.core;

import android.hardware.display.DisplayManager;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8171IW implements DisplayManager.DisplayListener {
    public final DisplayManager A00;
    public final /* synthetic */ C8173IY A01;

    public C8171IW(C8173IY c8173iy, DisplayManager displayManager) {
        this.A01 = c8173iy;
        this.A00 = displayManager;
    }

    public final void A00() {
        this.A00.registerDisplayListener(this, null);
    }

    public final void A01() {
        this.A00.unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        if (i3 != 0) {
            return;
        }
        this.A01.A03();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i3) {
    }
}

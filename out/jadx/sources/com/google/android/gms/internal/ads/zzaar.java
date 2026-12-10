package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: loaded from: classes10.dex */
final class zzaar implements DisplayManager.DisplayListener {
    final /* synthetic */ zzaat zza;
    private final DisplayManager zzb;

    public zzaar(zzaat zzaatVar, DisplayManager displayManager) {
        this.zza = zzaatVar;
        this.zzb = displayManager;
    }

    private final Display zzc() {
        return this.zzb.getDisplay(0);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        if (i3 == 0) {
            zzaat.zzb(this.zza, zzc());
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i3) {
    }

    public final void zza() {
        this.zzb.registerDisplayListener(this, zzen.zzy(null));
        zzaat.zzb(this.zza, zzc());
    }

    public final void zzb() {
        this.zzb.unregisterDisplayListener(this);
    }
}

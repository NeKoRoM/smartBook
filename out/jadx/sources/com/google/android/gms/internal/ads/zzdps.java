package com.google.android.gms.internal.ads;

import android.view.InputEvent;
import androidx.annotation.VisibleForTesting;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzdps {

    @Nullable
    private volatile InputEvent zza;

    @VisibleForTesting
    public zzdps() {
    }

    @Nullable
    public final InputEvent zza() {
        return this.zza;
    }

    public final void zzb(InputEvent inputEvent) {
        this.zza = inputEvent;
    }
}

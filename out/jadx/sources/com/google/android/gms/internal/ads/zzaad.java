package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaad extends zzsp {
    public zzaad(Throwable th, @Nullable zzsq zzsqVar, @Nullable Surface surface) {
        super(th, zzsqVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}

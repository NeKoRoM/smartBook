package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaal extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzaaj zzd;
    private boolean zze;

    /* synthetic */ zzaal(zzaaj zzaajVar, SurfaceTexture surfaceTexture, boolean z2, zzaak zzaakVar) {
        super(surfaceTexture);
        this.zzd = zzaajVar;
        this.zza = z2;
    }

    public static zzaal zza(Context context, boolean z2) {
        boolean z3 = true;
        if (z2 && !zzb(context)) {
            z3 = false;
        }
        zzdb.zzf(z3);
        return new zzaaj().zza(z2 ? zzb : 0);
    }

    public static synchronized boolean zzb(Context context) {
        int i3;
        try {
            if (!zzc) {
                if (zzdk.zzb(context)) {
                    i3 = zzdk.zzc() ? 1 : 2;
                } else {
                    i3 = 0;
                }
                zzb = i3;
                zzc = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.zzd) {
            try {
                if (!this.zze) {
                    this.zzd.zzb();
                    this.zze = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

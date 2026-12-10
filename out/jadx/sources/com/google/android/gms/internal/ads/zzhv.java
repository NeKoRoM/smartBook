package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class zzhv {
    private final zzfxg zza;
    private final zzht zzb;

    @Nullable
    private zzhu zzc;
    private float zze = 1.0f;
    private int zzd = 0;

    public zzhv(final Context context, Handler handler, zzhu zzhuVar) {
        this.zza = zzfxk.zza(new zzfxg() { // from class: com.google.android.gms.internal.ads.zzhr
            @Override // com.google.android.gms.internal.ads.zzfxg
            public final Object zza() {
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                audioManager.getClass();
                return audioManager;
            }
        });
        this.zzc = zzhuVar;
        this.zzb = new zzht(this, handler);
    }

    static /* bridge */ /* synthetic */ void zzc(zzhv zzhvVar, int i3) {
        if (i3 == -3 || i3 == -2) {
            if (i3 != -2) {
                zzhvVar.zzg(4);
                return;
            } else {
                zzhvVar.zzf(0);
                zzhvVar.zzg(3);
                return;
            }
        }
        if (i3 == -1) {
            zzhvVar.zzf(-1);
            zzhvVar.zze();
            zzhvVar.zzg(1);
        } else if (i3 == 1) {
            zzhvVar.zzg(2);
            zzhvVar.zzf(1);
        } else {
            zzdt.zzf("AudioFocusManager", "Unknown focus change type: " + i3);
        }
    }

    private final void zze() {
        int i3 = this.zzd;
        if (i3 == 1 || i3 == 0 || zzen.zza >= 26) {
            return;
        }
        ((AudioManager) this.zza.zza()).abandonAudioFocus(this.zzb);
    }

    private final void zzf(int i3) {
        zzhu zzhuVar = this.zzc;
        if (zzhuVar != null) {
            int iZzS = zzjv.zzS(i3);
            zzjv zzjvVar = ((zzjr) zzhuVar).zza;
            zzjvVar.zzaf(zzjvVar.zzu(), i3, iZzS);
        }
    }

    private final void zzg(int i3) {
        if (this.zzd == i3) {
            return;
        }
        this.zzd = i3;
        float f3 = i3 == 4 ? 0.2f : 1.0f;
        if (this.zze != f3) {
            this.zze = f3;
            zzhu zzhuVar = this.zzc;
            if (zzhuVar != null) {
                ((zzjr) zzhuVar).zza.zzac();
            }
        }
    }

    public final float zza() {
        return this.zze;
    }

    public final int zzb(boolean z2, int i3) {
        zze();
        zzg(0);
        return 1;
    }

    public final void zzd() {
        this.zzc = null;
        zze();
        zzg(0);
    }
}

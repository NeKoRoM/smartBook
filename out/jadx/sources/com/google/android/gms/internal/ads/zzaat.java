package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
public final class zzaat {
    private final zzaac zza = new zzaac();

    @Nullable
    private final zzaar zzb;

    @Nullable
    private final zzaas zzc;
    private boolean zzd;

    @Nullable
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzaat(@Nullable Context context) {
        DisplayManager displayManager;
        zzaar zzaarVar = (context == null || (displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d)) == null) ? null : new zzaar(this, displayManager);
        this.zzb = zzaarVar;
        this.zzc = zzaarVar != null ? zzaas.zza() : null;
        this.zzk = C16907C.TIME_UNSET;
        this.zzl = C16907C.TIME_UNSET;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    static /* bridge */ /* synthetic */ void zzb(zzaat zzaatVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            zzaatVar.zzk = refreshRate;
            zzaatVar.zzl = (refreshRate * 80) / 100;
        } else {
            zzdt.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            zzaatVar.zzk = C16907C.TIME_UNSET;
            zzaatVar.zzl = C16907C.TIME_UNSET;
        }
    }

    private final void zzk() {
        Surface surface;
        if (zzen.zza < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == 0.0f) {
            return;
        }
        this.zzh = 0.0f;
        zzaaq.zza(surface, 0.0f);
    }

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    private final void zzm() {
        if (zzen.zza < 30 || this.zze == null) {
            return;
        }
        float fZza = this.zza.zzg() ? this.zza.zza() : this.zzf;
        float f3 = this.zzg;
        if (fZza != f3) {
            if (fZza != -1.0f && f3 != -1.0f) {
                float f4 = 1.0f;
                if (this.zza.zzg() && this.zza.zzd() >= 5000000000L) {
                    f4 = 0.02f;
                }
                if (Math.abs(fZza - this.zzg) < f4) {
                    return;
                }
            } else if (fZza == -1.0f && this.zza.zzb() < 30) {
                return;
            }
            this.zzg = fZza;
            zzn(false);
        }
    }

    private final void zzn(boolean z2) {
        Surface surface;
        if (zzen.zza < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE) {
            return;
        }
        float f3 = 0.0f;
        if (this.zzd) {
            float f4 = this.zzg;
            if (f4 != -1.0f) {
                f3 = this.zzi * f4;
            }
        }
        if (z2 || this.zzh != f3) {
            this.zzh = f3;
            zzaaq.zza(surface, f3);
        }
    }

    public final long zza(long j3) {
        long j4;
        if (this.zzp != -1 && this.zza.zzg()) {
            long jZzc = this.zzq + ((long) ((this.zza.zzc() * (this.zzm - this.zzp)) / this.zzi));
            if (Math.abs(j3 - jZzc) > 20000000) {
                zzl();
            } else {
                j3 = jZzc;
            }
        }
        this.zzn = this.zzm;
        this.zzo = j3;
        zzaas zzaasVar = this.zzc;
        if (zzaasVar != null && this.zzk != C16907C.TIME_UNSET) {
            long j5 = zzaasVar.zza;
            if (j5 != C16907C.TIME_UNSET) {
                long j6 = this.zzk;
                long j7 = j5 + (((j3 - j5) / j6) * j6);
                if (j3 <= j7) {
                    j4 = j7 - j6;
                } else {
                    j7 = j6 + j7;
                    j4 = j7;
                }
                long j8 = this.zzl;
                if (j7 - j3 >= j3 - j4) {
                    j7 = j4;
                }
                return j7 - j8;
            }
        }
        return j3;
    }

    public final void zzc(float f3) {
        this.zzf = f3;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j3) {
        long j4 = this.zzn;
        if (j4 != -1) {
            this.zzp = j4;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j3 * 1000);
        zzm();
    }

    public final void zze(float f3) {
        this.zzi = f3;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        if (this.zzb != null) {
            zzaas zzaasVar = this.zzc;
            zzaasVar.getClass();
            zzaasVar.zzb();
            this.zzb.zza();
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzaar zzaarVar = this.zzb;
        if (zzaarVar != null) {
            zzaarVar.zzb();
            zzaas zzaasVar = this.zzc;
            zzaasVar.getClass();
            zzaasVar.zzc();
        }
        zzk();
    }

    public final void zzi(@Nullable Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzk();
        this.zze = surface;
        zzn(true);
    }

    public final void zzj(int i3) {
        if (this.zzj == i3) {
            return;
        }
        this.zzj = i3;
        zzn(true);
    }
}

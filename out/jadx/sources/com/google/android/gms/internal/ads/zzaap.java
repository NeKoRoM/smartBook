package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaap {
    private final zzaao zza;
    private final zzaat zzb;
    private boolean zzc;
    private long zzf;
    private boolean zzi;
    private int zzd = 0;
    private long zze = C16907C.TIME_UNSET;
    private long zzg = C16907C.TIME_UNSET;
    private long zzh = C16907C.TIME_UNSET;
    private float zzj = 1.0f;
    private zzdc zzk = zzdc.zza;

    public zzaap(Context context, zzaao zzaaoVar, long j3) {
        this.zza = zzaaoVar;
        this.zzb = new zzaat(context);
    }

    private final void zzq(int i3) {
        this.zzd = Math.min(this.zzd, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        if (r6 > 100000) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r21 >= r25) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r18.zzc != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(long j3, long j4, long j5, long j6, boolean z2, zzaan zzaanVar) throws zzig {
        zzaan.zzg(zzaanVar);
        if (this.zze == C16907C.TIME_UNSET) {
            this.zze = j4;
        }
        if (this.zzg != j3) {
            this.zzb.zzd(j3);
            this.zzg = j3;
        }
        long jZzs = (long) ((j3 - j4) / ((double) this.zzj));
        if (this.zzc) {
            jZzs -= zzen.zzs(this.zzk.zzb()) - j5;
        }
        zzaanVar.zza = jZzs;
        long j7 = zzaanVar.zza;
        boolean z3 = false;
        if (this.zzh == C16907C.TIME_UNSET || this.zzi) {
            int i3 = this.zzd;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        long jZzs2 = zzen.zzs(this.zzk.zzb()) - this.zzf;
                        if (this.zzc) {
                            if (j7 < -30000) {
                            }
                        }
                    }
                }
                return 0;
            }
        }
        if (!this.zzc || j4 == this.zze) {
            return 5;
        }
        long jZzc = this.zzk.zzc();
        zzaanVar.zzb = this.zzb.zza((zzaanVar.zza * 1000) + jZzc);
        zzaanVar.zza = (zzaanVar.zzb - jZzc) / 1000;
        if (this.zzh != C16907C.TIME_UNSET && !this.zzi) {
            z3 = true;
        }
        zzaao zzaaoVar = this.zza;
        if (zzaanVar.zza < -500000 && !z2 && ((zzaai) zzaaoVar).zzaT(j4, z3)) {
            return 4;
        }
        if (zzaanVar.zza >= -30000 || z2) {
            return zzaanVar.zza > 50000 ? 5 : 1;
        }
        return z3 ? 3 : 2;
    }

    public final void zzb() {
        if (this.zzd == 0) {
            this.zzd = 1;
        }
    }

    public final void zzc(boolean z2) {
        this.zzi = z2;
        this.zzh = C16907C.TIME_UNSET;
    }

    public final void zzd() {
        zzq(0);
    }

    public final void zze(boolean z2) {
        this.zzd = z2 ? 1 : 0;
    }

    public final void zzf() {
        zzq(2);
    }

    public final void zzg() {
        this.zzc = true;
        this.zzf = zzen.zzs(this.zzk.zzb());
        this.zzb.zzg();
    }

    public final void zzh() {
        this.zzc = false;
        this.zzh = C16907C.TIME_UNSET;
        this.zzb.zzh();
    }

    public final void zzi() {
        this.zzb.zzf();
        this.zzg = C16907C.TIME_UNSET;
        this.zze = C16907C.TIME_UNSET;
        zzq(1);
        this.zzh = C16907C.TIME_UNSET;
    }

    public final void zzj(int i3) {
        this.zzb.zzj(i3);
    }

    public final void zzk(zzdc zzdcVar) {
        this.zzk = zzdcVar;
    }

    public final void zzl(float f3) {
        this.zzb.zzc(f3);
    }

    public final void zzm(@Nullable Surface surface) {
        this.zzb.zzi(surface);
        zzq(1);
    }

    public final void zzn(float f3) {
        if (f3 == this.zzj) {
            return;
        }
        this.zzj = f3;
        this.zzb.zze(f3);
    }

    public final boolean zzo(boolean z2) {
        boolean z3 = true;
        if (z2 && this.zzd == 3) {
            this.zzh = C16907C.TIME_UNSET;
        } else {
            if (this.zzh == C16907C.TIME_UNSET) {
                return false;
            }
            if (this.zzk.zzb() >= this.zzh) {
                z3 = false;
                this.zzh = C16907C.TIME_UNSET;
            }
        }
        return z3;
    }

    public final boolean zzp() {
        int i3 = this.zzd;
        this.zzd = 3;
        this.zzf = zzen.zzs(this.zzk.zzb());
        return i3 != 3;
    }
}

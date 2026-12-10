package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
public final class zzano implements zzaob {
    private final zzann zza;
    private final zzed zzb = new zzed(32);
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzano(zzann zzannVar) {
        this.zza = zzannVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zza(zzed zzedVar, int i3) {
        int iZzd;
        int i4 = i3 & 1;
        if (i4 != 0) {
            iZzd = zzedVar.zzd() + zzedVar.zzm();
        } else {
            iZzd = -1;
        }
        if (this.zzf) {
            if (i4 == 0) {
                return;
            }
            this.zzf = false;
            zzedVar.zzL(iZzd);
            this.zzd = 0;
        }
        while (zzedVar.zzb() > 0) {
            int i5 = this.zzd;
            if (i5 < 3) {
                if (i5 == 0) {
                    int iZzm = zzedVar.zzm();
                    zzedVar.zzL(zzedVar.zzd() - 1);
                    if (iZzm == 255) {
                        this.zzf = true;
                        return;
                    }
                }
                int iMin = Math.min(zzedVar.zzb(), 3 - this.zzd);
                zzedVar.zzH(this.zzb.zzN(), this.zzd, iMin);
                int i6 = this.zzd + iMin;
                this.zzd = i6;
                if (i6 == 3) {
                    this.zzb.zzL(0);
                    this.zzb.zzK(3);
                    this.zzb.zzM(1);
                    zzed zzedVar2 = this.zzb;
                    int iZzm2 = zzedVar2.zzm();
                    boolean z2 = (iZzm2 & 128) != 0;
                    int iZzm3 = zzedVar2.zzm();
                    this.zze = z2;
                    this.zzc = (iZzm3 | ((iZzm2 & 15) << 8)) + 3;
                    int iZzc = this.zzb.zzc();
                    int i7 = this.zzc;
                    if (iZzc < i7) {
                        int iZzc2 = this.zzb.zzc();
                        this.zzb.zzF(Math.min(4098, Math.max(i7, iZzc2 + iZzc2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zzedVar.zzb(), this.zzc - i5);
                zzedVar.zzH(this.zzb.zzN(), this.zzd, iMin2);
                int i8 = this.zzd + iMin2;
                this.zzd = i8;
                int i9 = this.zzc;
                if (i8 != i9) {
                    continue;
                } else {
                    if (!this.zze) {
                        this.zzb.zzK(i9);
                    } else {
                        if (zzen.zzf(this.zzb.zzN(), 0, i9, -1) != 0) {
                            this.zzf = true;
                            return;
                        }
                        this.zzb.zzK(this.zzc - 4);
                    }
                    this.zzb.zzL(0);
                    this.zza.zza(this.zzb);
                    this.zzd = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zzb(zzek zzekVar, zzacu zzacuVar, zzaoa zzaoaVar) {
        this.zza.zzb(zzekVar, zzacuVar, zzaoaVar);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zzc() {
        this.zzf = true;
    }
}

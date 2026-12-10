package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes5.dex */
final class zzafc extends zzafb {
    private final zzed zzb;
    private final zzed zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzafc(zzadx zzadxVar) {
        super(zzadxVar);
        this.zzb = new zzed(zzfp.zza);
        this.zzc = new zzed(4);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zza(zzed zzedVar) throws zzafa {
        int iZzm = zzedVar.zzm();
        int i3 = iZzm >> 4;
        int i4 = iZzm & 15;
        if (i4 == 7) {
            this.zzg = i3;
            return i3 != 5;
        }
        throw new zzafa("Video format not supported: " + i4);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    protected final boolean zzb(zzed zzedVar, long j3) throws zzbh {
        int i3;
        int iZzm = zzedVar.zzm();
        long jZzh = zzedVar.zzh();
        if (iZzm == 0) {
            if (!this.zze) {
                zzed zzedVar2 = new zzed(new byte[zzedVar.zzb()]);
                zzedVar.zzH(zzedVar2.zzN(), 0, zzedVar.zzb());
                zzabv zzabvVarZza = zzabv.zza(zzedVar2);
                this.zzd = zzabvVarZza.zzb;
                zzab zzabVar = new zzab();
                zzabVar.zzZ("video/avc");
                zzabVar.zzA(zzabvVarZza.zzl);
                zzabVar.zzae(zzabvVarZza.zzc);
                zzabVar.zzJ(zzabvVarZza.zzd);
                zzabVar.zzV(zzabvVarZza.zzk);
                zzabVar.zzM(zzabvVarZza.zza);
                this.zza.zzl(zzabVar.zzaf());
                this.zze = true;
                return false;
            }
        } else if (iZzm == 1 && this.zze) {
            int i4 = this.zzg == 1 ? 1 : 0;
            if (this.zzf) {
                i3 = i4;
            } else if (i4 != 0) {
                i3 = 1;
            }
            byte[] bArrZzN = this.zzc.zzN();
            bArrZzN[0] = 0;
            bArrZzN[1] = 0;
            bArrZzN[2] = 0;
            int i5 = 4 - this.zzd;
            int i6 = 0;
            while (zzedVar.zzb() > 0) {
                zzedVar.zzH(this.zzc.zzN(), i5, this.zzd);
                this.zzc.zzL(0);
                zzed zzedVar3 = this.zzc;
                zzed zzedVar4 = this.zzb;
                int iZzp = zzedVar3.zzp();
                zzedVar4.zzL(0);
                this.zza.zzq(this.zzb, 4);
                this.zza.zzq(zzedVar, iZzp);
                i6 = i6 + 4 + iZzp;
            }
            this.zza.zzs(j3 + (jZzh * 1000), i3, i6, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}

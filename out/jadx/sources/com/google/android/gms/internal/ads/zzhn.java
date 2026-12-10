package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzhn extends zzbv {
    private final int zzb;
    private final zzwj zzc;

    public zzhn(boolean z2, zzwj zzwjVar) {
        this.zzc = zzwjVar;
        this.zzb = zzwjVar.zzc();
    }

    private final int zzw(int i3, boolean z2) {
        if (z2) {
            return this.zzc.zzd(i3);
        }
        if (i3 >= this.zzb - 1) {
            return -1;
        }
        return i3 + 1;
    }

    private final int zzx(int i3, boolean z2) {
        if (z2) {
            return this.zzc.zze(i3);
        }
        if (i3 <= 0) {
            return -1;
        }
        return i3 - 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zza(Object obj) {
        int iZza;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iZzp = zzp(obj2);
            if (iZzp != -1 && (iZza = zzu(iZzp).zza(obj3)) != -1) {
                return zzs(iZzp) + iZza;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbt zzd(int i3, zzbt zzbtVar, boolean z2) {
        int iZzq = zzq(i3);
        int iZzt = zzt(iZzq);
        zzu(iZzq).zzd(i3 - zzs(iZzq), zzbtVar, z2);
        zzbtVar.zzc += iZzt;
        if (z2) {
            Object objZzv = zzv(iZzq);
            Object obj = zzbtVar.zzb;
            obj.getClass();
            zzbtVar.zzb = Pair.create(objZzv, obj);
        }
        return zzbtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbu zze(int i3, zzbu zzbuVar, long j3) {
        int iZzr = zzr(i3);
        int iZzt = zzt(iZzr);
        int iZzs = zzs(iZzr);
        zzu(iZzr).zze(i3 - iZzt, zzbuVar, j3);
        Object objZzv = zzv(iZzr);
        if (!zzbu.zza.equals(zzbuVar.zzb)) {
            objZzv = Pair.create(objZzv, zzbuVar.zzb);
        }
        zzbuVar.zzb = objZzv;
        zzbuVar.zzn += iZzs;
        zzbuVar.zzo += iZzs;
        return zzbuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final Object zzf(int i3) {
        int iZzq = zzq(i3);
        return Pair.create(zzv(iZzq), zzu(iZzq).zzf(i3 - zzs(iZzq)));
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzg(boolean z2) {
        if (this.zzb != 0) {
            int iZza = z2 ? this.zzc.zza() : 0;
            while (zzu(iZza).zzo()) {
                iZza = zzw(iZza, z2);
                if (iZza == -1) {
                }
            }
            return zzt(iZza) + zzu(iZza).zzg(z2);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzh(boolean z2) {
        int i3 = this.zzb;
        if (i3 != 0) {
            int iZzb = z2 ? this.zzc.zzb() : i3 - 1;
            while (zzu(iZzb).zzo()) {
                iZzb = zzx(iZzb, z2);
                if (iZzb == -1) {
                }
            }
            return zzt(iZzb) + zzu(iZzb).zzh(z2);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzj(int i3, int i4, boolean z2) {
        int iZzr = zzr(i3);
        int iZzt = zzt(iZzr);
        int iZzj = zzu(iZzr).zzj(i3 - iZzt, i4 == 2 ? 0 : i4, z2);
        if (iZzj != -1) {
            return iZzt + iZzj;
        }
        int iZzw = zzw(iZzr, z2);
        while (iZzw != -1 && zzu(iZzw).zzo()) {
            iZzw = zzw(iZzw, z2);
        }
        if (iZzw != -1) {
            return zzt(iZzw) + zzu(iZzw).zzg(z2);
        }
        if (i4 == 2) {
            return zzg(z2);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzk(int i3, int i4, boolean z2) {
        int iZzr = zzr(i3);
        int iZzt = zzt(iZzr);
        int iZzk = zzu(iZzr).zzk(i3 - iZzt, 0, false);
        if (iZzk != -1) {
            return iZzt + iZzk;
        }
        int iZzx = zzx(iZzr, false);
        while (iZzx != -1 && zzu(iZzx).zzo()) {
            iZzx = zzx(iZzx, false);
        }
        if (iZzx != -1) {
            return zzt(iZzx) + zzu(iZzx).zzh(false);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbt zzn(Object obj, zzbt zzbtVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzp = zzp(obj2);
        int iZzt = zzt(iZzp);
        zzu(iZzp).zzn(obj3, zzbtVar);
        zzbtVar.zzc += iZzt;
        zzbtVar.zzb = obj;
        return zzbtVar;
    }

    protected abstract int zzp(Object obj);

    protected abstract int zzq(int i3);

    protected abstract int zzr(int i3);

    protected abstract int zzs(int i3);

    protected abstract int zzt(int i3);

    protected abstract zzbv zzu(int i3);

    protected abstract Object zzv(int i3);
}

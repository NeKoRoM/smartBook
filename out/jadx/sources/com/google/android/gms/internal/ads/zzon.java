package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
final class zzon {
    public static final zzon zza;
    public final int zzb;
    public final int zzc;

    @Nullable
    private final zzfzt zzd;

    static {
        zzon zzonVar;
        if (zzen.zza >= 33) {
            zzfzs zzfzsVar = new zzfzs();
            for (int i3 = 1; i3 <= 10; i3++) {
                zzfzsVar.zzf(Integer.valueOf(zzen.zzi(i3)));
            }
            zzonVar = new zzon(2, zzfzsVar.zzi());
        } else {
            zzonVar = new zzon(2, 10);
        }
        zza = zzonVar;
    }

    public zzon(int i3, int i4) {
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = null;
    }

    @RequiresApi
    public zzon(int i3, Set set) {
        this.zzb = i3;
        zzfzt zzfztVarZzl = zzfzt.zzl(set);
        this.zzd = zzfztVarZzl;
        zzgbu it = zzfztVarZzl.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.zzc = iMax;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzon)) {
            return false;
        }
        zzon zzonVar = (zzon) obj;
        return this.zzb == zzonVar.zzb && this.zzc == zzonVar.zzc && Objects.equals(this.zzd, zzonVar.zzd);
    }

    public final int hashCode() {
        zzfzt zzfztVar = this.zzd;
        return (((this.zzb * 31) + this.zzc) * 31) + (zzfztVar == null ? 0 : zzfztVar.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.zzb + ", maxChannelCount=" + this.zzc + ", channelMasks=" + String.valueOf(this.zzd) + C14170v8.i.f104248e;
    }

    public final int zza(int i3, zzg zzgVar) {
        if (this.zzd != null) {
            return this.zzc;
        }
        if (zzen.zza >= 29) {
            return zzol.zza(this.zzb, i3, zzgVar);
        }
        Integer num = (Integer) zzop.zzb.getOrDefault(Integer.valueOf(this.zzb), 0);
        num.getClass();
        return num.intValue();
    }

    public final boolean zzb(int i3) {
        if (this.zzd == null) {
            return i3 <= this.zzc;
        }
        int iZzi = zzen.zzi(i3);
        if (iZzi == 0) {
            return false;
        }
        return this.zzd.contains(Integer.valueOf(iZzi));
    }
}

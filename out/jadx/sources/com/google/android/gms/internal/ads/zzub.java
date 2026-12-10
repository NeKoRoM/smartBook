package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class zzub implements zzwi {
    private final zzfzo zza;
    private long zzb;

    public zzub(List list, List list2) {
        zzfzl zzfzlVar = new zzfzl();
        zzdb.zzd(list.size() == list2.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzfzlVar.zzf(new zzua((zzwi) list.get(i3), (List) list2.get(i3)));
        }
        this.zza = zzfzlVar.zzi();
        this.zzb = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzwi
    public final long zzb() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            zzua zzuaVar = (zzua) this.zza.get(i3);
            long jZzb = zzuaVar.zzb();
            if ((zzuaVar.zza().contains(1) || zzuaVar.zza().contains(2) || zzuaVar.zza().contains(4)) && jZzb != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzb);
            }
            if (jZzb != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jZzb);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.zzb = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.zzb;
        return j3 != C16907C.TIME_UNSET ? j3 : jMin2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzwi
    public final long zzc() {
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            long jZzc = ((zzua) this.zza.get(i3)).zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzwi
    public final void zzm(long j3) {
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            ((zzua) this.zza.get(i3)).zzm(j3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzwi
    public final boolean zzo(zzko zzkoVar) {
        boolean zZzo;
        boolean z2 = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            zZzo = false;
            for (int i3 = 0; i3 < this.zza.size(); i3++) {
                long jZzc2 = ((zzua) this.zza.get(i3)).zzc();
                boolean z3 = jZzc2 != Long.MIN_VALUE && jZzc2 <= zzkoVar.zza;
                if (jZzc2 == jZzc || z3) {
                    zZzo |= ((zzua) this.zza.get(i3)).zzo(zzkoVar);
                }
            }
            z2 |= zZzo;
        } while (zZzo);
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzwi
    public final boolean zzp() {
        for (int i3 = 0; i3 < this.zza.size(); i3++) {
            if (((zzua) this.zza.get(i3)).zzp()) {
                return true;
            }
        }
        return false;
    }
}

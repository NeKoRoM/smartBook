package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes9.dex */
final class zzve implements zzup, zzuo {
    private final zzup[] zza;

    @Nullable
    private zzuo zze;

    @Nullable
    private zzwr zzf;
    private final ArrayList zzc = new ArrayList();
    private final HashMap zzd = new HashMap();
    private zzwi zzh = new zzub(zzfzo.zzn(), zzfzo.zzn());
    private final IdentityHashMap zzb = new IdentityHashMap();
    private zzup[] zzg = new zzup[0];

    public zzve(zzuc zzucVar, long[] jArr, zzup... zzupVarArr) {
        this.zza = zzupVarArr;
        for (int i3 = 0; i3 < zzupVarArr.length; i3++) {
            long j3 = jArr[i3];
            if (j3 != 0) {
                this.zza[i3] = new zzwo(zzupVarArr[i3], j3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zza(long j3, zzls zzlsVar) {
        zzup[] zzupVarArr = this.zzg;
        return (zzupVarArr.length > 0 ? zzupVarArr[0] : this.zza[0]).zza(j3, zzlsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzb() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzc() {
        return this.zzh.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzd() {
        long j3 = -9223372036854775807L;
        for (zzup zzupVar : this.zzg) {
            long jZzd = zzupVar.zzd();
            if (jZzd == C16907C.TIME_UNSET) {
                if (j3 != C16907C.TIME_UNSET && zzupVar.zze(j3) != j3) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j3 == C16907C.TIME_UNSET) {
                for (zzup zzupVar2 : this.zzg) {
                    if (zzupVar2 == zzupVar) {
                        break;
                    }
                    if (zzupVar2.zze(jZzd) != jZzd) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j3 = jZzd;
            } else if (jZzd != j3) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j3;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zze(long j3) {
        long jZze = this.zzg[0].zze(j3);
        int i3 = 1;
        while (true) {
            zzup[] zzupVarArr = this.zzg;
            if (i3 >= zzupVarArr.length) {
                return jZze;
            }
            if (zzupVarArr[i3].zze(jZze) != jZze) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzf(zzyd[] zzydVarArr, boolean[] zArr, zzwg[] zzwgVarArr, boolean[] zArr2, long j3) {
        int length;
        int length2 = zzydVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i3 = 0;
        while (true) {
            length = zzydVarArr.length;
            if (i3 >= length) {
                break;
            }
            zzwg zzwgVar = zzwgVarArr[i3];
            Integer num = zzwgVar != null ? (Integer) this.zzb.get(zzwgVar) : null;
            iArr[i3] = num == null ? -1 : num.intValue();
            zzyd zzydVar = zzydVarArr[i3];
            if (zzydVar != null) {
                String str = zzydVar.zze().zzb;
                iArr2[i3] = Integer.parseInt(str.substring(0, str.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER)));
            } else {
                iArr2[i3] = -1;
            }
            i3++;
        }
        this.zzb.clear();
        zzwg[] zzwgVarArr2 = new zzwg[length];
        zzwg[] zzwgVarArr3 = new zzwg[length];
        zzyd[] zzydVarArr2 = new zzyd[length];
        ArrayList arrayList = new ArrayList(this.zza.length);
        long j4 = j3;
        int i4 = 0;
        while (i4 < this.zza.length) {
            for (int i5 = 0; i5 < zzydVarArr.length; i5++) {
                zzwgVarArr3[i5] = iArr[i5] == i4 ? zzwgVarArr[i5] : null;
                if (iArr2[i5] == i4) {
                    zzyd zzydVar2 = zzydVarArr[i5];
                    zzydVar2.getClass();
                    zzbw zzbwVar = (zzbw) this.zzd.get(zzydVar2.zze());
                    zzbwVar.getClass();
                    zzydVarArr2[i5] = new zzvd(zzydVar2, zzbwVar);
                } else {
                    zzydVarArr2[i5] = null;
                }
            }
            ArrayList arrayList2 = arrayList;
            zzyd[] zzydVarArr3 = zzydVarArr2;
            zzwg[] zzwgVarArr4 = zzwgVarArr3;
            long jZzf = this.zza[i4].zzf(zzydVarArr2, zArr, zzwgVarArr3, zArr2, j4);
            if (i4 == 0) {
                j4 = jZzf;
            } else if (jZzf != j4) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z2 = false;
            for (int i6 = 0; i6 < zzydVarArr.length; i6++) {
                if (iArr2[i6] == i4) {
                    zzwg zzwgVar2 = zzwgVarArr4[i6];
                    zzwgVar2.getClass();
                    zzwgVarArr2[i6] = zzwgVar2;
                    this.zzb.put(zzwgVar2, Integer.valueOf(i4));
                    z2 = true;
                } else if (iArr[i6] == i4) {
                    zzdb.zzf(zzwgVarArr4[i6] == null);
                }
            }
            if (z2) {
                arrayList2.add(this.zza[i4]);
            }
            i4++;
            arrayList = arrayList2;
            zzydVarArr2 = zzydVarArr3;
            zzwgVarArr3 = zzwgVarArr4;
        }
        ArrayList arrayList3 = arrayList;
        System.arraycopy(zzwgVarArr2, 0, zzwgVarArr, 0, length);
        this.zzg = (zzup[]) arrayList3.toArray(new zzup[0]);
        this.zzh = new zzub(arrayList3, zzgae.zzb(arrayList3, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzvc
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return ((zzup) obj).zzh().zzc();
            }
        }));
        return j4;
    }

    @Override // com.google.android.gms.internal.ads.zzwh
    public final /* bridge */ /* synthetic */ void zzg(zzwi zzwiVar) {
        zzuo zzuoVar = this.zze;
        zzuoVar.getClass();
        zzuoVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final zzwr zzh() {
        zzwr zzwrVar = this.zzf;
        zzwrVar.getClass();
        return zzwrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    public final void zzi(zzup zzupVar) {
        this.zzc.remove(zzupVar);
        if (!this.zzc.isEmpty()) {
            return;
        }
        int i3 = 0;
        for (zzup zzupVar2 : this.zza) {
            i3 += zzupVar2.zzh().zzb;
        }
        zzbw[] zzbwVarArr = new zzbw[i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            zzup[] zzupVarArr = this.zza;
            if (i4 >= zzupVarArr.length) {
                this.zzf = new zzwr(zzbwVarArr);
                zzuo zzuoVar = this.zze;
                zzuoVar.getClass();
                zzuoVar.zzi(this);
                return;
            }
            zzwr zzwrVarZzh = zzupVarArr[i4].zzh();
            int i6 = zzwrVarZzh.zzb;
            int i7 = 0;
            while (i7 < i6) {
                zzbw zzbwVarZzb = zzwrVarZzh.zzb(i7);
                zzad[] zzadVarArr = new zzad[zzbwVarZzb.zza];
                for (int i8 = 0; i8 < zzbwVarZzb.zza; i8++) {
                    zzad zzadVarZzb = zzbwVarZzb.zzb(i8);
                    zzab zzabVarZzb = zzadVarZzb.zzb();
                    String str = zzadVarZzb.zza;
                    if (str == null) {
                        str = "";
                    }
                    zzabVarZzb.zzL(i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + str);
                    zzadVarArr[i8] = zzabVarZzb.zzaf();
                }
                zzbw zzbwVar = new zzbw(i4 + StringUtils.PROCESS_POSTFIX_DELIMITER + zzbwVarZzb.zzb, zzadVarArr);
                this.zzd.put(zzbwVar, zzbwVarZzb);
                zzbwVarArr[i5] = zzbwVar;
                i7++;
                i5++;
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzj(long j3, boolean z2) {
        for (zzup zzupVar : this.zzg) {
            zzupVar.zzj(j3, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzk() throws IOException {
        int i3 = 0;
        while (true) {
            zzup[] zzupVarArr = this.zza;
            if (i3 >= zzupVarArr.length) {
                return;
            }
            zzupVarArr[i3].zzk();
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzl(zzuo zzuoVar, long j3) {
        this.zze = zzuoVar;
        Collections.addAll(this.zzc, this.zza);
        int i3 = 0;
        while (true) {
            zzup[] zzupVarArr = this.zza;
            if (i3 >= zzupVarArr.length) {
                return;
            }
            zzupVarArr[i3].zzl(this, j3);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final void zzm(long j3) {
        this.zzh.zzm(j3);
    }

    public final zzup zzn(int i3) {
        zzup zzupVar = this.zza[i3];
        return zzupVar instanceof zzwo ? ((zzwo) zzupVar).zzn() : zzupVar;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzo(zzko zzkoVar) {
        if (this.zzc.isEmpty()) {
            return this.zzh.zzo(zzkoVar);
        }
        int size = this.zzc.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((zzup) this.zzc.get(i3)).zzo(zzkoVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzp() {
        return this.zzh.zzp();
    }
}

package com.google.android.gms.measurement.internal;

import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class zzhr implements com.google.android.gms.internal.measurement.zzv {
    private final /* synthetic */ zzhl zza;

    zzhr(zzhl zzhlVar) {
        this.zza = zzhlVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List<String> list, boolean z2, boolean z3) {
        zzgq zzgqVarZzc;
        int i3 = zzht.zza[zzsVar.ordinal()];
        if (i3 == 1) {
            zzgqVarZzc = this.zza.zzj().zzc();
        } else if (i3 != 2) {
            if (i3 != 3) {
                zzgqVarZzc = i3 != 4 ? this.zza.zzj().zzo() : this.zza.zzj().zzp();
            } else if (z2) {
                zzgqVarZzc = this.zza.zzj().zzw();
            } else {
                zzgqVarZzc = !z3 ? this.zza.zzj().zzv() : this.zza.zzj().zzu();
            }
        } else if (z2) {
            zzgqVarZzc = this.zza.zzj().zzn();
        } else {
            zzgqVarZzc = !z3 ? this.zza.zzj().zzm() : this.zza.zzj().zzg();
        }
        int size = list.size();
        if (size == 1) {
            zzgqVarZzc.zza(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzgqVarZzc.zza(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzgqVarZzc.zza(str);
        } else {
            zzgqVarZzc.zza(str, list.get(0), list.get(1), list.get(2));
        }
    }
}

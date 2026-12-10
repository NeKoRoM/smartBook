package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes8.dex */
abstract class zzw extends zzj {
    final CharSequence zzb;
    final zzo zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    protected zzw(zzx zzxVar, CharSequence charSequence) {
        this.zzc = zzxVar.zza;
        this.zzd = zzxVar.zzb;
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzj
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i3 = this.zze;
        while (true) {
            int i4 = this.zze;
            if (i4 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i4);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zze = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zze = iZzc;
            }
            if (iZzc == i3) {
                int i5 = iZzc + 1;
                this.zze = i5;
                if (i5 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                if (i3 < iZzd) {
                    this.zzb.charAt(i3);
                }
                if (i3 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                if (!this.zzd || i3 != iZzd) {
                    int i6 = this.zzf;
                    if (i6 == 1) {
                        iZzd = this.zzb.length();
                        this.zze = -1;
                        if (iZzd > i3) {
                            this.zzb.charAt(iZzd - 1);
                        }
                    } else {
                        this.zzf = i6 - 1;
                    }
                    return this.zzb.subSequence(i3, iZzd).toString();
                }
                i3 = this.zze;
            }
        }
    }

    abstract int zzc(int i3);

    abstract int zzd(int i3);
}

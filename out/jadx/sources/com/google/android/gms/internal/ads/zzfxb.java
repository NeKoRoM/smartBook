package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes8.dex */
abstract class zzfxb extends zzfvz {
    final CharSequence zzb;
    int zzc = 0;
    int zzd = Integer.MAX_VALUE;

    protected zzfxb(zzfxd zzfxdVar, CharSequence charSequence) {
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzfvz
    @CheckForNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i3 = this.zzc;
        while (true) {
            int i4 = this.zzc;
            if (i4 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i4);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zzc = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zzc = iZzc;
            }
            if (iZzc != i3) {
                if (i3 < iZzd) {
                    this.zzb.charAt(i3);
                }
                if (i3 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                int i5 = this.zzd;
                if (i5 == 1) {
                    iZzd = this.zzb.length();
                    this.zzc = -1;
                    if (iZzd > i3) {
                        this.zzb.charAt(iZzd - 1);
                    }
                } else {
                    this.zzd = i5 - 1;
                }
                return this.zzb.subSequence(i3, iZzd).toString();
            }
            int i6 = iZzc + 1;
            this.zzc = i6;
            if (i6 > this.zzb.length()) {
                this.zzc = -1;
            }
        }
    }

    abstract int zzc(int i3);

    abstract int zzd(int i3);
}

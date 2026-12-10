package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzfww extends zzfxb {
    final /* synthetic */ zzfwx zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfww(zzfwx zzfwxVar, zzfxd zzfxdVar, CharSequence charSequence) {
        super(zzfxdVar, charSequence);
        this.zza = zzfwxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfxb
    final int zzc(int i3) {
        return i3 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfxb
    final int zzd(int i3) {
        CharSequence charSequence = ((zzfxb) this).zzb;
        int length = charSequence.length();
        zzfwq.zzb(i3, length, "index");
        while (i3 < length) {
            zzfwx zzfwxVar = this.zza;
            if (zzfwxVar.zza.zzb(charSequence.charAt(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }
}

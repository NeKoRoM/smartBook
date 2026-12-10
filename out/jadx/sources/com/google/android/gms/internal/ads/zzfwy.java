package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzfwy extends zzfxb {
    zzfwy(zzfwz zzfwzVar, zzfxd zzfxdVar, CharSequence charSequence) {
        super(zzfxdVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzfxb
    public final int zzc(int i3) {
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzfxb
    public final int zzd(int i3) {
        int i4 = i3 + 4000;
        if (i4 < ((zzfxb) this).zzb.length()) {
            return i4;
        }
        return -1;
    }
}

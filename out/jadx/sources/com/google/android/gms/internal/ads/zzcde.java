package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
final class zzcde extends zzaqy {
    static final zzcde zzb = new zzcde();

    zzcde() {
    }

    @Override // com.google.android.gms.internal.ads.zzaqy
    public final zzarc zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzare();
        }
        return "mvhd".equals(str) ? new zzarf() : new zzarg(str);
    }
}

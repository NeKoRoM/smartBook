package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzfry extends zzfsg {
    private String zza;
    private boolean zzb;
    private byte zzc;
    private int zzd;

    zzfry() {
    }

    public final zzfsg zza(String str) {
        this.zza = "";
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfsg
    public final zzfsg zzb(boolean z2) {
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfsg
    final zzfsg zzc(boolean z2) {
        this.zzb = z2;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfsg
    public final zzfsh zzd() {
        if (this.zzc == 3 && this.zza != null && this.zzd != 0) {
            return new zzfsa(this.zza, false, this.zzb, null, null, this.zzd, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" fileOwner");
        }
        if ((this.zzc & 1) == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if ((this.zzc & 2) == 0) {
            sb.append(" skipChecks");
        }
        if (this.zzd == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.ads.zzfsg
    public final zzfsg zze(int i3) {
        this.zzd = 1;
        return this;
    }
}

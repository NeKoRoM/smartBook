package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes4.dex */
final class zzuj extends zzur {
    private String zza;
    private boolean zzb;
    private int zzc;
    private byte zzd;

    zzuj() {
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzur
    public final zzur zza(boolean z2) {
        this.zzb = true;
        this.zzd = (byte) (1 | this.zzd);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzur
    public final zzur zzb(int i3) {
        this.zzc = 1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    public final zzur zzc(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzur
    public final zzus zzd() {
        String str;
        if (this.zzd == 3 && (str = this.zza) != null) {
            return new zzul(str, this.zzb, this.zzc, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" libraryName");
        }
        if ((this.zzd & 1) == 0) {
            sb.append(" enableFirelog");
        }
        if ((this.zzd & 2) == 0) {
            sb.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}

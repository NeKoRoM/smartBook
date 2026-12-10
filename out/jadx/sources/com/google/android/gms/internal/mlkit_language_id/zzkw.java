package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes2.dex */
final class zzkw extends zzla {
    private String zza;
    private boolean zzb;
    private int zzc;
    private byte zzd;

    zzkw() {
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzla
    public final zzla zza(boolean z2) {
        this.zzb = true;
        this.zzd = (byte) (1 | this.zzd);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzla
    public final zzla zzb(int i3) {
        this.zzc = 1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    public final zzla zzc(String str) {
        this.zza = "play-services-mlkit-language-id";
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzla
    public final zzlb zzd() {
        String str;
        if (this.zzd == 3 && (str = this.zza) != null) {
            return new zzky(str, this.zzb, this.zzc, null);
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

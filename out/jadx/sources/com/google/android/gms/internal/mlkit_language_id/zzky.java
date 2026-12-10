package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes3.dex */
final class zzky extends zzlb {
    private final String zza;
    private final boolean zzb;
    private final int zzc;

    /* synthetic */ zzky(String str, boolean z2, int i3, zzkx zzkxVar) {
        this.zza = str;
        this.zzb = z2;
        this.zzc = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzlb) {
            zzlb zzlbVar = (zzlb) obj;
            if (this.zza.equals(zzlbVar.zzb()) && this.zzb == zzlbVar.zzc() && this.zzc == zzlbVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ (true != this.zzb ? 1237 : 1231)) * 1000003) ^ this.zzc;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.zza + ", enableFirelog=" + this.zzb + ", firelogEventType=" + this.zzc + "}";
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzlb
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzlb
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzlb
    public final boolean zzc() {
        return this.zzb;
    }
}

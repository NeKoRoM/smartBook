package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzfsa extends zzfsh {
    private final String zzb;
    private final boolean zzc;
    private final int zzd;

    /* synthetic */ zzfsa(String str, boolean z2, boolean z3, zzfrw zzfrwVar, zzfrx zzfrxVar, int i3, zzfrz zzfrzVar) {
        this.zzb = str;
        this.zzc = z3;
        this.zzd = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfsh) {
            zzfsh zzfshVar = (zzfsh) obj;
            if (this.zzb.equals(zzfshVar.zzc())) {
                zzfshVar.zzd();
                if (this.zzc == zzfshVar.zze()) {
                    zzfshVar.zza();
                    zzfshVar.zzb();
                    int i3 = this.zzd;
                    int iZzf = zzfshVar.zzf();
                    if (i3 == 0) {
                        throw null;
                    }
                    if (iZzf == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() ^ 1000003;
        if (this.zzd == 0) {
            throw null;
        }
        return (((((iHashCode * 1000003) ^ 1237) * 1000003) ^ (true != this.zzc ? 1237 : 1231)) * 583896283) ^ 1;
    }

    public final String toString() {
        String str = this.zzd != 1 ? "null" : "READ_AND_WRITE";
        boolean z2 = this.zzc;
        return "FileComplianceOptions{fileOwner=" + this.zzb + ", hasDifferentDmaOwner=false, skipChecks=" + z2 + ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=" + str + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final zzfrw zza() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final zzfrx zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final String zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final boolean zzd() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final boolean zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final int zzf() {
        return this.zzd;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
final class zzftz extends zzfuk {

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    /* synthetic */ zzftz(String str, String str2, zzfty zzftyVar) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfuk) {
            zzfuk zzfukVar = (zzfuk) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzfukVar.zzb()) : zzfukVar.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzfukVar.zza()) : zzfukVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "OverlayDisplayDismissRequest{sessionToken=" + this.zza + ", appId=" + this.zzb + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    @Nullable
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    @Nullable
    public final String zzb() {
        return this.zza;
    }
}

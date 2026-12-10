package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
final class zzedd extends zzedh {
    private final String zza;
    private final String zzb;

    @Nullable
    private final Drawable zzc;

    zzedd(String str, String str2, @Nullable Drawable drawable) {
        if (str == null) {
            throw new NullPointerException("Null advertiserName");
        }
        this.zza = str;
        if (str2 == null) {
            throw new NullPointerException("Null imageUrl");
        }
        this.zzb = str2;
        this.zzc = drawable;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzedh) {
            zzedh zzedhVar = (zzedh) obj;
            if (this.zza.equals(zzedhVar.zzb()) && this.zzb.equals(zzedhVar.zzc()) && ((drawable = this.zzc) != null ? drawable.equals(zzedhVar.zza()) : zzedhVar.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (iHashCode * 1000003) ^ (drawable == null ? 0 : drawable.hashCode());
    }

    public final String toString() {
        return "OfflineAdAssets{advertiserName=" + this.zza + ", imageUrl=" + this.zzb + ", icon=" + String.valueOf(this.zzc) + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzedh
    @Nullable
    final Drawable zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzedh
    final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzedh
    final String zzc() {
        return this.zzb;
    }
}

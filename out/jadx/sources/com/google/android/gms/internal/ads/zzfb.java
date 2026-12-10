package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfb implements zzbc {
    public static final Parcelable.Creator<zzfb> CREATOR = new zzez();
    public final long zza;
    public final long zzb;
    public final long zzc;

    public zzfb(long j3, long j4, long j5) {
        this.zza = j3;
        this.zzb = j4;
        this.zzc = j5;
    }

    /* synthetic */ zzfb(Parcel parcel, zzfa zzfaVar) {
        this.zza = parcel.readLong();
        this.zzb = parcel.readLong();
        this.zzc = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfb)) {
            return false;
        }
        zzfb zzfbVar = (zzfb) obj;
        return this.zza == zzfbVar.zza && this.zzb == zzfbVar.zzb && this.zzc == zzfbVar.zzc;
    }

    public final int hashCode() {
        long j3 = this.zza;
        int i3 = (int) (j3 ^ (j3 >>> 32));
        long j4 = this.zzc;
        long j5 = this.zzb;
        return ((((i3 + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.zza + ", modification time=" + this.zzb + ", timescale=" + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.zza);
        parcel.writeLong(this.zzb);
        parcel.writeLong(this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzbc
    public final /* synthetic */ void zza(zzay zzayVar) {
    }
}

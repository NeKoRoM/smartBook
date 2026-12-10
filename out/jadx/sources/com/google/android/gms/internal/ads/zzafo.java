package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzafo implements zzbc {
    public static final Parcelable.Creator<zzafo> CREATOR;
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzf;

    static {
        zzab zzabVar = new zzab();
        zzabVar.zzZ(MimeTypes.APPLICATION_ID3);
        zzabVar.zzaf();
        zzab zzabVar2 = new zzab();
        zzabVar2.zzZ(MimeTypes.APPLICATION_SCTE35);
        zzabVar2.zzaf();
        CREATOR = new zzafn();
    }

    zzafo(Parcel parcel) {
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zza = string;
        this.zzb = parcel.readString();
        this.zzc = parcel.readLong();
        this.zzd = parcel.readLong();
        this.zze = parcel.createByteArray();
    }

    public zzafo(String str, String str2, long j3, long j4, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j3;
        this.zzd = j4;
        this.zze = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzafo.class == obj.getClass()) {
            zzafo zzafoVar = (zzafo) obj;
            if (this.zzc == zzafoVar.zzc && this.zzd == zzafoVar.zzd && Objects.equals(this.zza, zzafoVar.zza) && Objects.equals(this.zzb, zzafoVar.zzb) && Arrays.equals(this.zze, zzafoVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zzf;
        if (i3 != 0) {
            return i3;
        }
        String str = this.zza;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.zzb;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i4 = iHashCode + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        long j3 = this.zzc;
        long j4 = this.zzd;
        int iHashCode3 = (((((((i4 * 31) + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + Arrays.hashCode(this.zze);
        this.zzf = iHashCode3;
        return iHashCode3;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.zza + ", id=" + this.zzd + ", durationMs=" + this.zzc + ", value=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.zza);
        parcel.writeString(this.zzb);
        parcel.writeLong(this.zzc);
        parcel.writeLong(this.zzd);
        parcel.writeByteArray(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzbc
    public final /* synthetic */ void zza(zzay zzayVar) {
    }
}

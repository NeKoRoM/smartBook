package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class zzafr implements zzbc {
    public static final Parcelable.Creator<zzafr> CREATOR = new zzafq();
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    public zzafr(int i3, String str, String str2, int i4, int i5, int i6, int i7, byte[] bArr) {
        this.zza = i3;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = i6;
        this.zzg = i7;
        this.zzh = bArr;
    }

    zzafr(Parcel parcel) {
        this.zza = parcel.readInt();
        String string = parcel.readString();
        int i3 = zzen.zza;
        this.zzb = string;
        this.zzc = parcel.readString();
        this.zzd = parcel.readInt();
        this.zze = parcel.readInt();
        this.zzf = parcel.readInt();
        this.zzg = parcel.readInt();
        this.zzh = parcel.createByteArray();
    }

    public static zzafr zzb(zzed zzedVar) {
        int iZzg = zzedVar.zzg();
        String strZze = zzbg.zze(zzedVar.zzB(zzedVar.zzg(), StandardCharsets.US_ASCII));
        String strZzB = zzedVar.zzB(zzedVar.zzg(), StandardCharsets.UTF_8);
        int iZzg2 = zzedVar.zzg();
        int iZzg3 = zzedVar.zzg();
        int iZzg4 = zzedVar.zzg();
        int iZzg5 = zzedVar.zzg();
        int iZzg6 = zzedVar.zzg();
        byte[] bArr = new byte[iZzg6];
        zzedVar.zzH(bArr, 0, iZzg6);
        return new zzafr(iZzg, strZze, strZzB, iZzg2, iZzg3, iZzg4, iZzg5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzafr.class == obj.getClass()) {
            zzafr zzafrVar = (zzafr) obj;
            if (this.zza == zzafrVar.zza && this.zzb.equals(zzafrVar.zzb) && this.zzc.equals(zzafrVar.zzc) && this.zzd == zzafrVar.zzd && this.zze == zzafrVar.zze && this.zzf == zzafrVar.zzf && this.zzg == zzafrVar.zzg && Arrays.equals(this.zzh, zzafrVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.zza + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31) + Arrays.hashCode(this.zzh);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.zzb + ", description=" + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.zza);
        parcel.writeString(this.zzb);
        parcel.writeString(this.zzc);
        parcel.writeInt(this.zzd);
        parcel.writeInt(this.zze);
        parcel.writeInt(this.zzf);
        parcel.writeInt(this.zzg);
        parcel.writeByteArray(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzbc
    public final void zza(zzay zzayVar) {
        zzayVar.zza(this.zzh, this.zza);
    }
}

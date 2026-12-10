package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
public final class zzdw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdw> CREATOR = new zzdv();

    @SafeParcelable.Field(m74627id = 1)
    public final long zza;

    @SafeParcelable.Field(m74627id = 2)
    public final long zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final boolean zzc;

    @Nullable
    @SafeParcelable.Field(m74627id = 4)
    public final String zzd;

    @Nullable
    @SafeParcelable.Field(m74627id = 5)
    public final String zze;

    @Nullable
    @SafeParcelable.Field(m74627id = 6)
    public final String zzf;

    @Nullable
    @SafeParcelable.Field(m74627id = 7)
    public final Bundle zzg;

    @Nullable
    @SafeParcelable.Field(m74627id = 8)
    public final String zzh;

    @SafeParcelable.Constructor
    public zzdw(@SafeParcelable.Param(m74628id = 1) long j3, @SafeParcelable.Param(m74628id = 2) long j4, @SafeParcelable.Param(m74628id = 3) boolean z2, @Nullable @SafeParcelable.Param(m74628id = 4) String str, @Nullable @SafeParcelable.Param(m74628id = 5) String str2, @Nullable @SafeParcelable.Param(m74628id = 6) String str3, @Nullable @SafeParcelable.Param(m74628id = 7) Bundle bundle, @Nullable @SafeParcelable.Param(m74628id = 8) String str4) {
        this.zza = j3;
        this.zzb = j4;
        this.zzc = z2;
        this.zzd = str;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = bundle;
        this.zzh = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzc);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeBundle(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

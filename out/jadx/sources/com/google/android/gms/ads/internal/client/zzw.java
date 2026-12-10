package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "AdapterResponseInfoParcelCreator")
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new zzx();

    @SafeParcelable.Field(m74627id = 1)
    public final String zza;

    @SafeParcelable.Field(m74627id = 2)
    public long zzb;

    @Nullable
    @SafeParcelable.Field(m74627id = 3)
    public zze zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final Bundle zzd;

    @SafeParcelable.Field(m74627id = 5)
    public final String zze;

    @SafeParcelable.Field(m74627id = 6)
    public final String zzf;

    @SafeParcelable.Field(m74627id = 7)
    public final String zzg;

    @SafeParcelable.Field(m74627id = 8)
    public final String zzh;

    @SafeParcelable.Constructor
    public zzw(@SafeParcelable.Param(m74628id = 1) String str, @SafeParcelable.Param(m74628id = 2) long j3, @Nullable @SafeParcelable.Param(m74628id = 3) zze zzeVar, @SafeParcelable.Param(m74628id = 4) Bundle bundle, @SafeParcelable.Param(m74628id = 5) String str2, @SafeParcelable.Param(m74628id = 6) String str3, @SafeParcelable.Param(m74628id = 7) String str4, @SafeParcelable.Param(m74628id = 8) String str5) {
        this.zza = str;
        this.zzb = j3;
        this.zzc = zzeVar;
        this.zzd = bundle;
        this.zze = str2;
        this.zzf = str3;
        this.zzg = str4;
        this.zzh = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i3, false);
        SafeParcelWriter.writeBundle(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 5, this.zze, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

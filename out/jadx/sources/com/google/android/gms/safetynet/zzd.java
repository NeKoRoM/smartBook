package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "HarmfulAppsInfoCreator")
@SafeParcelable.Reserved({1})
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();

    @SafeParcelable.Field(m74627id = 2)
    public final long zza;

    @SafeParcelable.Field(m74627id = 3)
    public final HarmfulAppsData[] zzb;

    @SafeParcelable.Field(m74627id = 4)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 5)
    public final boolean zzd;

    @SafeParcelable.Constructor
    public zzd(@SafeParcelable.Param(m74628id = 2) long j3, @SafeParcelable.Param(m74628id = 3) HarmfulAppsData[] harmfulAppsDataArr, @SafeParcelable.Param(m74628id = 4) int i3, @SafeParcelable.Param(m74628id = 5) boolean z2) {
        this.zza = j3;
        this.zzb = harmfulAppsDataArr;
        this.zzd = z2;
        if (z2) {
            this.zzc = i3;
        } else {
            this.zzc = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 2, this.zza);
        SafeParcelWriter.writeTypedArray(parcel, 3, this.zzb, i3, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzd);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

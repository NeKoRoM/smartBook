package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "ProgramRequestCreator")
public final class zzfrg extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfrg> CREATOR = new zzfrh();

    @SafeParcelable.VersionField(m74630id = 1)
    public final int zza;

    @SafeParcelable.Field(m74627id = 2)
    public final int zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final String zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final String zzd;

    @SafeParcelable.Field(m74627id = 5)
    public final int zze;

    @SafeParcelable.Constructor
    zzfrg(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) int i4, @SafeParcelable.Param(m74628id = 5) int i5, @SafeParcelable.Param(m74628id = 3) String str, @SafeParcelable.Param(m74628id = 4) String str2) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = str;
        this.zzd = str2;
        this.zze = i5;
    }

    public zzfrg(int i3, int i4, String str, String str2) {
        this(1, 1, i4 - 1, str, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

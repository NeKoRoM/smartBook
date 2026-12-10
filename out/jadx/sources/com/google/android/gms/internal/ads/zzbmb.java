package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes9.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "InstreamAdConfigurationParcelCreator")
public final class zzbmb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbmb> CREATOR = new zzbmc();

    @SafeParcelable.VersionField(m74630id = 1000)
    public final int zza;

    @SafeParcelable.Field(m74627id = 1)
    public final int zzb;

    @SafeParcelable.Field(m74627id = 2)
    public final String zzc;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzd;

    @SafeParcelable.Constructor
    public zzbmb(@SafeParcelable.Param(m74628id = 1000) int i3, @SafeParcelable.Param(m74628id = 1) int i4, @SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) int i5) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = str;
        this.zzd = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zzb;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeString(parcel, 2, this.zzc, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzd);
        SafeParcelWriter.writeInt(parcel, 1000, this.zza);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

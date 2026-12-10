package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "AdapterStatusParcelCreator")
public final class zzblp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzblp> CREATOR = new zzblq();

    @SafeParcelable.Field(m74627id = 1)
    public final String zza;

    @SafeParcelable.Field(m74627id = 2)
    public final boolean zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final String zzd;

    @SafeParcelable.Constructor
    public zzblp(@SafeParcelable.Param(m74628id = 1) String str, @SafeParcelable.Param(m74628id = 2) boolean z2, @SafeParcelable.Param(m74628id = 3) int i3, @SafeParcelable.Param(m74628id = 4) String str2) {
        this.zza = str;
        this.zzb = z2;
        this.zzc = i3;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

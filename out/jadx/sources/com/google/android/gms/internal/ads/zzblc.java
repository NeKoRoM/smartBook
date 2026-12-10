package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes13.dex */
@SafeParcelable.Class(creator = "HttpRequestParcelCreator")
public final class zzblc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzblc> CREATOR = new zzbld();

    @SafeParcelable.Field(m74627id = 1)
    public final String zza;

    @SafeParcelable.Field(m74627id = 2)
    public final String[] zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final String[] zzc;

    @SafeParcelable.Constructor
    zzblc(@SafeParcelable.Param(m74628id = 1) String str, @SafeParcelable.Param(m74628id = 2) String[] strArr, @SafeParcelable.Param(m74628id = 3) String[] strArr2) {
        this.zza = str;
        this.zzb = strArr;
        this.zzc = strArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeStringArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeStringArray(parcel, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

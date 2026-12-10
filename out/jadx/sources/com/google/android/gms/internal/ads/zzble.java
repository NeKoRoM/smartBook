package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes12.dex */
@SafeParcelable.Class(creator = "HttpResponseParcelCreator")
public final class zzble extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzble> CREATOR = new zzblf();

    @SafeParcelable.Field(m74627id = 1)
    public final boolean zza;

    @SafeParcelable.Field(m74627id = 2)
    public final String zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final byte[] zzd;

    @SafeParcelable.Field(m74627id = 5)
    public final String[] zze;

    @SafeParcelable.Field(m74627id = 6)
    public final String[] zzf;

    @SafeParcelable.Field(m74627id = 7)
    public final boolean zzg;

    @SafeParcelable.Field(m74627id = 8)
    public final long zzh;

    @SafeParcelable.Constructor
    zzble(@SafeParcelable.Param(m74628id = 1) boolean z2, @SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) int i3, @SafeParcelable.Param(m74628id = 4) byte[] bArr, @SafeParcelable.Param(m74628id = 5) String[] strArr, @SafeParcelable.Param(m74628id = 6) String[] strArr2, @SafeParcelable.Param(m74628id = 7) boolean z3, @SafeParcelable.Param(m74628id = 8) long j3) {
        this.zza = z2;
        this.zzb = str;
        this.zzc = i3;
        this.zzd = bArr;
        this.zze = strArr;
        this.zzf = strArr2;
        this.zzg = z3;
        this.zzh = j3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        boolean z2 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, z2);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeStringArray(parcel, 5, this.zze, false);
        SafeParcelWriter.writeStringArray(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeLong(parcel, 8, this.zzh);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

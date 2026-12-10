package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes6.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "HttpRequestParcelCreator")
public final class zzbvb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbvb> CREATOR = new zzbvc();

    @SafeParcelable.Field(m74627id = 1)
    public final String zza;

    @SafeParcelable.Field(m74627id = 2)
    public final int zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final Bundle zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final byte[] zzd;

    @SafeParcelable.Field(m74627id = 5)
    public final boolean zze;

    @SafeParcelable.Field(m74627id = 6)
    public final String zzf;

    @SafeParcelable.Field(m74627id = 7)
    public final String zzg;

    @SafeParcelable.Constructor
    public zzbvb(@SafeParcelable.Param(m74628id = 1) String str, @SafeParcelable.Param(m74628id = 2) int i3, @SafeParcelable.Param(m74628id = 3) Bundle bundle, @SafeParcelable.Param(m74628id = 4) byte[] bArr, @SafeParcelable.Param(m74628id = 5) boolean z2, @SafeParcelable.Param(m74628id = 6) String str2, @SafeParcelable.Param(m74628id = 7) String str3) {
        this.zza = str;
        this.zzb = i3;
        this.zzc = bundle;
        this.zzd = bArr;
        this.zze = z2;
        this.zzf = str2;
        this.zzg = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeBundle(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zze);
        SafeParcelWriter.writeString(parcel, 6, this.zzf, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

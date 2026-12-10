package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
@SafeParcelable.Class(creator = "ProgramResponseCreator")
public final class zzfri extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfri> CREATOR = new zzfrj();

    @SafeParcelable.VersionField(m74630id = 1)
    public final int zza;

    @SafeParcelable.Field(m74627id = 2)
    public final byte[] zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzc;

    @SafeParcelable.Constructor
    zzfri(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) byte[] bArr, @SafeParcelable.Param(m74628id = 3) int i4) {
        this.zza = i3;
        this.zzb = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.zzc = i4;
    }

    public zzfri(byte[] bArr, int i3) {
        this(1, null, 1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

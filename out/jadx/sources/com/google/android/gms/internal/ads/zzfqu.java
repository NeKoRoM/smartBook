package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "GassEventParcelCreator")
public final class zzfqu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfqu> CREATOR = new zzfqv();

    @SafeParcelable.VersionField(m74630id = 1)
    public final int zza;

    @SafeParcelable.Field(m74627id = 2)
    public final byte[] zzb;

    @SafeParcelable.Constructor
    zzfqu(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) byte[] bArr) {
        this.zza = i3;
        this.zzb = bArr;
    }

    public zzfqu(byte[] bArr) {
        this(1, bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeByteArray(parcel, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "OnListEntriesResponseCreator")
@SafeParcelable.Reserved({1})
public final class zzft extends com.google.android.gms.drive.zzu {
    public static final Parcelable.Creator<zzft> CREATOR = new zzfu();

    @SafeParcelable.Field(m74627id = 3)
    final boolean zzea;

    @SafeParcelable.Field(m74627id = 2)
    final DataHolder zzii;

    @SafeParcelable.Constructor
    public zzft(@SafeParcelable.Param(m74628id = 2) DataHolder dataHolder, @SafeParcelable.Param(m74628id = 3) boolean z2) {
        this.zzii = dataHolder;
        this.zzea = z2;
    }

    @Override // com.google.android.gms.drive.zzu
    protected final void zza(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzii, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzea);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final DataHolder zzau() {
        return this.zzii;
    }
}

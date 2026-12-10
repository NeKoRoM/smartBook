package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes8.dex */
@SafeParcelable.Class(creator = "QueryResultEventParcelableCreator")
@SafeParcelable.Reserved({1})
public final class zzo extends com.google.android.gms.drive.zzu implements DriveEvent {
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();

    @Nullable
    @SafeParcelable.Field(m74627id = 2)
    private final DataHolder zzav;

    @SafeParcelable.Field(m74627id = 3)
    private final boolean zzcq;

    @SafeParcelable.Field(m74627id = 4)
    private final int zzcr;

    @SafeParcelable.Constructor
    public zzo(@Nullable @SafeParcelable.Param(m74628id = 2) DataHolder dataHolder, @SafeParcelable.Param(m74628id = 3) boolean z2, @SafeParcelable.Param(m74628id = 4) int i3) {
        this.zzav = dataHolder;
        this.zzcq = z2;
        this.zzcr = i3;
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public final int getType() {
        return 3;
    }

    @Override // com.google.android.gms.drive.zzu
    public final void zza(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzav, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzcq);
        SafeParcelWriter.writeInt(parcel, 4, this.zzcr);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final boolean zzaa() {
        return this.zzcq;
    }

    public final int zzab() {
        return this.zzcr;
    }

    @Nullable
    public final DataHolder zzz() {
        return this.zzav;
    }
}

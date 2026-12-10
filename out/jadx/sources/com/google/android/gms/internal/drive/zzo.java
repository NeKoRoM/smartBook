package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes13.dex */
@SafeParcelable.Class(creator = "CloseContentsRequestCreator")
@SafeParcelable.Reserved({1})
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new zzp();

    @Nullable
    @SafeParcelable.Field(m74627id = 2)
    private final Contents zzdf;

    @SafeParcelable.Field(m74627id = 4)
    private final int zzdh;

    @SafeParcelable.Field(m74627id = 3)
    private final Boolean zzdj;

    @VisibleForTesting
    public zzo(int i3, boolean z2) {
        this(null, Boolean.FALSE, i3);
    }

    @SafeParcelable.Constructor
    @VisibleForTesting
    public zzo(@SafeParcelable.Param(m74628id = 2) Contents contents, @SafeParcelable.Param(m74628id = 3) Boolean bool, @SafeParcelable.Param(m74628id = 4) int i3) {
        this.zzdf = contents;
        this.zzdj = bool;
        this.zzdh = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzdf, i3, false);
        SafeParcelWriter.writeBooleanObject(parcel, 3, this.zzdj, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzdh);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

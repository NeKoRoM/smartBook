package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "CreateFileRequestCreator")
@SafeParcelable.Reserved({1, 10})
public final class zzw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzw> CREATOR = new zzx();

    @SafeParcelable.Field(m74627id = 7)
    private final String zzan;

    @SafeParcelable.Field(m74627id = 4)
    private final Contents zzdf;

    @SafeParcelable.Field(m74627id = 3)
    private final MetadataBundle zzdn;

    @SafeParcelable.Field(m74627id = 5)
    private final Integer zzdo;

    @SafeParcelable.Field(m74627id = 2)
    private final DriveId zzdp;

    @SafeParcelable.Field(m74627id = 6)
    private final boolean zzdq;

    @SafeParcelable.Field(m74627id = 8)
    private final int zzdr;

    @SafeParcelable.Field(m74627id = 9)
    private final int zzds;

    @VisibleForTesting
    public zzw(DriveId driveId, MetadataBundle metadataBundle, int i3, int i4, ExecutionOptions executionOptions) {
        this(driveId, metadataBundle, null, i4, executionOptions.zzm(), executionOptions.zzl(), executionOptions.zzn(), i3);
    }

    @SafeParcelable.Constructor
    zzw(@SafeParcelable.Param(m74628id = 2) DriveId driveId, @SafeParcelable.Param(m74628id = 3) MetadataBundle metadataBundle, @SafeParcelable.Param(m74628id = 4) Contents contents, @SafeParcelable.Param(m74628id = 5) int i3, @SafeParcelable.Param(m74628id = 6) boolean z2, @SafeParcelable.Param(m74628id = 7) String str, @SafeParcelable.Param(m74628id = 8) int i4, @SafeParcelable.Param(m74628id = 9) int i5) {
        if (contents != null && i5 != 0) {
            Preconditions.checkArgument(contents.getRequestId() == i5, "inconsistent contents reference");
        }
        if (i3 == 0 && contents == null && i5 == 0) {
            throw new IllegalArgumentException("Need a valid contents");
        }
        this.zzdp = (DriveId) Preconditions.checkNotNull(driveId);
        this.zzdn = (MetadataBundle) Preconditions.checkNotNull(metadataBundle);
        this.zzdf = contents;
        this.zzdo = Integer.valueOf(i3);
        this.zzan = str;
        this.zzdr = i4;
        this.zzdq = z2;
        this.zzds = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzdp, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzdn, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzdf, i3, false);
        SafeParcelWriter.writeIntegerObject(parcel, 5, this.zzdo, false);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zzdq);
        SafeParcelWriter.writeString(parcel, 7, this.zzan, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zzdr);
        SafeParcelWriter.writeInt(parcel, 9, this.zzds);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

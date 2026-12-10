package com.google.android.gms.internal.drive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes12.dex */
@SafeParcelable.Class(creator = "CloseContentsAndUpdateMetadataRequestCreator")
@SafeParcelable.Reserved({1})
public final class zzm extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzm> CREATOR = new zzn();

    @SafeParcelable.Field(m74627id = 6)
    private final String zzan;

    @SafeParcelable.Field(m74627id = 5)
    private final boolean zzao;

    @SafeParcelable.Field(defaultValue = C13781a.f101796g, m74627id = 10)
    private final boolean zzat;

    @SafeParcelable.Field(m74627id = 2)
    private final DriveId zzdd;

    @SafeParcelable.Field(m74627id = 3)
    private final MetadataBundle zzde;

    @Nullable
    @SafeParcelable.Field(m74627id = 4)
    private final Contents zzdf;

    @SafeParcelable.Field(m74627id = 7)
    private final int zzdg;

    @SafeParcelable.Field(m74627id = 8)
    private final int zzdh;

    @SafeParcelable.Field(m74627id = 9)
    private final boolean zzdi;

    @VisibleForTesting
    public zzm(DriveId driveId, MetadataBundle metadataBundle, int i3, boolean z2, com.google.android.gms.drive.zzn zznVar) {
        this(driveId, metadataBundle, null, zznVar.zzm(), zznVar.zzl(), zznVar.zzn(), i3, z2, zznVar.zzp());
    }

    @SafeParcelable.Constructor
    zzm(@SafeParcelable.Param(m74628id = 2) DriveId driveId, @SafeParcelable.Param(m74628id = 3) MetadataBundle metadataBundle, @SafeParcelable.Param(m74628id = 4) Contents contents, @SafeParcelable.Param(m74628id = 5) boolean z2, @SafeParcelable.Param(m74628id = 6) String str, @SafeParcelable.Param(m74628id = 7) int i3, @SafeParcelable.Param(m74628id = 8) int i4, @SafeParcelable.Param(m74628id = 9) boolean z3, @SafeParcelable.Param(m74628id = 10) boolean z4) {
        this.zzdd = driveId;
        this.zzde = metadataBundle;
        this.zzdf = contents;
        this.zzao = z2;
        this.zzan = str;
        this.zzdg = i3;
        this.zzdh = i4;
        this.zzdi = z3;
        this.zzat = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzdd, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzde, i3, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzdf, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zzao);
        SafeParcelWriter.writeString(parcel, 6, this.zzan, false);
        SafeParcelWriter.writeInt(parcel, 7, this.zzdg);
        SafeParcelWriter.writeInt(parcel, 8, this.zzdh);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzdi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzat);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

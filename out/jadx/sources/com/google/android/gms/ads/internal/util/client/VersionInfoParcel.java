package com.google.android.gms.ads.internal.util.client;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes9.dex */
@SafeParcelable.Class(creator = "VersionInfoParcelCreator")
@SafeParcelable.Reserved({1})
public final class VersionInfoParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VersionInfoParcel> CREATOR = new zzs();

    @NonNull
    @SafeParcelable.Field(m74627id = 2)
    public String afmaVersion;

    @SafeParcelable.Field(m74627id = 3)
    public int buddyApkVersion;

    @SafeParcelable.Field(m74627id = 4)
    public int clientJarVersion;

    @SafeParcelable.Field(m74627id = 5)
    public boolean isClientJar;

    @SafeParcelable.Field(m74627id = 6)
    public boolean isLiteSdk;

    public VersionInfoParcel(int i3, int i4, boolean z2) {
        this(i3, i4, z2, false, false);
    }

    public VersionInfoParcel(int i3, int i4, boolean z2, boolean z3) {
        this(i3, i4, z2, false, z3);
    }

    public VersionInfoParcel(int i3, int i4, boolean z2, boolean z3, boolean z4) {
        this("afma-sdk-a-v" + i3 + "." + i4 + "." + (z2 ? "0" : z3 ? "2" : "1"), i3, i4, z2, z4);
    }

    @SafeParcelable.Constructor
    VersionInfoParcel(@SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) int i3, @SafeParcelable.Param(m74628id = 4) int i4, @SafeParcelable.Param(m74628id = 5) boolean z2, @SafeParcelable.Param(m74628id = 6) boolean z3) {
        this.afmaVersion = str;
        this.buddyApkVersion = i3;
        this.clientJarVersion = i4;
        this.isClientJar = z2;
        this.isLiteSdk = z3;
    }

    @NonNull
    public static VersionInfoParcel forPackage() {
        return new VersionInfoParcel(12451000, 12451000, true);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.afmaVersion, false);
        SafeParcelWriter.writeInt(parcel, 3, this.buddyApkVersion);
        SafeParcelWriter.writeInt(parcel, 4, this.clientJarVersion);
        SafeParcelWriter.writeBoolean(parcel, 5, this.isClientJar);
        SafeParcelWriter.writeBoolean(parcel, 6, this.isLiteSdk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

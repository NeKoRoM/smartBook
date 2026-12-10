package com.google.android.gms.safetynet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes9.dex */
@SafeParcelable.Class(creator = "HarmfulAppsDataCreator")
@SafeParcelable.Reserved({1})
public class HarmfulAppsData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<HarmfulAppsData> CREATOR = new zzc();

    @SafeParcelable.Field(m74627id = 4)
    public final int apkCategory;

    @NonNull
    @SafeParcelable.Field(m74627id = 2)
    public final String apkPackageName;

    @NonNull
    @SafeParcelable.Field(m74627id = 3)
    public final byte[] apkSha256;

    @SafeParcelable.Constructor
    public HarmfulAppsData(@NonNull @SafeParcelable.Param(m74628id = 2) String str, @NonNull @SafeParcelable.Param(m74628id = 3) byte[] bArr, @SafeParcelable.Param(m74628id = 4) int i3) {
        this.apkPackageName = str;
        this.apkSha256 = bArr;
        this.apkCategory = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.apkPackageName, false);
        SafeParcelWriter.writeByteArray(parcel, 3, this.apkSha256, false);
        SafeParcelWriter.writeInt(parcel, 4, this.apkCategory);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

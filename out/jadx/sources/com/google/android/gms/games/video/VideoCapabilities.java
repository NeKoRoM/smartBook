package com.google.android.gms.games.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.games.internal.zzc;

/* JADX INFO: loaded from: classes9.dex */
@SafeParcelable.Class(creator = "VideoCapabilitiesCreator")
@SafeParcelable.Reserved({1000})
public final class VideoCapabilities extends zzc {

    @NonNull
    public static final Parcelable.Creator<VideoCapabilities> CREATOR = new zza();

    @SafeParcelable.Field(getter = "isCameraSupported", m74627id = 1)
    private final boolean zza;

    @SafeParcelable.Field(getter = "isMicSupported", m74627id = 2)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "isWriteStorageSupported", m74627id = 3)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getSupportedCaptureModes", m74627id = 4)
    private final boolean[] zzd;

    @SafeParcelable.Field(getter = "getSupportedQualityLevels", m74627id = 5)
    private final boolean[] zze;

    @SafeParcelable.Constructor
    public VideoCapabilities(@SafeParcelable.Param(m74628id = 1) boolean z2, @SafeParcelable.Param(m74628id = 2) boolean z3, @SafeParcelable.Param(m74628id = 3) boolean z4, @NonNull @SafeParcelable.Param(m74628id = 4) boolean[] zArr, @NonNull @SafeParcelable.Param(m74628id = 5) boolean[] zArr2) {
        this.zza = z2;
        this.zzb = z3;
        this.zzc = z4;
        this.zzd = zArr;
        this.zze = zArr2;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof VideoCapabilities)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        VideoCapabilities videoCapabilities = (VideoCapabilities) obj;
        return Objects.equal(videoCapabilities.getSupportedCaptureModes(), getSupportedCaptureModes()) && Objects.equal(videoCapabilities.getSupportedQualityLevels(), getSupportedQualityLevels()) && Objects.equal(Boolean.valueOf(videoCapabilities.isCameraSupported()), Boolean.valueOf(isCameraSupported())) && Objects.equal(Boolean.valueOf(videoCapabilities.isMicSupported()), Boolean.valueOf(isMicSupported())) && Objects.equal(Boolean.valueOf(videoCapabilities.isWriteStorageSupported()), Boolean.valueOf(isWriteStorageSupported()));
    }

    @NonNull
    public boolean[] getSupportedCaptureModes() {
        return this.zzd;
    }

    @NonNull
    public boolean[] getSupportedQualityLevels() {
        return this.zze;
    }

    public int hashCode() {
        return Objects.hashCode(getSupportedCaptureModes(), getSupportedQualityLevels(), Boolean.valueOf(isCameraSupported()), Boolean.valueOf(isMicSupported()), Boolean.valueOf(isWriteStorageSupported()));
    }

    public boolean isCameraSupported() {
        return this.zza;
    }

    public boolean isFullySupported(int i3, int i4) {
        return this.zza && this.zzb && this.zzc && supportsCaptureMode(i3) && supportsQualityLevel(i4);
    }

    public boolean isMicSupported() {
        return this.zzb;
    }

    public boolean isWriteStorageSupported() {
        return this.zzc;
    }

    public boolean supportsCaptureMode(int i3) {
        Preconditions.checkState(VideoConfiguration.isValidCaptureMode(i3, false));
        return this.zzd[i3];
    }

    public boolean supportsQualityLevel(int i3) {
        Preconditions.checkState(VideoConfiguration.isValidQualityLevel(i3, false));
        return this.zze[i3];
    }

    @NonNull
    public String toString() {
        return Objects.toStringHelper(this).add("SupportedCaptureModes", getSupportedCaptureModes()).add("SupportedQualityLevels", getSupportedQualityLevels()).add("CameraSupported", Boolean.valueOf(isCameraSupported())).add("MicSupported", Boolean.valueOf(isMicSupported())).add("StorageWriteSupported", Boolean.valueOf(isWriteStorageSupported())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, isCameraSupported());
        SafeParcelWriter.writeBoolean(parcel, 2, isMicSupported());
        SafeParcelWriter.writeBoolean(parcel, 3, isWriteStorageSupported());
        SafeParcelWriter.writeBooleanArray(parcel, 4, getSupportedCaptureModes(), false);
        SafeParcelWriter.writeBooleanArray(parcel, 5, getSupportedQualityLevels(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

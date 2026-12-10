package com.google.android.gms.games.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
@SafeParcelable.Class(creator = "VideoConfigurationCreator")
@SafeParcelable.Reserved({1000})
public final class VideoConfiguration extends AbstractSafeParcelable {
    public static final int CAPTURE_MODE_FILE = 0;
    public static final int CAPTURE_MODE_STREAM = 1;
    public static final int CAPTURE_MODE_UNKNOWN = -1;

    @NonNull
    public static final Parcelable.Creator<VideoConfiguration> CREATOR = new zzb();
    public static final int NUM_CAPTURE_MODE = 2;
    public static final int NUM_QUALITY_LEVEL = 4;
    public static final int QUALITY_LEVEL_FULLHD = 3;
    public static final int QUALITY_LEVEL_HD = 1;
    public static final int QUALITY_LEVEL_SD = 0;
    public static final int QUALITY_LEVEL_UNKNOWN = -1;
    public static final int QUALITY_LEVEL_XHD = 2;

    @SafeParcelable.Field(getter = "getQualityLevel", m74627id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getCaptureMode", m74627id = 2)
    private final int zzb;

    @SafeParcelable.Field(getter = "shouldShowToastAfterRecording", m74627id = 7)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getCameraEnabled", m74627id = 8)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "getMicEnabled", m74627id = 9)
    private final boolean zze;

    /* JADX INFO: loaded from: classes.dex */
    public static final class Builder {
        private int zza;
        private int zzb;
        private boolean zzd = true;
        private boolean zze = true;
        private boolean zzc = true;

        public Builder(int i3, int i4) {
            this.zza = i3;
            this.zzb = i4;
        }

        @NonNull
        public VideoConfiguration build() {
            return new VideoConfiguration(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }

        @NonNull
        public Builder setCameraEnabled(boolean z2) {
            this.zzd = z2;
            return this;
        }

        @NonNull
        public Builder setCaptureMode(int i3) {
            this.zzb = i3;
            return this;
        }

        @NonNull
        public Builder setMicEnabled(boolean z2) {
            this.zze = z2;
            return this;
        }

        @NonNull
        public Builder setQualityLevel(int i3) {
            this.zza = i3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ValidCaptureModes {
    }

    @SafeParcelable.Constructor
    public VideoConfiguration(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) int i4, @SafeParcelable.Param(m74628id = 7) boolean z2, @SafeParcelable.Param(m74628id = 8) boolean z3, @SafeParcelable.Param(m74628id = 9) boolean z4) {
        Preconditions.checkArgument(isValidQualityLevel(i3, false));
        Preconditions.checkArgument(isValidCaptureMode(i4, false));
        this.zza = i3;
        this.zzb = i4;
        this.zzc = z2;
        this.zzd = z3;
        this.zze = z4;
    }

    public static boolean isValidCaptureMode(int i3, boolean z2) {
        if (i3 != -1) {
            z2 = true;
            if (i3 != 0 && i3 != 1) {
                return false;
            }
        }
        return z2;
    }

    public static boolean isValidQualityLevel(int i3, boolean z2) {
        if (i3 != -1) {
            z2 = true;
            if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3) {
                return false;
            }
        }
        return z2;
    }

    public boolean getCameraEnabled() {
        return this.zzd;
    }

    public int getCaptureMode() {
        return this.zzb;
    }

    public boolean getMicEnabled() {
        return this.zze;
    }

    public int getQualityLevel() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getQualityLevel());
        SafeParcelWriter.writeInt(parcel, 2, getCaptureMode());
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 8, getCameraEnabled());
        SafeParcelWriter.writeBoolean(parcel, 9, getMicEnabled());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "NativeAdOptionsParcelCreator")
public final class zzbfn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbfn> CREATOR = new zzbfo();

    @SafeParcelable.Field(m74627id = 1)
    public final int zza;

    @SafeParcelable.Field(m74627id = 2)
    public final boolean zzb;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 4)
    public final boolean zzd;

    @SafeParcelable.Field(m74627id = 5)
    public final int zze;

    @Nullable
    @SafeParcelable.Field(m74627id = 6)
    public final com.google.android.gms.ads.internal.client.zzga zzf;

    @SafeParcelable.Field(m74627id = 7)
    public final boolean zzg;

    @SafeParcelable.Field(m74627id = 8)
    public final int zzh;

    @SafeParcelable.Field(m74627id = 9)
    public final int zzi;

    @SafeParcelable.Field(m74627id = 10)
    public final boolean zzj;

    @SafeParcelable.Field(m74627id = 11)
    public final int zzk;

    @SafeParcelable.Constructor
    public zzbfn(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) boolean z2, @SafeParcelable.Param(m74628id = 3) int i4, @SafeParcelable.Param(m74628id = 4) boolean z3, @SafeParcelable.Param(m74628id = 5) int i5, @SafeParcelable.Param(m74628id = 6) com.google.android.gms.ads.internal.client.zzga zzgaVar, @SafeParcelable.Param(m74628id = 7) boolean z4, @SafeParcelable.Param(m74628id = 8) int i6, @SafeParcelable.Param(m74628id = 9) int i7, @SafeParcelable.Param(m74628id = 10) boolean z5, @SafeParcelable.Param(m74628id = 11) int i8) {
        this.zza = i3;
        this.zzb = z2;
        this.zzc = i4;
        this.zzd = z3;
        this.zze = i5;
        this.zzf = zzgaVar;
        this.zzg = z4;
        this.zzh = i6;
        this.zzj = z5;
        this.zzi = i7;
        this.zzk = i8;
    }

    @Deprecated
    public zzbfn(@NonNull NativeAdOptions nativeAdOptions) {
        this(4, nativeAdOptions.shouldReturnUrlsForImageAssets(), nativeAdOptions.getImageOrientation(), nativeAdOptions.shouldRequestMultipleImages(), nativeAdOptions.getAdChoicesPlacement(), nativeAdOptions.getVideoOptions() != null ? new com.google.android.gms.ads.internal.client.zzga(nativeAdOptions.getVideoOptions()) : null, nativeAdOptions.zza(), nativeAdOptions.getMediaAspectRatio(), 0, false, 0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @NonNull
    public static com.google.android.gms.ads.nativead.NativeAdOptions zza(@Nullable zzbfn zzbfnVar) {
        com.google.android.gms.ads.nativead.NativeAdOptions.Builder builder = new com.google.android.gms.ads.nativead.NativeAdOptions.Builder();
        if (zzbfnVar == null) {
            return builder.build();
        }
        int i3 = zzbfnVar.zza;
        int i4 = 2;
        if (i3 == 2) {
            builder.setAdChoicesPlacement(zzbfnVar.zze);
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    builder.setRequestCustomMuteThisAd(zzbfnVar.zzg);
                    builder.setMediaAspectRatio(zzbfnVar.zzh);
                    builder.enableCustomClickGestureDirection(zzbfnVar.zzi, zzbfnVar.zzj);
                    int i5 = zzbfnVar.zzk;
                    if (i5 == 0) {
                        i4 = 1;
                    } else if (i5 == 2) {
                        i4 = 3;
                    } else if (i5 != 1) {
                        i4 = 1;
                    }
                    builder.zzi(i4);
                }
            }
            com.google.android.gms.ads.internal.client.zzga zzgaVar = zzbfnVar.zzf;
            if (zzgaVar != null) {
                builder.setVideoOptions(new VideoOptions(zzgaVar));
            }
            builder.setAdChoicesPlacement(zzbfnVar.zze);
        }
        builder.setReturnUrlsForImageAssets(zzbfnVar.zzb);
        builder.setRequestMultipleImages(zzbfnVar.zzd);
        return builder.build();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.writeInt(parcel, 5, this.zze);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeInt(parcel, 8, this.zzh);
        SafeParcelWriter.writeInt(parcel, 9, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzj);
        SafeParcelWriter.writeInt(parcel, 11, this.zzk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

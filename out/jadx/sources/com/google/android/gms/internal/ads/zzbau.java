package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
@SafeParcelable.Class(creator = "CacheEntryParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzbau extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbau> CREATOR = new zzbav();

    @Nullable
    @SafeParcelable.Field(getter = "getContentFileDescriptor", m74627id = 2)
    private ParcelFileDescriptor zza;

    @SafeParcelable.Field(getter = "hasAdditionalMetadataFromReadV2", m74627id = 3)
    private final boolean zzb;

    @SafeParcelable.Field(getter = "isDownloaded", m74627id = 4)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "getCachedBytes", m74627id = 5)
    private final long zzd;

    @SafeParcelable.Field(getter = "isGcacheHit", m74627id = 6)
    private final boolean zze;

    public zzbau() {
        this(null, false, false, 0L, false);
    }

    @SafeParcelable.Constructor
    public zzbau(@Nullable @SafeParcelable.Param(m74628id = 2) ParcelFileDescriptor parcelFileDescriptor, @SafeParcelable.Param(m74628id = 3) boolean z2, @SafeParcelable.Param(m74628id = 4) boolean z3, @SafeParcelable.Param(m74628id = 5) long j3, @SafeParcelable.Param(m74628id = 6) boolean z4) {
        this.zza = parcelFileDescriptor;
        this.zzb = z2;
        this.zzc = z3;
        this.zzd = j3;
        this.zze = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, zzb(), i3, false);
        SafeParcelWriter.writeBoolean(parcel, 3, zzd());
        SafeParcelWriter.writeBoolean(parcel, 4, zzf());
        SafeParcelWriter.writeLong(parcel, 5, zza());
        SafeParcelWriter.writeBoolean(parcel, 6, zzg());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final synchronized long zza() {
        return this.zzd;
    }

    final synchronized ParcelFileDescriptor zzb() {
        return this.zza;
    }

    @Nullable
    public final synchronized InputStream zzc() {
        if (this.zza == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.zza);
        this.zza = null;
        return autoCloseInputStream;
    }

    public final synchronized boolean zzd() {
        return this.zzb;
    }

    public final synchronized boolean zze() {
        return this.zza != null;
    }

    public final synchronized boolean zzf() {
        return this.zzc;
    }

    public final synchronized boolean zzg() {
        return this.zze;
    }
}

package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
public final class zzon extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzon> CREATOR = new zzoq();

    @SafeParcelable.Field(m74627id = 2)
    public final String zza;

    @SafeParcelable.Field(m74627id = 3)
    public final long zzb;

    @Nullable
    @SafeParcelable.Field(m74627id = 4)
    public final Long zzc;

    @Nullable
    @SafeParcelable.Field(m74627id = 6)
    public final String zzd;

    @SafeParcelable.Field(m74627id = 7)
    public final String zze;

    @Nullable
    @SafeParcelable.Field(m74627id = 8)
    public final Double zzf;

    @SafeParcelable.Field(m74627id = 1)
    private final int zzg;

    @SafeParcelable.Constructor
    zzon(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) long j3, @Nullable @SafeParcelable.Param(m74628id = 4) Long l2, @SafeParcelable.Param(m74628id = 5) Float f3, @Nullable @SafeParcelable.Param(m74628id = 6) String str2, @SafeParcelable.Param(m74628id = 7) String str3, @Nullable @SafeParcelable.Param(m74628id = 8) Double d3) {
        this.zzg = i3;
        this.zza = str;
        this.zzb = j3;
        this.zzc = l2;
        if (i3 == 1) {
            this.zzf = f3 != null ? Double.valueOf(f3.doubleValue()) : null;
        } else {
            this.zzf = d3;
        }
        this.zzd = str2;
        this.zze = str3;
    }

    zzon(zzop zzopVar) {
        this(zzopVar.zzc, zzopVar.zzd, zzopVar.zze, zzopVar.zzb);
    }

    zzon(String str, long j3, @Nullable Object obj, String str2) {
        Preconditions.checkNotEmpty(str);
        this.zzg = 2;
        this.zza = str;
        this.zzb = j3;
        this.zze = str2;
        if (obj == null) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = null;
            return;
        }
        if (obj instanceof Long) {
            this.zzc = (Long) obj;
            this.zzf = null;
            this.zzd = null;
        } else if (obj instanceof String) {
            this.zzc = null;
            this.zzf = null;
            this.zzd = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.zzc = null;
            this.zzf = (Double) obj;
            this.zzd = null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zzg);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzb);
        SafeParcelWriter.writeLongObject(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeFloatObject(parcel, 5, null, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 7, this.zze, false);
        SafeParcelWriter.writeDoubleObject(parcel, 8, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Nullable
    public final Object zza() {
        Long l2 = this.zzc;
        if (l2 != null) {
            return l2;
        }
        Double d3 = this.zzf;
        if (d3 != null) {
            return d3;
        }
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        return null;
    }
}

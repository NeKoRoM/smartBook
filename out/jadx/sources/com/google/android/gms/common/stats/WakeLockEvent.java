package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "WakeLockEventCreator")
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();

    @SafeParcelable.VersionField(m74630id = 1)
    final int zza;

    @SafeParcelable.Field(getter = "getTimeMillis", m74627id = 2)
    private final long zzb;

    @SafeParcelable.Field(getter = "getEventType", m74627id = 11)
    private final int zzc;

    @SafeParcelable.Field(getter = "getWakeLockName", m74627id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getSecondaryWakeLockName", m74627id = 10)
    private final String zze;

    @SafeParcelable.Field(getter = "getCodePackage", m74627id = 17)
    private final String zzf;

    @SafeParcelable.Field(getter = "getWakeLockType", m74627id = 5)
    private final int zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingPackages", m74627id = 6)
    private final List zzh;

    @SafeParcelable.Field(getter = "getEventKey", m74627id = 12)
    private final String zzi;

    @SafeParcelable.Field(getter = "getElapsedRealtime", m74627id = 8)
    private final long zzj;

    @SafeParcelable.Field(getter = "getDeviceState", m74627id = 14)
    private final int zzk;

    @SafeParcelable.Field(getter = "getHostPackage", m74627id = 13)
    private final String zzl;

    @SafeParcelable.Field(getter = "getBeginPowerPercentage", m74627id = 15)
    private final float zzm;

    @SafeParcelable.Field(getter = "getTimeout", m74627id = 16)
    private final long zzn;

    @SafeParcelable.Field(getter = "getAcquiredWithTimeout", m74627id = 18)
    private final boolean zzo;

    @SafeParcelable.Constructor
    WakeLockEvent(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) long j3, @SafeParcelable.Param(m74628id = 11) int i4, @SafeParcelable.Param(m74628id = 4) String str, @SafeParcelable.Param(m74628id = 5) int i5, @SafeParcelable.Param(m74628id = 6) @Nullable List list, @SafeParcelable.Param(m74628id = 12) String str2, @SafeParcelable.Param(m74628id = 8) long j4, @SafeParcelable.Param(m74628id = 14) int i6, @SafeParcelable.Param(m74628id = 10) String str3, @SafeParcelable.Param(m74628id = 13) String str4, @SafeParcelable.Param(m74628id = 15) float f3, @SafeParcelable.Param(m74628id = 16) long j5, @SafeParcelable.Param(m74628id = 17) String str5, @SafeParcelable.Param(m74628id = 18) boolean z2) {
        this.zza = i3;
        this.zzb = j3;
        this.zzc = i4;
        this.zzd = str;
        this.zze = str3;
        this.zzf = str5;
        this.zzg = i5;
        this.zzh = list;
        this.zzi = str2;
        this.zzj = j4;
        this.zzk = i6;
        this.zzl = str4;
        this.zzm = f3;
        this.zzn = j5;
        this.zzo = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeLong(parcel, 2, this.zzb);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeInt(parcel, 5, this.zzg);
        SafeParcelWriter.writeStringList(parcel, 6, this.zzh, false);
        SafeParcelWriter.writeLong(parcel, 8, this.zzj);
        SafeParcelWriter.writeString(parcel, 10, this.zze, false);
        SafeParcelWriter.writeInt(parcel, 11, this.zzc);
        SafeParcelWriter.writeString(parcel, 12, this.zzi, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeInt(parcel, 14, this.zzk);
        SafeParcelWriter.writeFloat(parcel, 15, this.zzm);
        SafeParcelWriter.writeLong(parcel, 16, this.zzn);
        SafeParcelWriter.writeString(parcel, 17, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzo);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    @NonNull
    public final String zzc() {
        List list = this.zzh;
        String strJoin = list == null ? "" : TextUtils.join(StringUtils.COMMA, list);
        int i3 = this.zzk;
        String str = this.zze;
        String str2 = this.zzl;
        float f3 = this.zzm;
        String str3 = this.zzf;
        int i4 = this.zzg;
        String str4 = this.zzd;
        boolean z2 = this.zzo;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i4);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i3);
        sb.append("\t");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(f3);
        sb.append("\t");
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(z2);
        return sb.toString();
    }
}

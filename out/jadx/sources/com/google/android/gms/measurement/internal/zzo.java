package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.p040vk.openvk.preload.falconx.statistic.StatisticData;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "AppMetadataCreator")
@SafeParcelable.Reserved({1, 17, 20, 33})
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new zzq();

    @Nullable
    @SafeParcelable.Field(m74627id = 2)
    public final String zza;

    @SafeParcelable.Field(m74627id = 32)
    public final int zzaa;

    @SafeParcelable.Field(m74627id = DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER)
    public final long zzab;

    @Nullable
    @SafeParcelable.Field(m74627id = C24020c9.f164483J)
    public final String zzac;

    @SafeParcelable.Field(defaultValue = "", m74627id = 36)
    public final String zzad;

    @SafeParcelable.Field(m74627id = 13)
    @Deprecated
    private final long zzae;

    @Nullable
    @SafeParcelable.Field(m74627id = 24)
    private final String zzaf;

    @Nullable
    @SafeParcelable.Field(m74627id = 3)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(m74627id = 4)
    public final String zzc;

    @Nullable
    @SafeParcelable.Field(m74627id = 5)
    public final String zzd;

    @SafeParcelable.Field(m74627id = 6)
    public final long zze;

    @SafeParcelable.Field(m74627id = 7)
    public final long zzf;

    @Nullable
    @SafeParcelable.Field(m74627id = 8)
    public final String zzg;

    @SafeParcelable.Field(defaultValue = C13781a.f101796g, m74627id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(m74627id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MIN_VALUE", m74627id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(m74627id = 12)
    public final String zzk;

    @SafeParcelable.Field(m74627id = 14)
    public final long zzl;

    @SafeParcelable.Field(m74627id = 15)
    public final int zzm;

    @SafeParcelable.Field(defaultValue = C13781a.f101796g, m74627id = 16)
    public final boolean zzn;

    @SafeParcelable.Field(m74627id = 18)
    public final boolean zzo;

    @Nullable
    @SafeParcelable.Field(m74627id = 19)
    public final String zzp;

    @Nullable
    @SafeParcelable.Field(m74627id = 21)
    public final Boolean zzq;

    @SafeParcelable.Field(m74627id = 22)
    public final long zzr;

    @Nullable
    @SafeParcelable.Field(m74627id = 23)
    public final List<String> zzs;

    @SafeParcelable.Field(defaultValue = "", m74627id = 25)
    public final String zzt;

    @SafeParcelable.Field(defaultValue = "", m74627id = 26)
    public final String zzu;

    @Nullable
    @SafeParcelable.Field(m74627id = 27)
    public final String zzv;

    @SafeParcelable.Field(defaultValue = "false", m74627id = Service.MONITORING_FIELD_NUMBER)
    public final boolean zzw;

    @SafeParcelable.Field(m74627id = 29)
    public final long zzx;

    @SafeParcelable.Field(defaultValue = StatisticData.ERROR_CODE_NOT_FOUND, m74627id = 30)
    public final int zzy;

    @SafeParcelable.Field(defaultValue = "", m74627id = DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER)
    public final String zzz;

    zzo(@Nullable String str, @Nullable String str2, @Nullable String str3, long j3, @Nullable String str4, long j4, long j5, @Nullable String str5, boolean z2, boolean z3, @Nullable String str6, long j6, long j7, int i3, boolean z4, boolean z5, @Nullable String str7, @Nullable Boolean bool, long j8, @Nullable List<String> list, @Nullable String str8, String str9, String str10, @Nullable String str11, boolean z6, long j9, int i4, String str12, int i5, long j10, @Nullable String str13, String str14) {
        Preconditions.checkNotEmpty(str);
        this.zza = str;
        this.zzb = TextUtils.isEmpty(str2) ? null : str2;
        this.zzc = str3;
        this.zzj = j3;
        this.zzd = str4;
        this.zze = j4;
        this.zzf = j5;
        this.zzg = str5;
        this.zzh = z2;
        this.zzi = z3;
        this.zzk = str6;
        this.zzae = j6;
        this.zzl = j7;
        this.zzm = i3;
        this.zzn = z4;
        this.zzo = z5;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j8;
        this.zzs = list;
        this.zzaf = null;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z6;
        this.zzx = j9;
        this.zzy = i4;
        this.zzz = str12;
        this.zzaa = i5;
        this.zzab = j10;
        this.zzac = str13;
        this.zzad = str14;
    }

    @SafeParcelable.Constructor
    zzo(@Nullable @SafeParcelable.Param(m74628id = 2) String str, @Nullable @SafeParcelable.Param(m74628id = 3) String str2, @Nullable @SafeParcelable.Param(m74628id = 4) String str3, @Nullable @SafeParcelable.Param(m74628id = 5) String str4, @SafeParcelable.Param(m74628id = 6) long j3, @SafeParcelable.Param(m74628id = 7) long j4, @Nullable @SafeParcelable.Param(m74628id = 8) String str5, @SafeParcelable.Param(m74628id = 9) boolean z2, @SafeParcelable.Param(m74628id = 10) boolean z3, @SafeParcelable.Param(m74628id = 11) long j5, @Nullable @SafeParcelable.Param(m74628id = 12) String str6, @SafeParcelable.Param(m74628id = 13) long j6, @SafeParcelable.Param(m74628id = 14) long j7, @SafeParcelable.Param(m74628id = 15) int i3, @SafeParcelable.Param(m74628id = 16) boolean z4, @SafeParcelable.Param(m74628id = 18) boolean z5, @Nullable @SafeParcelable.Param(m74628id = 19) String str7, @Nullable @SafeParcelable.Param(m74628id = 21) Boolean bool, @SafeParcelable.Param(m74628id = 22) long j8, @Nullable @SafeParcelable.Param(m74628id = 23) List<String> list, @Nullable @SafeParcelable.Param(m74628id = 24) String str8, @SafeParcelable.Param(m74628id = 25) String str9, @SafeParcelable.Param(m74628id = 26) String str10, @SafeParcelable.Param(m74628id = 27) String str11, @SafeParcelable.Param(m74628id = Service.MONITORING_FIELD_NUMBER) boolean z6, @SafeParcelable.Param(m74628id = 29) long j9, @SafeParcelable.Param(m74628id = 30) int i4, @SafeParcelable.Param(m74628id = DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER) String str12, @SafeParcelable.Param(m74628id = 32) int i5, @SafeParcelable.Param(m74628id = DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER) long j10, @Nullable @SafeParcelable.Param(m74628id = C24020c9.f164483J) String str13, @SafeParcelable.Param(m74628id = 36) String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzj = j5;
        this.zzd = str4;
        this.zze = j3;
        this.zzf = j4;
        this.zzg = str5;
        this.zzh = z2;
        this.zzi = z3;
        this.zzk = str6;
        this.zzae = j6;
        this.zzl = j7;
        this.zzm = i3;
        this.zzn = z4;
        this.zzo = z5;
        this.zzp = str7;
        this.zzq = bool;
        this.zzr = j8;
        this.zzs = list;
        this.zzaf = str8;
        this.zzt = str9;
        this.zzu = str10;
        this.zzv = str11;
        this.zzw = z6;
        this.zzx = j9;
        this.zzy = i4;
        this.zzz = str12;
        this.zzaa = i5;
        this.zzab = j10;
        this.zzac = str13;
        this.zzad = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzd, false);
        SafeParcelWriter.writeLong(parcel, 6, this.zze);
        SafeParcelWriter.writeLong(parcel, 7, this.zzf);
        SafeParcelWriter.writeString(parcel, 8, this.zzg, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzh);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzi);
        SafeParcelWriter.writeLong(parcel, 11, this.zzj);
        SafeParcelWriter.writeString(parcel, 12, this.zzk, false);
        SafeParcelWriter.writeLong(parcel, 13, this.zzae);
        SafeParcelWriter.writeLong(parcel, 14, this.zzl);
        SafeParcelWriter.writeInt(parcel, 15, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzn);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzo);
        SafeParcelWriter.writeString(parcel, 19, this.zzp, false);
        SafeParcelWriter.writeBooleanObject(parcel, 21, this.zzq, false);
        SafeParcelWriter.writeLong(parcel, 22, this.zzr);
        SafeParcelWriter.writeStringList(parcel, 23, this.zzs, false);
        SafeParcelWriter.writeString(parcel, 24, this.zzaf, false);
        SafeParcelWriter.writeString(parcel, 25, this.zzt, false);
        SafeParcelWriter.writeString(parcel, 26, this.zzu, false);
        SafeParcelWriter.writeString(parcel, 27, this.zzv, false);
        SafeParcelWriter.writeBoolean(parcel, 28, this.zzw);
        SafeParcelWriter.writeLong(parcel, 29, this.zzx);
        SafeParcelWriter.writeInt(parcel, 30, this.zzy);
        SafeParcelWriter.writeString(parcel, 31, this.zzz, false);
        SafeParcelWriter.writeInt(parcel, 32, this.zzaa);
        SafeParcelWriter.writeLong(parcel, 34, this.zzab);
        SafeParcelWriter.writeString(parcel, 35, this.zzac, false);
        SafeParcelWriter.writeString(parcel, 36, this.zzad, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

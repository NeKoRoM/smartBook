package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.json.C13337bt;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes9.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "PoolConfigurationCreator")
public final class zzfhj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfhj> CREATOR = new zzfhk();

    @Nullable
    public final Context zza;
    public final zzfhg zzb;

    @SafeParcelable.Field(m74627id = 2)
    public final int zzc;

    @SafeParcelable.Field(m74627id = 3)
    public final int zzd;

    @SafeParcelable.Field(m74627id = 4)
    public final int zze;

    @SafeParcelable.Field(m74627id = 5)
    public final String zzf;
    public final int zzg;
    private final zzfhg[] zzh;

    @SafeParcelable.Field(getter = "getFormatInt", m74627id = 1)
    private final int zzi;

    @SafeParcelable.Field(getter = "getPoolDiscardStrategyInt", m74627id = 6)
    private final int zzj;

    @SafeParcelable.Field(getter = "getPrecacheStartTriggerInt", m74627id = 7)
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    @SafeParcelable.Constructor
    public zzfhj(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) int i4, @SafeParcelable.Param(m74628id = 3) int i5, @SafeParcelable.Param(m74628id = 4) int i6, @SafeParcelable.Param(m74628id = 5) String str, @SafeParcelable.Param(m74628id = 6) int i7, @SafeParcelable.Param(m74628id = 7) int i8) {
        zzfhg[] zzfhgVarArrValues = zzfhg.values();
        this.zzh = zzfhgVarArrValues;
        int[] iArrZza = zzfhh.zza();
        this.zzl = iArrZza;
        int[] iArrZza2 = zzfhi.zza();
        this.zzm = iArrZza2;
        this.zza = null;
        this.zzi = i3;
        this.zzb = zzfhgVarArrValues[i3];
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = str;
        this.zzj = i7;
        this.zzg = iArrZza[i7];
        this.zzk = i8;
        int i9 = iArrZza2[i8];
    }

    private zzfhj(@Nullable Context context, zzfhg zzfhgVar, int i3, int i4, int i5, String str, String str2, String str3) {
        this.zzh = zzfhg.values();
        this.zzl = zzfhh.zza();
        this.zzm = zzfhi.zza();
        this.zza = context;
        this.zzi = zzfhgVar.ordinal();
        this.zzb = zzfhgVar;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = str;
        int i6 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.zzg = i6;
        this.zzj = i6 - 1;
        C13337bt.f99460g.equals(str3);
        this.zzk = 0;
    }

    @Nullable
    public static zzfhj zza(zzfhg zzfhgVar, Context context) {
        if (zzfhgVar == zzfhg.Rewarded) {
            return new zzfhj(context, zzfhgVar, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgj)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgp)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgr)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgt), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgl), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgn));
        }
        if (zzfhgVar == zzfhg.Interstitial) {
            return new zzfhj(context, zzfhgVar, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgk)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgq)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgs)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgu), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgm), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgo));
        }
        if (zzfhgVar != zzfhg.AppOpen) {
            return null;
        }
        return new zzfhj(context, zzfhgVar, ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgx)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgz)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgA)).intValue(), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgv), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgw), (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgy));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zzi;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeInt(parcel, 2, this.zzc);
        SafeParcelWriter.writeInt(parcel, 3, this.zzd);
        SafeParcelWriter.writeInt(parcel, 4, this.zze);
        SafeParcelWriter.writeString(parcel, 5, this.zzf, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzj);
        SafeParcelWriter.writeInt(parcel, 7, this.zzk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}

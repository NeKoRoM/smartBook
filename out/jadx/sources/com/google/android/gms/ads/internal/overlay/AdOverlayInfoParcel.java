package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbih;
import com.google.android.gms.internal.ads.zzbij;
import com.google.android.gms.internal.ads.zzbsz;
import com.google.android.gms.internal.ads.zzcaj;
import com.google.android.gms.internal.ads.zzcfk;
import com.google.android.gms.internal.ads.zzcwz;
import com.google.android.gms.internal.ads.zzdel;
import com.google.api.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes11.dex */
@SafeParcelable.Class(creator = "AdOverlayInfoCreator")
@SafeParcelable.Reserved({1})
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzo();
    private static final AtomicLong zzy = new AtomicLong(0);
    private static final ConcurrentHashMap zzz = new ConcurrentHashMap();

    @SafeParcelable.Field(m74627id = 2)
    public final zzc zza;

    @SafeParcelable.Field(getter = "getAdClickListenerAsBinder", m74627id = 3, type = "android.os.IBinder")
    public final com.google.android.gms.ads.internal.client.zza zzb;

    @SafeParcelable.Field(getter = "getAdOverlayListenerAsBinder", m74627id = 4, type = "android.os.IBinder")
    public final zzr zzc;

    @SafeParcelable.Field(getter = "getAdWebViewAsBinder", m74627id = 5, type = "android.os.IBinder")
    public final zzcfk zzd;

    @SafeParcelable.Field(getter = "getAppEventGmsgListenerAsBinder", m74627id = 6, type = "android.os.IBinder")
    public final zzbij zze;

    @NonNull
    @SafeParcelable.Field(m74627id = 7)
    public final String zzf;

    @SafeParcelable.Field(m74627id = 8)
    public final boolean zzg;

    @NonNull
    @SafeParcelable.Field(m74627id = 9)
    public final String zzh;

    @SafeParcelable.Field(getter = "getLeaveApplicationListenerAsBinder", m74627id = 10, type = "android.os.IBinder")
    public final zzac zzi;

    @SafeParcelable.Field(m74627id = 11)
    public final int zzj;

    @SafeParcelable.Field(m74627id = 12)
    public final int zzk;

    @NonNull
    @SafeParcelable.Field(m74627id = 13)
    public final String zzl;

    @NonNull
    @SafeParcelable.Field(m74627id = 14)
    public final VersionInfoParcel zzm;

    @NonNull
    @SafeParcelable.Field(m74627id = 16)
    public final String zzn;

    @SafeParcelable.Field(m74627id = 17)
    public final com.google.android.gms.ads.internal.zzl zzo;

    @SafeParcelable.Field(getter = "getAdMetadataGmsgListenerAsBinder", m74627id = 18, type = "android.os.IBinder")
    public final zzbih zzp;

    @NonNull
    @SafeParcelable.Field(m74627id = 19)
    public final String zzq;

    @NonNull
    @SafeParcelable.Field(m74627id = 24)
    public final String zzr;

    @NonNull
    @SafeParcelable.Field(m74627id = 25)
    public final String zzs;

    @SafeParcelable.Field(getter = "getAdFailedToShowEventEmitterAsBinder", m74627id = 26, type = "android.os.IBinder")
    public final zzcwz zzt;

    @SafeParcelable.Field(getter = "getPhysicalClickListenerAsBinder", m74627id = 27, type = "android.os.IBinder")
    public final zzdel zzu;

    @SafeParcelable.Field(getter = "getOfflineUtilsAsBinder", m74627id = Service.MONITORING_FIELD_NUMBER, type = "android.os.IBinder")
    public final zzbsz zzv;

    @SafeParcelable.Field(m74627id = 29)
    public final boolean zzw;

    @SafeParcelable.Field(m74627id = 30)
    public final long zzx;

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzac zzacVar, zzcfk zzcfkVar, int i3, VersionInfoParcel versionInfoParcel, String str, com.google.android.gms.ads.internal.zzl zzlVar, String str2, String str3, String str4, zzcwz zzcwzVar, zzbsz zzbszVar) {
        this.zza = null;
        this.zzb = null;
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzp = null;
        this.zze = null;
        this.zzg = false;
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzaQ)).booleanValue()) {
            this.zzf = null;
            this.zzh = null;
        } else {
            this.zzf = str2;
            this.zzh = str3;
        }
        this.zzi = null;
        this.zzj = i3;
        this.zzk = 1;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = str;
        this.zzo = zzlVar;
        this.zzq = null;
        this.zzr = null;
        this.zzs = str4;
        this.zzt = zzcwzVar;
        this.zzu = null;
        this.zzv = zzbszVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzac zzacVar, zzcfk zzcfkVar, boolean z2, int i3, VersionInfoParcel versionInfoParcel, zzdel zzdelVar, zzbsz zzbszVar) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = z2;
        this.zzh = null;
        this.zzi = zzacVar;
        this.zzj = i3;
        this.zzk = 2;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdelVar;
        this.zzv = zzbszVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbih zzbihVar, zzbij zzbijVar, zzac zzacVar, zzcfk zzcfkVar, boolean z2, int i3, String str, VersionInfoParcel versionInfoParcel, zzdel zzdelVar, zzbsz zzbszVar, boolean z3) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzp = zzbihVar;
        this.zze = zzbijVar;
        this.zzf = null;
        this.zzg = z2;
        this.zzh = null;
        this.zzi = zzacVar;
        this.zzj = i3;
        this.zzk = 3;
        this.zzl = str;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdelVar;
        this.zzv = zzbszVar;
        this.zzw = z3;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbih zzbihVar, zzbij zzbijVar, zzac zzacVar, zzcfk zzcfkVar, boolean z2, int i3, String str, String str2, VersionInfoParcel versionInfoParcel, zzdel zzdelVar, zzbsz zzbszVar) {
        this.zza = null;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzp = zzbihVar;
        this.zze = zzbijVar;
        this.zzf = str2;
        this.zzg = z2;
        this.zzh = str;
        this.zzi = zzacVar;
        this.zzj = i3;
        this.zzk = 3;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdelVar;
        this.zzv = zzbszVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    @SafeParcelable.Constructor
    AdOverlayInfoParcel(@SafeParcelable.Param(m74628id = 2) zzc zzcVar, @SafeParcelable.Param(m74628id = 3) IBinder iBinder, @SafeParcelable.Param(m74628id = 4) IBinder iBinder2, @SafeParcelable.Param(m74628id = 5) IBinder iBinder3, @SafeParcelable.Param(m74628id = 6) IBinder iBinder4, @SafeParcelable.Param(m74628id = 7) String str, @SafeParcelable.Param(m74628id = 8) boolean z2, @SafeParcelable.Param(m74628id = 9) String str2, @SafeParcelable.Param(m74628id = 10) IBinder iBinder5, @SafeParcelable.Param(m74628id = 11) int i3, @SafeParcelable.Param(m74628id = 12) int i4, @SafeParcelable.Param(m74628id = 13) String str3, @SafeParcelable.Param(m74628id = 14) VersionInfoParcel versionInfoParcel, @SafeParcelable.Param(m74628id = 16) String str4, @SafeParcelable.Param(m74628id = 17) com.google.android.gms.ads.internal.zzl zzlVar, @SafeParcelable.Param(m74628id = 18) IBinder iBinder6, @SafeParcelable.Param(m74628id = 19) String str5, @SafeParcelable.Param(m74628id = 24) String str6, @SafeParcelable.Param(m74628id = 25) String str7, @SafeParcelable.Param(m74628id = 26) IBinder iBinder7, @SafeParcelable.Param(m74628id = 27) IBinder iBinder8, @SafeParcelable.Param(m74628id = Service.MONITORING_FIELD_NUMBER) IBinder iBinder9, @SafeParcelable.Param(m74628id = 29) boolean z3, @SafeParcelable.Param(m74628id = 30) long j3) {
        this.zza = zzcVar;
        this.zzf = str;
        this.zzg = z2;
        this.zzh = str2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = str3;
        this.zzm = versionInfoParcel;
        this.zzn = str4;
        this.zzo = zzlVar;
        this.zzq = str5;
        this.zzr = str6;
        this.zzs = str7;
        this.zzw = z3;
        this.zzx = j3;
        if (!((Boolean) zzbe.zzc().zza(zzbcn.zzmC)).booleanValue()) {
            this.zzb = (com.google.android.gms.ads.internal.client.zza) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder));
            this.zzc = (zzr) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder2));
            this.zzd = (zzcfk) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder3));
            this.zzp = (zzbih) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder6));
            this.zze = (zzbij) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder4));
            this.zzi = (zzac) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder5));
            this.zzt = (zzcwz) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder7));
            this.zzu = (zzdel) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder8));
            this.zzv = (zzbsz) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder9));
            return;
        }
        zzp zzpVar = (zzp) zzz.remove(Long.valueOf(j3));
        if (zzpVar == null) {
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.zzb = zzpVar.zza;
        this.zzc = zzpVar.zzb;
        this.zzd = zzpVar.zzc;
        this.zzp = zzpVar.zzd;
        this.zze = zzpVar.zze;
        this.zzt = zzpVar.zzg;
        this.zzu = zzpVar.zzh;
        this.zzv = zzpVar.zzi;
        this.zzi = zzpVar.zzf;
        zzpVar.zzj.cancel(false);
    }

    public AdOverlayInfoParcel(zzc zzcVar, com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzac zzacVar, VersionInfoParcel versionInfoParcel, zzcfk zzcfkVar, zzdel zzdelVar) {
        this.zza = zzcVar;
        this.zzb = zzaVar;
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = zzacVar;
        this.zzj = -1;
        this.zzk = 4;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = zzdelVar;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzr zzrVar, zzcfk zzcfkVar, int i3, VersionInfoParcel versionInfoParcel) {
        this.zzc = zzrVar;
        this.zzd = zzcfkVar;
        this.zzj = 1;
        this.zzm = versionInfoParcel;
        this.zza = null;
        this.zzb = null;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzk = 1;
        this.zzl = null;
        this.zzn = null;
        this.zzo = null;
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = null;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzcfk zzcfkVar, VersionInfoParcel versionInfoParcel, String str, String str2, int i3, zzbsz zzbszVar) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzcfkVar;
        this.zzp = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = false;
        this.zzh = null;
        this.zzi = null;
        this.zzj = 14;
        this.zzk = 5;
        this.zzl = null;
        this.zzm = versionInfoParcel;
        this.zzn = null;
        this.zzo = null;
        this.zzq = str;
        this.zzr = str2;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = zzbszVar;
        this.zzw = false;
        this.zzx = zzy.getAndIncrement();
    }

    @Nullable
    public static AdOverlayInfoParcel zza(@NonNull Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e3) {
            if (!((Boolean) zzbe.zzc().zza(zzbcn.zzmC)).booleanValue()) {
                return null;
            }
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "AdOverlayInfoParcel.getFromIntent");
            return null;
        }
    }

    @Nullable
    private static final IBinder zzc(Object obj) {
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzmC)).booleanValue()) {
            return null;
        }
        return ObjectWrapper.wrap(obj).asBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zza, i3, false);
        SafeParcelWriter.writeIBinder(parcel, 3, zzc(this.zzb), false);
        SafeParcelWriter.writeIBinder(parcel, 4, zzc(this.zzc), false);
        SafeParcelWriter.writeIBinder(parcel, 5, zzc(this.zzd), false);
        SafeParcelWriter.writeIBinder(parcel, 6, zzc(this.zze), false);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzg);
        SafeParcelWriter.writeString(parcel, 9, this.zzh, false);
        SafeParcelWriter.writeIBinder(parcel, 10, zzc(this.zzi), false);
        SafeParcelWriter.writeInt(parcel, 11, this.zzj);
        SafeParcelWriter.writeInt(parcel, 12, this.zzk);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeParcelable(parcel, 14, this.zzm, i3, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzn, false);
        SafeParcelWriter.writeParcelable(parcel, 17, this.zzo, i3, false);
        SafeParcelWriter.writeIBinder(parcel, 18, zzc(this.zzp), false);
        SafeParcelWriter.writeString(parcel, 19, this.zzq, false);
        SafeParcelWriter.writeString(parcel, 24, this.zzr, false);
        SafeParcelWriter.writeString(parcel, 25, this.zzs, false);
        SafeParcelWriter.writeIBinder(parcel, 26, zzc(this.zzt), false);
        SafeParcelWriter.writeIBinder(parcel, 27, zzc(this.zzu), false);
        SafeParcelWriter.writeIBinder(parcel, 28, zzc(this.zzv), false);
        SafeParcelWriter.writeBoolean(parcel, 29, this.zzw);
        SafeParcelWriter.writeLong(parcel, 30, this.zzx);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzmC)).booleanValue()) {
            zzz.put(Long.valueOf(this.zzx), new zzp(this.zzb, this.zzc, this.zzd, this.zzp, this.zze, this.zzi, this.zzt, this.zzu, this.zzv, zzcaj.zzd.schedule(new zzq(this.zzx), ((Integer) zzbe.zzc().zza(zzbcn.zzmE)).intValue(), TimeUnit.SECONDS)));
        }
    }
}

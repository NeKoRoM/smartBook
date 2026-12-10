package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class zzfko implements Runnable {

    @GuardedBy
    @VisibleForTesting
    public static Boolean zzb;
    private final Context zze;
    private final VersionInfoParcel zzf;
    private int zzi;
    private final zzdqa zzj;
    private final List zzk;
    private final zzbwf zzm;

    @VisibleForTesting
    public static final Object zza = new Object();
    private static final Object zzc = new Object();
    private static final Object zzd = new Object();

    @GuardedBy
    private final zzfkt zzg = zzfkx.zzb();
    private String zzh = "";

    @GuardedBy
    private boolean zzl = false;

    public zzfko(Context context, VersionInfoParcel versionInfoParcel, zzdqa zzdqaVar, zzebv zzebvVar, zzbwf zzbwfVar) {
        this.zze = context;
        this.zzf = versionInfoParcel;
        this.zzj = zzdqaVar;
        this.zzm = zzbwfVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziv)).booleanValue()) {
            this.zzk = com.google.android.gms.ads.internal.util.zzs.zzd();
        } else {
            this.zzk = zzfzo.zzn();
        }
    }

    public static boolean zza() {
        boolean zBooleanValue;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    if (((Boolean) zzbeg.zzb.zze()).booleanValue()) {
                        zzb = Boolean.valueOf(Math.random() < ((Double) zzbeg.zza.zze()).doubleValue());
                    } else {
                        zzb = Boolean.FALSE;
                    }
                }
                zBooleanValue = zzb.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrZzaV;
        if (zza()) {
            Object obj = zzc;
            synchronized (obj) {
                try {
                    if (this.zzg.zza() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            bArrZzaV = ((zzfkx) this.zzg.zzbr()).zzaV();
                            this.zzg.zzc();
                        }
                        new zzebu(this.zze, this.zzf.afmaVersion, this.zzm, Binder.getCallingUid()).zza(new zzebs((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzip), MBridgeCommon.DEFAULT_LOAD_TIMEOUT, new HashMap(), bArrZzaV, CommonGatewayClient.HEADER_PROTOBUF, false));
                    } catch (Exception e3) {
                        if ((e3 instanceof zzdwn) && ((zzdwn) e3).zza() == 3) {
                            return;
                        }
                        com.google.android.gms.ads.internal.zzv.zzp().zzv(e3, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void zzb(@Nullable final zzfke zzfkeVar) {
        zzcaj.zza.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfkn
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc(zzfkeVar);
            }
        });
    }

    final /* synthetic */ void zzc(zzfke zzfkeVar) {
        synchronized (zzd) {
            try {
                if (!this.zzl) {
                    this.zzl = true;
                    if (zza()) {
                        try {
                            com.google.android.gms.ads.internal.zzv.zzq();
                            this.zzh = com.google.android.gms.ads.internal.util.zzs.zzp(this.zze);
                        } catch (RemoteException | RuntimeException e3) {
                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        this.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze);
                        int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziq)).intValue();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlB)).booleanValue()) {
                            long j3 = iIntValue;
                            zzcaj.zzd.scheduleWithFixedDelay(this, j3, j3, TimeUnit.MILLISECONDS);
                        } else {
                            long j4 = iIntValue;
                            zzcaj.zzd.scheduleAtFixedRate(this, j4, j4, TimeUnit.MILLISECONDS);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zza() && zzfkeVar != null) {
            synchronized (zzc) {
                try {
                    if (this.zzg.zza() >= ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzir)).intValue()) {
                        return;
                    }
                    zzfkp zzfkpVarZza = zzfks.zza();
                    zzfkpVarZza.zzu(zzfkeVar.zzm());
                    zzfkpVarZza.zzq(zzfkeVar.zzl());
                    zzfkpVarZza.zzg(zzfkeVar.zzb());
                    zzfkpVarZza.zzw(3);
                    zzfkpVarZza.zzn(this.zzf.afmaVersion);
                    zzfkpVarZza.zzb(this.zzh);
                    zzfkpVarZza.zzk(Build.VERSION.RELEASE);
                    zzfkpVarZza.zzr(Build.VERSION.SDK_INT);
                    zzfkpVarZza.zzv(zzfkeVar.zzo());
                    zzfkpVarZza.zzj(zzfkeVar.zza());
                    zzfkpVarZza.zze(this.zzi);
                    zzfkpVarZza.zzt(zzfkeVar.zzn());
                    zzfkpVarZza.zzc(zzfkeVar.zze());
                    zzfkpVarZza.zzf(zzfkeVar.zzg());
                    zzfkpVarZza.zzh(zzfkeVar.zzh());
                    zzfkpVarZza.zzi(this.zzj.zzb(zzfkeVar.zzh()));
                    zzfkpVarZza.zzl(zzfkeVar.zzi());
                    zzfkpVarZza.zzm(zzfkeVar.zzd());
                    zzfkpVarZza.zzd(zzfkeVar.zzf());
                    zzfkpVarZza.zzs(zzfkeVar.zzk());
                    zzfkpVarZza.zzo(zzfkeVar.zzj());
                    zzfkpVarZza.zzp(zzfkeVar.zzc());
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zziv)).booleanValue()) {
                        zzfkpVarZza.zza(this.zzk);
                    }
                    zzfkt zzfktVar = this.zzg;
                    zzfku zzfkuVarZza = zzfkv.zza();
                    zzfkuVarZza.zza(zzfkpVarZza);
                    zzfktVar.zzb(zzfkuVarZza);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzcue implements zzczj, zzdex {
    private zzbvr zza;
    private final Context zzc;
    private final zzfko zzd;
    private final VersionInfoParcel zze;
    private final Executor zzf;
    private boolean zzg = false;
    private boolean zzh = false;
    private final AtomicBoolean zzb = new AtomicBoolean();

    zzcue(Context context, zzfko zzfkoVar, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.zzc = context;
        this.zzd = zzfkoVar;
        this.zze = versionInfoParcel;
        this.zzf = executor;
    }

    final /* synthetic */ void zzc() {
        zzbbx.zze(this.zzc);
        this.zzh = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    public final void zzd() {
        zzbvr zzbvrVar;
        int i3;
        zzboi zzboiVarZza;
        if (!this.zzb.getAndSet(true)) {
            if (((Boolean) zzben.zzk.zze()).booleanValue()) {
                i3 = 2;
            } else {
                i3 = 3;
                if (!((Boolean) zzben.zzl.zze()).booleanValue()) {
                    if (((Boolean) zzben.zzj.zze()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc()).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i3 = 2;
                            } else if (!TextUtils.equals(strOptString, NotificationCompat.CATEGORY_SERVICE)) {
                                i3 = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i3 = 1;
                    }
                }
            }
            int i4 = i3 - 1;
            if (i4 == 1) {
                zzboiVarZza = com.google.android.gms.ads.internal.zzv.zzg().zza(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
            } else if (i4 == 2) {
                zzboiVarZza = com.google.android.gms.ads.internal.zzv.zzg().zzb(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
            }
            zzboc zzbocVar = zzbof.zza;
            this.zza = new zzbvt(this.zzc, zzboiVarZza.zza("google.afma.sdkConstants.getSdkConstants", zzbocVar, zzbocVar), this.zze);
            this.zzg = true;
        }
        if (this.zzg && (zzbvrVar = this.zza) != null) {
            ListenableFuture listenableFutureZza = zzbvrVar.zza();
            if (!this.zzh && ((Boolean) zzbef.zzi.zze()).booleanValue()) {
                listenableFutureZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcud
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzc();
                    }
                }, this.zzf);
            }
            zzcam.zza(listenableFutureZza, "persistFlagsClient");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzczj
    public final void zzdn(zzbvx zzbvxVar) {
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzczj
    public final void zzdo(zzfff zzfffVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbd zzbdVar) {
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzdex
    public final void zzf(@Nullable String str) {
        zzd();
    }
}

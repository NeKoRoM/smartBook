package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcrd implements zzcya, zzcxg {
    private final Context zza;

    @Nullable
    private final zzcfk zzb;
    private final zzfet zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private zzeew zze;
    private boolean zzf;
    private final zzeeu zzg;

    public zzcrd(Context context, @Nullable zzcfk zzcfkVar, zzfet zzfetVar, VersionInfoParcel versionInfoParcel, zzeeu zzeeuVar) {
        this.zza = context;
        this.zzb = zzcfkVar;
        this.zzc = zzfetVar;
        this.zzd = versionInfoParcel;
        this.zzg = zzeeuVar;
    }

    private final synchronized void zza() {
        zzeet zzeetVar;
        zzees zzeesVar;
        try {
            if (this.zzc.zzT && this.zzb != null) {
                if (com.google.android.gms.ads.internal.zzv.zzB().zzl(this.zza)) {
                    VersionInfoParcel versionInfoParcel = this.zzd;
                    String str = versionInfoParcel.buddyApkVersion + "." + versionInfoParcel.clientJarVersion;
                    zzffr zzffrVar = this.zzc.zzV;
                    String strZza = zzffrVar.zza();
                    if (zzffrVar.zzc() == 1) {
                        zzeesVar = zzees.VIDEO;
                        zzeetVar = zzeet.DEFINED_BY_JAVASCRIPT;
                    } else {
                        zzfet zzfetVar = this.zzc;
                        zzees zzeesVar2 = zzees.HTML_DISPLAY;
                        zzeetVar = zzfetVar.zze == 1 ? zzeet.ONE_PIXEL : zzeet.BEGIN_TO_RENDER;
                        zzeesVar = zzeesVar2;
                    }
                    this.zze = com.google.android.gms.ads.internal.zzv.zzB().zza(str, this.zzb.zzG(), "", "javascript", strZza, zzeetVar, zzeesVar, this.zzc.zzal);
                    View viewZzF = this.zzb.zzF();
                    zzeew zzeewVar = this.zze;
                    if (zzeewVar != null) {
                        zzfmw zzfmwVarZza = zzeewVar.zza();
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfd)).booleanValue()) {
                            com.google.android.gms.ads.internal.zzv.zzB().zzj(zzfmwVarZza, this.zzb.zzG());
                            Iterator it = this.zzb.zzV().iterator();
                            while (it.hasNext()) {
                                com.google.android.gms.ads.internal.zzv.zzB().zzg(zzfmwVarZza, (View) it.next());
                            }
                        } else {
                            com.google.android.gms.ads.internal.zzv.zzB().zzj(zzfmwVarZza, viewZzF);
                        }
                        this.zzb.zzat(this.zze);
                        com.google.android.gms.ads.internal.zzv.zzB().zzk(zzfmwVarZza);
                        this.zzf = true;
                        this.zzb.zzd("onSdkLoaded", new ArrayMap());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean zzb() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfe)).booleanValue() && this.zzg.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcxg
    public final synchronized void zzr() {
        zzcfk zzcfkVar;
        if (zzb()) {
            this.zzg.zzb();
            return;
        }
        if (!this.zzf) {
            zza();
        }
        if (!this.zzc.zzT || this.zze == null || (zzcfkVar = this.zzb) == null) {
            return;
        }
        zzcfkVar.zzd("onSdkImpression", new ArrayMap());
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final synchronized void zzs() {
        if (zzb()) {
            this.zzg.zzc();
        } else {
            if (this.zzf) {
                return;
            }
            zza();
        }
    }
}

package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzbu;
import com.google.android.gms.ads.internal.client.zzby;
import com.google.android.gms.ads.internal.client.zzci;
import com.google.android.gms.ads.internal.client.zzco;
import com.google.android.gms.ads.internal.client.zzcz;
import com.google.android.gms.ads.internal.client.zzdu;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzab;
import com.google.android.gms.ads.internal.overlay.zzaf;
import com.google.android.gms.ads.internal.overlay.zzah;
import com.google.android.gms.ads.internal.overlay.zzai;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbgc;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbkq;
import com.google.android.gms.internal.ads.zzbkt;
import com.google.android.gms.internal.ads.zzbpg;
import com.google.android.gms.internal.ads.zzbsz;
import com.google.android.gms.internal.ads.zzbtg;
import com.google.android.gms.internal.ads.zzbwm;
import com.google.android.gms.internal.ads.zzbxc;
import com.google.android.gms.internal.ads.zzbzh;
import com.google.android.gms.internal.ads.zzchk;
import com.google.android.gms.internal.ads.zzdjs;
import com.google.android.gms.internal.ads.zzdju;
import com.google.android.gms.internal.ads.zzdtv;
import com.google.android.gms.internal.ads.zzelv;
import com.google.android.gms.internal.ads.zzezt;
import com.google.android.gms.internal.ads.zzfbh;
import com.google.android.gms.internal.ads.zzfcy;
import com.google.android.gms.internal.ads.zzfem;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ClientApi extends zzco {
    @KeepForSdk
    public ClientApi() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbu zzb(IObjectWrapper iObjectWrapper, String str, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        return new zzelv(zzchk.zzb(context, zzbpgVar, i3), context, str);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzby zzc(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzs zzsVar, String str, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzezt zzeztVarZzt = zzchk.zzb(context, zzbpgVar, i3).zzt();
        zzeztVarZzt.zza(str);
        zzeztVarZzt.zzb(context);
        return zzeztVarZzt.zzc().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzby zzd(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzs zzsVar, String str, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfbh zzfbhVarZzu = zzchk.zzb(context, zzbpgVar, i3).zzu();
        zzfbhVarZzu.zzc(context);
        zzfbhVarZzu.zza(zzsVar);
        zzfbhVarZzu.zzb(str);
        return zzfbhVarZzu.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzby zze(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzs zzsVar, String str, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfcy zzfcyVarZzv = zzchk.zzb(context, zzbpgVar, i3).zzv();
        zzfcyVarZzv.zzc(context);
        zzfcyVarZzv.zza(zzsVar);
        zzfcyVarZzv.zzb(str);
        return zzfcyVarZzv.zzd().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzby zzf(IObjectWrapper iObjectWrapper, com.google.android.gms.ads.internal.client.zzs zzsVar, String str, int i3) {
        return new zzu((Context) ObjectWrapper.unwrap(iObjectWrapper), zzsVar, str, new VersionInfoParcel(243799000, i3, true, false));
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzci zzg(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3) {
        return zzchk.zzb((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpgVar, i3).zzA();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzcz zzh(IObjectWrapper iObjectWrapper, int i3) {
        return zzchk.zzb((Context) ObjectWrapper.unwrap(iObjectWrapper), null, i3).zzc();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzdu zzi(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3) {
        return zzchk.zzb((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpgVar, i3).zzm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbgc zzj(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) {
        return new zzdju((FrameLayout) ObjectWrapper.unwrap(iObjectWrapper), (FrameLayout) ObjectWrapper.unwrap(iObjectWrapper2), 243799000);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbgi zzk(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        return new zzdjs((View) ObjectWrapper.unwrap(iObjectWrapper), (HashMap) ObjectWrapper.unwrap(iObjectWrapper2), (HashMap) ObjectWrapper.unwrap(iObjectWrapper3));
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbkt zzl(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3, zzbkq zzbkqVar) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzdtv zzdtvVarZzk = zzchk.zzb(context, zzbpgVar, i3).zzk();
        zzdtvVarZzk.zzb(context);
        zzdtvVarZzk.zza(zzbkqVar);
        return zzdtvVarZzk.zzc().zzd();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbsz zzm(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3) {
        return zzchk.zzb((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpgVar, i3).zzn();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbtg zzn(IObjectWrapper iObjectWrapper) {
        Activity activity = (Activity) ObjectWrapper.unwrap(iObjectWrapper);
        AdOverlayInfoParcel adOverlayInfoParcelZza = AdOverlayInfoParcel.zza(activity.getIntent());
        if (adOverlayInfoParcelZza == null) {
            return new zzw(activity);
        }
        int i3 = adOverlayInfoParcelZza.zzk;
        if (i3 == 1) {
            return new com.google.android.gms.ads.internal.overlay.zzv(activity);
        }
        if (i3 == 2) {
            return new zzah(activity);
        }
        if (i3 == 3) {
            return new zzai(activity);
        }
        if (i3 != 4) {
            return i3 != 5 ? new zzw(activity) : new zzaf(activity);
        }
        return new zzab(activity, adOverlayInfoParcelZza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbwm zzo(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfem zzfemVarZzw = zzchk.zzb(context, zzbpgVar, i3).zzw();
        zzfemVarZzw.zzb(context);
        return zzfemVarZzw.zzc().zzb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbxc zzp(IObjectWrapper iObjectWrapper, String str, zzbpg zzbpgVar, int i3) {
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzfem zzfemVarZzw = zzchk.zzb(context, zzbpgVar, i3).zzw();
        zzfemVarZzw.zzb(context);
        zzfemVarZzw.zza(str);
        return zzfemVarZzw.zzc().zza();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcp
    public final zzbzh zzq(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3) {
        return zzchk.zzb((Context) ObjectWrapper.unwrap(iObjectWrapper), zzbpgVar, i3).zzq();
    }
}

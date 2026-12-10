package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzbiz implements zzbjr {
    zzbiz() {
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfk zzcfkVar = (zzcfk) obj;
        if (TextUtils.isEmpty((CharSequence) map.get("appId"))) {
            com.google.android.gms.ads.internal.util.zze.zza("Missing App Id, cannot show LMD Overlay without it");
            return;
        }
        zzfve zzfveVarZzl = zzfvf.zzl();
        zzfveVarZzl.zzb((String) map.get("appId"));
        zzfveVarZzl.zzh(zzcfkVar.getWidth());
        zzfveVarZzl.zzg(zzcfkVar.zzF().getWindowToken());
        if (map.containsKey("gravityX") && map.containsKey("gravityY")) {
            zzfveVarZzl.zzd(Integer.parseInt((String) map.get("gravityX")) | Integer.parseInt((String) map.get("gravityY")));
        } else {
            zzfveVarZzl.zzd(81);
        }
        if (map.containsKey("verticalMargin")) {
            zzfveVarZzl.zze(Float.parseFloat((String) map.get("verticalMargin")));
        } else {
            zzfveVarZzl.zze(0.02f);
        }
        if (map.containsKey("enifd")) {
            zzfveVarZzl.zza((String) map.get("enifd"));
        }
        try {
            com.google.android.gms.ads.internal.zzv.zzk().zzj(zzcfkVar, zzfveVarZzl.zzi());
        } catch (NullPointerException e3) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "DefaultGmsgHandlers.ShowLMDOverlay");
            com.google.android.gms.ads.internal.util.zze.zza("Missing parameters for LMD Overlay show request");
        }
    }
}

package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.json.C14170v8;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzdhq implements zzbjr {
    private final WeakReference zza;

    /* synthetic */ zzdhq(zzdhu zzdhuVar, zzdht zzdhtVar) {
        this.zza = new WeakReference(zzdhuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final void zza(Object obj, Map map) {
        zzdhu zzdhuVar = (zzdhu) this.zza.get();
        if (zzdhuVar != null && "_ac".equals((String) map.get(C14170v8.h.f104181j0))) {
            zzdhuVar.zzh.onAdClicked();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzkt)).booleanValue()) {
                zzdhuVar.zzi.zzdG();
                if (TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                    return;
                }
                zzdhuVar.zzi.zzdf();
            }
        }
    }
}

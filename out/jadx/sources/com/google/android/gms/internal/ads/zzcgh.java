package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzcgh implements zzbjr {
    final /* synthetic */ zzcgj zza;

    zzcgh(zzcgj zzcgjVar) {
        this.zza = zzcgjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i3 = Integer.parseInt(str);
                synchronized (this.zza) {
                    try {
                        zzcgj zzcgjVar = this.zza;
                        if (zzcgjVar.zzI != i3) {
                            zzcgjVar.zzI = i3;
                            this.zza.requestLayout();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzk("Exception occurred while getting webview content height", e3);
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzdjx implements zzbfm {
    final /* synthetic */ zzdku zza;
    final /* synthetic */ ViewGroup zzb;

    zzdjx(zzdku zzdkuVar, ViewGroup viewGroup) {
        this.zza = zzdkuVar;
        this.zzb = viewGroup;
    }

    @Override // com.google.android.gms.internal.ads.zzbfm
    public final JSONObject zza() {
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzbfm
    public final JSONObject zzb() {
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzbfm
    public final void zzc() {
        zzfzo zzfzoVar = zzdju.zza;
        Map mapZzm = this.zza.zzm();
        if (mapZzm == null) {
            return;
        }
        int size = zzfzoVar.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = mapZzm.get((String) zzfzoVar.get(i3));
            i3++;
            if (obj != null) {
                this.zza.onClick(this.zzb);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfm
    public final void zzd(MotionEvent motionEvent) {
        this.zza.onTouch(null, motionEvent);
    }
}

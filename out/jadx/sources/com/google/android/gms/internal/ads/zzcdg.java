package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcdg implements zzbjr {
    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzccf zzccfVar = (zzccf) obj;
        zzcgm zzcgmVarZzq = zzccfVar.zzq();
        if (zzcgmVarZzq == null) {
            try {
                zzcgm zzcgmVar = new zzcgm(zzccfVar, Float.parseFloat((String) map.get(IronSourceConstants.EVENTS_DURATION)), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                zzccfVar.zzC(zzcgmVar);
                zzcgmVarZzq = zzcgmVar;
            } catch (NullPointerException e3) {
                e = e3;
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to parse videoMeta message.", e);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e4) {
                e = e4;
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to parse videoMeta message.", e);
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float f3 = Float.parseFloat((String) map.get(IronSourceConstants.EVENTS_DURATION));
        boolean zEquals = "1".equals(map.get("muted"));
        float f4 = Float.parseFloat((String) map.get("currentTime"));
        int i3 = Integer.parseInt((String) map.get("playbackState"));
        int i4 = 0;
        if (i3 >= 0 && i3 <= 3) {
            i4 = i3;
        }
        String str = (String) map.get("aspectRatio");
        float f5 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3)) {
            com.google.android.gms.ads.internal.util.client.zzm.zze("Video Meta GMSG: currentTime : " + f4 + " , duration : " + f3 + " , isMuted : " + zEquals + " , playbackState : " + i4 + " , aspectRatio : " + str);
        }
        zzcgmVarZzq.zzc(f4, f3, i4, zEquals, f5);
    }
}

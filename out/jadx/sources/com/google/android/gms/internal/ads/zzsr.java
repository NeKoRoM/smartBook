package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.mediacodec.AbstractC2865j;
import androidx.media3.exoplayer.mediacodec.AbstractC2866k;
import androidx.media3.exoplayer.mediacodec.AbstractC2867l;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
final class zzsr {
    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[EDGE_INSN: B:13:0x0027->B:32:0x0091 BREAK  A[LOOP:0: B:17:0x0042->B:31:0x008e]] */
    @DoNotInline
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        List supportedPerformancePoints;
        List supportedPerformancePoints2 = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints2 == null || supportedPerformancePoints2.isEmpty()) {
            return 0;
        }
        int iZzb = zzb(supportedPerformancePoints2, AbstractC2865j.m35625a(i3, i4, (int) d3));
        boolean z2 = true;
        if (iZzb == 1 && zzss.zza == null) {
            if (zzen.zza >= 35) {
                z2 = false;
                break;
            }
            try {
                zzab zzabVar = new zzab();
                zzabVar.zzZ("video/avc");
                zzad zzadVarZzaf = zzabVar.zzaf();
                if (zzadVarZzaf.zzo != null) {
                    List listZze = zztl.zze(zzta.zza, zzadVarZzaf, false, false);
                    for (int i5 = 0; i5 < listZze.size(); i5++) {
                        if (((zzsq) listZze.get(i5)).zzd != null && ((zzsq) listZze.get(i5)).zzd.getVideoCapabilities() != null && (supportedPerformancePoints = ((zzsq) listZze.get(i5)).zzd.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            AbstractC2866k.m35626a();
                            if (zzb(supportedPerformancePoints, AbstractC2865j.m35625a(1280, 720, 60)) == 1) {
                                break;
                            }
                            z2 = false;
                            break;
                        }
                    }
                }
            } catch (zztf unused) {
            }
            zzss.zza = Boolean.valueOf(z2);
            if (zzss.zza.booleanValue()) {
                return 0;
            }
        }
        return iZzb;
    }

    private static int zzb(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (AbstractC2867l.m35627a(list.get(i3)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}

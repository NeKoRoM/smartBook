package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;

/* JADX INFO: loaded from: classes12.dex */
final class zzss {
    private static Boolean zza;

    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        if (zzen.zza < 29) {
            return 0;
        }
        Boolean bool = zza;
        if (bool == null || !bool.booleanValue()) {
            return zzsr.zza(videoCapabilities, i3, i4, d3);
        }
        return 0;
    }
}

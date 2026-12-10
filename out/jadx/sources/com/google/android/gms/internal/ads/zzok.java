package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi
final class zzok {
    @DoNotInline
    public static boolean zza(AudioManager audioManager, @Nullable zzow zzowVar) {
        AudioDeviceInfo[] devices;
        if (zzowVar == null) {
            audioManager.getClass();
            devices = audioManager.getDevices(2);
        } else {
            devices = new AudioDeviceInfo[]{zzowVar.zza};
        }
        zzfzt<Integer> zzfztVarZzb = zzb();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (zzfztVarZzb.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return true;
            }
        }
        return false;
    }

    @DoNotInline
    private static zzfzt<Integer> zzb() {
        zzfzs zzfzsVar = new zzfzs();
        zzfzsVar.zzg(8, 7);
        int i3 = zzen.zza;
        if (i3 >= 31) {
            zzfzsVar.zzg(26, 27);
        }
        if (i3 >= 33) {
            zzfzsVar.zzf((Object) 30);
        }
        return zzfzsVar.zzi();
    }
}

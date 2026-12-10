package com.google.android.gms.internal.ads;

import android.media.AudioManager;
import android.media.AudioProfile;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.AbstractC2747r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi
final class zzom {
    @DoNotInline
    public static zzop zza(AudioManager audioManager, zzg zzgVar) {
        List directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(zzgVar.zza().zza);
        HashMap map = new HashMap();
        map.put(2, new HashSet(zzgcr.zzg(12)));
        for (int i3 = 0; i3 < directProfilesForAttributes.size(); i3++) {
            AudioProfile audioProfileM74683a = AbstractC10349y.m74683a(directProfilesForAttributes.get(i3));
            if (audioProfileM74683a.getEncapsulationType() != 1) {
                int format = audioProfileM74683a.getFormat();
                if (zzen.zzJ(format) || zzop.zzb.containsKey(Integer.valueOf(format))) {
                    Integer numValueOf = Integer.valueOf(format);
                    if (map.containsKey(numValueOf)) {
                        Set set = (Set) map.get(numValueOf);
                        set.getClass();
                        set.addAll(zzgcr.zzg(audioProfileM74683a.getChannelMasks()));
                    } else {
                        map.put(numValueOf, new HashSet(zzgcr.zzg(audioProfileM74683a.getChannelMasks())));
                    }
                }
            }
        }
        zzfzl zzfzlVar = new zzfzl();
        for (Map.Entry entry : map.entrySet()) {
            zzfzlVar.zzf(new zzon(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new zzop(zzfzlVar.zzi());
    }

    @Nullable
    @DoNotInline
    public static zzow zzb(AudioManager audioManager, zzg zzgVar) {
        try {
            if (audioManager == null) {
                throw null;
            }
            List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(zzgVar.zza().zza);
            if (!audioDevicesForAttributes.isEmpty()) {
                return new zzow(AbstractC2747r.m34859a(audioDevicesForAttributes.get(0)));
            }
            return null;
        } catch (RuntimeException unused) {
        }
    }
}

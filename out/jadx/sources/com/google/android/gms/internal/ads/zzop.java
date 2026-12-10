package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class zzop {

    @VisibleForTesting
    static final zzfzr zzb;
    private final SparseArray zzd;
    private final int zze;
    public static final zzop zza = new zzop(zzfzo.zzo(zzon.zza));

    @SuppressLint({"InlinedApi"})
    private static final zzfzo zzc = zzfzo.zzq(2, 5, 6);

    static {
        zzfzq zzfzqVar = new zzfzq();
        zzfzqVar.zza(5, 6);
        zzfzqVar.zza(17, 6);
        zzfzqVar.zza(7, 6);
        zzfzqVar.zza(30, 10);
        zzfzqVar.zza(18, 6);
        zzfzqVar.zza(6, 8);
        zzfzqVar.zza(8, 8);
        zzfzqVar.zza(14, 8);
        zzb = zzfzqVar.zzc();
    }

    private zzop(List list) {
        this.zzd = new SparseArray();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzon zzonVar = (zzon) list.get(i3);
            this.zzd.put(zzonVar.zzb, zzonVar);
        }
        int iMax = 0;
        for (int i4 = 0; i4 < this.zzd.size(); i4++) {
            iMax = Math.max(iMax, ((zzon) this.zzd.valueAt(i4)).zzc);
        }
        this.zze = iMax;
    }

    @Nullable
    static Uri zza() {
        if (zzf()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    @SuppressLint({"UnprotectedReceiver"})
    static zzop zzc(Context context, zzg zzgVar, @Nullable zzow zzowVar) {
        return zzd(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzgVar, zzowVar);
    }

    @SuppressLint({"InlinedApi"})
    static zzop zzd(Context context, @Nullable Intent intent, zzg zzgVar, @Nullable zzow zzowVar) {
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        if (zzowVar == null) {
            zzowVar = zzen.zza >= 33 ? zzom.zzb(audioManager, zzgVar) : null;
        }
        int i3 = zzen.zza;
        if (i3 >= 33 && (zzen.zzM(context) || zzen.zzI(context))) {
            return zzom.zza(audioManager, zzgVar);
        }
        if (i3 >= 23 && zzok.zza(audioManager, zzowVar)) {
            return zza;
        }
        zzfzs zzfzsVar = new zzfzs();
        zzfzsVar.zzf((Object) 2);
        if (i3 >= 29 && (zzen.zzM(context) || zzen.zzI(context))) {
            zzfzsVar.zzh(zzol.zzb(zzgVar));
            return new zzop(zze(zzgcr.zzh(zzfzsVar.zzi()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z2 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if ((z2 || zzf()) && Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zzfzsVar.zzh(zzc);
        }
        if (intent == null || z2 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new zzop(zze(zzgcr.zzh(zzfzsVar.zzi()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zzfzsVar.zzh(zzgcr.zzg(intArrayExtra));
        }
        return new zzop(zze(zzgcr.zzh(zzfzsVar.zzi()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    private static zzfzo zze(@Nullable int[] iArr, int i3) {
        zzfzl zzfzlVar = new zzfzl();
        for (int i4 : iArr) {
            zzfzlVar.zzf(new zzon(i4, i3));
        }
        return zzfzlVar.zzi();
    }

    private static boolean zzf() {
        String str = zzen.zzc;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[RETURN] */
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzop)) {
            return false;
        }
        zzop zzopVar = (zzop) obj;
        SparseArray sparseArray = this.zzd;
        SparseArray sparseArray2 = zzopVar.zzd;
        if (zzen.zza < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i3 = 0; i3 < size; i3++) {
                    if (Objects.equals(sparseArray.valueAt(i3), sparseArray2.get(sparseArray.keyAt(i3)))) {
                    }
                }
                if (this.zze == zzopVar.zze) {
                    return true;
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.zze == zzopVar.zze) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        int i3 = zzen.zza;
        SparseArray sparseArray = this.zzd;
        if (i3 >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iKeyAt = 17;
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i4)) * 31) + Objects.hashCode(sparseArray.valueAt(i4));
            }
            iContentHashCode = iKeyAt;
        }
        return this.zze + (iContentHashCode * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.zze + ", audioProfiles=" + this.zzd.toString() + C14170v8.i.f104248e;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[PHI: r0
      0x003c: PHI (r0v3 int) = (r0v2 int), (r0v7 int) binds: [B:11:0x002d, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    @Nullable
    public final Pair zzb(zzad zzadVar, zzg zzgVar) {
        String str = zzadVar.zzo;
        str.getClass();
        int iZza = zzbg.zza(str, zzadVar.zzk);
        if (!zzb.containsKey(Integer.valueOf(iZza))) {
            return null;
        }
        int i3 = 8;
        if (iZza != 18) {
            if (iZza != 8) {
                if (iZza == 30 && !zzen.zzG(this.zzd, 30)) {
                    iZza = 7;
                }
            } else if (zzen.zzG(this.zzd, 8)) {
                iZza = 8;
                if (iZza == 30) {
                    iZza = 7;
                }
            } else {
                iZza = 7;
            }
        } else if (zzen.zzG(this.zzd, 18)) {
            iZza = 18;
            if (iZza != 8) {
                if (iZza == 30) {
                    iZza = 7;
                }
            } else if (zzen.zzG(this.zzd, 8)) {
                iZza = 8;
                if (iZza == 30) {
                    iZza = 7;
                }
            } else {
                iZza = 7;
            }
        } else {
            iZza = 6;
        }
        if (!zzen.zzG(this.zzd, iZza)) {
            return null;
        }
        zzon zzonVar = (zzon) this.zzd.get(iZza);
        zzonVar.getClass();
        int iZza2 = zzadVar.zzC;
        if (iZza2 == -1 || iZza == 18) {
            int i4 = zzadVar.zzD;
            if (i4 == -1) {
                i4 = 48000;
            }
            iZza2 = zzonVar.zza(i4, zzgVar);
        } else if (!zzadVar.zzo.equals("audio/vnd.dts.uhd;profile=p2") || zzen.zza >= 33) {
            if (!zzonVar.zzb(iZza2)) {
                return null;
            }
        } else if (iZza2 > 10) {
            return null;
        }
        int i5 = zzen.zza;
        if (i5 > 28) {
            i3 = iZza2;
        } else if (iZza2 != 7) {
            if (iZza2 == 3 || iZza2 == 4 || iZza2 == 5) {
                i3 = 6;
            } else {
                i3 = iZza2;
            }
        }
        if (i5 <= 26 && "fugu".equals(zzen.zzb) && i3 == 1) {
            i3 = 2;
        }
        int iZzi = zzen.zzi(i3);
        if (iZzi != 0) {
            return Pair.create(Integer.valueOf(iZza), Integer.valueOf(iZzi));
        }
        return null;
    }
}

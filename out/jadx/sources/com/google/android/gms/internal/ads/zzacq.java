package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes4.dex */
public final class zzacq {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] zzc = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, -1, -1};
    private static final int[] zzd = {64, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, C13781a.f101803n, IronSourceConstants.IS_AD_UNIT_CAPPED, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final int[] zze = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 24000, 48000, 96000, 192000, 384000};
    private static final int[] zzf = {5, 8, 10, 12};
    private static final int[] zzg = {6, 9, 12, 15};
    private static final int[] zzh = {2, 4, 6, 8};
    private static final int[] zzi = {9, 11, 13, 16};
    private static final int[] zzj = {5, 8, 10, 12};

    public static int zza(byte[] bArr) {
        zzec zzecVarZzg = zzg(bArr);
        zzecVarZzg.zzn(42);
        return zzecVarZzg.zzd(true != zzecVarZzg.zzp() ? 8 : 12) + 1;
    }

    public static int zzb(byte[] bArr) {
        zzec zzecVarZzg = zzg(bArr);
        zzecVarZzg.zzn(32);
        return zzf(zzecVarZzg, zzj, true) + 1;
    }

    public static zzad zzc(byte[] bArr, @Nullable String str, @Nullable String str2, int i3, @Nullable zzw zzwVar) {
        zzec zzecVarZzg = zzg(bArr);
        zzecVarZzg.zzn(60);
        int i4 = zzb[zzecVarZzg.zzd(6)];
        int i5 = zzc[zzecVarZzg.zzd(4)];
        int iZzd = zzecVarZzg.zzd(5);
        int i6 = iZzd >= 29 ? -1 : (zzd[iZzd] * 1000) / 2;
        zzecVarZzg.zzn(10);
        int i7 = i4 + (zzecVarZzg.zzd(2) > 0 ? 1 : 0);
        zzab zzabVar = new zzab();
        zzabVar.zzL(str);
        zzabVar.zzZ(MimeTypes.AUDIO_DTS);
        zzabVar.zzy(i6);
        zzabVar.zzz(i7);
        zzabVar.zzaa(i5);
        zzabVar.zzF(null);
        zzabVar.zzP(str2);
        zzabVar.zzX(i3);
        return zzabVar.zzaf();
    }

    public static zzaco zzd(byte[] bArr) throws zzbh {
        int iZzd;
        int iZzd2;
        int i3;
        long jZzu;
        int i4;
        zzec zzecVarZzg = zzg(bArr);
        zzecVarZzg.zzn(40);
        int iZzd3 = zzecVarZzg.zzd(2);
        boolean zZzp = zzecVarZzg.zzp();
        int i5 = true != zZzp ? 16 : 20;
        zzecVarZzg.zzn(true != zZzp ? 8 : 12);
        int iZzd4 = zzecVarZzg.zzd(i5) + 1;
        boolean zZzp2 = zzecVarZzg.zzp();
        int i6 = 0;
        if (zZzp2) {
            iZzd = zzecVarZzg.zzd(2);
            int iZzd5 = zzecVarZzg.zzd(3) + 1;
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzn(36);
            }
            int iZzd6 = zzecVarZzg.zzd(3) + 1;
            int iZzd7 = zzecVarZzg.zzd(3) + 1;
            if (iZzd6 != 1 || iZzd7 != 1) {
                throw zzbh.zzc("Multiple audio presentations or assets not supported");
            }
            int i7 = iZzd3 + 1;
            int iZzd8 = zzecVarZzg.zzd(i7);
            for (int i8 = 0; i8 < i7; i8++) {
                if (((iZzd8 >> i8) & 1) == 1) {
                    zzecVarZzg.zzn(8);
                }
            }
            int i9 = iZzd5 * 512;
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzn(2);
                int iZzd9 = (zzecVarZzg.zzd(2) + 1) << 2;
                int iZzd10 = zzecVarZzg.zzd(2) + 1;
                while (i6 < iZzd10) {
                    zzecVarZzg.zzn(iZzd9);
                    i6++;
                }
            }
            i6 = i9;
        } else {
            iZzd = -1;
        }
        zzecVarZzg.zzn(i5);
        zzecVarZzg.zzn(12);
        if (zZzp2) {
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzn(4);
            }
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzn(24);
            }
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzo(zzecVarZzg.zzd(10) + 1);
            }
            zzecVarZzg.zzn(5);
            int i10 = zze[zzecVarZzg.zzd(4)];
            iZzd2 = zzecVarZzg.zzd(8) + 1;
            i3 = i10;
        } else {
            iZzd2 = -1;
            i3 = -2147483647;
        }
        if (zZzp2) {
            if (iZzd == 0) {
                i4 = 32000;
            } else if (iZzd == 1) {
                i4 = 44100;
            } else {
                if (iZzd != 2) {
                    throw zzbh.zza("Unsupported reference clock code in DTS HD header: " + iZzd, null);
                }
                i4 = 48000;
            }
            jZzu = zzen.zzu(i6, 1000000L, i4, RoundingMode.FLOOR);
        } else {
            jZzu = C16907C.TIME_UNSET;
        }
        return new zzaco(MimeTypes.AUDIO_DTS_EXPRESS, iZzd2, i3, iZzd4, jZzu, 0, null);
    }

    public static zzaco zze(byte[] bArr, AtomicInteger atomicInteger) throws zzbh {
        long jZzu;
        int iZzd;
        int i3;
        int i4;
        zzec zzecVarZzg = zzg(bArr);
        int iZzd2 = zzecVarZzg.zzd(32);
        int iZzf = zzf(zzecVarZzg, zzf, true);
        int i5 = iZzf + 1;
        char c3 = iZzd2 == 1078008818 ? (char) 1 : (char) 0;
        if (c3 == 0) {
            jZzu = -9223372036854775807L;
            iZzd = -2147483647;
        } else {
            if (!zzecVarZzg.zzp()) {
                throw zzbh.zzc("Only supports full channel mask-based audio presentation");
            }
            int i6 = iZzf - 1;
            if (((bArr[iZzf] & 255) | ((char) (bArr[i6] << 8))) != zzen.zze(bArr, 0, i6, Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                throw zzbh.zza("CRC check failed", null);
            }
            int iZzd3 = zzecVarZzg.zzd(2);
            if (iZzd3 == 0) {
                i3 = 512;
            } else if (iZzd3 == 1) {
                i3 = 480;
            } else {
                if (iZzd3 != 2) {
                    throw zzbh.zza("Unsupported base duration index in DTS UHD header: " + iZzd3, null);
                }
                i3 = 384;
            }
            int iZzd4 = zzecVarZzg.zzd(3) + 1;
            int iZzd5 = zzecVarZzg.zzd(2);
            if (iZzd5 == 0) {
                i4 = 32000;
            } else if (iZzd5 == 1) {
                i4 = 44100;
            } else {
                if (iZzd5 != 2) {
                    throw zzbh.zza("Unsupported clock rate index in DTS UHD header: " + iZzd5, null);
                }
                i4 = 48000;
            }
            if (zzecVarZzg.zzp()) {
                zzecVarZzg.zzn(36);
            }
            iZzd = (1 << zzecVarZzg.zzd(2)) * i4;
            jZzu = zzen.zzu(i3 * iZzd4, 1000000L, i4, RoundingMode.FLOOR);
        }
        int iZzf2 = 0;
        for (char c4 = 0; c4 < c3; c4 = 1) {
            iZzf2 += zzf(zzecVarZzg, zzg, true);
        }
        for (int i7 = 0; i7 <= 0; i7++) {
            if (c3 != 0) {
                atomicInteger.set(zzf(zzecVarZzg, zzh, true));
            }
            iZzf2 += atomicInteger.get() != 0 ? zzf(zzecVarZzg, zzi, true) : 0;
        }
        return new zzaco("audio/vnd.dts.uhd;profile=p2", 2, iZzd, i5 + iZzf2, jZzu, 0, null);
    }

    private static int zzf(zzec zzecVar, int[] iArr, boolean z2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 3 && zzecVar.zzp(); i4++) {
            i3++;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            i5 += 1 << iArr[i6];
        }
        return i5 + zzecVar.zzd(iArr[i3]);
    }

    private static zzec zzg(byte[] bArr) {
        byte b3 = bArr[0];
        if (b3 == 127 || b3 == 100 || b3 == 64 || b3 == 113) {
            return new zzec(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b4 = bArrCopyOf[0];
        if (b4 == -2 || b4 == -1 || b4 == 37 || b4 == -14 || b4 == -24) {
            for (int i3 = 0; i3 < bArrCopyOf.length - 1; i3 += 2) {
                byte b5 = bArrCopyOf[i3];
                int i4 = i3 + 1;
                bArrCopyOf[i3] = bArrCopyOf[i4];
                bArrCopyOf[i4] = b5;
            }
        }
        int length = bArrCopyOf.length;
        zzec zzecVar = new zzec(bArrCopyOf, length);
        if (bArrCopyOf[0] == 31) {
            zzec zzecVar2 = new zzec(bArrCopyOf, length);
            while (zzecVar2.zza() >= 16) {
                zzecVar2.zzn(2);
                zzecVar.zzg(zzecVar2.zzd(14), 14);
            }
        }
        zzecVar.zzk(bArrCopyOf, bArrCopyOf.length);
        return zzecVar;
    }
}

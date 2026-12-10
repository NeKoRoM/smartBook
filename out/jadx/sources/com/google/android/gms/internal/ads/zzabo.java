package com.google.android.gms.internal.ads;

import com.google.android.gms.safetynet.SafetyNetStatusCodes;

/* JADX INFO: loaded from: classes.dex */
public final class zzabo {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzabm zza(byte[] bArr) throws zzbh {
        return zzb(new zzec(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (r11 != 3) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzabm zzb(zzec zzecVar, boolean z2) throws zzbh {
        int iZzc = zzc(zzecVar);
        int iZzd = zzd(zzecVar);
        int iZzd2 = zzecVar.zzd(4);
        String str = "mp4a.40." + iZzc;
        int i3 = 22;
        if (iZzc == 5 || iZzc == 29) {
            iZzd = zzd(zzecVar);
            iZzc = zzc(zzecVar);
            if (iZzc == 22) {
                iZzd2 = zzecVar.zzd(4);
            }
        }
        if (z2) {
            int i4 = 3;
            if (iZzc != 1 && iZzc != 2 && iZzc != 3 && iZzc != 4 && iZzc != 6 && iZzc != 7 && iZzc != 17) {
                switch (iZzc) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw zzbh.zzc("Unsupported audio object type: " + iZzc);
                }
            }
            if (zzecVar.zzp()) {
                zzdt.zzf("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (zzecVar.zzp()) {
                zzecVar.zzn(14);
            }
            boolean zZzp = zzecVar.zzp();
            if (iZzd2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iZzc == 6) {
                zzecVar.zzn(3);
            } else if (iZzc == 20) {
                iZzc = 20;
                zzecVar.zzn(3);
            }
            if (zZzp) {
                if (iZzc == 22) {
                    zzecVar.zzn(16);
                } else {
                    i3 = iZzc;
                }
                if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                    zzecVar.zzn(3);
                }
                zzecVar.zzn(1);
            }
            switch (iZzc) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iZzd3 = zzecVar.zzd(2);
                    if (iZzd3 == 2) {
                        i4 = iZzd3;
                    }
                    throw zzbh.zzc("Unsupported epConfig: " + i4);
            }
        }
        int i5 = zzc[iZzd2];
        if (i5 != -1) {
            return new zzabm(iZzd, i5, str, null);
        }
        throw zzbh.zza(null, null);
    }

    private static int zzc(zzec zzecVar) {
        int iZzd = zzecVar.zzd(5);
        return iZzd == 31 ? zzecVar.zzd(6) + 32 : iZzd;
    }

    private static int zzd(zzec zzecVar) throws zzbh {
        int iZzd = zzecVar.zzd(4);
        if (iZzd == 15) {
            if (zzecVar.zza() >= 24) {
                return zzecVar.zzd(24);
            }
            throw zzbh.zza("AAC header insufficient data", null);
        }
        if (iZzd < 13) {
            return zzb[iZzd];
        }
        throw zzbh.zza("AAC header wrong Sampling Frequency Index", null);
    }
}

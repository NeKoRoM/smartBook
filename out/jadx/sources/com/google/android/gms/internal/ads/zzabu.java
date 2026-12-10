package com.google.android.gms.internal.ads;

import com.json.mediationsdk.metadata.C13781a;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;

/* JADX INFO: loaded from: classes10.dex */
public final class zzabu {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, C13781a.f101803n};

    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    public static zzabs zza(zzec zzecVar) {
        int i3;
        int i4;
        int iZzd;
        int iZzd2 = zzecVar.zzd(16);
        int iZzd3 = zzecVar.zzd(16);
        if (iZzd3 == 65535) {
            iZzd3 = zzecVar.zzd(24);
            i3 = 7;
        } else {
            i3 = 4;
        }
        int i5 = iZzd3 + i3;
        if (iZzd2 == 44097) {
            i5 += 2;
        }
        int i6 = i5;
        int iZzd4 = zzecVar.zzd(2);
        if (iZzd4 == 3) {
            int i7 = 0;
            while (true) {
                iZzd = i7 + zzecVar.zzd(2);
                if (!zzecVar.zzp()) {
                    break;
                }
                i7 = (iZzd + 1) << 2;
            }
            iZzd4 = iZzd + 3;
        }
        int i8 = iZzd4;
        int iZzd5 = zzecVar.zzd(10);
        if (zzecVar.zzp() && zzecVar.zzd(3) > 0) {
            zzecVar.zzn(2);
        }
        int i9 = true != zzecVar.zzp() ? 44100 : 48000;
        int iZzd6 = zzecVar.zzd(4);
        if (i9 == 44100 && iZzd6 == 13) {
            i4 = zzb[13];
        } else if (i9 != 48000 || iZzd6 >= 14) {
            i4 = 0;
        } else {
            int i10 = zzb[iZzd6];
            int i11 = iZzd5 % 5;
            if (i11 == 1) {
                if (iZzd6 != 3 || iZzd6 == 8) {
                    i10++;
                }
            } else if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4 && (iZzd6 == 3 || iZzd6 == 8 || iZzd6 == 11)) {
                        i10++;
                    }
                } else if (iZzd6 != 3) {
                    i10++;
                } else {
                    i10++;
                }
            } else if (iZzd6 == 8 || iZzd6 == 11) {
                i10++;
            }
            i4 = i10;
        }
        return new zzabs(i8, 2, i9, i6, i4, null);
    }

    public static void zzb(int i3, zzed zzedVar) {
        zzedVar.zzI(7);
        byte[] bArrZzN = zzedVar.zzN();
        bArrZzN[0] = -84;
        bArrZzN[1] = 64;
        bArrZzN[2] = -1;
        bArrZzN[3] = -1;
        bArrZzN[4] = (byte) ((i3 >> 16) & 255);
        bArrZzN[5] = (byte) ((i3 >> 8) & 255);
        bArrZzN[6] = (byte) (i3 & 255);
    }
}

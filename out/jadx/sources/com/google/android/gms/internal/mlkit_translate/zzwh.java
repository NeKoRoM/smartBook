package com.google.android.gms.internal.mlkit_translate;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class zzwh {
    private static final int[] zzb = {0, 0, 1, 2, 4, 8, 16};

    @VisibleForTesting
    public static final Random zza = new SecureRandom();

    public static boolean zza(zzwg zzwgVar) throws InterruptedException {
        int[] iArr = zzb;
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = iArr[i3];
            if (i4 > 0) {
                int i5 = i4 * MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
                Thread.sleep((i5 / 2) + zza.nextInt(i5));
            }
            try {
                if (zzwgVar.zza()) {
                    return true;
                }
            } catch (zzwf e3) {
                e = e3;
                Log.e("MLK ExponentialBackoff", "retryWithRandomizedExponentialBackoff: ".concat(String.valueOf(e.getMessage())), e);
            } catch (IOException e4) {
                e = e4;
                Log.e("MLK ExponentialBackoff", "retryWithRandomizedExponentialBackoff: ".concat(String.valueOf(e.getMessage())), e);
            } catch (InterruptedException e5) {
                Log.i("MLK ExponentialBackoff", "retryWithRandomizedExponentialBackoff: interrupted");
                throw e5;
            }
        }
        return false;
    }
}

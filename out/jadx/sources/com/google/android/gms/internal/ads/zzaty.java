package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes12.dex */
final class zzaty implements Runnable {
    private zzaty() {
        throw null;
    }

    /* synthetic */ zzaty(zzatz zzatzVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzaua.zzd = MessageDigest.getInstance(SameMD5.TAG);
            countDownLatch = zzaua.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzaua.zzb;
        } catch (Throwable th) {
            zzaua.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }
}

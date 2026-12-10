package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
final class zzcdq implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzcdr zze;

    zzcdq(zzcdr zzcdrVar, String str, String str2, String str3, String str4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = zzcdrVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    @Override // java.lang.Runnable
    public final void run() {
        byte b3;
        HashMap map = new HashMap();
        map.put(NotificationCompat.CATEGORY_EVENT, "precacheCanceled");
        map.put("src", this.zza);
        if (!TextUtils.isEmpty(this.zzb)) {
            map.put("cachedSrc", this.zzb);
        }
        switch (this.zzc) {
            case "interrupted":
                b3 = 3;
                break;
            case "badUrl":
                b3 = 8;
                break;
            case "inProgress":
                b3 = 2;
                break;
            case "downloadTimeout":
                b3 = 9;
                break;
            case "contentLengthMissing":
                b3 = 0;
                break;
            case "playerFailed":
                b3 = 5;
                break;
            case "sizeExceeded":
                b3 = Ascii.f52493VT;
                break;
            case "externalAbort":
                b3 = 10;
                break;
            case "noop":
                b3 = 4;
                break;
            case "error":
                b3 = 1;
                break;
            case "expireFailed":
                b3 = 6;
                break;
            case "noCacheDir":
                b3 = 7;
                break;
            default:
                b3 = -1;
                break;
        }
        String str = "internal";
        switch (b3) {
            case 6:
            case 7:
                str = "io";
                break;
            case 8:
            case 9:
                str = "network";
                break;
            case 10:
            case 11:
                str = "policy";
                break;
        }
        map.put("type", str);
        map.put("reason", this.zzc);
        if (!TextUtils.isEmpty(this.zzd)) {
            map.put(PglCryptUtils.KEY_MESSAGE, this.zzd);
        }
        zzcdr.zze(this.zze, "onPrecacheEvent", map);
    }
}

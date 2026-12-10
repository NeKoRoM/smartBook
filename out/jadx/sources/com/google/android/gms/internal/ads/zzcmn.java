package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.json.C13832nb;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcmn implements zzclr {
    private final CookieManager zza;

    public zzcmn(Context context) {
        this.zza = com.google.android.gms.ads.internal.zzv.zzr().zza(context);
    }

    @Override // com.google.android.gms.internal.ads.zzclr
    public final void zza(Map map) {
        if (this.zza == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.zza.setCookie((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaV), str);
            return;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaV);
        String cookie = this.zza.getCookie(str2);
        if (cookie != null) {
            List listZze = zzfxd.zzb(zzfwf.zzc(';')).zze(cookie);
            for (int i3 = 0; i3 < listZze.size(); i3++) {
                CookieManager cookieManager = this.zza;
                Iterator it = zzfxd.zzb(zzfwf.zzc(C13832nb.f102278T)).zzc((String) listZze.get(i3)).iterator();
                it.getClass();
                if (!it.hasNext()) {
                    throw new IndexOutOfBoundsException("position (0) must be less than the number of elements that remained (0)");
                }
                cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaH))));
            }
        }
    }
}

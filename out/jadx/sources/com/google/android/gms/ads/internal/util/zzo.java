package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.internal.ads.zzbdn;
import com.google.android.gms.internal.ads.zzbdo;
import com.google.android.gms.internal.ads.zzhgq;

/* JADX INFO: loaded from: classes3.dex */
final class zzo implements zzbdn {
    final /* synthetic */ zzbdo zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Uri zzc;

    zzo(zzs zzsVar, zzbdo zzbdoVar, Context context, Uri uri) {
        this.zza = zzbdoVar;
        this.zzb = context;
        this.zzc = uri;
    }

    @Override // com.google.android.gms.internal.ads.zzbdn
    public final void zza() {
        CustomTabsIntent customTabsIntentM2012a = new CustomTabsIntent.Builder(this.zza.zza()).m2012a();
        customTabsIntentM2012a.f3736a.setPackage(zzhgq.zza(this.zzb));
        customTabsIntentM2012a.m2003a(this.zzb, this.zzc);
        this.zza.zzf((Activity) this.zzb);
    }
}

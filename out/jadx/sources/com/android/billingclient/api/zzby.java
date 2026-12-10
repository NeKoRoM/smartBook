package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzej;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes7.dex */
final class zzby implements zzej {
    final /* synthetic */ Consumer zza;
    final /* synthetic */ Runnable zzb;
    final /* synthetic */ zzcc zzc;
    final /* synthetic */ int zzd;

    zzby(zzcc zzccVar, int i3, Consumer consumer, Runnable runnable) {
        this.zzd = i3;
        this.zza = consumer;
        this.zzb = runnable;
        this.zzc = zzccVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzej
    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.zzc.zzaS(IronSourceConstants.FIRST_INSTANCE_RESULT, 28, zzcj.zzG);
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.zzc.zzaS(107, 28, zzcj.zzG);
            com.google.android.gms.internal.play_billing.zze.zzm("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.zzb.run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzej
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        zzcc zzccVar = this.zzc;
        if (!zzcc.zzaP(iIntValue)) {
            this.zzb.run();
        } else {
            this.zza.accept(zzccVar.zzaQ(this.zzd, num.intValue()));
        }
    }
}

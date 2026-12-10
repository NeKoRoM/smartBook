package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdError;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
@VisibleForTesting
final class zzfpy implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    @VisibleForTesting
    protected final zzfqw zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;
    private final zzfpp zzf;
    private final long zzg;
    private final int zzh;

    public zzfpy(Context context, int i3, int i4, String str, String str2, String str3, zzfpp zzfppVar) {
        this.zzb = str;
        this.zzh = i4;
        this.zzc = str2;
        this.zzf = zzfppVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        this.zzg = System.currentTimeMillis();
        zzfqw zzfqwVar = new zzfqw(context, handlerThread.getLooper(), this, this, 19621000);
        this.zza = zzfqwVar;
        this.zzd = new LinkedBlockingQueue();
        zzfqwVar.checkAvailabilityAndConnect();
    }

    private final void zzd(int i3, long j3, Exception exc) {
        this.zzf.zzc(i3, System.currentTimeMillis() - j3, exc);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzfrb zzfrbVarZzc = zzc();
        if (zzfrbVarZzc != null) {
            try {
                zzfri zzfriVarZzf = zzfrbVarZzc.zzf(new zzfrg(1, this.zzh, this.zzb, this.zzc));
                zzd(IronSourceConstants.errorCode_internal, this.zzg, null);
                this.zzd.put(zzfriVarZzf);
            } catch (Throwable th) {
                try {
                    zzd(IronSourceError.ERROR_OLD_INIT_API_APP_KEY_IS_NULL, this.zzg, new Exception(th));
                } finally {
                    zzb();
                    this.zze.quit();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        try {
            zzd(4012, this.zzg, null);
            this.zzd.put(new zzfri(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i3) {
        try {
            zzd(4011, this.zzg, null);
            this.zzd.put(new zzfri(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    public final zzfri zza(int i3) {
        zzfri zzfriVar;
        try {
            zzfriVar = (zzfri) this.zzd.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e3) {
            zzd(AdError.INTERSTITIAL_AD_TIMEOUT, this.zzg, e3);
            zzfriVar = null;
        }
        zzd(3004, this.zzg, null);
        if (zzfriVar != null) {
            if (zzfriVar.zzc == 7) {
                zzfpp.zzg(3);
            } else {
                zzfpp.zzg(2);
            }
        }
        return zzfriVar == null ? new zzfri(null, 1) : zzfriVar;
    }

    public final void zzb() {
        zzfqw zzfqwVar = this.zza;
        if (zzfqwVar != null) {
            if (zzfqwVar.isConnected() || this.zza.isConnecting()) {
                this.zza.disconnect();
            }
        }
    }

    protected final zzfrb zzc() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes12.dex */
public final class zzauu implements zzaux {

    @Nullable
    private static zzauu zzb;
    private final Context zzc;
    private final zzfre zzd;
    private final zzfrl zze;
    private final zzfrn zzf;
    private final zzavz zzg;
    private final zzfpp zzh;
    private final Executor zzi;
    private final zzfrk zzj;
    private final zzawo zzl;

    @Nullable
    private final zzawg zzm;

    @Nullable
    private final zzavx zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;

    @VisibleForTesting
    volatile long zza = 0;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    @VisibleForTesting
    zzauu(@NonNull Context context, @NonNull zzfpp zzfppVar, @NonNull zzfre zzfreVar, @NonNull zzfrl zzfrlVar, @NonNull zzfrn zzfrnVar, @NonNull zzavz zzavzVar, @NonNull Executor executor, @NonNull zzfpk zzfpkVar, int i3, @Nullable zzawo zzawoVar, @Nullable zzawg zzawgVar, @Nullable zzavx zzavxVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzfppVar;
        this.zzd = zzfreVar;
        this.zze = zzfrlVar;
        this.zzf = zzfrnVar;
        this.zzg = zzavzVar;
        this.zzi = executor;
        this.zzr = i3;
        this.zzl = zzawoVar;
        this.zzm = zzawgVar;
        this.zzn = zzavxVar;
        this.zzq = false;
        this.zzj = new zzaus(this, zzfpkVar);
    }

    public static synchronized zzauu zza(@NonNull Context context, @NonNull zzarj zzarjVar, boolean z2) {
        zzfpq zzfpqVarZzc;
        zzfpqVarZzc = zzfpr.zzc();
        zzfpqVarZzc.zza(zzarjVar.zzf());
        zzfpqVarZzc.zzg(zzarjVar.zzi());
        return zzs(context, Executors.newCachedThreadPool(), zzfpqVarZzc.zzh(), z2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: all -> 0x009d, zzgzm -> 0x00a0, TryCatch #0 {zzgzm -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc A[Catch: all -> 0x009d, zzgzm -> 0x00a0, TryCatch #0 {zzgzm -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    static /* bridge */ /* synthetic */ void zzj(zzauu zzauuVar) {
        String str;
        String strZzj;
        int length;
        boolean zZza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfrd zzfrdVarZzu = zzauuVar.zzu(1);
        if (zzfrdVarZzu != null) {
            String strZzk = zzfrdVarZzu.zza().zzk();
            strZzj = zzfrdVarZzu.zza().zzj();
            str = strZzk;
        } else {
            str = null;
            strZzj = null;
        }
        try {
            try {
                zzfri zzfriVarZza = zzfpz.zza(zzauuVar.zzc, 1, zzauuVar.zzr, str, strZzj, "1", zzauuVar.zzh);
                byte[] bArr = zzfriVarZza.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    zzauuVar.zzh.zzd(IronSourceConstants.errorCode_adClosed, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzaxy zzaxyVarZzb = zzaxy.zzb(zzgxp.zzv(bArr, 0, length), zzgyh.zza());
                        if (zzaxyVarZzb.zzc().zzk().isEmpty() || zzaxyVarZzb.zzc().zzj().isEmpty() || zzaxyVarZzb.zzd().zzA().length == 0) {
                            zzauuVar.zzh.zzd(IronSourceConstants.errorCode_destroy, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zzfrd zzfrdVarZzu2 = zzauuVar.zzu(1);
                            if (zzfrdVarZzu2 != null) {
                                zzayb zzaybVarZza = zzfrdVarZzu2.zza();
                                if (zzaxyVarZzb.zzc().zzk().equals(zzaybVarZza.zzk()) && zzaxyVarZzb.zzc().zzj().equals(zzaybVarZza.zzj())) {
                                    zzauuVar.zzh.zzd(IronSourceConstants.errorCode_destroy, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            }
                            zzfrk zzfrkVar = zzauuVar.zzj;
                            int i3 = zzfriVarZza.zzc;
                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzct)).booleanValue()) {
                                zZza = zzauuVar.zzd.zza(zzaxyVarZzb, zzfrkVar);
                            } else if (i3 == 3) {
                                zZza = zzauuVar.zze.zza(zzaxyVarZzb);
                            } else if (i3 == 4) {
                                zZza = zzauuVar.zze.zzb(zzaxyVarZzb, zzfrkVar);
                            } else {
                                zzauuVar.zzh.zzd(IronSourceConstants.NT_INSTANCE_SHOW, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zZza) {
                                zzfrd zzfrdVarZzu3 = zzauuVar.zzu(1);
                                if (zzfrdVarZzu3 != null) {
                                    if (zzauuVar.zzf.zzc(zzfrdVarZzu3)) {
                                        zzauuVar.zzq = true;
                                    }
                                    zzauuVar.zza = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                zzauuVar.zzh.zzd(IronSourceConstants.NT_INSTANCE_SHOW, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        zzauuVar.zzh.zzd(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (zzgzm e3) {
                zzauuVar.zzh.zzc(4002, System.currentTimeMillis() - jCurrentTimeMillis, e3);
            }
        } finally {
            zzauuVar.zzk.countDown();
        }
    }

    private static synchronized zzauu zzs(@NonNull Context context, @NonNull Executor executor, zzfpr zzfprVar, boolean z2) {
        try {
            if (zzb == null) {
                zzfpp zzfppVarZza = zzfpp.zza(context, executor, z2);
                zzavi zzaviVarZzc = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdv)).booleanValue() ? zzavi.zzc(context) : null;
                zzawo zzawoVarZzd = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdw)).booleanValue() ? zzawo.zzd(context, executor) : null;
                zzawg zzawgVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcL)).booleanValue() ? new zzawg() : null;
                zzavx zzavxVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcS)).booleanValue() ? new zzavx() : null;
                zzfqi zzfqiVarZze = zzfqi.zze(context, executor, zzfppVarZza, zzfprVar);
                zzavy zzavyVar = new zzavy(context);
                zzavz zzavzVar = new zzavz(zzfprVar, zzfqiVarZze, new zzawm(context, zzavyVar), zzavyVar, zzaviVarZzc, zzawoVarZzd, zzawgVar, zzavxVar);
                int iZzb = zzfqr.zzb(context, zzfppVarZza);
                zzfpk zzfpkVar = new zzfpk();
                zzauu zzauuVar = new zzauu(context, zzfppVarZza, new zzfre(context, iZzb), new zzfrl(context, iZzb, new zzaur(zzfppVarZza), ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcv)).booleanValue()), new zzfrn(context, zzavzVar, zzfppVarZza, zzfpkVar), zzavzVar, executor, zzfpkVar, iZzb, zzawoVarZzd, zzawgVar, zzavxVar);
                zzb = zzauuVar;
                zzauuVar.zzm();
                zzb.zzp();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    private final void zzt() {
        zzawo zzawoVar = this.zzl;
        if (zzawoVar != null) {
            zzawoVar.zzh();
        }
    }

    private final zzfrd zzu(int i3) {
        if (zzfqr.zza(this.zzr)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzct)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzd(Context context, @Nullable String str, @Nullable View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zze(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcL)).booleanValue()) {
            this.zzm.zzi();
        }
        zzp();
        zzfps zzfpsVarZza = this.zzf.zza();
        if (zzfpsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzfpsVarZza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzf(Context context) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcL)).booleanValue()) {
            this.zzm.zzj();
        }
        zzp();
        zzfps zzfpsVarZza = this.zzf.zza();
        if (zzfpsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzfpsVarZza.zzc(context, null);
        this.zzh.zzf(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzg(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzh(Context context, @Nullable View view, @Nullable Activity activity) {
        zzt();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzcL)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzp();
        zzfps zzfpsVarZza = this.zzf.zza();
        if (zzfpsVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzfpsVarZza.zzb(context, null, view, activity);
        this.zzh.zzf(IronSourceConstants.errorCode_isReadyException, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzk(@Nullable MotionEvent motionEvent) {
        zzfps zzfpsVarZza = this.zzf.zza();
        if (zzfpsVarZza != null) {
            try {
                zzfpsVarZza.zzd(null, motionEvent);
            } catch (zzfrm e3) {
                this.zzh.zzc(e3.zza(), -1L, e3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzl(int i3, int i4, int i5) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlG)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f3 = i3;
        float f4 = displayMetrics.density;
        float f5 = i4;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f3 * f4, f5 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain);
        motionEventObtain.recycle();
        float f6 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f3 * f6, f5 * f6, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain2);
        motionEventObtain2.recycle();
        float f7 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i5, 1, f3 * f7, f5 * f7, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    final synchronized void zzm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzfrd zzfrdVarZzu = zzu(1);
        if (zzfrdVarZzu == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zzc(zzfrdVarZzu)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzavx zzavxVar = this.zzn;
        if (zzavxVar != null) {
            zzavxVar.zzb(Arrays.asList(stackTraceElementArr));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzo(@Nullable View view) {
        this.zzg.zzd(view);
    }

    public final void zzp() {
        if (this.zzp) {
            return;
        }
        synchronized (this.zzo) {
            try {
                if (!this.zzp) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzfrd zzfrdVarZzb = this.zzf.zzb();
                    if ((zzfrdVarZzb == null || zzfrdVarZzb.zzd(3600L)) && zzfqr.zza(this.zzr)) {
                        this.zzi.execute(new zzaut(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }
}

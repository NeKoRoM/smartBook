package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzbc;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzarh;
import com.google.android.gms.internal.ads.zzarj;
import com.google.android.gms.internal.ads.zzauq;
import com.google.android.gms.internal.ads.zzauu;
import com.google.android.gms.internal.ads.zzaux;
import com.google.android.gms.internal.ads.zzauz;
import com.google.android.gms.internal.ads.zzavb;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzcaj;
import com.google.android.gms.internal.ads.zzfpp;
import com.google.android.gms.internal.ads.zzfqr;
import com.google.android.gms.internal.ads.zzfrl;
import com.google.android.gms.internal.ads.zzgei;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk implements Runnable, zzaux {

    @VisibleForTesting
    protected boolean zza;
    private final boolean zzf;
    private final boolean zzg;
    private final Executor zzh;
    private final zzfpp zzi;
    private Context zzj;
    private final Context zzk;
    private VersionInfoParcel zzl;
    private final VersionInfoParcel zzm;
    private final boolean zzn;
    private int zzo;
    private final List zzc = new Vector();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    final CountDownLatch zzb = new CountDownLatch(1);

    public zzk(Context context, VersionInfoParcel versionInfoParcel) {
        this.zzj = context;
        this.zzk = context;
        this.zzl = versionInfoParcel;
        this.zzm = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.zzh = executorServiceNewCachedThreadPool;
        boolean zBooleanValue = ((Boolean) zzbe.zzc().zza(zzbcn.zzcx)).booleanValue();
        this.zzn = zBooleanValue;
        this.zzi = zzfpp.zza(context, executorServiceNewCachedThreadPool, zBooleanValue);
        this.zzf = ((Boolean) zzbe.zzc().zza(zzbcn.zzcu)).booleanValue();
        this.zzg = ((Boolean) zzbe.zzc().zza(zzbcn.zzcy)).booleanValue();
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzcw)).booleanValue()) {
            this.zzo = 2;
        } else {
            this.zzo = 1;
        }
        if (!((Boolean) zzbe.zzc().zza(zzbcn.zzdz)).booleanValue()) {
            this.zza = zzi();
        }
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzdt)).booleanValue()) {
            zzcaj.zza.execute(this);
            return;
        }
        zzbc.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzv()) {
            zzcaj.zza.execute(this);
        } else {
            run();
        }
    }

    @Nullable
    private final zzaux zzq() {
        return zzm() == 2 ? (zzaux) this.zze.get() : (zzaux) this.zzd.get();
    }

    private final void zzr() {
        List list = this.zzc;
        zzaux zzauxVarZzq = zzq();
        if (list.isEmpty() || zzauxVarZzq == null) {
            return;
        }
        for (Object[] objArr : this.zzc) {
            int length = objArr.length;
            if (length == 1) {
                zzauxVarZzq.zzk((MotionEvent) objArr[0]);
            } else if (length == 3) {
                zzauxVarZzq.zzl(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.zzc.clear();
    }

    private final void zzs(boolean z2) {
        String str = this.zzl.afmaVersion;
        Context contextZzt = zzt(this.zzj);
        zzarh zzarhVarZza = zzarj.zza();
        zzarhVarZza.zza(z2);
        zzarhVarZza.zzb(str);
        this.zzd.set(zzavb.zzu(contextZzt, new zzauz((zzarj) zzarhVarZza.zzbr())));
    }

    private static final Context zzt(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    private static final zzauu zzu(Context context, VersionInfoParcel versionInfoParcel, boolean z2, boolean z3) {
        zzarh zzarhVarZza = zzarj.zza();
        zzarhVarZza.zza(z2);
        zzarhVarZza.zzb(versionInfoParcel.afmaVersion);
        return zzauu.zza(zzt(context), (zzarj) zzarhVarZza.zzbr(), z3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (((Boolean) zzbe.zzc().zza(zzbcn.zzdz)).booleanValue()) {
                this.zza = zzi();
            }
            boolean z2 = this.zzl.isClientJar;
            final boolean z3 = false;
            if (!((Boolean) zzbe.zzc().zza(zzbcn.zzbd)).booleanValue() && z2) {
                z3 = true;
            }
            if (zzm() == 1) {
                zzs(z3);
                if (this.zzo == 2) {
                    this.zzh.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.zzi
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzc(z3);
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    zzauu zzauuVarZzu = zzu(this.zzj, this.zzl, z3, this.zzn);
                    this.zze.set(zzauuVarZzu);
                    if (this.zzg && !zzauuVarZzu.zzr()) {
                        this.zzo = 1;
                        zzs(z3);
                    }
                } catch (NullPointerException e3) {
                    this.zzo = 1;
                    zzs(z3);
                    this.zzi.zzc(2031, System.currentTimeMillis() - jCurrentTimeMillis, e3);
                }
            }
            this.zzb.countDown();
            this.zzj = null;
            this.zzl = null;
        } catch (Throwable th) {
            this.zzb.countDown();
            this.zzj = null;
            this.zzl = null;
            throw th;
        }
    }

    public final String zzb(Context context, byte[] bArr) {
        zzaux zzauxVarZzq;
        if (!zzj() || (zzauxVarZzq = zzq()) == null) {
            return "";
        }
        zzr();
        return zzauxVarZzq.zzf(zzt(context));
    }

    final /* synthetic */ void zzc(boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zzu(this.zzk, this.zzm, z2, this.zzn).zzp();
        } catch (NullPointerException e3) {
            this.zzi.zzc(2027, System.currentTimeMillis() - jCurrentTimeMillis, e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzd(Context context, String str, View view) {
        return zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zze(Context context, String str, View view, Activity activity) {
        if (!zzj()) {
            return "";
        }
        zzaux zzauxVarZzq = zzq();
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzko)).booleanValue()) {
            zzv.zzq();
            com.google.android.gms.ads.internal.util.zzs.zzJ(view, 4, null);
        }
        if (zzauxVarZzq == null) {
            return "";
        }
        zzr();
        return zzauxVarZzq.zze(zzt(context), str, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzf(Context context) {
        return zzb(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzg(final Context context) {
        try {
            return (String) zzgei.zzj(new Callable() { // from class: com.google.android.gms.ads.internal.zzh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzb(context, null);
                }
            }, this.zzh).get(((Integer) zzbe.zzc().zza(zzbcn.zzcO)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return zzauq.zza(context, this.zzm.afmaVersion, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final String zzh(Context context, View view, Activity activity) {
        if (!((Boolean) zzbe.zzc().zza(zzbcn.zzkn)).booleanValue()) {
            zzaux zzauxVarZzq = zzq();
            if (((Boolean) zzbe.zzc().zza(zzbcn.zzko)).booleanValue()) {
                zzv.zzq();
                com.google.android.gms.ads.internal.util.zzs.zzJ(view, 2, null);
            }
            return zzauxVarZzq != null ? zzauxVarZzq.zzh(context, view, activity) : "";
        }
        if (!zzj()) {
            return "";
        }
        zzaux zzauxVarZzq2 = zzq();
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzko)).booleanValue()) {
            zzv.zzq();
            com.google.android.gms.ads.internal.util.zzs.zzJ(view, 2, null);
        }
        return zzauxVarZzq2 != null ? zzauxVarZzq2.zzh(context, view, activity) : "";
    }

    protected final boolean zzi() {
        Context context = this.zzj;
        zzj zzjVar = new zzj(this);
        zzfpp zzfppVar = this.zzi;
        return new zzfrl(this.zzj, zzfqr.zzb(context, zzfppVar), zzjVar, ((Boolean) zzbe.zzc().zza(zzbcn.zzcv)).booleanValue()).zzd(1);
    }

    public final boolean zzj() {
        try {
            this.zzb.await();
            return true;
        } catch (InterruptedException e3) {
            com.google.android.gms.ads.internal.util.client.zzm.zzk("Interrupted during GADSignals creation.", e3);
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzk(MotionEvent motionEvent) {
        zzaux zzauxVarZzq = zzq();
        if (zzauxVarZzq == null) {
            this.zzc.add(new Object[]{motionEvent});
        } else {
            zzr();
            zzauxVarZzq.zzk(motionEvent);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzl(int i3, int i4, int i5) {
        zzaux zzauxVarZzq = zzq();
        if (zzauxVarZzq == null) {
            this.zzc.add(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
        } else {
            zzr();
            zzauxVarZzq.zzl(i3, i4, i5);
        }
    }

    protected final int zzm() {
        if (!this.zzf || this.zza) {
            return this.zzo;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzn(StackTraceElement[] stackTraceElementArr) {
        zzaux zzauxVarZzq;
        zzaux zzauxVarZzq2;
        if (((Boolean) zzbe.zzc().zza(zzbcn.zzcT)).booleanValue()) {
            if (this.zzb.getCount() != 0 || (zzauxVarZzq2 = zzq()) == null) {
                return;
            }
            zzauxVarZzq2.zzn(stackTraceElementArr);
            return;
        }
        if (!zzj() || (zzauxVarZzq = zzq()) == null) {
            return;
        }
        zzauxVarZzq.zzn(stackTraceElementArr);
    }

    @Override // com.google.android.gms.internal.ads.zzaux
    public final void zzo(View view) {
        zzaux zzauxVarZzq = zzq();
        if (zzauxVarZzq != null) {
            zzauxVarZzq.zzo(view);
        }
    }

    public final int zzp() {
        return this.zzo;
    }
}

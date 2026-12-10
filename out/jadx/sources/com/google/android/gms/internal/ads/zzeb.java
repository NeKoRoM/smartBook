package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeb {

    @Nullable
    private static zzeb zza;
    private final Handler zzb = new Handler(Looper.getMainLooper());
    private final CopyOnWriteArrayList zzc = new CopyOnWriteArrayList();
    private final Object zzd = new Object();

    @GuardedBy
    private int zze = 0;

    private zzeb(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new zzdz(this, null), intentFilter);
    }

    public static synchronized zzeb zzb(Context context) {
        try {
            if (zza == null) {
                zza = new zzeb(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    static /* synthetic */ void zzc(zzeb zzebVar, int i3) {
        synchronized (zzebVar.zzd) {
            try {
                if (zzebVar.zze == i3) {
                    return;
                }
                zzebVar.zze = i3;
                for (WeakReference weakReference : zzebVar.zzc) {
                    zzyt zzytVar = (zzyt) weakReference.get();
                    if (zzytVar != null) {
                        zzytVar.zza.zzl(i3);
                    } else {
                        zzebVar.zzc.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int zza() {
        int i3;
        synchronized (this.zzd) {
            i3 = this.zze;
        }
        return i3;
    }

    public final void zzd(final zzyt zzytVar) {
        for (WeakReference weakReference : this.zzc) {
            if (weakReference.get() == null) {
                this.zzc.remove(weakReference);
            }
        }
        this.zzc.add(new WeakReference(zzytVar));
        this.zzb.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdx
            @Override // java.lang.Runnable
            public final void run() {
                zzytVar.zza.zzl(this.zza.zza());
            }
        });
    }
}

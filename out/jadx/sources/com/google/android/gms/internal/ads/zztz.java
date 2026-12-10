package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public abstract class zztz extends zztq {
    private final HashMap zza = new HashMap();

    @Nullable
    private Handler zzb;

    @Nullable
    private zzhd zzc;

    protected zztz() {
    }

    protected abstract void zzA(Object obj, zzut zzutVar, zzbv zzbvVar);

    protected final void zzB(final Object obj, zzut zzutVar) {
        zzdb.zzd(!this.zza.containsKey(obj));
        zzus zzusVar = new zzus() { // from class: com.google.android.gms.internal.ads.zztw
            @Override // com.google.android.gms.internal.ads.zzus
            public final void zza(zzut zzutVar2, zzbv zzbvVar) {
                this.zza.zzA(obj, zzutVar2, zzbvVar);
            }
        };
        zztx zztxVar = new zztx(this, obj);
        this.zza.put(obj, new zzty(zzutVar, zzusVar, zztxVar));
        Handler handler = this.zzb;
        handler.getClass();
        zzutVar.zzh(handler, zztxVar);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzutVar.zzg(handler2, zztxVar);
        zzutVar.zzm(zzusVar, this.zzc, zzb());
        if (zzu()) {
            return;
        }
        zzutVar.zzi(zzusVar);
    }

    @Override // com.google.android.gms.internal.ads.zztq
    @CallSuper
    protected final void zzj() {
        for (zzty zztyVar : this.zza.values()) {
            zztyVar.zza.zzi(zztyVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztq
    @CallSuper
    protected final void zzl() {
        for (zzty zztyVar : this.zza.values()) {
            zztyVar.zza.zzk(zztyVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztq
    @CallSuper
    protected void zzn(@Nullable zzhd zzhdVar) {
        this.zzc = zzhdVar;
        this.zzb = zzen.zzy(null);
    }

    @Override // com.google.android.gms.internal.ads.zztq
    @CallSuper
    protected void zzq() {
        for (zzty zztyVar : this.zza.values()) {
            zztyVar.zza.zzp(zztyVar.zzb);
            zztyVar.zza.zzs(zztyVar.zzc);
            zztyVar.zza.zzr(zztyVar.zzc);
        }
        this.zza.clear();
    }

    protected int zzw(Object obj, int i3) {
        return 0;
    }

    protected long zzx(Object obj, long j3, @Nullable zzur zzurVar) {
        return j3;
    }

    @Nullable
    protected zzur zzy(Object obj, zzur zzurVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    @CallSuper
    public void zzz() throws IOException {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((zzty) it.next()).zza.zzz();
        }
    }
}

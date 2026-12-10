package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes5.dex */
@ParametersAreNonnullByDefault
public abstract class zzcdr implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcdr(zzccf zzccfVar) {
        Context context = zzccfVar.getContext();
        this.zza = context;
        this.zzb = com.google.android.gms.ads.internal.zzv.zzq().zzc(context, zzccfVar.zzn().afmaVersion);
        this.zzc = new WeakReference(zzccfVar);
    }

    static /* bridge */ /* synthetic */ void zze(zzcdr zzcdrVar, String str, Map map) {
        zzccf zzccfVar = (zzccf) zzcdrVar.zzc.get();
        if (zzccfVar != null) {
            zzccfVar.zzd("onPrecacheEvent", map);
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String str, @Nullable String str2, String str3, @Nullable String str4) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdq(this, str, str2, str3, str4));
    }

    protected final void zzh(String str, String str2, int i3) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdo(this, str, str2, i3));
    }

    public final void zzj(String str, String str2, long j3) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdp(this, str, str2, j3));
    }

    public final void zzn(String str, String str2, int i3, int i4, long j3, long j4, boolean z2, int i5, int i6) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdn(this, str, str2, i3, i4, j3, j4, z2, i5, i6));
    }

    public final void zzo(String str, String str2, long j3, long j4, boolean z2, long j5, long j6, long j7, int i3, int i4) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdm(this, str, str2, j3, j4, j5, j6, j7, z2, i3, i4));
    }

    protected void zzp(int i3) {
    }

    protected void zzq(int i3) {
    }

    protected void zzr(int i3) {
    }

    protected void zzs(int i3) {
    }

    public abstract boolean zzt(String str);

    public boolean zzu(String str, String[] strArr) {
        return zzt(str);
    }

    public boolean zzw(String str, String[] strArr, zzcdj zzcdjVar) {
        return zzt(str);
    }
}

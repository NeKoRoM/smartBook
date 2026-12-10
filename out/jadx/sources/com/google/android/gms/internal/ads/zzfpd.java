package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzfpd extends AsyncTask {
    private zzfpe zza;
    protected final zzfov zzd;

    public zzfpd(zzfov zzfovVar) {
        this.zzd = zzfovVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        zzfpe zzfpeVar = this.zza;
        if (zzfpeVar != null) {
            zzfpeVar.zza(this);
        }
    }

    public final void zzb(zzfpe zzfpeVar) {
        this.zza = zzfpeVar;
    }
}

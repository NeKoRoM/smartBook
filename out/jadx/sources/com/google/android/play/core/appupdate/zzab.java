package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes14.dex */
public final class zzab {

    /* JADX INFO: renamed from: a */
    private zzi f85584a;

    /* synthetic */ zzab(zzaa zzaaVar) {
    }

    /* JADX INFO: renamed from: a */
    public final zza m78981a() {
        zzi zziVar = this.f85584a;
        if (zziVar != null) {
            return new zzz(zziVar, null);
        }
        throw new IllegalStateException(String.valueOf(zzi.class.getCanonicalName()).concat(" must be set"));
    }

    /* JADX INFO: renamed from: b */
    public final zzab m78982b(zzi zziVar) {
        this.f85584a = zziVar;
        return this;
    }
}

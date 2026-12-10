package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes14.dex */
public final class zzad implements zzaf {

    /* JADX INFO: renamed from: c */
    private static final Object f85527c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile zzaf f85528a;

    /* JADX INFO: renamed from: b */
    private volatile Object f85529b = f85527c;

    private zzad(zzaf zzafVar) {
        this.f85528a = zzafVar;
    }

    /* JADX INFO: renamed from: a */
    public static zzaf m78929a(zzaf zzafVar) {
        zzafVar.getClass();
        return zzafVar instanceof zzad ? zzafVar : new zzad(zzafVar);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public final Object zza() {
        Object objZza = this.f85529b;
        Object obj = f85527c;
        if (objZza == obj) {
            synchronized (this) {
                try {
                    objZza = this.f85529b;
                    if (objZza == obj) {
                        objZza = this.f85528a.zza();
                        Object obj2 = this.f85529b;
                        if (obj2 != obj && obj2 != objZza) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objZza + ". This is likely due to a circular dependency.");
                        }
                        this.f85529b = objZza;
                        this.f85528a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return objZza;
    }
}

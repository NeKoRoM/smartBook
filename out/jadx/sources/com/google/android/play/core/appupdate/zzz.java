package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.internal.zzad;
import com.google.android.play.core.appupdate.internal.zzaf;

/* JADX INFO: loaded from: classes8.dex */
final class zzz implements zza {

    /* JADX INFO: renamed from: a */
    private final zzz f85626a = this;

    /* JADX INFO: renamed from: b */
    private final zzaf f85627b;

    /* JADX INFO: renamed from: c */
    private final zzaf f85628c;

    /* JADX INFO: renamed from: d */
    private final zzaf f85629d;

    /* JADX INFO: renamed from: e */
    private final zzaf f85630e;

    /* JADX INFO: renamed from: f */
    private final zzaf f85631f;

    /* JADX INFO: renamed from: g */
    private final zzaf f85632g;

    /* synthetic */ zzz(zzi zziVar, zzy zzyVar) {
        zzk zzkVar = new zzk(zziVar);
        this.f85627b = zzkVar;
        zzaf zzafVarM78929a = zzad.m78929a(new zzu(zzkVar));
        this.f85628c = zzafVarM78929a;
        zzaf zzafVarM78929a2 = zzad.m78929a(new zzs(zzkVar, zzafVarM78929a));
        this.f85629d = zzafVarM78929a2;
        zzaf zzafVarM78929a3 = zzad.m78929a(new zzd(zzkVar));
        this.f85630e = zzafVarM78929a3;
        zzaf zzafVarM78929a4 = zzad.m78929a(new zzh(zzafVarM78929a2, zzafVarM78929a3, zzkVar));
        this.f85631f = zzafVarM78929a4;
        this.f85632g = zzad.m78929a(new zzj(zzafVarM78929a4));
    }

    @Override // com.google.android.play.core.appupdate.zza
    public final AppUpdateManager zza() {
        return (AppUpdateManager) this.f85632g.zza();
    }
}

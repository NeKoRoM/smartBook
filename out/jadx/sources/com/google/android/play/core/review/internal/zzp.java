package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzp extends zzj {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ IBinder f85686c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzr f85687d;

    zzp(zzr zzrVar, IBinder iBinder) {
        this.f85686c = iBinder;
        this.f85687d = zzrVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    /* JADX INFO: renamed from: a */
    public final void mo79037a() {
        this.f85687d.f85689b.f85703m = zze.m79031i0(this.f85686c);
        zzt.m79054q(this.f85687d.f85689b);
        this.f85687d.f85689b.f85697g = false;
        Iterator it = this.f85687d.f85689b.f85694d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f85687d.f85689b.f85694d.clear();
    }
}

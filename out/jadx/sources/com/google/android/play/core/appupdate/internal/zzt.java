package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzt extends zzn {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ IBinder f85551c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzw f85552d;

    zzt(zzw zzwVar, IBinder iBinder) {
        this.f85552d = zzwVar;
        this.f85551c = iBinder;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    /* JADX INFO: renamed from: a */
    public final void mo78951a() {
        this.f85552d.f85554b.f85568m = zze.m78937i0(this.f85551c);
        zzx.m78968q(this.f85552d.f85554b);
        this.f85552d.f85554b.f85562g = false;
        Iterator it = this.f85552d.f85554b.f85559d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f85552d.f85554b.f85559d.clear();
    }
}

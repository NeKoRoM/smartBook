package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes12.dex */
final class zzr extends zzn {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ zzx f85550c;

    zzr(zzx zzxVar) {
        this.f85550c = zzxVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    /* JADX INFO: renamed from: a */
    public final void mo78951a() {
        synchronized (this.f85550c.f85561f) {
            try {
                if (this.f85550c.f85566k.get() > 0 && this.f85550c.f85566k.decrementAndGet() > 0) {
                    this.f85550c.f85557b.m78949d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                zzx zzxVar = this.f85550c;
                if (zzxVar.f85568m != null) {
                    zzxVar.f85557b.m78949d("Unbind from service.", new Object[0]);
                    zzx zzxVar2 = this.f85550c;
                    zzxVar2.f85556a.unbindService(zzxVar2.f85567l);
                    this.f85550c.f85562g = false;
                    this.f85550c.f85568m = null;
                    this.f85550c.f85567l = null;
                }
                this.f85550c.m78971w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

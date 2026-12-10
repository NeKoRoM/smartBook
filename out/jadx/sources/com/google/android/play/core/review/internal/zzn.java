package com.google.android.play.core.review.internal;

/* JADX INFO: loaded from: classes12.dex */
final class zzn extends zzj {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ zzt f85685c;

    zzn(zzt zztVar) {
        this.f85685c = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    /* JADX INFO: renamed from: a */
    public final void mo79037a() {
        synchronized (this.f85685c.f85696f) {
            try {
                if (this.f85685c.f85701k.get() > 0 && this.f85685c.f85701k.decrementAndGet() > 0) {
                    this.f85685c.f85692b.m79035c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                zzt zztVar = this.f85685c;
                if (zztVar.f85703m != null) {
                    zztVar.f85692b.m79035c("Unbind from service.", new Object[0]);
                    zzt zztVar2 = this.f85685c;
                    zztVar2.f85691a.unbindService(zztVar2.f85702l);
                    this.f85685c.f85697g = false;
                    this.f85685c.f85703m = null;
                    this.f85685c.f85702l = null;
                }
                this.f85685c.m79057w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

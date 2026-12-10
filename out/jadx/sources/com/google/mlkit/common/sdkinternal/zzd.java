package com.google.mlkit.common.sdkinternal;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
final class zzd extends PhantomReference implements Cleaner.Cleanable {

    /* JADX INFO: renamed from: b */
    private final Set f93434b;

    /* JADX INFO: renamed from: c */
    private final Runnable f93435c;

    /* synthetic */ zzd(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, zzc zzcVar) {
        super(obj, referenceQueue);
        this.f93434b = set;
        this.f93435c = runnable;
    }

    @Override // com.google.mlkit.common.sdkinternal.Cleaner.Cleanable
    /* JADX INFO: renamed from: a */
    public final void mo87736a() {
        if (this.f93434b.remove(this)) {
            clear();
            this.f93435c.run();
        }
    }
}

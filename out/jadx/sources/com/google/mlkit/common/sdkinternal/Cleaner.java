package com.google.mlkit.common.sdkinternal;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class Cleaner {

    /* JADX INFO: renamed from: a */
    private final ReferenceQueue f93307a = new ReferenceQueue();

    /* JADX INFO: renamed from: b */
    private final Set f93308b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: loaded from: classes8.dex */
    public interface Cleanable {
        /* JADX INFO: renamed from: a */
        void mo87736a();
    }

    private Cleaner() {
    }

    /* JADX INFO: renamed from: a */
    public static Cleaner m87734a() {
        Cleaner cleaner = new Cleaner();
        cleaner.m87735b(cleaner, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zza
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = cleaner.f93307a;
        final Set set = cleaner.f93308b;
        Thread thread = new Thread(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzb
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((zzd) referenceQueue2.remove()).mo87736a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return cleaner;
    }

    /* JADX INFO: renamed from: b */
    public Cleanable m87735b(Object obj, Runnable runnable) {
        zzd zzdVar = new zzd(obj, this.f93307a, this.f93308b, runnable, null);
        this.f93308b.add(zzdVar);
        return zzdVar;
    }
}

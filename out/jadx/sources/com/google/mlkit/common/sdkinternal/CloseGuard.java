package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzmm;
import com.google.android.gms.internal.mlkit_common.zzmn;
import com.google.android.gms.internal.mlkit_common.zzmv;
import com.google.android.gms.internal.mlkit_common.zzmw;
import com.google.android.gms.internal.mlkit_common.zzsh;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.internal.mlkit_common.zzss;
import java.io.Closeable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes13.dex */
@KeepForSdk
public class CloseGuard implements Closeable {

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f93309b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private final String f93310c;

    /* JADX INFO: renamed from: d */
    private final Cleaner.Cleanable f93311d;

    /* JADX INFO: loaded from: classes8.dex */
    @KeepForSdk
    public static class Factory {

        /* JADX INFO: renamed from: a */
        private final Cleaner f93312a;

        public Factory(Cleaner cleaner) {
            this.f93312a = cleaner;
        }

        /* JADX INFO: renamed from: a */
        public CloseGuard m87738a(Object obj, int i3, Runnable runnable) {
            return new CloseGuard(obj, i3, this.f93312a, runnable, zzss.zzb("common"));
        }
    }

    CloseGuard(Object obj, final int i3, Cleaner cleaner, final Runnable runnable, final zzsh zzshVar) {
        this.f93310c = obj.toString();
        this.f93311d = cleaner.m87735b(obj, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zze
            @Override // java.lang.Runnable
            public final void run() {
                this.f93436b.m87737a(i3, zzshVar, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ void m87737a(int i3, zzsh zzshVar, Runnable runnable) {
        if (!this.f93309b.get()) {
            Log.e("MlKitCloseGuard", String.format(Locale.ENGLISH, "%s has not been closed", this.f93310c));
            zzmw zzmwVar = new zzmw();
            zzmn zzmnVar = new zzmn();
            zzmnVar.zzb(zzmm.zzb(i3));
            zzmwVar.zzh(zzmnVar.zzc());
            zzshVar.zzd(zzsk.zzf(zzmwVar), zzmv.HANDLE_LEAKED);
        }
        runnable.run();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f93309b.set(true);
        this.f93311d.mo87736a();
    }
}

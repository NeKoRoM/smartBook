package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class zzf extends com.google.android.play.core.review.internal.zzj {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f85715c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ zzi f85716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzf(zzi zziVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f85715c = taskCompletionSource2;
        this.f85716d = zziVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    /* JADX INFO: renamed from: a */
    protected final void mo79037a() {
        try {
            com.google.android.play.core.review.internal.zzf zzfVar = (com.google.android.play.core.review.internal.zzf) this.f85716d.f85721a.m79059e();
            String str = this.f85716d.f85722b;
            Bundle bundle = new Bundle();
            Map mapM79069a = zzj.m79069a();
            bundle.putInt("playcore_version_code", ((Integer) mapM79069a.get("java")).intValue());
            if (mapM79069a.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapM79069a.get("native")).intValue());
            }
            if (mapM79069a.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapM79069a.get("unity")).intValue());
            }
            zzi zziVar = this.f85716d;
            zzfVar.mo79030g0(str, bundle, new zzh(zziVar, this.f85715c, zziVar.f85722b));
        } catch (RemoteException e3) {
            zzi.f85720c.m79034b(e3, "error requesting in-app review for %s", this.f85716d.f85722b);
            this.f85715c.trySetException(new RuntimeException(e3));
        }
    }
}

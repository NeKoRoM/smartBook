package com.google.mlkit.common.sdkinternal.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_common.zzmu;
import com.google.android.gms.internal.mlkit_common.zzna;
import com.google.android.gms.internal.mlkit_common.zzry;
import com.google.android.gms.internal.mlkit_common.zzsh;
import com.google.android.gms.internal.mlkit_common.zzsi;
import com.google.android.gms.internal.mlkit_common.zzsj;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;

/* JADX INFO: loaded from: classes14.dex */
@WorkerThread
final class zzc extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private final long f93429a;

    /* JADX INFO: renamed from: b */
    private final TaskCompletionSource f93430b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ RemoteModelDownloadManager f93431c;

    /* synthetic */ zzc(RemoteModelDownloadManager remoteModelDownloadManager, long j3, TaskCompletionSource taskCompletionSource, zzb zzbVar) {
        this.f93431c = remoteModelDownloadManager;
        this.f93429a = j3;
        this.f93430b = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("extra_download_id", -1L);
        if (longExtra != this.f93429a) {
            return;
        }
        RemoteModelDownloadManager remoteModelDownloadManager = this.f93431c;
        Integer numM87840e = remoteModelDownloadManager.m87840e();
        synchronized (remoteModelDownloadManager) {
            try {
                this.f93431c.f93408c.m87754b().unregisterReceiver(this);
            } catch (IllegalArgumentException e3) {
                RemoteModelDownloadManager.f93404m.m74625w("ModelDownloadManager", "Exception thrown while trying to unregister the broadcast receiver for the download", e3);
            }
            this.f93431c.f93406a.remove(this.f93429a);
            this.f93431c.f93407b.remove(this.f93429a);
        }
        if (numM87840e != null) {
            if (numM87840e.intValue() == 16) {
                RemoteModelDownloadManager remoteModelDownloadManager2 = this.f93431c;
                zzsh zzshVar = remoteModelDownloadManager2.f93412g;
                zzry zzryVarZzg = zzsk.zzg();
                RemoteModel remoteModel = remoteModelDownloadManager2.f93410e;
                Long lValueOf = Long.valueOf(longExtra);
                zzshVar.zze(zzryVarZzg, remoteModel, false, remoteModelDownloadManager2.m87841f(lValueOf));
                this.f93430b.setException(this.f93431c.m87832v(lValueOf));
                return;
            }
            if (numM87840e.intValue() == 8) {
                RemoteModelDownloadManager remoteModelDownloadManager3 = this.f93431c;
                zzsh zzshVar2 = remoteModelDownloadManager3.f93412g;
                zzry zzryVarZzg2 = zzsk.zzg();
                RemoteModel remoteModel2 = remoteModelDownloadManager3.f93410e;
                zzsi zzsiVarZzh = zzsj.zzh();
                zzsiVarZzh.zzb(zzmu.NO_ERROR);
                zzsiVarZzh.zze(true);
                zzsiVarZzh.zzd(this.f93431c.f93410e.m87727d());
                zzsiVarZzh.zza(zzna.SUCCEEDED);
                zzshVar2.zzg(zzryVarZzg2, remoteModel2, zzsiVarZzh.zzh());
                this.f93430b.setResult(null);
                return;
            }
        }
        RemoteModelDownloadManager remoteModelDownloadManager4 = this.f93431c;
        remoteModelDownloadManager4.f93412g.zze(zzsk.zzg(), remoteModelDownloadManager4.f93410e, false, 0);
        this.f93430b.setException(new MlKitException("Model downloading failed", 13));
    }
}

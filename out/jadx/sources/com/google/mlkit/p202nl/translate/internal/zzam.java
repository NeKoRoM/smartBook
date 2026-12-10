package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zznh;
import com.google.android.gms.internal.mlkit_translate.zzoe;
import com.google.android.gms.internal.mlkit_translate.zzoq;
import com.google.android.gms.internal.mlkit_translate.zzor;
import com.google.android.gms.internal.mlkit_translate.zzoz;
import com.google.android.gms.internal.mlkit_translate.zzuy;
import com.google.android.gms.internal.mlkit_translate.zzvd;
import com.google.android.gms.internal.mlkit_translate.zzvl;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;

/* JADX INFO: loaded from: classes11.dex */
public final class zzam implements RemoteModelManagerInterface {

    /* JADX INFO: renamed from: a */
    private final zzuy f93577a = zzvl.zzb("translate");

    /* JADX INFO: renamed from: b */
    private final zzz f93578b;

    /* JADX INFO: renamed from: c */
    private final Task f93579c;

    public zzam(zzz zzzVar, zzp zzpVar) {
        this.f93578b = zzzVar;
        this.f93579c = zzpVar.m87803d();
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Task mo87716a(RemoteModel remoteModel) {
        final TranslateRemoteModel translateRemoteModel = (TranslateRemoteModel) remoteModel;
        return translateRemoteModel.m87877f().equals("en") ? Tasks.forResult(null) : this.f93579c.continueWith(MLTaskExecutor.m87743f(), new Continuation() { // from class: com.google.mlkit.nl.translate.internal.zzak
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f93574a.m87922d(translateRemoteModel, task);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.nl.translate.internal.zzal
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f93576a.m87923e(task);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Task m87920b(TranslateRemoteModel translateRemoteModel, DownloadConditions downloadConditions, Task task) {
        return this.f93578b.m87980a(translateRemoteModel, true).m87902b(downloadConditions);
    }

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Boolean m87921c(TranslateRemoteModel translateRemoteModel, Task task) {
        return Boolean.valueOf(this.f93578b.m87980a(translateRemoteModel, false).m87906f());
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Void m87922d(TranslateRemoteModel translateRemoteModel, Task task) {
        this.f93578b.m87980a(translateRemoteModel, true).m87905e();
        return null;
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ void m87923e(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        zzor zzorVar = new zzor();
        zznh zznhVar = new zznh();
        zznhVar.zzb(zzoz.BASE_TRANSLATE);
        zznhVar.zza(Boolean.valueOf(zIsSuccessful));
        zzorVar.zzf(zznhVar.zzc());
        this.f93577a.zzd(zzvd.zzf(zzorVar), zzoq.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    /* JADX INFO: renamed from: f */
    final /* synthetic */ void m87924f(Task task) {
        Boolean bool = (Boolean) task.getResult();
        bool.booleanValue();
        zzor zzorVar = new zzor();
        zzoe zzoeVar = new zzoe();
        zzoeVar.zzb(zzoz.BASE_TRANSLATE);
        zzoeVar.zza(bool);
        zzorVar.zzh(zzoeVar.zzc());
        this.f93577a.zzd(zzvd.zzf(zzorVar), zzoq.REMOTE_MODEL_IS_DOWNLOADED);
    }
}

package com.google.mlkit.common.internal.model;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzlm;
import com.google.android.gms.internal.mlkit_common.zzmh;
import com.google.android.gms.internal.mlkit_common.zzmv;
import com.google.android.gms.internal.mlkit_common.zzmw;
import com.google.android.gms.internal.mlkit_common.zzne;
import com.google.android.gms.internal.mlkit_common.zzsh;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.internal.mlkit_common.zzss;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;

/* JADX INFO: loaded from: classes9.dex */
public final class zzg implements RemoteModelManagerInterface {

    /* JADX INFO: renamed from: a */
    private final MlKitContext f93287a;

    /* JADX INFO: renamed from: b */
    private final zzsh f93288b;

    public zzg(MlKitContext mlKitContext) {
        zzsh zzshVarZzb = zzss.zzb("common");
        this.f93287a = mlKitContext;
        this.f93288b = zzshVarZzb;
    }

    /* JADX INFO: renamed from: f */
    private final RemoteModelDownloadManager m87715f(CustomRemoteModel customRemoteModel) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.f93287a, customRemoteModel, null, new ModelFileHelper(this.f93287a), new zza(this.f93287a, customRemoteModel.mo87728e()));
        MlKitContext mlKitContext = this.f93287a;
        return RemoteModelDownloadManager.m87822g(this.f93287a, customRemoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.m87753a(ModelInfoRetrieverInterop.class));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Task mo87716a(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        MLTaskExecutor.m87743f().execute(new Runnable() { // from class: com.google.mlkit.common.internal.model.zzb
            @Override // java.lang.Runnable
            public final void run() {
                this.f93279b.m87718c(customRemoteModel, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.mlkit.common.internal.model.zzc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f93282a.m87719d(task);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Boolean m87717b(CustomRemoteModel customRemoteModel) {
        return Boolean.valueOf(m87715f(customRemoteModel).m87842h());
    }

    /* JADX INFO: renamed from: c */
    final /* synthetic */ void m87718c(CustomRemoteModel customRemoteModel, TaskCompletionSource taskCompletionSource) {
        try {
            new ModelFileHelper(this.f93287a).m87808a(ModelType.CUSTOM, (String) Preconditions.checkNotNull(customRemoteModel.m87725b()));
            taskCompletionSource.setResult(null);
        } catch (RuntimeException e3) {
            taskCompletionSource.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e3));
        }
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ void m87719d(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        zzmw zzmwVar = new zzmw();
        zzlm zzlmVar = new zzlm();
        zzlmVar.zzb(zzne.CUSTOM);
        zzlmVar.zza(Boolean.valueOf(zIsSuccessful));
        zzmwVar.zze(zzlmVar.zzc());
        this.f93288b.zzd(zzsk.zzf(zzmwVar), zzmv.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ void m87720e(Task task) {
        Boolean bool = (Boolean) task.getResult();
        bool.booleanValue();
        zzmw zzmwVar = new zzmw();
        zzmh zzmhVar = new zzmh();
        zzmhVar.zzb(zzne.CUSTOM);
        zzmhVar.zza(bool);
        zzmwVar.zzg(zzmhVar.zzc());
        this.f93288b.zzd(zzsk.zzf(zzmwVar), zzmv.REMOTE_MODEL_IS_DOWNLOADED);
    }
}

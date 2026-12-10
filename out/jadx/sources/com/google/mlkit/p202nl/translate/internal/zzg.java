package com.google.mlkit.p202nl.translate.internal;

import android.app.DownloadManager;
import android.content.Context;
import com.google.android.gms.internal.mlkit_translate.zztc;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;

/* JADX INFO: loaded from: classes9.dex */
public final class zzg {

    /* JADX INFO: renamed from: a */
    private final MlKitContext f93592a;

    /* JADX INFO: renamed from: b */
    private final Context f93593b;

    /* JADX INFO: renamed from: c */
    private final zzq f93594c;

    /* JADX INFO: renamed from: d */
    private final zzae f93595d;

    /* JADX INFO: renamed from: e */
    private final ModelFileHelper f93596e;

    /* JADX INFO: renamed from: f */
    private final SharedPrefManager f93597f;

    public zzg(MlKitContext mlKitContext, Context context, zzq zzqVar, zzae zzaeVar, ModelFileHelper modelFileHelper, SharedPrefManager sharedPrefManager) {
        this.f93592a = mlKitContext;
        this.f93593b = context;
        this.f93594c = zzqVar;
        this.f93595d = zzaeVar;
        this.f93596e = modelFileHelper;
        this.f93597f = sharedPrefManager;
    }

    /* JADX INFO: renamed from: a */
    public final zzh m87928a(TranslateRemoteModel translateRemoteModel) {
        String[] strArrSplit = translateRemoteModel.mo87728e().split("_");
        zztc zztcVar = new zztc();
        zztcVar.zza(strArrSplit[0]);
        zztcVar.zzb(strArrSplit[1]);
        zzs zzsVarM87946a = this.f93594c.m87946a(zztcVar.zzc());
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.f93592a, translateRemoteModel, null, this.f93596e, new zzaf(this.f93592a, zzac.m87908b(translateRemoteModel.m87877f())));
        zzt zztVar = new zzt(zzsVarM87946a);
        DownloadManager downloadManager = (DownloadManager) this.f93593b.getSystemService("download");
        zzb zzbVar = new zzb();
        return new zzh(this.f93593b, remoteModelFileManager, translateRemoteModel, this.f93595d, zzsVarM87946a, zztVar, downloadManager, this.f93596e, this.f93597f, zzbVar);
    }
}

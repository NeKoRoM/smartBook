package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zzd implements SuccessContinuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RemoteModelDownloadManager f93283a;

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        return this.f93283a.m87836a();
    }
}

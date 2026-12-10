package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public interface RemoteModelManagerInterface<RemoteT extends RemoteModel> {
    /* JADX INFO: renamed from: a */
    Task mo87716a(RemoteModel remoteModel);
}

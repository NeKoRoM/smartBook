package com.google.firebase.iid.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface FirebaseInstanceIdInternal {

    @KeepForSdk
    public interface NewTokenListener {
    }

    /* JADX INFO: renamed from: a */
    Task m85070a();

    /* JADX INFO: renamed from: b */
    void m85071b(NewTokenListener newTokenListener);

    String getToken();
}

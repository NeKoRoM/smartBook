package com.google.firebase.auth.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.internal.InternalTokenProvider;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public interface InternalAuthProvider extends InternalTokenProvider {
    /* JADX INFO: renamed from: a */
    Task m82438a(boolean z2);

    /* JADX INFO: renamed from: b */
    void m82439b(IdTokenListener idTokenListener);
}

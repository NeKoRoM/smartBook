package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.inject.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class ExecutorSelector {

    /* JADX INFO: renamed from: a */
    private final Provider f93314a;

    public ExecutorSelector(Provider provider) {
        this.f93314a = provider;
    }

    /* JADX INFO: renamed from: a */
    public Executor m87741a(Executor executor) {
        return executor != null ? executor : (Executor) this.f93314a.get();
    }
}

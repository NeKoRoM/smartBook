package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes7.dex */
class GetAuthTokenListener implements StateListener {

    /* JADX INFO: renamed from: a */
    private final Utils f91023a;

    /* JADX INFO: renamed from: b */
    private final TaskCompletionSource f91024b;

    public GetAuthTokenListener(Utils utils, TaskCompletionSource taskCompletionSource) {
        this.f91023a = utils;
        this.f91024b = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.StateListener
    /* JADX INFO: renamed from: a */
    public boolean mo85115a(Exception exc) {
        this.f91024b.trySetException(exc);
        return true;
    }

    @Override // com.google.firebase.installations.StateListener
    /* JADX INFO: renamed from: b */
    public boolean mo85116b(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.m85163k() || this.f91023a.m85128f(persistedInstallationEntry)) {
            return false;
        }
        this.f91024b.setResult(InstallationTokenResult.m85117a().mo85076b(persistedInstallationEntry.mo85130b()).mo85078d(persistedInstallationEntry.mo85131c()).mo85077c(persistedInstallationEntry.mo85136h()).mo85075a());
        return true;
    }
}

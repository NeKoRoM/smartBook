package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.local.PersistedInstallationEntry;

/* JADX INFO: loaded from: classes9.dex */
class GetIdListener implements StateListener {

    /* JADX INFO: renamed from: a */
    final TaskCompletionSource f91025a;

    public GetIdListener(TaskCompletionSource taskCompletionSource) {
        this.f91025a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.StateListener
    /* JADX INFO: renamed from: a */
    public boolean mo85115a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.StateListener
    /* JADX INFO: renamed from: b */
    public boolean mo85116b(PersistedInstallationEntry persistedInstallationEntry) {
        if (!persistedInstallationEntry.m85164l() && !persistedInstallationEntry.m85163k() && !persistedInstallationEntry.m85161i()) {
            return false;
        }
        this.f91025a.trySetResult(persistedInstallationEntry.mo85132d());
        return true;
    }
}

package com.google.android.play.core.appupdate;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.install.InstallException;

/* JADX INFO: loaded from: classes14.dex */
final class zzq extends zzo {

    /* JADX INFO: renamed from: f */
    private final String f85609f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ zzr f85610g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzq(zzr zzrVar, TaskCompletionSource taskCompletionSource, String str) {
        super(zzrVar, new com.google.android.play.core.appupdate.internal.zzm("OnRequestInstallCallback"), taskCompletionSource);
        this.f85610g = zzrVar;
        this.f85609f = str;
    }

    @Override // com.google.android.play.core.appupdate.zzo, com.google.android.play.core.appupdate.internal.zzh
    /* JADX INFO: renamed from: r */
    public final void mo78938r(Bundle bundle) {
        super.mo78938r(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f85607c.trySetException(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.f85607c.trySetResult(zzr.m78991e(this.f85610g, bundle, this.f85609f));
        }
    }
}

package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.google.android.play.core.common.IntentSenderForResultStarter;

/* JADX INFO: loaded from: classes13.dex */
final class zzf implements IntentSenderForResultStarter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Activity f85588a;

    zzf(zzg zzgVar, Activity activity) {
        this.f85588a = activity;
    }

    @Override // com.google.android.play.core.common.IntentSenderForResultStarter
    /* JADX INFO: renamed from: a */
    public final void mo78984a(IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) throws IntentSender.SendIntentException {
        this.f85588a.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6, bundle);
    }
}

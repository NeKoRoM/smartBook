package com.google.android.play.core.ktx;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
final /* synthetic */ class AppUpdateManagerKtxKt$startUpdateFlowForResult$1 implements IntentSenderForResultStarter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Fragment f85659a;

    @Override // com.google.android.play.core.common.IntentSenderForResultStarter
    /* JADX INFO: renamed from: a */
    public final void mo78984a(IntentSender p2, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.m151744j(p2, "p0");
        this.f85659a.startIntentSenderForResult(p2, i3, intent, i4, i5, i6, bundle);
    }
}

package com.google.ads.mediation;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
final class zzd extends FullScreenContentCallback {

    /* JADX INFO: renamed from: b */
    final AbstractAdViewAdapter f72722b;

    /* JADX INFO: renamed from: c */
    final MediationInterstitialListener f72723c;

    public zzd(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f72722b = abstractAdViewAdapter;
        this.f72723c = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f72723c.onAdClosed(this.f72722b);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f72723c.onAdOpened(this.f72722b);
    }
}

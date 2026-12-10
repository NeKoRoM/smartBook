package com.unity3d.scar.adapter.common;

import android.app.Activity;
import android.content.Context;
import android.widget.RelativeLayout;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.common.scarads.UnityAdFormat;
import com.unity3d.scar.adapter.common.signals.ISignalCollectionListener;

/* JADX INFO: loaded from: classes4.dex */
public interface IScarAdapter {
    /* JADX INFO: renamed from: a */
    void mo119755a(Context context, boolean z2, ISignalCollectionListener iSignalCollectionListener);

    /* JADX INFO: renamed from: b */
    void mo119756b(Context context, String str, UnityAdFormat unityAdFormat, ISignalCollectionListener iSignalCollectionListener);

    /* JADX INFO: renamed from: c */
    void mo119757c(Activity activity, String str, String str2);

    /* JADX INFO: renamed from: d */
    void mo119758d(Context context, RelativeLayout relativeLayout, ScarAdMetadata scarAdMetadata, int i3, int i4, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper);

    /* JADX INFO: renamed from: e */
    void mo119759e(Context context, ScarAdMetadata scarAdMetadata, IScarRewardedAdListenerWrapper iScarRewardedAdListenerWrapper);

    /* JADX INFO: renamed from: f */
    void mo119760f(Context context, ScarAdMetadata scarAdMetadata, IScarInterstitialAdListenerWrapper iScarInterstitialAdListenerWrapper);
}

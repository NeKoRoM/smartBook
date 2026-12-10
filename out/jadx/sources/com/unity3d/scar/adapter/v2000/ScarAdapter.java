package com.unity3d.scar.adapter.v2000;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarAdapter;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.IScarInterstitialAdListenerWrapper;
import com.unity3d.scar.adapter.common.IScarRewardedAdListenerWrapper;
import com.unity3d.scar.adapter.common.ScarAdapterBase;
import com.unity3d.scar.adapter.common.Utils;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.common.signals.SignalsStorage;
import com.unity3d.scar.adapter.v2000.scarads.ScarBannerAd;
import com.unity3d.scar.adapter.v2000.scarads.ScarInterstitialAd;
import com.unity3d.scar.adapter.v2000.scarads.ScarRewardedAd;
import com.unity3d.scar.adapter.v2000.signals.SignalsCollector;

/* JADX INFO: loaded from: classes5.dex */
public class ScarAdapter extends ScarAdapterBase implements IScarAdapter {

    /* JADX INFO: renamed from: e */
    private SignalsStorage f131359e;

    public ScarAdapter(IAdsErrorHandler iAdsErrorHandler) {
        super(iAdsErrorHandler);
        SignalsStorage signalsStorage = new SignalsStorage();
        this.f131359e = signalsStorage;
        this.f131330a = new SignalsCollector(signalsStorage);
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: d */
    public void mo119758d(Context context, RelativeLayout relativeLayout, ScarAdMetadata scarAdMetadata, int i3, int i4, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        final ScarBannerAd scarBannerAd = new ScarBannerAd(context, (QueryInfo) this.f131359e.m119782a(scarAdMetadata.m119767c()), relativeLayout, scarAdMetadata, i3, i4, this.f131333d, iScarBannerAdListenerWrapper);
        Utils.m119761a(new Runnable() { // from class: com.unity3d.scar.adapter.v2000.ScarAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                scarBannerAd.m119786a(null);
            }
        });
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: e */
    public void mo119759e(Context context, final ScarAdMetadata scarAdMetadata, IScarRewardedAdListenerWrapper iScarRewardedAdListenerWrapper) {
        final ScarRewardedAd scarRewardedAd = new ScarRewardedAd(context, (QueryInfo) this.f131359e.m119782a(scarAdMetadata.m119767c()), scarAdMetadata, this.f131333d, iScarRewardedAdListenerWrapper);
        Utils.m119761a(new Runnable() { // from class: com.unity3d.scar.adapter.v2000.ScarAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                scarRewardedAd.m119786a(new IScarLoadListener() { // from class: com.unity3d.scar.adapter.v2000.ScarAdapter.2.1
                    @Override // com.unity3d.scar.adapter.common.scarads.IScarLoadListener
                    public void onAdLoaded() {
                    }
                });
            }
        });
    }

    @Override // com.unity3d.scar.adapter.common.IScarAdapter
    /* JADX INFO: renamed from: f */
    public void mo119760f(Context context, final ScarAdMetadata scarAdMetadata, IScarInterstitialAdListenerWrapper iScarInterstitialAdListenerWrapper) {
        final ScarInterstitialAd scarInterstitialAd = new ScarInterstitialAd(context, (QueryInfo) this.f131359e.m119782a(scarAdMetadata.m119767c()), scarAdMetadata, this.f131333d, iScarInterstitialAdListenerWrapper);
        Utils.m119761a(new Runnable() { // from class: com.unity3d.scar.adapter.v2000.ScarAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                scarInterstitialAd.m119786a(new IScarLoadListener() { // from class: com.unity3d.scar.adapter.v2000.ScarAdapter.1.1
                    @Override // com.unity3d.scar.adapter.common.scarads.IScarLoadListener
                    public void onAdLoaded() {
                    }
                });
            }
        });
    }
}

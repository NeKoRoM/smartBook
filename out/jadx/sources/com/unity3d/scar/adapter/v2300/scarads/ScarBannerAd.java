package com.unity3d.scar.adapter.v2300.scarads;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2300.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes6.dex */
public class ScarBannerAd extends ScarAdBase<AdView> {

    /* JADX INFO: renamed from: g */
    private RelativeLayout f131467g;

    /* JADX INFO: renamed from: h */
    private int f131468h;

    /* JADX INFO: renamed from: i */
    private int f131469i;

    /* JADX INFO: renamed from: j */
    private AdView f131470j;

    public ScarBannerAd(Context context, RelativeLayout relativeLayout, AdRequestFactory adRequestFactory, ScarAdMetadata scarAdMetadata, int i3, int i4, IAdsErrorHandler iAdsErrorHandler, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        super(context, scarAdMetadata, adRequestFactory, iAdsErrorHandler);
        this.f131467g = relativeLayout;
        this.f131468h = i3;
        this.f131469i = i4;
        this.f131470j = new AdView(this.f131461b);
        this.f131464e = new ScarBannerAdListener(iScarBannerAdListenerWrapper, this);
    }

    @Override // com.unity3d.scar.adapter.v2300.scarads.ScarAdBase
    /* JADX INFO: renamed from: b */
    protected void mo119833b(AdRequest adRequest, IScarLoadListener iScarLoadListener) {
        AdView adView;
        RelativeLayout relativeLayout = this.f131467g;
        if (relativeLayout == null || (adView = this.f131470j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f131470j.setAdSize(new AdSize(this.f131468h, this.f131469i));
        this.f131470j.setAdUnitId(this.f131462c.m119766b());
        this.f131470j.setAdListener(((ScarBannerAdListener) this.f131464e).m119839d());
        this.f131470j.loadAd(adRequest);
    }

    /* JADX INFO: renamed from: d */
    public void m119836d() {
        AdView adView;
        RelativeLayout relativeLayout = this.f131467g;
        if (relativeLayout == null || (adView = this.f131470j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }
}

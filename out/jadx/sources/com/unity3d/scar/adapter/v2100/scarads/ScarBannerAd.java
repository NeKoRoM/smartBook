package com.unity3d.scar.adapter.v2100.scarads;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;
import com.unity3d.scar.adapter.v2100.requests.AdRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class ScarBannerAd extends ScarAdBase<AdView> {

    /* JADX INFO: renamed from: g */
    private RelativeLayout f131422g;

    /* JADX INFO: renamed from: h */
    private int f131423h;

    /* JADX INFO: renamed from: i */
    private int f131424i;

    /* JADX INFO: renamed from: j */
    private AdView f131425j;

    public ScarBannerAd(Context context, RelativeLayout relativeLayout, AdRequestFactory adRequestFactory, ScarAdMetadata scarAdMetadata, int i3, int i4, IAdsErrorHandler iAdsErrorHandler, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        super(context, scarAdMetadata, adRequestFactory, iAdsErrorHandler);
        this.f131422g = relativeLayout;
        this.f131423h = i3;
        this.f131424i = i4;
        this.f131425j = new AdView(this.f131416b);
        this.f131419e = new ScarBannerAdListener(iScarBannerAdListenerWrapper, this);
    }

    @Override // com.unity3d.scar.adapter.v2100.scarads.ScarAdBase
    /* JADX INFO: renamed from: b */
    protected void mo119810b(AdRequest adRequest, IScarLoadListener iScarLoadListener) {
        AdView adView;
        RelativeLayout relativeLayout = this.f131422g;
        if (relativeLayout == null || (adView = this.f131425j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f131425j.setAdSize(new AdSize(this.f131423h, this.f131424i));
        this.f131425j.setAdUnitId(this.f131417c.m119766b());
        this.f131425j.setAdListener(((ScarBannerAdListener) this.f131419e).m119816d());
        this.f131425j.loadAd(adRequest);
    }

    /* JADX INFO: renamed from: d */
    public void m119813d() {
        AdView adView;
        RelativeLayout relativeLayout = this.f131422g;
        if (relativeLayout == null || (adView = this.f131425j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }
}

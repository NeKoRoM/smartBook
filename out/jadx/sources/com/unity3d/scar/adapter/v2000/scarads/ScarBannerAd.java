package com.unity3d.scar.adapter.v2000.scarads;

import android.content.Context;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.query.QueryInfo;
import com.unity3d.scar.adapter.common.IAdsErrorHandler;
import com.unity3d.scar.adapter.common.IScarBannerAdListenerWrapper;
import com.unity3d.scar.adapter.common.scarads.IScarLoadListener;
import com.unity3d.scar.adapter.common.scarads.ScarAdMetadata;

/* JADX INFO: loaded from: classes7.dex */
public class ScarBannerAd extends ScarAdBase<AdView> {

    /* JADX INFO: renamed from: g */
    private RelativeLayout f131377g;

    /* JADX INFO: renamed from: h */
    private int f131378h;

    /* JADX INFO: renamed from: i */
    private int f131379i;

    /* JADX INFO: renamed from: j */
    private AdView f131380j;

    public ScarBannerAd(Context context, QueryInfo queryInfo, RelativeLayout relativeLayout, ScarAdMetadata scarAdMetadata, int i3, int i4, IAdsErrorHandler iAdsErrorHandler, IScarBannerAdListenerWrapper iScarBannerAdListenerWrapper) {
        super(context, scarAdMetadata, queryInfo, iAdsErrorHandler);
        this.f131377g = relativeLayout;
        this.f131378h = i3;
        this.f131379i = i4;
        this.f131380j = new AdView(this.f131371b);
        this.f131374e = new ScarBannerAdListener(iScarBannerAdListenerWrapper, this);
    }

    @Override // com.unity3d.scar.adapter.v2000.scarads.ScarAdBase
    /* JADX INFO: renamed from: b */
    protected void mo119787b(AdRequest adRequest, IScarLoadListener iScarLoadListener) {
        AdView adView;
        RelativeLayout relativeLayout = this.f131377g;
        if (relativeLayout == null || (adView = this.f131380j) == null) {
            return;
        }
        relativeLayout.addView(adView);
        this.f131380j.setAdSize(new AdSize(this.f131378h, this.f131379i));
        this.f131380j.setAdUnitId(this.f131372c.m119766b());
        this.f131380j.setAdListener(((ScarBannerAdListener) this.f131374e).m119793d());
        this.f131380j.loadAd(adRequest);
    }

    /* JADX INFO: renamed from: d */
    public void m119790d() {
        AdView adView;
        RelativeLayout relativeLayout = this.f131377g;
        if (relativeLayout == null || (adView = this.f131380j) == null) {
            return;
        }
        relativeLayout.removeView(adView);
    }
}

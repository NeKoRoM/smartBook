package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import com.applovin.impl.AbstractActivityC4132ad;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4210bd;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5137tm;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.C5388R;

/* JADX INFO: loaded from: classes8.dex */
public class MaxHybridNativeAdActivity extends AbstractActivityC4132ad {

    /* JADX INFO: renamed from: f */
    private MaxNativeAdView f60989f;

    /* JADX INFO: renamed from: com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity$a */
    /* JADX INFO: loaded from: classes9.dex */
    class RunnableC5376a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MaxNativeAd f60990a;

        RunnableC5376a(MaxNativeAd maxNativeAd) {
            this.f60990a = maxNativeAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f60990a.prepareForInteraction(MaxHybridNativeAdActivity.this.f60989f.getClickableViews(), MaxHybridNativeAdActivity.this.f60989f)) {
                return;
            }
            this.f60990a.prepareViewForInteraction(MaxHybridNativeAdActivity.this.f60989f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m54562a(C4210bd c4210bd, MaxNativeAd maxNativeAd, C5018j c5018j, MaxAdapterListener maxAdapterListener) {
        super.m45857a(c4210bd, c5018j, maxAdapterListener);
        MaxNativeAdView maxNativeAdView = new MaxNativeAdView(maxNativeAd, new MaxNativeAdViewBinder.Builder(C5388R.layout.max_hybrid_native_ad_view).setTitleTextViewId(C5388R.id.applovin_native_title_text_view).setBodyTextViewId(C5388R.id.applovin_native_body_text_view).setAdvertiserTextViewId(C5388R.id.applovin_native_advertiser_text_view).setIconImageViewId(C5388R.id.applovin_native_icon_image_view).setMediaContentViewGroupId(C5388R.id.applovin_native_media_content_view).setOptionsContentViewGroupId(C5388R.id.applovin_native_options_view).setCallToActionButtonId(C5388R.id.applovin_native_cta_button).build(), this);
        this.f60989f = maxNativeAdView;
        maxNativeAdView.renderCustomNativeAdView(maxNativeAd);
        RunnableC5376a runnableC5376a = new RunnableC5376a(maxNativeAd);
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            runOnUiThread(runnableC5376a);
        } else {
            c5018j.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(c5018j, "MaxHybridNativeAdPrepareForInteraction", runnableC5376a), C5137tm.b.MEDIATION);
        }
    }

    @Override // com.applovin.impl.AbstractActivityC4132ad, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m45856a(this.f60989f, "MaxHybridNativeAdActivity");
    }
}

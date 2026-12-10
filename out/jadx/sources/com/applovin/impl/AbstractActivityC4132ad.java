package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.sdk.C5018j;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;

/* JADX INFO: renamed from: com.applovin.impl.ad */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractActivityC4132ad extends Activity implements ViewOnClickListenerC5349zc.a {

    /* JADX INFO: renamed from: a */
    protected C5018j f52907a;

    /* JADX INFO: renamed from: b */
    protected ViewOnClickListenerC5349zc f52908b;

    /* JADX INFO: renamed from: c */
    protected C4210bd f52909c = new C4210bd(null);

    /* JADX INFO: renamed from: d */
    private MaxAdapterListener f52910d;

    /* JADX INFO: renamed from: a */
    private void m45855a(String str) {
        MaxAdapterError maxAdapterError = new MaxAdapterError(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, "Null hybrid ad view (" + str + ")");
        MaxAdapterListener maxAdapterListener = this.f52910d;
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayFailed(maxAdapterError);
        } else {
            if (!(maxAdapterListener instanceof MaxAppOpenAdapterListener)) {
                throw new IllegalStateException("Failed to fire display failed callback (" + this.f52910d + "): neither interstitial nor app open ad");
            }
            ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayFailed(maxAdapterError);
        }
        finish();
    }

    /* JADX INFO: renamed from: a */
    protected void m45856a(View view, String str) {
        if (view == null) {
            m45855a(str);
            return;
        }
        ((ViewGroup) findViewById(R.id.content)).addView(view);
        this.f52908b.bringToFront();
        MaxAdapterListener maxAdapterListener = this.f52910d;
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayed();
            return;
        }
        if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
            ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayed();
            return;
        }
        throw new IllegalStateException("Failed to fire display callback (" + this.f52910d + "): neither interstitial nor app open ad");
    }

    /* JADX INFO: renamed from: a */
    protected void m45857a(C4210bd c4210bd, C5018j c5018j, MaxAdapterListener maxAdapterListener) {
        this.f52907a = c5018j;
        this.f52909c = c4210bd;
        this.f52910d = maxAdapterListener;
    }

    @Override // com.applovin.impl.ViewOnClickListenerC5349zc.a
    /* JADX INFO: renamed from: a */
    public void mo45858a(ViewOnClickListenerC5349zc viewOnClickListenerC5349zc) {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(16777216);
        getWindow().addFlags(128);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
        viewGroup.setBackgroundColor(this.f52909c.m46537a());
        C5018j c5018j = this.f52907a;
        AbstractC4895r.m50935a(c5018j != null ? ((Boolean) c5018j.m52027a(C5097sj.f59105z2)).booleanValue() : true, this);
        ViewOnClickListenerC5349zc viewOnClickListenerC5349zc = new ViewOnClickListenerC5349zc(this.f52909c, this);
        this.f52908b = viewOnClickListenerC5349zc;
        viewOnClickListenerC5349zc.setListener(this);
        this.f52908b.setVisibility(4);
        viewGroup.addView(this.f52908b);
        AbstractC5363zq.m54536a(this.f52908b, this.f52909c.m46538b());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MaxAdapterListener maxAdapterListener = this.f52910d;
        if (maxAdapterListener != null) {
            if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
                ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdHidden();
            } else {
                if (!(maxAdapterListener instanceof MaxAppOpenAdapterListener)) {
                    throw new IllegalStateException("Failed to fire hidden callback (" + this.f52910d + "): neither interstitial nor app open ad");
                }
                ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdHidden();
            }
        }
        super.onDestroy();
    }
}

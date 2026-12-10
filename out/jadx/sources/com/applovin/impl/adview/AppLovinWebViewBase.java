package com.applovin.impl.adview;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* JADX INFO: loaded from: classes8.dex */
public class AppLovinWebViewBase extends WebView {
    public AppLovinWebViewBase(Context context) {
        super(context);
    }

    protected void applySettings(AbstractC4963b abstractC4963b) {
        Boolean boolM46035m;
        loadUrl(AndroidWebViewClient.BLANK_PAGE);
        int iM51792v0 = abstractC4963b.m51792v0();
        if (iM51792v0 >= 0) {
            setLayerType(iM51792v0, null);
        }
        if (AbstractC5340z3.m54350d()) {
            getSettings().setMediaPlaybackRequiresUserGesture(abstractC4963b.m51702H());
        }
        if (AbstractC5340z3.m54351e() && abstractC4963b.m51708L0()) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        C4160m c4160mM51794w0 = abstractC4963b.m51794w0();
        if (c4160mM51794w0 != null) {
            WebSettings settings = getSettings();
            WebSettings.PluginState pluginStateM46024b = c4160mM51794w0.m46024b();
            if (pluginStateM46024b != null) {
                settings.setPluginState(pluginStateM46024b);
            }
            Boolean boolM46027e = c4160mM51794w0.m46027e();
            if (boolM46027e != null) {
                settings.setAllowFileAccess(boolM46027e.booleanValue());
            }
            Boolean boolM46031i = c4160mM51794w0.m46031i();
            if (boolM46031i != null) {
                settings.setLoadWithOverviewMode(boolM46031i.booleanValue());
            }
            Boolean boolM46039q = c4160mM51794w0.m46039q();
            if (boolM46039q != null) {
                settings.setUseWideViewPort(boolM46039q.booleanValue());
            }
            Boolean boolM46026d = c4160mM51794w0.m46026d();
            if (boolM46026d != null) {
                settings.setAllowContentAccess(boolM46026d.booleanValue());
            }
            Boolean boolM46038p = c4160mM51794w0.m46038p();
            if (boolM46038p != null) {
                settings.setBuiltInZoomControls(boolM46038p.booleanValue());
            }
            Boolean boolM46030h = c4160mM51794w0.m46030h();
            if (boolM46030h != null) {
                settings.setDisplayZoomControls(boolM46030h.booleanValue());
            }
            Boolean boolM46034l = c4160mM51794w0.m46034l();
            if (boolM46034l != null) {
                settings.setSaveFormData(boolM46034l.booleanValue());
            }
            Boolean boolM46025c = c4160mM51794w0.m46025c();
            if (boolM46025c != null) {
                settings.setGeolocationEnabled(boolM46025c.booleanValue());
            }
            Boolean boolM46032j = c4160mM51794w0.m46032j();
            if (boolM46032j != null) {
                settings.setNeedInitialFocus(boolM46032j.booleanValue());
            }
            Boolean boolM46028f = c4160mM51794w0.m46028f();
            if (boolM46028f != null) {
                settings.setAllowFileAccessFromFileURLs(boolM46028f.booleanValue());
            }
            Boolean boolM46029g = c4160mM51794w0.m46029g();
            if (boolM46029g != null) {
                settings.setAllowUniversalAccessFromFileURLs(boolM46029g.booleanValue());
            }
            Boolean boolM46037o = c4160mM51794w0.m46037o();
            if (boolM46037o != null) {
                settings.setLoadsImagesAutomatically(boolM46037o.booleanValue());
            }
            Boolean boolM46036n = c4160mM51794w0.m46036n();
            if (boolM46036n != null) {
                settings.setBlockNetworkImage(boolM46036n.booleanValue());
            }
            if (AbstractC5340z3.m54352f()) {
                Integer numM46023a = c4160mM51794w0.m46023a();
                if (numM46023a != null) {
                    settings.setMixedContentMode(numM46023a.intValue());
                }
                if (AbstractC5340z3.m54353g()) {
                    Boolean boolM46033k = c4160mM51794w0.m46033k();
                    if (boolM46033k != null) {
                        settings.setOffscreenPreRaster(boolM46033k.booleanValue());
                    }
                    if (!AbstractC5340z3.m54358l() || (boolM46035m = c4160mM51794w0.m46035m()) == null) {
                        return;
                    }
                    settings.setAlgorithmicDarkeningAllowed(boolM46035m.booleanValue());
                }
            }
        }
    }
}

package com.applovin.impl;

import android.os.Bundle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;

/* JADX INFO: renamed from: com.applovin.impl.pc */
/* JADX INFO: loaded from: classes7.dex */
public class C4828pc {

    /* JADX INFO: renamed from: a */
    private final StringBuilder f57367a = new StringBuilder();

    /* JADX INFO: renamed from: a */
    public C4828pc m50660a() {
        this.f57367a.append("\n========================================");
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50661a(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        for (String str : bundle.keySet()) {
            m50667a(str, bundle.get(str));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50662a(AppLovinAdView appLovinAdView) {
        return m50667a("Size", appLovinAdView.getSize().getWidth() + "x" + appLovinAdView.getSize().getHeight()).m50667a("Alpha", Float.valueOf(appLovinAdView.getAlpha())).m50667a("Visibility", AbstractC5363zq.m54534a(appLovinAdView.getVisibility()));
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50663a(AbstractC4360fe abstractC4360fe) {
        return m50667a(AndroidInitializeBoldSDK.MSG_NETWORK, abstractC4360fe.m50515c()).m50667a("Adapter Version", abstractC4360fe.m48010z()).m50667a("Format", abstractC4360fe.getFormat().getLabel()).m50667a("Ad Unit ID", abstractC4360fe.getAdUnitId()).m50667a("Placement", abstractC4360fe.getPlacement()).m50667a("Network Placement", abstractC4360fe.m47984T()).m50667a("Serve ID", abstractC4360fe.m47982R()).m50667a("Creative ID", StringUtils.isValidString(abstractC4360fe.getCreativeId()) ? abstractC4360fe.getCreativeId() : "None").m50667a("Ad Review Creative ID", StringUtils.isValidString(abstractC4360fe.getAdReviewCreativeId()) ? abstractC4360fe.getAdReviewCreativeId() : "None").m50667a("Ad Domain", StringUtils.isValidString(abstractC4360fe.m48006v()) ? abstractC4360fe.m48006v() : "None").m50667a("DSP Name", StringUtils.isValidString(abstractC4360fe.getDspName()) ? abstractC4360fe.getDspName() : "None").m50667a("DSP ID", StringUtils.isValidString(abstractC4360fe.getDspId()) ? abstractC4360fe.getDspId() : "None").m50667a("Server Parameters", abstractC4360fe.m50531l());
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50664a(AbstractC4963b abstractC4963b) {
        boolean z2 = abstractC4963b instanceof C4186aq;
        m50667a("Format", abstractC4963b.getAdZone().m48377d() != null ? abstractC4963b.getAdZone().m48377d().getLabel() : null).m50667a("Ad ID", Long.valueOf(abstractC4963b.getAdIdNumber())).m50667a("Zone ID", abstractC4963b.getAdZone().m48378e()).m50667a("Ad Class", z2 ? "VastAd" : "AdServerAd");
        String dspName = abstractC4963b.getDspName();
        if (StringUtils.isValidString(dspName)) {
            m50667a("DSP Name", dspName);
        }
        if (z2) {
            m50667a("VAST DSP", ((C4186aq) abstractC4963b).m46270t1());
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50665a(C5018j c5018j) {
        return m50667a("Muted", Boolean.valueOf(c5018j.m52058f0().isMuted()));
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50666a(String str) {
        StringBuilder sb = this.f57367a;
        sb.append("\n");
        sb.append(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50667a(String str, Object obj) {
        return m50668a(str, obj, "");
    }

    /* JADX INFO: renamed from: a */
    public C4828pc m50668a(String str, Object obj, String str2) {
        StringBuilder sb = this.f57367a;
        sb.append("\n");
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append(str2);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4828pc m50669b(AbstractC4963b abstractC4963b) {
        m50667a("Target", abstractC4963b.m51759f0()).m50667a("close_style", abstractC4963b.m51777n()).m50668a("close_delay_graphic", Long.valueOf(abstractC4963b.m51781p()), "s");
        if (abstractC4963b instanceof C4961a) {
            C4961a c4961a = (C4961a) abstractC4963b;
            m50667a("HTML", c4961a.m51620l1().substring(0, Math.min(c4961a.m51620l1().length(), 64)));
        }
        if (abstractC4963b.hasVideoUrl()) {
            m50668a("close_delay", Long.valueOf(abstractC4963b.m51776m0()), "s").m50667a("skip_style", abstractC4963b.m51753d0()).m50667a("Streaming", Boolean.valueOf(abstractC4963b.mo46254K0())).m50667a("Video Location", abstractC4963b.mo46256Q()).m50667a("video_button_properties", abstractC4963b.m51773k0());
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4828pc m50670b(String str) {
        this.f57367a.append(str);
        return this;
    }

    public String toString() {
        return this.f57367a.toString();
    }
}

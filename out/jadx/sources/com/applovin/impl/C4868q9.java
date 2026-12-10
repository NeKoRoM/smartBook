package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: renamed from: com.applovin.impl.q9 */
/* JADX INFO: loaded from: classes10.dex */
public class C4868q9 extends AbstractC4751n9 {
    public C4868q9(AbstractC4963b abstractC4963b, Activity activity, C5018j c5018j) {
        super(abstractC4963b, activity, c5018j);
    }

    @Override // com.applovin.impl.AbstractC4751n9
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo50221a(C4149g c4149g) {
        super.mo50221a(c4149g);
    }

    /* JADX INFO: renamed from: a */
    public void m50829a(C4149g c4149g, C4157k c4157k, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.f56879d.addView(appLovinAdView);
        if (c4149g != null) {
            m50222a(this.f56878c.m51774l(), (this.f56878c.m51691A0() ? 3 : 5) | 48, c4149g);
        }
        if (c4157k != null) {
            this.f56879d.addView(c4157k, this.f56880e);
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f56879d);
        } else {
            this.f56877b.setContentView(this.f56879d);
        }
    }
}

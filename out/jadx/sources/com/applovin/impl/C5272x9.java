package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.adview.C4149g;
import com.applovin.impl.adview.C4157k;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.x9 */
/* JADX INFO: loaded from: classes10.dex */
public class C5272x9 extends AbstractC4751n9 {
    public C5272x9(AbstractC4963b abstractC4963b, Activity activity, C5018j c5018j) {
        super(abstractC4963b, activity, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public void m53768a(ImageView imageView, C4149g c4149g, C4149g c4149g2, C4778o c4778o, C4157k c4157k, AppLovinAdView appLovinAdView, ViewGroup viewGroup) {
        this.f56879d.addView(appLovinAdView);
        if (c4149g != null) {
            m50222a(this.f56878c.m51774l(), (this.f56878c.m51705I0() ? 3 : 5) | 48, c4149g);
        }
        if (c4149g2 != null) {
            m50222a(this.f56878c.m51774l(), (this.f56878c.m51691A0() ? 3 : 5) | 48, c4149g2);
        }
        if (imageView != null) {
            int iDpToPx = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59033q2)).intValue());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx, iDpToPx, ((Integer) this.f56876a.m52027a(C5097sj.f59049s2)).intValue());
            int iDpToPx2 = AppLovinSdkUtils.dpToPx(this.f56877b, ((Integer) this.f56876a.m52027a(C5097sj.f59041r2)).intValue());
            layoutParams.setMargins(iDpToPx2, iDpToPx2, iDpToPx2, iDpToPx2);
            this.f56879d.addView(imageView, layoutParams);
        }
        if (c4778o != null) {
            this.f56879d.addView(c4778o, this.f56880e);
        }
        if (c4157k != null) {
            this.f56879d.addView(c4157k, new ViewGroup.LayoutParams(-1, -1));
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f56879d);
        } else {
            this.f56877b.setContentView(this.f56879d);
        }
    }

    @Override // com.applovin.impl.AbstractC4751n9
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo50221a(C4149g c4149g) {
        super.mo50221a(c4149g);
    }
}

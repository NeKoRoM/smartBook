package com.applovin.impl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.impl.adview.C4153i;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.zc */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC5349zc extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private a f60881a;

    /* JADX INFO: renamed from: com.applovin.impl.zc$a */
    /* JADX INFO: loaded from: classes7.dex */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo45858a(ViewOnClickListenerC5349zc viewOnClickListenerC5349zc);
    }

    public ViewOnClickListenerC5349zc(C4210bd c4210bd, Context context) {
        super(context);
        setOnClickListener(this);
        C4153i c4153i = new C4153i(context);
        int iDpToPx = AppLovinSdkUtils.dpToPx(context, c4210bd.m46541e());
        c4153i.setLayoutParams(new FrameLayout.LayoutParams(iDpToPx, iDpToPx, 17));
        c4153i.mo45995a(iDpToPx);
        addView(c4153i);
        int iDpToPx2 = AppLovinSdkUtils.dpToPx(context, c4210bd.m46541e() + (c4210bd.m46539c() * 2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx2, iDpToPx2, 8388661);
        int iDpToPx3 = AppLovinSdkUtils.dpToPx(context, c4210bd.m46542f());
        int iDpToPx4 = AppLovinSdkUtils.dpToPx(context, c4210bd.m46540d());
        layoutParams.setMargins(iDpToPx4, iDpToPx3, iDpToPx4, 0);
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f60881a.mo45858a(this);
    }

    public void setListener(a aVar) {
        this.f60881a = aVar;
    }
}

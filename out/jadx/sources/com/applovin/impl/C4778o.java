package com.applovin.impl;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.o */
/* JADX INFO: loaded from: classes9.dex */
public class C4778o extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private final ProgressBar f57044a;

    public C4778o(Context context, int i3, int i4) {
        RelativeLayout.LayoutParams layoutParams;
        super(context);
        setClickable(false);
        ProgressBar progressBar = new ProgressBar(context, null, i4);
        this.f57044a = progressBar;
        progressBar.setIndeterminate(true);
        progressBar.setClickable(false);
        if (i3 == -2 || i3 == -1) {
            layoutParams = new RelativeLayout.LayoutParams(i3, i3);
        } else {
            int iDpToPx = AppLovinSdkUtils.dpToPx(context, i3);
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        }
        layoutParams.addRule(13);
        progressBar.setLayoutParams(layoutParams);
        addView(progressBar);
    }

    /* JADX INFO: renamed from: a */
    public void m50335a() {
        setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    public void m50336b() {
        setVisibility(8);
    }

    public void setColor(int i3) {
        this.f57044a.getIndeterminateDrawable().setColorFilter(i3, PorterDuff.Mode.SRC_IN);
    }
}

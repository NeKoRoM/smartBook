package com.applovin.mediation.ads;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC4309e0;
import com.applovin.impl.AbstractC5363zq;
import com.applovin.impl.mediation.ads.AbstractC4640a;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.sdk.AppLovinSdk;
import com.json.mediationsdk.impressionData.ImpressionData;

/* JADX INFO: loaded from: classes2.dex */
public class MaxAdView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private MaxAdViewImpl f60976a;

    /* JADX INFO: renamed from: b */
    private View f60977b;

    /* JADX INFO: renamed from: c */
    private int f60978c;

    public MaxAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxAdView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        String strM47407a = AbstractC4309e0.m47407a(context, attributeSet, AppLovinAdView.NAMESPACE, "adUnitId");
        String strM47407a2 = AbstractC4309e0.m47407a(context, attributeSet, AppLovinAdView.NAMESPACE, ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT);
        MaxAdFormat fromString = StringUtils.isValidString(strM47407a2) ? MaxAdFormat.formatFromString(strM47407a2) : AbstractC4309e0.m47405a(context);
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 49);
        if (strM47407a == null) {
            throw new IllegalArgumentException("No ad unit ID specified");
        }
        if (TextUtils.isEmpty(strM47407a)) {
            throw new IllegalArgumentException("Empty ad unit ID specified");
        }
        if (isInEditMode()) {
            m54558a(context);
        } else {
            m54559a(strM47407a, fromString, attributeIntValue, AppLovinSdk.getInstance(context), context);
        }
    }

    public MaxAdView(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat, Context context) {
        this(str, maxAdFormat, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdView(String str, MaxAdFormat maxAdFormat, AppLovinSdk appLovinSdk, Context context) {
        super(context.getApplicationContext());
        AbstractC4640a.logApiCall("MaxAdView", "MaxAdView(adUnitId=" + str + ", adFormat=" + maxAdFormat + ", sdk=" + appLovinSdk + ")");
        m54559a(str, maxAdFormat, 49, appLovinSdk, context);
    }

    public MaxAdView(String str, AppLovinSdk appLovinSdk, Context context) {
        this(str, AbstractC4309e0.m47405a(context), appLovinSdk, context);
    }

    /* JADX INFO: renamed from: a */
    private void m54558a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(-16777216);
        textView.setText("AppLovin MAX Ad");
        textView.setGravity(17);
        addView(textView, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m54559a(String str, MaxAdFormat maxAdFormat, int i3, AppLovinSdk appLovinSdk, Context context) {
        View view = new View(context.getApplicationContext());
        this.f60977b = view;
        view.setBackgroundColor(0);
        addView(this.f60977b);
        this.f60977b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f60978c = getVisibility();
        this.f60976a = new MaxAdViewImpl(str.trim(), maxAdFormat, this, this.f60977b, appLovinSdk.m54599a(), context);
        setGravity(i3);
        if (getBackground() instanceof ColorDrawable) {
            setBackgroundColor(((ColorDrawable) getBackground()).getColor());
        }
        super.setBackgroundColor(0);
    }

    public void destroy() {
        this.f60976a.logApiCall("destroy()");
        this.f60976a.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.f60976a.getAdFormat();
    }

    public String getAdUnitId() {
        return this.f60976a.getAdUnitId();
    }

    public String getPlacement() {
        this.f60976a.logApiCall("getPlacement()");
        return this.f60976a.getPlacement();
    }

    public void loadAd() {
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (isInEditMode()) {
            return;
        }
        this.f60976a.logApiCall("onWindowVisibilityChanged(visibility=" + i3 + ")");
        if (this.f60976a != null && AbstractC5363zq.m54538a(this.f60978c, i3)) {
            this.f60976a.onWindowVisibilityChanged(i3);
        }
        this.f60978c = i3;
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f60976a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f60976a.setAdReviewListener(maxAdReviewListener);
    }

    @Override // android.view.View
    public void setAlpha(float f3) {
        this.f60976a.logApiCall("setAlpha(alpha=" + f3 + ")");
        View view = this.f60977b;
        if (view != null) {
            view.setAlpha(f3);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f60976a.logApiCall("setBackgroundColor(color=" + i3 + ")");
        MaxAdViewImpl maxAdViewImpl = this.f60976a;
        if (maxAdViewImpl != null) {
            maxAdViewImpl.setPublisherBackgroundColor(i3);
        }
        View view = this.f60977b;
        if (view != null) {
            view.setBackgroundColor(i3);
        }
    }

    public void setCustomData(String str) {
        this.f60976a.logApiCall("setCustomData(value=" + str + ")");
        this.f60976a.setCustomData(str);
    }

    public void setExtraParameter(String str, String str2) {
        this.f60976a.logApiCall("setExtraParameter(key=" + str + ", value=" + str2 + ")");
        this.f60976a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdViewAdListener maxAdViewAdListener) {
        this.f60976a.logApiCall("setListener(listener=" + maxAdViewAdListener + ")");
        this.f60976a.setListener(maxAdViewAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f60976a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f60976a.setLocalExtraParameter(str, obj);
    }

    public void setPlacement(String str) {
        this.f60976a.logApiCall("setPlacement(placement=" + str + ")");
        this.f60976a.setPlacement(str);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f60976a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f60976a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f60976a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f60976a.setRevenueListener(maxAdRevenueListener);
    }

    public void startAutoRefresh() {
        this.f60976a.logApiCall("startAutoRefresh()");
        this.f60976a.startAutoRefresh();
    }

    public void stopAutoRefresh() {
        this.f60976a.logApiCall("stopAutoRefresh()");
        this.f60976a.stopAutoRefresh();
    }

    @Override // android.view.View
    @NonNull
    public String toString() {
        MaxAdViewImpl maxAdViewImpl = this.f60976a;
        return maxAdViewImpl != null ? maxAdViewImpl.toString() : "MaxAdView";
    }
}

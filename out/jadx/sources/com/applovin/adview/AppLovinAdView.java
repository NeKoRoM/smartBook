package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.adview.C4133a;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinAdView extends RelativeLayout {
    public static final String NAMESPACE = "http://schemas.applovin.com/android/1.0";

    /* JADX INFO: renamed from: a */
    private C4133a f52453a;

    public AppLovinAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        m45474a(null, null, null, context, attributeSet);
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinAdSize, (String) null, context);
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context);
        m45474a(appLovinAdSize, str, null, context, null);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinSdk, appLovinAdSize, null, context);
    }

    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context.getApplicationContext());
        m45474a(appLovinAdSize, str, appLovinSdk, context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m45473a(AttributeSet attributeSet, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        int iApplyDimension = (int) TypedValue.applyDimension(1, 50.0f, displayMetrics);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(-16777216);
        textView.setText("AppLovin Ad");
        textView.setGravity(17);
        addView(textView, i3, iApplyDimension);
    }

    /* JADX INFO: renamed from: a */
    private void m45474a(AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            m45473a(attributeSet, context);
            return;
        }
        C4133a c4133a = new C4133a();
        this.f52453a = c4133a;
        c4133a.m45926a(this, context, appLovinAdSize, str, appLovinSdk, attributeSet);
    }

    public void destroy() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45937b();
        }
    }

    public C4133a getController() {
        return this.f52453a;
    }

    public AppLovinAdSize getSize() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            return c4133a.m45949m();
        }
        return null;
    }

    public String getZoneId() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            return c4133a.m45950n();
        }
        return null;
    }

    public void loadNextAd() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45916B();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45917C();
        }
        super.onDetachedFromWindow();
    }

    public void pause() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45920F();
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45941c(appLovinAd);
        }
    }

    public void resume() {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45921H();
        }
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45932a(appLovinAdClickListener);
        }
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45933a(appLovinAdDisplayListener);
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45934a(appLovinAdLoadListener);
        }
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45927a(appLovinAdViewEventListener);
        }
    }

    public void setExtraInfo(@NonNull String str, @Nullable Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        C4133a c4133a = this.f52453a;
        if (c4133a != null) {
            c4133a.m45936a(str, obj);
        }
    }

    @Override // android.view.View
    public String toString() {
        return "AppLovinAdView{zoneId='" + getZoneId() + "\", size=" + getSize() + '}';
    }
}

package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.C4186aq;
import com.applovin.impl.C5097sj;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.C5388R;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinMediaView extends FrameLayout {
    protected final ImageView imageView;
    protected final C5030n logger;
    protected final C5018j sdk;

    public AppLovinMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, C5018j c5018j, Context context) {
        super(context);
        setBackgroundColor(-16777216);
        this.sdk = c5018j;
        this.logger = c5018j.m52003I();
        LayoutInflater.from(context).inflate(C5388R.layout.applovin_native_ad_media_view, (ViewGroup) this, true);
        Uri mainImageUri = appLovinNativeAdImpl.getMainImageUri();
        C4186aq vastAd = appLovinNativeAdImpl.getVastAd();
        Uri uriMo46271u0 = vastAd != null ? vastAd.mo46271u0() : null;
        if (mainImageUri == null && uriMo46271u0 == null) {
            throw new IllegalStateException("AppLovin native ad missing image AND video resources");
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (((Boolean) c5018j.m52027a(C5097sj.f58782I2)).booleanValue()) {
            setOnTouchListener(new AppLovinTouchToClickListener(c5018j, C5097sj.f58999m0, context, appLovinNativeAdImpl));
        } else {
            setOnClickListener(appLovinNativeAdImpl);
        }
        ImageView imageView = (ImageView) findViewById(C5388R.id.image_view);
        this.imageView = imageView;
        if (mainImageUri != null) {
            ImageViewUtils.setAndDownscaleImageUri(imageView, mainImageUri);
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
    }

    public void destroy() {
        setOnClickListener(null);
        setOnTouchListener(null);
        removeAllViews();
    }
}

package com.applovin.mediation.nativeAds;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.applovin.impl.mediation.nativeAds.MaxNativeAdImpl;
import com.applovin.mediation.MaxAdFormat;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class MaxNativeAd extends MaxNativeAdImpl {
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final MaxAdFormat format;
    private final MaxNativeAdImage icon;
    private final View iconView;
    private boolean isExpired;
    private final MaxNativeAdImage mainImage;
    private final float mediaContentAspectRatio;
    private final View mediaView;
    private MaxNativeAdView nativeAdView;
    private final View optionsView;
    private final Double starRating;
    private final String title;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private MaxAdFormat f60992a;

        /* JADX INFO: renamed from: b */
        private String f60993b;

        /* JADX INFO: renamed from: c */
        private String f60994c;

        /* JADX INFO: renamed from: d */
        private String f60995d;

        /* JADX INFO: renamed from: e */
        private String f60996e;

        /* JADX INFO: renamed from: f */
        private MaxNativeAdImage f60997f;

        /* JADX INFO: renamed from: g */
        private View f60998g;

        /* JADX INFO: renamed from: h */
        private View f60999h;

        /* JADX INFO: renamed from: i */
        private View f61000i;

        /* JADX INFO: renamed from: j */
        private MaxNativeAdImage f61001j;

        /* JADX INFO: renamed from: k */
        private float f61002k;

        /* JADX INFO: renamed from: l */
        private Double f61003l;

        public MaxNativeAd build() {
            return new MaxNativeAd(this);
        }

        public Builder setAdFormat(MaxAdFormat maxAdFormat) {
            this.f60992a = maxAdFormat;
            return this;
        }

        public Builder setAdvertiser(String str) {
            this.f60994c = str;
            return this;
        }

        public Builder setBody(String str) {
            this.f60995d = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.f60996e = str;
            return this;
        }

        public Builder setIcon(MaxNativeAdImage maxNativeAdImage) {
            this.f60997f = maxNativeAdImage;
            return this;
        }

        public Builder setIconView(View view) {
            this.f60998g = view;
            return this;
        }

        public Builder setMainImage(MaxNativeAdImage maxNativeAdImage) {
            this.f61001j = maxNativeAdImage;
            return this;
        }

        public Builder setMediaContentAspectRatio(float f3) {
            this.f61002k = f3;
            return this;
        }

        public Builder setMediaView(View view) {
            this.f61000i = view;
            return this;
        }

        public Builder setOptionsView(View view) {
            this.f60999h = view;
            return this;
        }

        public Builder setStarRating(Double d3) {
            this.f61003l = d3;
            return this;
        }

        public Builder setTitle(String str) {
            this.f60993b = str;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class MaxNativeAdImage {

        /* JADX INFO: renamed from: a */
        private Drawable f61004a;

        /* JADX INFO: renamed from: b */
        private Uri f61005b;

        public MaxNativeAdImage(Drawable drawable) {
            this.f61004a = drawable;
        }

        public MaxNativeAdImage(Uri uri) {
            this.f61005b = uri;
        }

        @Nullable
        public Drawable getDrawable() {
            return this.f61004a;
        }

        @Nullable
        public Uri getUri() {
            return this.f61005b;
        }
    }

    public MaxNativeAd(Builder builder) {
        this.format = builder.f60992a;
        this.title = builder.f60993b;
        this.advertiser = builder.f60994c;
        this.body = builder.f60995d;
        this.callToAction = builder.f60996e;
        this.icon = builder.f60997f;
        this.iconView = builder.f60998g;
        this.optionsView = builder.f60999h;
        this.mediaView = builder.f61000i;
        this.mainImage = builder.f61001j;
        this.mediaContentAspectRatio = builder.f61002k;
        Double d3 = builder.f61003l;
        this.starRating = (d3 == null || d3.doubleValue() < 3.0d) ? null : d3;
    }

    @Nullable
    public final String getAdvertiser() {
        return this.advertiser;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final String getCallToAction() {
        return this.callToAction;
    }

    @NonNull
    public final MaxAdFormat getFormat() {
        return this.format;
    }

    @Nullable
    public final MaxNativeAdImage getIcon() {
        return this.icon;
    }

    @Nullable
    public final View getIconView() {
        return this.iconView;
    }

    @Nullable
    public final MaxNativeAdImage getMainImage() {
        return this.mainImage;
    }

    public final float getMediaContentAspectRatio() {
        return this.mediaContentAspectRatio;
    }

    @Nullable
    public final View getMediaView() {
        return this.mediaView;
    }

    @Nullable
    public final View getOptionsView() {
        return this.optionsView;
    }

    @Nullable
    public final Double getStarRating() {
        return this.starRating;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public boolean isContainerClickable() {
        return false;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    @UiThread
    public void performClick() {
        Button callToActionButton;
        MaxNativeAdView maxNativeAdView = this.nativeAdView;
        if (maxNativeAdView == null || (callToActionButton = maxNativeAdView.getCallToActionButton()) == null) {
            return;
        }
        callToActionButton.performClick();
    }

    public boolean prepareForInteraction(List<View> list, ViewGroup viewGroup) {
        return false;
    }

    @Deprecated
    public void prepareViewForInteraction(MaxNativeAdView maxNativeAdView) {
    }

    public void setExpired() {
        this.isExpired = true;
    }

    public void setNativeAdView(MaxNativeAdView maxNativeAdView) {
        this.nativeAdView = maxNativeAdView;
    }

    public boolean shouldPrepareViewForInteractionOnMainThread() {
        return true;
    }
}

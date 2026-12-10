package com.applovin.mediation.nativeAds;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;

/* JADX INFO: loaded from: classes13.dex */
public class MaxNativeAdViewBinder {

    @IdRes
    protected final int advertiserTextViewId;

    @IdRes
    protected final int bodyTextViewId;

    @IdRes
    protected final int callToActionButtonId;

    @IdRes
    protected final int iconContentViewId;

    @IdRes
    protected final int iconImageViewId;

    @LayoutRes
    protected final int layoutResourceId;
    protected final View mainView;

    @IdRes
    protected final int mediaContentFrameLayoutId;

    @IdRes
    protected final int mediaContentViewGroupId;

    @IdRes
    protected final int optionsContentFrameLayoutId;

    @IdRes
    protected final int optionsContentViewGroupId;

    @IdRes
    protected final int starRatingContentViewGroupId;
    protected final String templateType;

    @IdRes
    protected final int titleTextViewId;

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final View f61023a;

        /* JADX INFO: renamed from: b */
        private final int f61024b;

        /* JADX INFO: renamed from: c */
        private int f61025c;

        /* JADX INFO: renamed from: d */
        private int f61026d;

        /* JADX INFO: renamed from: e */
        private int f61027e;

        /* JADX INFO: renamed from: f */
        private int f61028f;

        /* JADX INFO: renamed from: g */
        private int f61029g;

        /* JADX INFO: renamed from: h */
        private int f61030h;

        /* JADX INFO: renamed from: i */
        private int f61031i;

        /* JADX INFO: renamed from: j */
        private int f61032j;

        /* JADX INFO: renamed from: k */
        private int f61033k;

        /* JADX INFO: renamed from: l */
        private int f61034l;

        /* JADX INFO: renamed from: m */
        private int f61035m;

        /* JADX INFO: renamed from: n */
        private String f61036n;

        public Builder(@LayoutRes int i3) {
            this(i3, null);
        }

        private Builder(int i3, View view) {
            this.f61025c = -1;
            this.f61026d = -1;
            this.f61027e = -1;
            this.f61028f = -1;
            this.f61029g = -1;
            this.f61030h = -1;
            this.f61031i = -1;
            this.f61032j = -1;
            this.f61033k = -1;
            this.f61034l = -1;
            this.f61035m = -1;
            this.f61024b = i3;
            this.f61023a = view;
        }

        public Builder(View view) {
            this(-1, view);
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.f61023a, this.f61024b, this.f61025c, this.f61026d, this.f61027e, this.f61028f, this.f61029g, this.f61032j, this.f61030h, this.f61031i, this.f61033k, this.f61034l, this.f61035m, this.f61036n);
        }

        public Builder setAdvertiserTextViewId(@IdRes int i3) {
            this.f61026d = i3;
            return this;
        }

        public Builder setBodyTextViewId(@IdRes int i3) {
            this.f61027e = i3;
            return this;
        }

        public Builder setCallToActionButtonId(@IdRes int i3) {
            this.f61035m = i3;
            return this;
        }

        @Deprecated
        protected Builder setIconContentViewId(@IdRes int i3) {
            this.f61029g = i3;
            return this;
        }

        public Builder setIconImageViewId(@IdRes int i3) {
            this.f61028f = i3;
            return this;
        }

        @Deprecated
        protected Builder setMediaContentFrameLayoutId(@IdRes int i3) {
            this.f61034l = i3;
            return this;
        }

        public Builder setMediaContentViewGroupId(@IdRes int i3) {
            this.f61033k = i3;
            return this;
        }

        @Deprecated
        protected Builder setOptionsContentFrameLayoutId(@IdRes int i3) {
            this.f61031i = i3;
            return this;
        }

        public Builder setOptionsContentViewGroupId(@IdRes int i3) {
            this.f61030h = i3;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(@IdRes int i3) {
            this.f61032j = i3;
            return this;
        }

        protected Builder setTemplateType(String str) {
            this.f61036n = str;
            return this;
        }

        public Builder setTitleTextViewId(@IdRes int i3) {
            this.f61025c = i3;
            return this;
        }
    }

    private MaxNativeAdViewBinder(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, String str) {
        this.mainView = view;
        this.layoutResourceId = i3;
        this.titleTextViewId = i4;
        this.advertiserTextViewId = i5;
        this.bodyTextViewId = i6;
        this.iconImageViewId = i7;
        this.iconContentViewId = i8;
        this.starRatingContentViewGroupId = i9;
        this.optionsContentViewGroupId = i10;
        this.optionsContentFrameLayoutId = i11;
        this.mediaContentViewGroupId = i12;
        this.mediaContentFrameLayoutId = i13;
        this.callToActionButtonId = i14;
        this.templateType = str;
    }
}

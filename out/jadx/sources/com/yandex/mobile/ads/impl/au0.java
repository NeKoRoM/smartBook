package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class au0 implements MediatedNativeAdViewProvider {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f150081a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k21 f150082b;

    public au0(@NotNull View nativeAdView, @NotNull k21 nativeAdWeakViewProvider) {
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(nativeAdWeakViewProvider, "nativeAdWeakViewProvider");
        this.f150081a = nativeAdView;
        this.f150082b = nativeAdWeakViewProvider;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getAgeView() {
        View viewM137898a = this.f150082b.m137898a(IronSourceSegment.AGE);
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getBodyView() {
        View viewM137898a = this.f150082b.m137898a("body");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getCallToActionView() {
        View viewM137898a = this.f150082b.m137898a("call_to_action");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getDomainView() {
        View viewM137898a = this.f150082b.m137898a(C14170v8.i.f104218D);
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final ImageView getFeedbackView() {
        View viewM137898a = this.f150082b.m137898a("feedback");
        if (viewM137898a instanceof ImageView) {
            return (ImageView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final ImageView getIconView() {
        View viewM137898a = this.f150082b.m137898a("icon");
        if (viewM137898a instanceof ImageView) {
            return (ImageView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final FrameLayout getMediaView() {
        View viewM137898a = this.f150082b.m137898a(C14170v8.h.f104142I0);
        if (viewM137898a instanceof CustomizableMediaView) {
            return (CustomizableMediaView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @NotNull
    public final View getNativeAdView() {
        return this.f150081a;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getPriceView() {
        View viewM137898a = this.f150082b.m137898a("price");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final View getRatingView() {
        return this.f150082b.m137898a(CampaignEx.JSON_KEY_STAR);
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getReviewCountView() {
        View viewM137898a = this.f150082b.m137898a("review_count");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getSponsoredView() {
        View viewM137898a = this.f150082b.m137898a("sponsored");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getTitleView() {
        View viewM137898a = this.f150082b.m137898a("title");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdViewProvider
    @Nullable
    public final TextView getWarningView() {
        View viewM137898a = this.f150082b.m137898a("warning");
        if (viewM137898a instanceof TextView) {
            return (TextView) viewM137898a;
        }
        return null;
    }
}

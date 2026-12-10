package com.yandex.mobile.ads.nativeads;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001*R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\nR\u0013\u0010!\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b \u0010\u0006R\u0013\u0010#\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\nR\u0013\u0010%\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b$\u0010\nR\u0013\u0010'\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b&\u0010\nR\u0013\u0010)\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b(\u0010\n¨\u0006+"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder;", "", "Landroid/view/View;", "a", "Landroid/view/View;", "getNativeAdView", "()Landroid/view/View;", "nativeAdView", "Landroid/widget/TextView;", "getAgeView", "()Landroid/widget/TextView;", "ageView", "getBodyView", "bodyView", "getCallToActionView", "callToActionView", "getDomainView", "domainView", "Landroid/widget/ImageView;", "getFaviconView", "()Landroid/widget/ImageView;", "faviconView", "getFeedbackView", "feedbackView", "getIconView", "iconView", "Lcom/yandex/mobile/ads/nativeads/MediaView;", "getMediaView", "()Lcom/yandex/mobile/ads/nativeads/MediaView;", "mediaView", "getPriceView", "priceView", "getRatingView", "ratingView", "getReviewCountView", "reviewCountView", "getSponsoredView", "sponsoredView", "getTitleView", "titleView", "getWarningView", "warningView", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class NativeAdViewBinder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final View nativeAdView;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Map<String, View> f162148b;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010+\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-B\u0011\b\u0016\u0012\u0006\u0010+\u001a\u00020.¢\u0006\u0004\b,\u0010/J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\bJ%\u0010!\u001a\u00020\u0000\"\f\b\u0000\u0010\u001f*\u00020\u001d*\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010\bJ\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010\bJ\u0017\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b(\u0010\bJ\u0017\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b*\u0010\b¨\u00060"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder$Builder;", "", "Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder;", "build", "()Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder;", "Landroid/widget/TextView;", "ageView", "setAgeView", "(Landroid/widget/TextView;)Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder$Builder;", "bodyView", "setBodyView", "callToActionView", "setCallToActionView", "domainView", "setDomainView", "Landroid/widget/ImageView;", "faviconView", "setFaviconView", "(Landroid/widget/ImageView;)Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder$Builder;", "feedbackView", "setFeedbackView", "iconView", "setIconView", "Lcom/yandex/mobile/ads/nativeads/MediaView;", "mediaView", "setMediaView", "(Lcom/yandex/mobile/ads/nativeads/MediaView;)Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder$Builder;", "priceView", "setPriceView", "Landroid/view/View;", "Lcom/yandex/mobile/ads/nativeads/Rating;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "ratingView", "setRatingView", "(Landroid/view/View;)Lcom/yandex/mobile/ads/nativeads/NativeAdViewBinder$Builder;", "reviewCountView", "setReviewCountView", "sponsoredView", "setSponsoredView", "titleView", "setTitleView", "warningView", "setWarningView", "nativeAdView", "<init>", "(Landroid/view/View;)V", "Lcom/yandex/mobile/ads/nativeads/NativeAdView;", "(Lcom/yandex/mobile/ads/nativeads/NativeAdView;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final View f162149a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final LinkedHashMap f162150b;

        @Deprecated
        public Builder(@NotNull View nativeAdView) {
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
            this.f162149a = nativeAdView;
            this.f162150b = new LinkedHashMap();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull NativeAdView nativeAdView) {
            this((View) nativeAdView);
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
        }

        @NotNull
        public final NativeAdViewBinder build() {
            return new NativeAdViewBinder(this.f162149a, this.f162150b, null);
        }

        @NotNull
        public final Builder setAgeView(@Nullable TextView ageView) {
            this.f162150b.put(IronSourceSegment.AGE, ageView);
            return this;
        }

        @NotNull
        public final Builder setBodyView(@Nullable TextView bodyView) {
            this.f162150b.put("body", bodyView);
            return this;
        }

        @NotNull
        public final Builder setCallToActionView(@Nullable TextView callToActionView) {
            this.f162150b.put("call_to_action", callToActionView);
            return this;
        }

        @NotNull
        public final Builder setDomainView(@Nullable TextView domainView) {
            this.f162150b.put(C14170v8.i.f104218D, domainView);
            return this;
        }

        @NotNull
        public final Builder setFaviconView(@Nullable ImageView faviconView) {
            this.f162150b.put("favicon", faviconView);
            return this;
        }

        @NotNull
        public final Builder setFeedbackView(@Nullable ImageView feedbackView) {
            this.f162150b.put("feedback", feedbackView);
            return this;
        }

        @NotNull
        public final Builder setIconView(@Nullable ImageView iconView) {
            this.f162150b.put("icon", iconView);
            return this;
        }

        @NotNull
        public final Builder setMediaView(@Nullable MediaView mediaView) {
            this.f162150b.put(C14170v8.h.f104142I0, mediaView);
            return this;
        }

        @NotNull
        public final Builder setPriceView(@Nullable TextView priceView) {
            this.f162150b.put("price", priceView);
            return this;
        }

        @NotNull
        public final <T extends View & Rating> Builder setRatingView(@Nullable T ratingView) {
            this.f162150b.put(CampaignEx.JSON_KEY_STAR, ratingView);
            return this;
        }

        @NotNull
        public final Builder setReviewCountView(@Nullable TextView reviewCountView) {
            this.f162150b.put("review_count", reviewCountView);
            return this;
        }

        @NotNull
        public final Builder setSponsoredView(@Nullable TextView sponsoredView) {
            this.f162150b.put("sponsored", sponsoredView);
            return this;
        }

        @NotNull
        public final Builder setTitleView(@Nullable TextView titleView) {
            this.f162150b.put("title", titleView);
            return this;
        }

        @NotNull
        public final Builder setWarningView(@Nullable TextView warningView) {
            this.f162150b.put("warning", warningView);
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private NativeAdViewBinder(View view, Map<String, ? extends View> map) {
        this.nativeAdView = view;
        this.f162148b = map;
    }

    public /* synthetic */ NativeAdViewBinder(View view, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, map);
    }

    @Nullable
    public final TextView getAgeView() {
        View view = this.f162148b.get(IronSourceSegment.AGE);
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getBodyView() {
        View view = this.f162148b.get("body");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getCallToActionView() {
        View view = this.f162148b.get("call_to_action");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getDomainView() {
        View view = this.f162148b.get(C14170v8.i.f104218D);
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final ImageView getFaviconView() {
        View view = this.f162148b.get("favicon");
        if (view instanceof ImageView) {
            return (ImageView) view;
        }
        return null;
    }

    @Nullable
    public final ImageView getFeedbackView() {
        View view = this.f162148b.get("feedback");
        if (view instanceof ImageView) {
            return (ImageView) view;
        }
        return null;
    }

    @Nullable
    public final ImageView getIconView() {
        View view = this.f162148b.get("icon");
        if (view instanceof ImageView) {
            return (ImageView) view;
        }
        return null;
    }

    @Nullable
    public final MediaView getMediaView() {
        View view = this.f162148b.get(C14170v8.h.f104142I0);
        if (view instanceof MediaView) {
            return (MediaView) view;
        }
        return null;
    }

    @NotNull
    public final View getNativeAdView() {
        return this.nativeAdView;
    }

    @Nullable
    public final TextView getPriceView() {
        View view = this.f162148b.get("price");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final View getRatingView() {
        return this.f162148b.get(CampaignEx.JSON_KEY_STAR);
    }

    @Nullable
    public final TextView getReviewCountView() {
        View view = this.f162148b.get("review_count");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getSponsoredView() {
        View view = this.f162148b.get("sponsored");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getTitleView() {
        View view = this.f162148b.get("title");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }

    @Nullable
    public final TextView getWarningView() {
        View view = this.f162148b.get("warning");
        if (view instanceof TextView) {
            return (TextView) view;
        }
        return null;
    }
}

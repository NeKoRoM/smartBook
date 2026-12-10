package com.monetization.ads.mediation.nativeads;

import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001:\u00017B\u0095\u0001\b\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002\u0012\b\u00104\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b5\u00106R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u0019\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u0019\u00104\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006¨\u00068"}, m150671d2 = {"Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets;", "", "", "a", "Ljava/lang/String;", "getAge", "()Ljava/lang/String;", IronSourceSegment.AGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBody", "body", "c", "getCallToAction", "callToAction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDomain", C14170v8.i.f104218D, "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;", "e", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;", "getFavicon", "()Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;", "favicon", "f", "getIcon", "icon", "g", "getImage", "image", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;", "h", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;", "getMedia", "()Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;", C14170v8.h.f104142I0, "i", "getPrice", "price", "j", "getRating", CampaignEx.JSON_KEY_STAR, CampaignEx.JSON_KEY_AD_K, "getReviewCount", "reviewCount", "l", "getSponsored", "sponsored", "m", "getTitle", "title", C13832nb.f102296q, "getWarning", "warning", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Builder", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class MediatedNativeAdAssets {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String age;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final String body;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String callToAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final String domain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final MediatedNativeAdImage favicon;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private final MediatedNativeAdImage icon;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final MediatedNativeAdImage image;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final MediatedNativeAdMedia media;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private final String price;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private final String rating;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private final String reviewCount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private final String sponsored;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    private final String title;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private final String warning;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b'\u0010(J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\bJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b \u0010\bJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\"\u0010\bJ\u0017\u0010$\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010\bJ\u0017\u0010&\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010\b¨\u0006)"}, m150671d2 = {"Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets$Builder;", "", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets;", "build", "()Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets;", "", IronSourceSegment.AGE, "setAge", "(Ljava/lang/String;)Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets$Builder;", "body", "setBody", "callToAction", "setCallToAction", C14170v8.i.f104218D, "setDomain", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;", "favicon", "setFavicon", "(Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdImage;)Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets$Builder;", "icon", "setIcon", "image", "setImage", "Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;", C14170v8.h.f104142I0, "setMedia", "(Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdMedia;)Lcom/monetization/ads/mediation/nativeads/MediatedNativeAdAssets$Builder;", "price", "setPrice", CampaignEx.JSON_KEY_STAR, "setRating", "reviewCount", "setReviewCount", "sponsored", "setSponsored", "title", "setTitle", "warning", "setWarning", "<init>", "()V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        @Nullable
        private String f127777a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private String f127778b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private String f127779c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f127780d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private MediatedNativeAdImage f127781e;

        /* JADX INFO: renamed from: f */
        @Nullable
        private MediatedNativeAdImage f127782f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private MediatedNativeAdImage f127783g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private MediatedNativeAdMedia f127784h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private String f127785i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private String f127786j;

        /* JADX INFO: renamed from: k */
        @Nullable
        private String f127787k;

        /* JADX INFO: renamed from: l */
        @Nullable
        private String f127788l;

        /* JADX INFO: renamed from: m */
        @Nullable
        private String f127789m;

        /* JADX INFO: renamed from: n */
        @Nullable
        private String f127790n;

        @NotNull
        public final MediatedNativeAdAssets build() {
            return new MediatedNativeAdAssets(this.f127777a, this.f127778b, this.f127779c, this.f127780d, this.f127781e, this.f127782f, this.f127783g, this.f127784h, this.f127785i, this.f127786j, this.f127787k, this.f127788l, this.f127789m, this.f127790n, null);
        }

        @NotNull
        public final Builder setAge(@Nullable String age) {
            this.f127777a = age;
            return this;
        }

        @NotNull
        public final Builder setBody(@Nullable String body) {
            this.f127778b = body;
            return this;
        }

        @NotNull
        public final Builder setCallToAction(@Nullable String callToAction) {
            this.f127779c = callToAction;
            return this;
        }

        @NotNull
        public final Builder setDomain(@Nullable String domain) {
            this.f127780d = domain;
            return this;
        }

        @NotNull
        public final Builder setFavicon(@Nullable MediatedNativeAdImage favicon) {
            this.f127781e = favicon;
            return this;
        }

        @NotNull
        public final Builder setIcon(@Nullable MediatedNativeAdImage icon) {
            this.f127782f = icon;
            return this;
        }

        @NotNull
        public final Builder setImage(@Nullable MediatedNativeAdImage image) {
            this.f127783g = image;
            return this;
        }

        @NotNull
        public final Builder setMedia(@Nullable MediatedNativeAdMedia media) {
            this.f127784h = media;
            return this;
        }

        @NotNull
        public final Builder setPrice(@Nullable String price) {
            this.f127785i = price;
            return this;
        }

        @NotNull
        public final Builder setRating(@Nullable String rating) {
            this.f127786j = rating;
            return this;
        }

        @NotNull
        public final Builder setReviewCount(@Nullable String reviewCount) {
            this.f127787k = reviewCount;
            return this;
        }

        @NotNull
        public final Builder setSponsored(@Nullable String sponsored) {
            this.f127788l = sponsored;
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            this.f127789m = title;
            return this;
        }

        @NotNull
        public final Builder setWarning(@Nullable String warning) {
            this.f127790n = warning;
            return this;
        }
    }

    private MediatedNativeAdAssets(String str, String str2, String str3, String str4, MediatedNativeAdImage mediatedNativeAdImage, MediatedNativeAdImage mediatedNativeAdImage2, MediatedNativeAdImage mediatedNativeAdImage3, MediatedNativeAdMedia mediatedNativeAdMedia, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.age = str;
        this.body = str2;
        this.callToAction = str3;
        this.domain = str4;
        this.favicon = mediatedNativeAdImage;
        this.icon = mediatedNativeAdImage2;
        this.image = mediatedNativeAdImage3;
        this.media = mediatedNativeAdMedia;
        this.price = str5;
        this.rating = str6;
        this.reviewCount = str7;
        this.sponsored = str8;
        this.title = str9;
        this.warning = str10;
    }

    public /* synthetic */ MediatedNativeAdAssets(String str, String str2, String str3, String str4, MediatedNativeAdImage mediatedNativeAdImage, MediatedNativeAdImage mediatedNativeAdImage2, MediatedNativeAdImage mediatedNativeAdImage3, MediatedNativeAdMedia mediatedNativeAdMedia, String str5, String str6, String str7, String str8, String str9, String str10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, mediatedNativeAdImage, mediatedNativeAdImage2, mediatedNativeAdImage3, mediatedNativeAdMedia, str5, str6, str7, str8, str9, str10);
    }

    @Nullable
    public final String getAge() {
        return this.age;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final String getCallToAction() {
        return this.callToAction;
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final MediatedNativeAdImage getFavicon() {
        return this.favicon;
    }

    @Nullable
    public final MediatedNativeAdImage getIcon() {
        return this.icon;
    }

    @Nullable
    public final MediatedNativeAdImage getImage() {
        return this.image;
    }

    @Nullable
    public final MediatedNativeAdMedia getMedia() {
        return this.media;
    }

    @Nullable
    public final String getPrice() {
        return this.price;
    }

    @Nullable
    public final String getRating() {
        return this.rating;
    }

    @Nullable
    public final String getReviewCount() {
        return this.reviewCount;
    }

    @Nullable
    public final String getSponsored() {
        return this.sponsored;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getWarning() {
        return this.warning;
    }
}

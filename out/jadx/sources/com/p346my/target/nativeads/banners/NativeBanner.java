package com.p346my.target.nativeads.banners;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.C17732c;
import com.p346my.target.C17843i6;
import com.p346my.target.common.NavigationType;
import com.p346my.target.common.models.Disclaimer;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes9.dex */
public class NativeBanner {

    @Nullable
    ImageData adChoicesIcon;

    @Nullable
    String advertisingLabel;

    @Nullable
    String ageRestrictions;

    @Nullable
    String bundleId;

    @Nullable
    String ctaText;

    @Nullable
    String description;

    @Nullable
    String disclaimer;

    @Nullable
    Disclaimer disclaimerInfo;

    @Nullable
    String domain;
    boolean hasAdChoices;

    @Nullable
    ImageData icon;

    @NonNull
    String navigationType;
    float rating;

    @Nullable
    String storeType;

    @Nullable
    String title;
    int votes;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {

        @NonNull
        private final NativeBanner banner = new NativeBanner();

        private Builder() {
        }

        @NonNull
        public static Builder createBuilder() {
            return new Builder();
        }

        public NativeBanner build() {
            return this.banner;
        }

        @NonNull
        public Builder setAdChoicesIcon(@Nullable ImageData imageData) {
            this.banner.adChoicesIcon = imageData;
            return this;
        }

        @NonNull
        public Builder setAdvertisingLabel(@Nullable String str) {
            this.banner.advertisingLabel = str;
            return this;
        }

        @NonNull
        public Builder setAgeRestrictions(@Nullable String str) {
            this.banner.ageRestrictions = str;
            return this;
        }

        @NonNull
        public Builder setBundleId(@Nullable String str) {
            this.banner.bundleId = str;
            return this;
        }

        @NonNull
        public Builder setCtaText(@Nullable String str) {
            this.banner.ctaText = str;
            return this;
        }

        @NonNull
        public Builder setDescription(@Nullable String str) {
            this.banner.description = str;
            return this;
        }

        @NonNull
        public Builder setDisclaimer(@Nullable String str) {
            this.banner.disclaimer = str;
            return this;
        }

        @NonNull
        public Builder setDisclaimerInfo(@Nullable Disclaimer disclaimer) {
            this.banner.disclaimerInfo = disclaimer;
            return this;
        }

        @NonNull
        public Builder setDomain(@Nullable String str) {
            this.banner.domain = str;
            return this;
        }

        @NonNull
        public Builder setHasAdChoices(boolean z2) {
            this.banner.hasAdChoices = z2;
            return this;
        }

        @NonNull
        public Builder setIcon(@Nullable ImageData imageData) {
            this.banner.icon = imageData;
            return this;
        }

        @NonNull
        public Builder setNavigationType(@NonNull String str) {
            if (NavigationType.WEB.equals(str) || "store".equals(str)) {
                this.banner.navigationType = str;
            }
            return this;
        }

        @NonNull
        public Builder setRating(float f3) {
            this.banner.rating = f3;
            return this;
        }

        @NonNull
        public Builder setStoreType(@Nullable String str) {
            this.banner.storeType = str;
            return this;
        }

        @NonNull
        public Builder setTitle(String str) {
            this.banner.title = str;
            return this;
        }

        @NonNull
        public Builder setVotes(int i3) {
            this.banner.votes = i3;
            return this;
        }
    }

    public NativeBanner() {
        this.navigationType = NavigationType.WEB;
    }

    public NativeBanner(@NonNull C17843i6 c17843i6) {
        this.navigationType = NavigationType.WEB;
        this.navigationType = c17843i6.getNavigationType();
        this.storeType = c17843i6.getStoreType();
        this.rating = c17843i6.getRating();
        this.votes = c17843i6.getVotes();
        String title = c17843i6.getTitle();
        this.title = TextUtils.isEmpty(title) ? null : title;
        String ctaText = c17843i6.getCtaText();
        this.ctaText = TextUtils.isEmpty(ctaText) ? null : ctaText;
        String description = c17843i6.getDescription();
        this.description = TextUtils.isEmpty(description) ? null : description;
        String disclaimer = c17843i6.getDisclaimer();
        this.disclaimer = !TextUtils.isEmpty(disclaimer) ? disclaimer : null;
        this.disclaimerInfo = !TextUtils.isEmpty(disclaimer) ? new Disclaimer(c17843i6.getDisclaimerType(), disclaimer) : null;
        String ageRestrictions = c17843i6.getAgeRestrictions();
        this.ageRestrictions = TextUtils.isEmpty(ageRestrictions) ? null : ageRestrictions;
        String domain = c17843i6.getDomain();
        this.domain = TextUtils.isEmpty(domain) ? null : domain;
        String advertisingLabel = c17843i6.getAdvertisingLabel();
        this.advertisingLabel = TextUtils.isEmpty(advertisingLabel) ? null : advertisingLabel;
        this.icon = c17843i6.getIcon();
        String bundleId = c17843i6.getBundleId();
        this.bundleId = TextUtils.isEmpty(bundleId) ? null : bundleId;
        C17732c adChoices = c17843i6.getAdChoices();
        if (adChoices == null) {
            this.hasAdChoices = false;
            this.adChoicesIcon = null;
        } else {
            this.hasAdChoices = true;
            this.adChoicesIcon = adChoices.m116544c();
        }
    }

    public NativeBanner(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable ImageData imageData, float f3, @Nullable String str6, @Nullable String str7, @Nullable Disclaimer disclaimer, int i3, @NonNull String str8, @Nullable String str9, boolean z2, @Nullable ImageData imageData2, @Nullable String str10) {
        this.title = str;
        this.ctaText = str2;
        this.description = str3;
        this.domain = str4;
        this.advertisingLabel = str5;
        this.icon = imageData;
        this.rating = f3;
        this.ageRestrictions = str6;
        this.disclaimer = str7;
        this.disclaimerInfo = disclaimer;
        this.votes = i3;
        this.navigationType = str8;
        this.storeType = str9;
        this.hasAdChoices = z2;
        this.adChoicesIcon = imageData2;
        this.bundleId = str10;
    }

    @NonNull
    public static NativeBanner newBanner(@NonNull C17843i6 c17843i6) {
        return new NativeBanner(c17843i6);
    }

    @Nullable
    public ImageData getAdChoicesIcon() {
        return this.adChoicesIcon;
    }

    @Nullable
    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    @Nullable
    public String getAgeRestrictions() {
        return this.ageRestrictions;
    }

    @Nullable
    public String getBundleId() {
        return this.bundleId;
    }

    @Nullable
    public String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    @Deprecated
    public String getDisclaimer() {
        return this.disclaimer;
    }

    @Nullable
    public Disclaimer getDisclaimerInfo() {
        return this.disclaimerInfo;
    }

    @Nullable
    public String getDomain() {
        return this.domain;
    }

    @Nullable
    public ImageData getIcon() {
        return this.icon;
    }

    @NonNull
    public String getNavigationType() {
        return this.navigationType;
    }

    public float getRating() {
        return this.rating;
    }

    @Nullable
    public String getStoreType() {
        return this.storeType;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }

    public boolean hasAdChoices() {
        return this.hasAdChoices;
    }

    @NonNull
    public String toString() {
        return "NativeBanner{navigationType='" + this.navigationType + "', storeType='" + this.storeType + "', rating=" + this.rating + ", votes=" + this.votes + ", hasAdChoices=" + this.hasAdChoices + ", title='" + this.title + "', ctaText='" + this.ctaText + "', description='" + this.description + "', disclaimer='" + this.disclaimer + "', disclaimerInfo=" + this.disclaimerInfo + ", ageRestrictions='" + this.ageRestrictions + "', domain='" + this.domain + "', advertisingLabel='" + this.advertisingLabel + "', bundleId='" + this.bundleId + "', icon=" + this.icon + ", adChoicesIcon=" + this.adChoicesIcon + '}';
    }
}

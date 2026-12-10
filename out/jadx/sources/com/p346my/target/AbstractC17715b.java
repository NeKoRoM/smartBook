package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.NavigationType;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.b */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC17715b {

    @Nullable
    protected C17732c adChoices;

    @Nullable
    protected String bundleId;

    @Nullable
    protected String ctaLink;

    @Nullable
    protected String ctaText;

    @Nullable
    protected String deeplink;
    protected float duration;
    protected int height;

    @Nullable
    protected ImageData icon;

    @Nullable
    protected ImageData image;

    @Nullable
    protected C17976p7 omData;

    @Nullable
    private String paidType;
    protected float rating;

    @Nullable
    protected String storeType;

    @Nullable
    protected String trackingLink;

    @Nullable
    protected String urlscheme;
    protected int votes;
    protected int width;

    @NonNull
    private final C17762da statHolder = C17762da.m116681c();

    @NonNull
    private final C18110xa viewability = C18110xa.m118254d();

    @NonNull
    protected String description = "";

    @NonNull
    protected String title = "";

    @NonNull
    protected String disclaimer = "";

    @NonNull
    protected String ageRestrictions = "";

    @NonNull
    protected String category = "";

    @NonNull
    protected String subCategory = "";

    @NonNull
    protected String domain = "";

    @NonNull
    protected String navigationType = NavigationType.WEB;

    @NonNull
    protected String advertisingLabel = "";

    @NonNull
    protected C18100x0 clickArea = C18100x0.f129429p;
    protected boolean openInBrowser = false;
    protected boolean directLink = false;
    protected boolean appInWhiteList = false;
    protected int disclaimerType = 0;

    @NonNull
    protected String type = "";

    /* JADX INFO: renamed from: id */
    @NonNull
    protected String f127871id = "";
    private boolean logErrors = true;

    @Nullable
    public C17732c getAdChoices() {
        return this.adChoices;
    }

    @NonNull
    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    @NonNull
    public String getAgeRestrictions() {
        return this.ageRestrictions;
    }

    @Nullable
    public String getBundleId() {
        return this.bundleId;
    }

    @NonNull
    public String getCategory() {
        return this.category;
    }

    @NonNull
    public C18100x0 getClickArea() {
        return this.clickArea;
    }

    @Nullable
    public String getCtaLink() {
        return this.ctaLink;
    }

    @NonNull
    public String getCtaText() {
        String str = this.ctaText;
        if (str == null) {
            return "store".equals(this.navigationType) ? "Install" : "Visit";
        }
        return str;
    }

    @Nullable
    public String getDeeplink() {
        return this.deeplink;
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    @NonNull
    public String getDisclaimer() {
        return this.disclaimer;
    }

    public int getDisclaimerType() {
        return this.disclaimerType;
    }

    @NonNull
    public String getDomain() {
        return this.domain;
    }

    public float getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    @Nullable
    public ImageData getIcon() {
        return this.icon;
    }

    @NonNull
    public String getId() {
        return this.f127871id;
    }

    @Nullable
    public ImageData getImage() {
        return this.image;
    }

    @NonNull
    public String getNavigationType() {
        return this.navigationType;
    }

    @Nullable
    public C17976p7 getOmData() {
        return this.omData;
    }

    @Nullable
    public String getPaidType() {
        return this.paidType;
    }

    public float getRating() {
        return this.rating;
    }

    @NonNull
    public C17762da getStatHolder() {
        return this.statHolder;
    }

    @Nullable
    public String getStoreType() {
        return this.storeType;
    }

    @NonNull
    public String getSubCategory() {
        return this.subCategory;
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getTrackingLink() {
        return this.trackingLink;
    }

    @NonNull
    public String getType() {
        return this.type;
    }

    @Nullable
    public String getUrlscheme() {
        return this.urlscheme;
    }

    @NonNull
    public C18110xa getViewability() {
        return this.viewability;
    }

    public int getVotes() {
        return this.votes;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAppInWhiteList() {
        return this.appInWhiteList;
    }

    public boolean isDirectLink() {
        return this.directLink;
    }

    public boolean isLogErrors() {
        return this.logErrors;
    }

    public boolean isOpenInBrowser() {
        return this.openInBrowser;
    }

    public void setAdChoices(@Nullable C17732c c17732c) {
        this.adChoices = c17732c;
    }

    public void setAdvertisingLabel(@NonNull String str) {
        this.advertisingLabel = str;
    }

    public void setAgeRestrictions(@NonNull String str) {
        this.ageRestrictions = str;
    }

    public void setAppInWhiteList(boolean z2) {
        this.appInWhiteList = z2;
    }

    public void setBundleId(@Nullable String str) {
        this.bundleId = str;
    }

    public void setCategory(@NonNull String str) {
        this.category = str;
    }

    public void setClickArea(@NonNull C18100x0 c18100x0) {
        this.clickArea = c18100x0;
    }

    public void setCtaLink(@Nullable String str) {
        this.ctaLink = str;
    }

    public void setCtaText(@NonNull String str) {
        this.ctaText = str;
    }

    public void setDeeplink(@Nullable String str) {
        this.deeplink = str;
    }

    public void setDescription(@NonNull String str) {
        this.description = str;
    }

    public void setDirectLink(boolean z2) {
        this.directLink = z2;
    }

    public void setDisclaimer(@NonNull String str) {
        this.disclaimer = str;
    }

    public void setDisclaimerType(int i3) {
        this.disclaimerType = i3;
    }

    public void setDomain(@NonNull String str) {
        this.domain = str;
    }

    public void setDuration(float f3) {
        this.duration = f3;
    }

    public void setHeight(int i3) {
        this.height = i3;
    }

    public void setIcon(@Nullable ImageData imageData) {
        this.icon = imageData;
    }

    public void setId(@NonNull String str) {
        this.f127871id = str;
    }

    public void setImage(@Nullable ImageData imageData) {
        this.image = imageData;
    }

    public void setLogErrors(boolean z2) {
        this.logErrors = z2;
    }

    public void setNavigationType(@NonNull String str) {
        this.navigationType = str;
    }

    public void setOmData(@Nullable C17976p7 c17976p7) {
        this.omData = c17976p7;
    }

    public void setOpenInBrowser(boolean z2) {
        this.openInBrowser = z2;
    }

    public void setPaidType(@Nullable String str) {
        this.paidType = str;
    }

    public void setRating(float f3) {
        this.rating = f3;
    }

    public void setStoreType(@Nullable String str) {
        this.storeType = str;
    }

    public void setSubCategory(@NonNull String str) {
        this.subCategory = str;
    }

    public void setTitle(@NonNull String str) {
        this.title = str;
    }

    public void setTrackingLink(@Nullable String str) {
        this.trackingLink = str;
    }

    public void setType(@NonNull String str) {
        this.type = str;
    }

    public void setUrlscheme(@Nullable String str) {
        this.urlscheme = str;
    }

    public void setVotes(int i3) {
        this.votes = i3;
    }

    public void setWidth(int i3) {
        this.width = i3;
    }
}

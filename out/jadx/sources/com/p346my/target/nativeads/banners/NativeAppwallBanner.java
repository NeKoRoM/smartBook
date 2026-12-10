package com.p346my.target.nativeads.banners;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.C18138z6;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes11.dex */
public class NativeAppwallBanner {
    private final boolean appInstalled;

    @Nullable
    private final ImageData bubbleIcon;

    @Nullable
    private final String bubbleId;

    @Nullable
    private final String bundleId;
    private final int coins;

    @Nullable
    private final ImageData coinsIcon;
    private final int coinsIconBgColor;
    private final int coinsIconTextColor;

    @Nullable
    private final ImageData crossNotifIcon;

    @NonNull
    private final String description;

    @Nullable
    private final ImageData gotoAppIcon;
    private boolean hasNotification;

    @Nullable
    private final ImageData icon;

    /* JADX INFO: renamed from: id */
    @NonNull
    private final String f128668id;
    private final boolean isBanner;
    private final boolean isItemHighlight;
    private final boolean isMain;
    private final boolean isRequireCategoryHighlight;
    private final boolean isRequireWifi;
    private final boolean isSubItem;

    @Nullable
    private final ImageData itemHighlightIcon;

    @Nullable
    private final ImageData labelIcon;

    @Nullable
    private final String labelType;
    private final int mrgsId;

    @Nullable
    private final String paidType;
    private final float rating;

    @Nullable
    private final String status;

    @Nullable
    private final ImageData statusIcon;

    @NonNull
    private final String title;
    private final int votes;

    private NativeAppwallBanner(@NonNull C18138z6 c18138z6) {
        this.f128668id = c18138z6.getId();
        this.description = c18138z6.getDescription();
        this.title = c18138z6.getTitle();
        this.bubbleId = c18138z6.getBubbleId();
        this.labelType = c18138z6.getLabelType();
        this.status = c18138z6.getStatus();
        this.paidType = c18138z6.getPaidType();
        this.mrgsId = c18138z6.getMrgsId();
        this.coins = c18138z6.getCoins();
        this.coinsIconBgColor = c18138z6.getCoinsIconBgColor();
        this.coinsIconTextColor = c18138z6.getCoinsIconTextColor();
        this.votes = c18138z6.getVotes();
        this.rating = c18138z6.getRating();
        this.hasNotification = c18138z6.isHasNotification();
        this.isMain = c18138z6.isMain();
        this.isRequireCategoryHighlight = c18138z6.isRequireCategoryHighlight();
        this.isItemHighlight = c18138z6.isItemHighlight();
        this.isBanner = c18138z6.isBanner();
        this.isRequireWifi = c18138z6.isRequireWifi();
        this.isSubItem = c18138z6.isSubItem();
        this.appInstalled = c18138z6.isAppInstalled();
        this.icon = c18138z6.getIcon();
        this.coinsIcon = c18138z6.getCoinsIcon();
        this.labelIcon = c18138z6.getLabelIcon();
        this.gotoAppIcon = c18138z6.getGotoAppIcon();
        this.statusIcon = c18138z6.getStatusIcon();
        this.bubbleIcon = c18138z6.getBubbleIcon();
        this.itemHighlightIcon = c18138z6.getItemHighlightIcon();
        this.crossNotifIcon = c18138z6.getCrossNotifIcon();
        this.bundleId = c18138z6.getBundleId();
    }

    @NonNull
    public static NativeAppwallBanner newBanner(@NonNull C18138z6 c18138z6) {
        return new NativeAppwallBanner(c18138z6);
    }

    @Nullable
    public ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    @Nullable
    public String getBubbleId() {
        return this.bubbleId;
    }

    @Nullable
    public String getBundleId() {
        return this.bundleId;
    }

    public int getCoins() {
        return this.coins;
    }

    @Nullable
    public ImageData getCoinsIcon() {
        return this.coinsIcon;
    }

    public int getCoinsIconBgColor() {
        return this.coinsIconBgColor;
    }

    public int getCoinsIconTextColor() {
        return this.coinsIconTextColor;
    }

    @Nullable
    public ImageData getCrossNotifIcon() {
        return this.crossNotifIcon;
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
    }

    @Nullable
    public ImageData getIcon() {
        return this.icon;
    }

    @NonNull
    public String getId() {
        return this.f128668id;
    }

    @Nullable
    public ImageData getItemHighlightIcon() {
        return this.itemHighlightIcon;
    }

    @Nullable
    public ImageData getLabelIcon() {
        return this.labelIcon;
    }

    @Nullable
    public String getLabelType() {
        return this.labelType;
    }

    public int getMrgsId() {
        return this.mrgsId;
    }

    @Nullable
    public String getPaidType() {
        return this.paidType;
    }

    public float getRating() {
        return this.rating;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    @Nullable
    public ImageData getStatusIcon() {
        return this.statusIcon;
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    public int getVotes() {
        return this.votes;
    }

    public boolean isAppInstalled() {
        return this.appInstalled;
    }

    public boolean isBanner() {
        return this.isBanner;
    }

    public boolean isHasNotification() {
        return this.hasNotification;
    }

    public boolean isItemHighlight() {
        return this.isItemHighlight;
    }

    public boolean isMain() {
        return this.isMain;
    }

    public boolean isRequireCategoryHighlight() {
        return this.isRequireCategoryHighlight;
    }

    public boolean isRequireWifi() {
        return this.isRequireWifi;
    }

    public boolean isSubItem() {
        return this.isSubItem;
    }

    public void setHasNotification(boolean z2) {
        this.hasNotification = z2;
    }

    @NonNull
    public String toString() {
        return "NativeAppwallBanner{id='" + this.f128668id + "', description='" + this.description + "', title='" + this.title + "', bubbleId='" + this.bubbleId + "', labelType='" + this.labelType + "', status='" + this.status + "', paidType='" + this.paidType + "', bundleId='" + this.bundleId + "', mrgsId=" + this.mrgsId + ", coins=" + this.coins + ", coinsIconBgColor=" + this.coinsIconBgColor + ", coinsIconTextColor=" + this.coinsIconTextColor + ", votes=" + this.votes + ", rating=" + this.rating + ", isMain=" + this.isMain + ", isRequireCategoryHighlight=" + this.isRequireCategoryHighlight + ", isItemHighlight=" + this.isItemHighlight + ", isBanner=" + this.isBanner + ", isRequireWifi=" + this.isRequireWifi + ", isSubItem=" + this.isSubItem + ", appInstalled=" + this.appInstalled + ", icon=" + this.icon + ", coinsIcon=" + this.coinsIcon + ", labelIcon=" + this.labelIcon + ", gotoAppIcon=" + this.gotoAppIcon + ", statusIcon=" + this.statusIcon + ", bubbleIcon=" + this.bubbleIcon + ", itemHighlightIcon=" + this.itemHighlightIcon + ", crossNotifIcon=" + this.crossNotifIcon + ", hasNotification=" + this.hasNotification + '}';
    }
}

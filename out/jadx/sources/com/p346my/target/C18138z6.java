package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.z6 */
/* JADX INFO: loaded from: classes11.dex */
public class C18138z6 extends AbstractC17715b {
    private boolean appInstalled;

    @Nullable
    private ImageData bubbleIcon;

    @Nullable
    private String bubbleId;
    private int coins;

    @Nullable
    private ImageData coinsIcon;
    private int coinsIconBgColor = -552418;
    private int coinsIconTextColor = -1;

    @Nullable
    private ImageData crossNotifIcon;

    @Nullable
    private ImageData gotoAppIcon;
    private boolean hasNotification;
    private boolean isBanner;
    private boolean isItemHighlight;
    private boolean isMain;
    private boolean isRequireCategoryHighlight;
    private boolean isRequireWifi;
    private boolean isSubItem;

    @Nullable
    private ImageData itemHighlightIcon;

    @Nullable
    private ImageData labelIcon;

    @Nullable
    private String labelType;
    private int mrgsId;

    @Nullable
    private String status;

    @Nullable
    private ImageData statusIcon;

    private C18138z6() {
    }

    @NonNull
    public static C18138z6 newBanner() {
        return new C18138z6();
    }

    @Nullable
    public ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    @Nullable
    public String getBubbleId() {
        return this.bubbleId;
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

    @Nullable
    public ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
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
    public String getStatus() {
        return this.status;
    }

    @Nullable
    public ImageData getStatusIcon() {
        return this.statusIcon;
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

    public void setAppInstalled(boolean z2) {
        this.appInstalled = z2;
    }

    public void setBanner(boolean z2) {
        this.isBanner = z2;
    }

    public void setBubbleIcon(@Nullable ImageData imageData) {
        this.bubbleIcon = imageData;
    }

    public void setBubbleId(@Nullable String str) {
        this.bubbleId = str;
    }

    public void setCoins(int i3) {
        this.coins = i3;
    }

    public void setCoinsIcon(@Nullable ImageData imageData) {
        this.coinsIcon = imageData;
    }

    public void setCoinsIconBgColor(int i3) {
        this.coinsIconBgColor = i3;
    }

    public void setCoinsIconTextColor(int i3) {
        this.coinsIconTextColor = i3;
    }

    public void setCrossNotifIcon(@Nullable ImageData imageData) {
        this.crossNotifIcon = imageData;
    }

    public void setGotoAppIcon(@Nullable ImageData imageData) {
        this.gotoAppIcon = imageData;
    }

    public void setHasNotification(boolean z2) {
        this.hasNotification = z2;
    }

    public void setItemHighlight(boolean z2) {
        this.isItemHighlight = z2;
    }

    public void setItemHighlightIcon(@Nullable ImageData imageData) {
        this.itemHighlightIcon = imageData;
    }

    public void setLabelIcon(@Nullable ImageData imageData) {
        this.labelIcon = imageData;
    }

    public void setLabelType(@Nullable String str) {
        this.labelType = str;
    }

    public void setMain(boolean z2) {
        this.isMain = z2;
    }

    public void setMrgsId(int i3) {
        this.mrgsId = i3;
    }

    public void setRequireCategoryHighlight(boolean z2) {
        this.isRequireCategoryHighlight = z2;
    }

    public void setRequireWifi(boolean z2) {
        this.isRequireWifi = z2;
    }

    public void setStatus(@Nullable String str) {
        this.status = str;
    }

    public void setStatusIcon(@Nullable ImageData imageData) {
        this.statusIcon = imageData;
    }

    public void setSubItem(boolean z2) {
        this.isSubItem = z2;
    }
}

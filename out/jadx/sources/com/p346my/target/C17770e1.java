package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.e1 */
/* JADX INFO: loaded from: classes2.dex */
public class C17770e1 extends AbstractC17715b {

    @Nullable
    private String adSlotId;

    @Nullable
    private String apiFramework;
    private int assetHeight;
    private int assetWidth;
    private int expandedHeight;
    private int expandedWidth;

    @Nullable
    private String htmlResource;

    @Nullable
    private String iframeResource;

    @Nullable
    private String required;

    @Nullable
    private String staticResource;

    private C17770e1() {
        this.type = "companion";
    }

    @NonNull
    public static C17770e1 newBanner() {
        return new C17770e1();
    }

    @Nullable
    public String getAdSlotID() {
        return this.adSlotId;
    }

    @Nullable
    public String getApiFramework() {
        return this.apiFramework;
    }

    public int getAssetHeight() {
        return this.assetHeight;
    }

    public int getAssetWidth() {
        return this.assetWidth;
    }

    public int getExpandedHeight() {
        return this.expandedHeight;
    }

    public int getExpandedWidth() {
        return this.expandedWidth;
    }

    @Nullable
    public String getHtmlResource() {
        return this.htmlResource;
    }

    @Nullable
    public String getIframeResource() {
        return this.iframeResource;
    }

    @Nullable
    public String getRequired() {
        return this.required;
    }

    @Nullable
    public String getStaticResource() {
        return this.staticResource;
    }

    public void setAdSlotID(@Nullable String str) {
        this.adSlotId = str;
    }

    public void setApiFramework(@Nullable String str) {
        this.apiFramework = str;
    }

    public void setAssetHeight(int i3) {
        this.assetHeight = i3;
    }

    public void setAssetWidth(int i3) {
        this.assetWidth = i3;
    }

    public void setExpandedHeight(int i3) {
        this.expandedHeight = i3;
    }

    public void setExpandedWidth(int i3) {
        this.expandedWidth = i3;
    }

    public void setHtmlResource(@Nullable String str) {
        this.htmlResource = str;
    }

    public void setIframeResource(@Nullable String str) {
        this.iframeResource = str;
    }

    public void setRequired(@Nullable String str) {
        this.required = str;
    }

    public void setStaticResource(@Nullable String str) {
        this.staticResource = str;
    }
}

package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.ShareButtonData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.f0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17786f0 extends AbstractC17715b {

    @Nullable
    private String adText;

    @Nullable
    private ImageData preview;

    @NonNull
    private final ArrayList<C17770e1> companionBanners = new ArrayList<>();

    @NonNull
    private final ArrayList<ShareButtonData> shareButtonDatas = new ArrayList<>();

    @Nullable
    private C17863j9 shoppableBanner = null;

    @Nullable
    private C17829h9 shoppableAdsData = null;

    @NonNull
    private String closeActionText = "Close";

    @NonNull
    private String replayActionText = "Replay";

    @NonNull
    private String closeDelayActionText = "Ad can be skipped after %ds";
    private boolean autoMute = false;
    private boolean autoPlay = true;
    private boolean hasCtaButton = true;
    private boolean allowReplay = true;
    private boolean showPlayerControls = true;
    private boolean allowClose = true;
    private boolean allowSeek = false;
    private boolean allowSkip = false;
    private boolean allowTrackChange = false;
    private boolean allowPause = true;
    private float allowCloseDelay = 0.0f;
    private float point = -1.0f;
    private float pointP = -1.0f;
    private int mediaSectionType = 0;

    public void addCompanion(@NonNull C17770e1 c17770e1) {
        this.companionBanners.add(c17770e1);
    }

    public void addShareButtonData(@NonNull ShareButtonData shareButtonData) {
        this.shareButtonDatas.add(shareButtonData);
    }

    @Nullable
    public String getAdText() {
        return this.adText;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    @NonNull
    public String getCloseActionText() {
        return this.closeActionText;
    }

    @NonNull
    public String getCloseDelayActionText() {
        return this.closeDelayActionText;
    }

    @NonNull
    public ArrayList<C17770e1> getCompanionBanners() {
        return new ArrayList<>(this.companionBanners);
    }

    public int getMediaSectionType() {
        return this.mediaSectionType;
    }

    public float getPoint() {
        return this.point;
    }

    public float getPointP() {
        return this.pointP;
    }

    @Nullable
    public ImageData getPreview() {
        return this.preview;
    }

    @NonNull
    public String getReplayActionText() {
        return this.replayActionText;
    }

    @NonNull
    public ArrayList<ShareButtonData> getShareButtonDatas() {
        return new ArrayList<>(this.shareButtonDatas);
    }

    @Nullable
    public C17829h9 getShoppableAdsData() {
        return this.shoppableAdsData;
    }

    @Nullable
    public C17863j9 getShoppableBanner() {
        return this.shoppableBanner;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public boolean isAllowPause() {
        return this.allowPause;
    }

    public boolean isAllowReplay() {
        return this.allowReplay;
    }

    public boolean isAllowSeek() {
        return this.allowSeek;
    }

    public boolean isAllowSkip() {
        return this.allowSkip;
    }

    public boolean isAllowTrackChange() {
        return this.allowTrackChange;
    }

    public boolean isAutoMute() {
        return this.autoMute;
    }

    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    public boolean isHasCtaButton() {
        return this.hasCtaButton;
    }

    public boolean isShowPlayerControls() {
        return this.showPlayerControls;
    }

    public void setAdText(@Nullable String str) {
        this.adText = str;
    }

    public void setAllowClose(boolean z2) {
        this.allowClose = z2;
    }

    public void setAllowCloseDelay(float f3) {
        this.allowCloseDelay = f3;
    }

    public void setAllowPause(boolean z2) {
        this.allowPause = z2;
    }

    public void setAllowReplay(boolean z2) {
        this.allowReplay = z2;
    }

    public void setAllowSeek(boolean z2) {
        this.allowSeek = z2;
    }

    public void setAllowSkip(boolean z2) {
        this.allowSkip = z2;
    }

    public void setAllowTrackChange(boolean z2) {
        this.allowTrackChange = z2;
    }

    public void setAutoMute(boolean z2) {
        this.autoMute = z2;
    }

    public void setAutoPlay(boolean z2) {
        this.autoPlay = z2;
    }

    public void setCloseActionText(@NonNull String str) {
        this.closeActionText = str;
    }

    public void setCloseDelayActionText(@NonNull String str) {
        this.closeDelayActionText = str;
    }

    public void setHasCtaButton(boolean z2) {
        this.hasCtaButton = z2;
    }

    public void setMediaSectionType(int i3) {
        this.mediaSectionType = i3;
    }

    public void setPoint(float f3) {
        this.point = f3;
    }

    public void setPointP(float f3) {
        this.pointP = f3;
    }

    public void setPreview(@Nullable ImageData imageData) {
        this.preview = imageData;
    }

    public void setReplayActionText(@NonNull String str) {
        this.replayActionText = str;
    }

    public void setShoppableAdsData(@Nullable C17829h9 c17829h9) {
        this.shoppableAdsData = c17829h9;
    }

    public void setShoppableBanner(@Nullable C17863j9 c17863j9) {
        this.shoppableBanner = c17863j9;
    }

    public void setShowPlayerControls(boolean z2) {
        this.showPlayerControls = z2;
    }
}

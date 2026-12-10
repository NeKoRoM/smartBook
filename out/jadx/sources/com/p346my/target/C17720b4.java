package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.b4 */
/* JADX INFO: loaded from: classes4.dex */
public class C17720b4 extends AbstractC18005r3 {

    @Nullable
    private ImageData adIcon;

    @Nullable
    private String adIconClickLink;

    @Nullable
    private AbstractC18005r3 endCard;
    private int style;

    @Nullable
    private C17757d5 videoBanner;
    private boolean closeOnClick = true;
    private boolean videoRequired = false;

    @NonNull
    private final List<C18039t3> interstitialAdCards = new ArrayList();

    @NonNull
    private final C18010r8 promoStyleSettings = C18010r8.m117765l();

    private C17720b4() {
    }

    @NonNull
    public static C17720b4 newBanner() {
        return new C17720b4();
    }

    public void addInterstitialAdCard(@NonNull C18039t3 c18039t3) {
        this.interstitialAdCards.add(c18039t3);
    }

    @Nullable
    public ImageData getAdIcon() {
        return this.adIcon;
    }

    @Nullable
    public String getAdIconClickLink() {
        return this.adIconClickLink;
    }

    @Nullable
    public AbstractC18005r3 getEndCard() {
        return this.endCard;
    }

    @NonNull
    public List<C18039t3> getInterstitialAdCards() {
        return this.interstitialAdCards;
    }

    @NonNull
    public C18010r8 getPromoStyleSettings() {
        return this.promoStyleSettings;
    }

    public int getStyle() {
        return this.style;
    }

    @Nullable
    public C17757d5 getVideoBanner() {
        return this.videoBanner;
    }

    public boolean isCloseOnClick() {
        if (this.videoBanner != null) {
            return false;
        }
        return this.closeOnClick;
    }

    public boolean isVideoRequired() {
        return this.videoRequired;
    }

    public void setAdIcon(@Nullable ImageData imageData) {
        this.adIcon = imageData;
    }

    public void setAdIconClickLink(@Nullable String str) {
        this.adIconClickLink = str;
    }

    public void setCloseOnClick(boolean z2) {
        this.closeOnClick = z2;
    }

    public void setEndCard(@Nullable AbstractC18005r3 abstractC18005r3) {
        this.endCard = abstractC18005r3;
    }

    public void setStyle(int i3) {
        this.style = i3;
    }

    public void setVideoBanner(@Nullable C17757d5 c17757d5) {
        this.videoBanner = c17757d5;
    }

    public void setVideoRequired(boolean z2) {
        this.videoRequired = z2;
    }
}

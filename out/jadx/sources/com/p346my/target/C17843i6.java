package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.i6 */
/* JADX INFO: loaded from: classes14.dex */
public class C17843i6 extends AbstractC17715b {

    @Nullable
    private C17911m6 content;

    @Nullable
    private ImageData ctcIcon;

    @Nullable
    private C17757d5 videoBanner;

    @NonNull
    private final List<C17877k6> nativeAdCards = new ArrayList();

    @NonNull
    private String ctcText = "Try to play";

    private C17843i6() {
    }

    @NonNull
    public static C17843i6 newBanner() {
        return new C17843i6();
    }

    public void addNativeAdCard(@NonNull C17877k6 c17877k6) {
        this.nativeAdCards.add(c17877k6);
    }

    @Nullable
    public C17911m6 getContent() {
        return this.content;
    }

    @Nullable
    public ImageData getCtcIcon() {
        return this.ctcIcon;
    }

    @NonNull
    public String getCtcText() {
        return this.ctcText;
    }

    @NonNull
    public List<C17877k6> getNativeAdCards() {
        return new ArrayList(this.nativeAdCards);
    }

    @Nullable
    public C17757d5 getVideoBanner() {
        return this.videoBanner;
    }

    public void setContent(@Nullable C17911m6 c17911m6) {
        this.content = c17911m6;
    }

    public void setCtcIcon(@Nullable ImageData imageData) {
        this.ctcIcon = imageData;
    }

    public void setCtcText(@NonNull String str) {
        this.ctcText = str;
    }

    public void setVideoBanner(@Nullable C17757d5 c17757d5) {
        this.videoBanner = c17757d5;
    }
}

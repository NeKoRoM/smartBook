package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.d5 */
/* JADX INFO: loaded from: classes.dex */
public final class C17757d5 extends AbstractC17786f0 {

    @Nullable
    private AbstractC17774e5 mediaData;

    private C17757d5() {
    }

    @NonNull
    public static C17757d5 newAudioBanner() {
        return newBanner();
    }

    @NonNull
    public static <T extends AbstractC17774e5> C17757d5 newBanner() {
        return new C17757d5();
    }

    @NonNull
    public static C17757d5 newVideoBanner() {
        return newBanner();
    }

    @Override // com.p346my.target.AbstractC17715b
    public int getHeight() {
        AbstractC17774e5 abstractC17774e5 = this.mediaData;
        if (abstractC17774e5 != null) {
            return abstractC17774e5.getHeight();
        }
        return 0;
    }

    @Nullable
    public AbstractC17774e5 getMediaData() {
        return this.mediaData;
    }

    @Override // com.p346my.target.AbstractC17715b
    public int getWidth() {
        AbstractC17774e5 abstractC17774e5 = this.mediaData;
        if (abstractC17774e5 != null) {
            return abstractC17774e5.getWidth();
        }
        return 0;
    }

    public void setMediaData(@Nullable AbstractC17774e5 abstractC17774e5) {
        this.mediaData = abstractC17774e5;
    }
}

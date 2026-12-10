package com.p346my.target.nativeads.banners;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.C17877k6;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: loaded from: classes5.dex */
public class NativePromoCard {

    @Nullable
    private final String ctaText;

    @Nullable
    private final String description;

    @Nullable
    private final String discount;

    @Nullable
    private final ImageData image;

    @Nullable
    private final String title;

    private NativePromoCard(@NonNull C17877k6 c17877k6) {
        if (TextUtils.isEmpty(c17877k6.getTitle())) {
            this.title = null;
        } else {
            this.title = c17877k6.getTitle();
        }
        if (TextUtils.isEmpty(c17877k6.getDescription())) {
            this.description = null;
        } else {
            this.description = c17877k6.getDescription();
        }
        if (TextUtils.isEmpty(c17877k6.getCtaText())) {
            this.ctaText = null;
        } else {
            this.ctaText = c17877k6.getCtaText();
        }
        this.discount = c17877k6.getDiscount();
        this.image = c17877k6.getImage();
    }

    @NonNull
    public static NativePromoCard newCard(@NonNull C17877k6 c17877k6) {
        return new NativePromoCard(c17877k6);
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
    public String getDiscount() {
        return this.discount;
    }

    @Nullable
    public ImageData getImage() {
        return this.image;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }
}

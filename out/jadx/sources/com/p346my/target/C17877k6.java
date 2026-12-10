package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.k6 */
/* JADX INFO: loaded from: classes5.dex */
public class C17877k6 extends AbstractC17715b {

    @Nullable
    private String discount;

    private C17877k6() {
    }

    @NonNull
    public static C17877k6 newCard(@NonNull C17843i6 c17843i6) {
        C17877k6 c17877k6 = new C17877k6();
        c17877k6.ctaText = c17843i6.ctaText;
        c17877k6.navigationType = c17843i6.navigationType;
        c17877k6.urlscheme = c17843i6.urlscheme;
        c17877k6.bundleId = c17843i6.bundleId;
        c17877k6.directLink = c17843i6.directLink;
        c17877k6.openInBrowser = c17843i6.openInBrowser;
        c17877k6.deeplink = c17843i6.deeplink;
        c17877k6.clickArea = c17843i6.clickArea;
        c17877k6.rating = c17843i6.rating;
        c17877k6.votes = c17843i6.votes;
        c17877k6.domain = c17843i6.domain;
        c17877k6.category = c17843i6.category;
        c17877k6.subCategory = c17843i6.subCategory;
        return c17877k6;
    }

    @Nullable
    public String getDiscount() {
        return this.discount;
    }

    public void setDiscount(@Nullable String str) {
        this.discount = str;
    }
}
